package com.projetocarros.service;

import com.projetocarros.dto.CarroRequest;
import com.projetocarros.dto.CarroResponse;
import com.projetocarros.exception.PlacaDuplicadaException;
import com.projetocarros.exception.RecursoNaoEncontradoException;
import com.projetocarros.model.Carro;
import com.projetocarros.repository.CarroRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Regras de negócio da API de carros (tarefas 5, 6 e 7 do Trello).
 */
@Service
public class CarroService {

    private final CarroRepository carroRepository;

    public CarroService(CarroRepository carroRepository) {
        this.carroRepository = carroRepository;
    }

    /**
     * Tarefa 6: GET /api/carros — listar todos os carros.
     */
    @Transactional(readOnly = true)
    public List<CarroResponse> listar() {
        return carroRepository.findAll().stream()
                .map(CarroResponse::from)
                .toList();
    }

    /**
     * Tarefa 6: GET /api/carros/{id} — buscar carro por ID.
     */
    @Transactional(readOnly = true)
    public CarroResponse buscarPorId(Long id) {
        Carro carro = carroRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Carro não encontrado com o id " + id + "."));
        return CarroResponse.from(carro);
    }

    /**
     * Tarefa 5: POST /api/carros — cadastrar carro com placa única.
     */
    @Transactional
    public CarroResponse cadastrar(CarroRequest request) {
        if (carroRepository.existsByPlacaIgnoreCase(request.placa())) {
            throw new PlacaDuplicadaException("Já existe um carro cadastrado com a placa " + request.placa() + ".");
        }
        Carro carro = new Carro();
        aplicarDados(carro, request);
        return CarroResponse.from(carroRepository.save(carro));
    }

    /**
     * Tarefa 7: PUT /api/carros/{id} — editar carro.
     */
    @Transactional
    public CarroResponse atualizar(Long id, CarroRequest request) {
        Carro carro = carroRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Carro não encontrado com o id " + id + "."));

        if (carroRepository.existsByPlacaIgnoreCaseAndIdNot(request.placa(), id)) {
            throw new PlacaDuplicadaException("Já existe outro carro cadastrado com a placa " + request.placa() + ".");
        }

        aplicarDados(carro, request);
        return CarroResponse.from(carroRepository.save(carro));
    }

    /**
     * Tarefa 7: DELETE /api/carros/{id} — excluir carro.
     */
    @Transactional
    public void excluir(Long id) {
        if (!carroRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Carro não encontrado com o id " + id + ".");
        }
        carroRepository.deleteById(id);
    }

    private void aplicarDados(Carro carro, CarroRequest request) {
        carro.setMarca(request.marca().trim());
        carro.setModelo(request.modelo().trim());
        carro.setAno(request.ano());
        carro.setPlaca(request.placa().trim().toUpperCase());
        carro.setCor(request.cor() == null ? null : request.cor().trim());
        carro.setPreco(request.preco());
        carro.setDescricao(request.descricao());
    }
}
