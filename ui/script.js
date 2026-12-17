const API = "http://localhost:8080/api/carros";
// No deploy do Render, troque para, ex.:
// const API = "https://projeto-carros-api.onrender.com/api/carros";

const form = document.getElementById("carro-form");
const lista = document.getElementById("lista");
const mensagem = document.getElementById("mensagem");
const vazio = document.getElementById("vazio");
const tituloForm = document.getElementById("titulo-form");
const btnSalvar = document.getElementById("btn-salvar");

let carrosCache = [];
let editandoId = null;

const $ = (id) => document.getElementById(id);

function escaparHtml(texto) {
    return String(texto ?? "").replace(/[&<>"']/g, (ch) => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#39;"
    }[ch]));
}

function formatarMoeda(valor) {
    const numero = Number(valor);
    if (Number.isNaN(numero)) return "—";
    return numero.toLocaleString("pt-BR", { style: "currency", currency: "BRL" });
}

// Tarefa 12: validação dos campos do formulário
function validarCampos() {
    const marca = $("marca").value.trim();
    const modelo = $("modelo").value.trim();
    const ano = Number($("ano").value);
    const placa = $("placa").value.trim();
    const preco = Number($("preco").value);
    const anoAtual = new Date().getFullYear();

    if (!marca) return { ok: false, texto: "Informe a marca do carro." };
    if (!modelo) return { ok: false, texto: "Informe o modelo do carro." };
    if (!Number.isInteger(ano) || ano < 1886 || ano > anoAtual + 1) {
        return { ok: false, texto: `Informe um ano válido (1886 até ${anoAtual + 1}).` };
    }
    if (placa.length < 7 || placa.length > 10) {
        return { ok: false, texto: "A placa deve ter entre 7 e 10 caracteres." };
    }
    if (!Number.isFinite(preco) || preco <= 0) {
        return { ok: false, texto: "Informe um valor maior que zero." };
    }

    return {
        ok: true,
        dados: {
            marca,
            modelo,
            ano,
            placa: placa.toUpperCase(),
            cor: $("cor").value.trim(),
            preco,
            descricao: $("descricao").value.trim() || null
        }
    };
}

form.addEventListener("submit", async (event) => {
    event.preventDefault();

    const validacao = validarCampos();
    if (!validacao.ok) {
        mostrarMensagem(validacao.texto, "erro");
        return;
    }

    const metodo = editandoId ? "PUT" : "POST";
    const url = editandoId ? `${API}/${editandoId}` : API;

    let response;
    try {
        response = await fetch(url, {
            method: metodo,
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(validacao.dados)
        });
    } catch {
        mostrarMensagem("Não foi possível conectar à API. Verifique se o Spring Boot está rodando em http://localhost:8080.", "erro");
        return;
    }

    if (!response.ok) {
        mostrarMensagem(await extrairMensagemErro(response, "Não foi possível salvar o carro."), "erro");
        return;
    }

    mostrarMensagem(editandoId ? "Carro atualizado com sucesso!" : "Carro cadastrado com sucesso!", "sucesso");
    limparForm();
    await listarCarros();
});

async function extrairMensagemErro(response, fallback) {
    try {
        const dados = await response.json();
        if (dados?.errors && typeof dados.errors === "object") {
            const primeiraMensagem = Object.values(dados.errors).find(Boolean);
            if (primeiraMensagem) return primeiraMensagem;
        }
        return dados?.message || fallback;
    } catch {
        return fallback;
    }
}

// Tarefa 13: integração com a API; tarefa 14: listagem
async function listarCarros() {
    let response;
    try {
        response = await fetch(API);
    } catch {
        lista.innerHTML = "";
        vazio.hidden = true;
        mostrarMensagem("Não foi possível conectar à API. Verifique se o Spring Boot está rodando.", "erro");
        return;
    }

    if (!response.ok) {
        mostrarMensagem(`Erro ao buscar os carros (status ${response.status}).`, "erro");
        return;
    }

    carrosCache = await response.json();
    renderizarLista();
}

function renderizarLista() {
    vazio.hidden = carrosCache.length > 0;

    lista.innerHTML = carrosCache.map((carro) => `
        <article class="car-card">
            <h3>${escaparHtml(carro.marca)} ${escaparHtml(carro.modelo)}</h3>
            <p><strong>Ano:</strong> ${escaparHtml(carro.ano)}</p>
            <p><strong>Cor:</strong> ${escaparHtml(carro.cor || "—")}</p>
            <p><strong>Placa:</strong> ${escaparHtml(carro.placa)}</p>
            <p><strong>Valor:</strong> ${formatarMoeda(carro.preco)}</p>
            ${carro.descricao ? `<p class="descricao">${escaparHtml(carro.descricao)}</p>` : ""}
            <div class="actions">
                <button type="button" data-action="edit" data-id="${carro.id}">Editar</button>
                <button type="button" class="danger" data-action="delete" data-id="${carro.id}">Excluir</button>
            </div>
        </article>
    `).join("");
}

lista.addEventListener("click", (evento) => {
    const botao = evento.target.closest("button[data-action]");
    if (!botao) return;
    const id = Number(botao.dataset.id);
    if (botao.dataset.action === "edit") editarCarro(id);
    if (botao.dataset.action === "delete") excluirCarro(id);
});

// Tarefa 15: edição de carro
function editarCarro(id) {
    const carro = carrosCache.find((item) => item.id === id);
    if (!carro) return;

    editandoId = id;
    $("id").value = carro.id;
    $("marca").value = carro.marca ?? "";
    $("modelo").value = carro.modelo ?? "";
    $("ano").value = carro.ano ?? "";
    $("cor").value = carro.cor ?? "";
    $("placa").value = carro.placa ?? "";
    $("preco").value = carro.preco ?? "";
    $("descricao").value = carro.descricao ?? "";
    tituloForm.textContent = "Editar carro";
    btnSalvar.textContent = "Atualizar carro";
    window.scrollTo({ top: 0, behavior: "smooth" });
}

// Tarefa 16: exclusão com confirmação
async function excluirCarro(id) {
    if (!confirm("Deseja realmente excluir este carro? Esta ação não pode ser desfeita.")) return;

    let response;
    try {
        response = await fetch(`${API}/${id}`, { method: "DELETE" });
    } catch {
        mostrarMensagem("Sem conexão com a API. Tente novamente.", "erro");
        return;
    }

    if (response.ok) {
        mostrarMensagem("Carro excluído com sucesso!", "sucesso");
        await listarCarros();
    } else {
        mostrarMensagem(await extrairMensagemErro(response, "Não foi possível excluir o carro."), "erro");
    }
}

function limparForm() {
    form.reset();
    editandoId = null;
    $("id").value = "";
    tituloForm.textContent = "Cadastrar carro";
    btnSalvar.textContent = "Salvar carro";
}

$("btn-cancelar").addEventListener("click", limparForm);
$("btn-atualizar").addEventListener("click", listarCarros);

let timerMensagem;
function mostrarMensagem(texto, tipo) {
    clearTimeout(timerMensagem);
    mensagem.textContent = texto;
    mensagem.className = tipo === "erro" ? "mensagem erro" : "mensagem sucesso";
    timerMensagem = setTimeout(() => {
        mensagem.textContent = "";
        mensagem.className = "mensagem";
    }, 3500);
}

listarCarros();
