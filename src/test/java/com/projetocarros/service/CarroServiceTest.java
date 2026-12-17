package com.projetocarros.service;

import com.projetocarros.dto.CarroRequest;
import com.projetocarros.dto.CarroResponse;
import com.projetocarros.exception.PlacaDuplicadaException;
import com.projetocarros.exception.RecursoNaoEncontradoException;
import com.projetocarros.model.Carro;
import com.projetocarros.repository.CarroRepository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Tarefa 8 do Trello: testes unitários da camada de serviço com Mockito
 * (não exige banco de dados para executar).
 */
@ExtendWith(MockitoExtension.class)
class CarroServiceTest {

    @Mock
    private CarroRepository carroRepository;

    @InjectMocks
    private CarroService carroService;

    private CarroRequest requisicaoValida() {
        return new CarroRequest("Toyota", "Corolla", 2022, "ABC1234", "Prata",
                new BigDecimal("120000.00"), "Sedan");
    }

    private Carro carroExemplo(Long id) {
        Carro carro = new Carro();
        carro.setId(id);
        carro.setMarca("Toyota");
        carro.setModelo("Corolla");
        carro.setAno(2022);
        carro.setPlaca("ABC1234");
        carro.setCor("Prata");
        carro.setPreco(new BigDecimal("120000.00"));
        carro.setDescricao("Sedan");
        return carro;
    }

    @Test
    void listar_deveRetornarTodosOsCarros() {
        when(carroRepository.findAll()).thenReturn(List.of(carroExemplo(1L)));

        List<CarroResponse> lista = carroService.listar();

        assertEquals(1, lista.size());
        assertEquals(1L, lista.get(0).id());
    }

    @Test
    void buscarPorIdExistente_deveRetornarCarro() {
        when(carroRepository.findById(1L)).thenReturn(Optional.of(carroExemplo(1L)));

        CarroResponse resposta = carroService.buscarPorId(1L);

        assertEquals("Corolla", resposta.modelo());
    }

    @Test
    void buscarPorIdInexistente_deveLancar404() {
        when(carroRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RecursoNaoEncontradoException.class, () -> carroService.buscarPorId(99L));
    }

    @Test
    void cadastrarComPlacaNova_deveSalvar() {
        when(carroRepository.existsByPlacaIgnoreCase("ABC1234")).thenReturn(false);
        when(carroRepository.save(any(Carro.class))).thenAnswer(invocacao -> {
            Carro carro = invocacao.getArgument(0);
            carro.setId(1L);
            return carro;
        });

        CarroResponse resposta = carroService.cadastrar(requisicaoValida());

        assertEquals(1L, resposta.id());
        verify(carroRepository).save(any(Carro.class));
    }

    @Test
    void cadastrarComPlacaDuplicada_deveLancar409() {
        when(carroRepository.existsByPlacaIgnoreCase("ABC1234")).thenReturn(true);

        assertThrows(PlacaDuplicadaException.class, () -> carroService.cadastrar(requisicaoValida()));
        verify(carroRepository, never()).save(any());
    }

    @Test
    void atualizarCarroExistente_deveSalvar() {
        when(carroRepository.findById(1L)).thenReturn(Optional.of(carroExemplo(1L)));
        when(carroRepository.existsByPlacaIgnoreCaseAndIdNot("ABC1234", 1L)).thenReturn(false);
        when(carroRepository.save(any(Carro.class))).thenAnswer(invocacao -> invocacao.getArgument(0));

        CarroResponse resposta = carroService.atualizar(1L, requisicaoValida());

        assertEquals("Toyota", resposta.marca());
    }

    @Test
    void atualizarComPlacaDeOutroCarro_deveLancar409() {
        when(carroRepository.findById(1L)).thenReturn(Optional.of(carroExemplo(1L)));
        when(carroRepository.existsByPlacaIgnoreCaseAndIdNot("ABC1234", 1L)).thenReturn(true);

        assertThrows(PlacaDuplicadaException.class, () -> carroService.atualizar(1L, requisicaoValida()));
    }

    @Test
    void excluirCarroExistente_deveRemover() {
        when(carroRepository.existsById(1L)).thenReturn(true);

        carroService.excluir(1L);

        verify(carroRepository).deleteById(1L);
    }

    @Test
    void excluirCarroInexistente_deveLancar404() {
        when(carroRepository.existsById(99L)).thenReturn(false);

        assertThrows(RecursoNaoEncontradoException.class, () -> carroService.excluir(99L));
        verify(carroRepository, never()).deleteById(any());
    }
}
