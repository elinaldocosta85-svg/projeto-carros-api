package com.projetocarros.controller;

import com.projetocarros.dto.CarroRequest;
import com.projetocarros.dto.CarroResponse;
import com.projetocarros.service.CarroService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Tarefas 5, 6 e 7 do Trello: endpoints REST da API de carros.
 * Base: /api/carros
 */
@RestController
@RequestMapping("/api/carros")
public class CarroController {

    private final CarroService carroService;

    public CarroController(CarroService carroService) {
        this.carroService = carroService;
    }

    /** Tarefa 5: POST /api/carros — cadastrar. */
    @PostMapping
    public ResponseEntity<CarroResponse> cadastrar(@Valid @RequestBody CarroRequest request) {
        CarroResponse response = carroService.cadastrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /** Tarefa 6: GET /api/carros — listar todos. */
    @GetMapping
    public ResponseEntity<List<CarroResponse>> listar() {
        return ResponseEntity.ok(carroService.listar());
    }

    /** Tarefa 6: GET /api/carros/{id} — buscar por ID. */
    @GetMapping("/{id}")
    public ResponseEntity<CarroResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(carroService.buscarPorId(id));
    }

    /** Tarefa 7: PUT /api/carros/{id} — editar. */
    @PutMapping("/{id}")
    public ResponseEntity<CarroResponse> atualizar(@PathVariable Long id,
                                                    @Valid @RequestBody CarroRequest request) {
        return ResponseEntity.ok(carroService.atualizar(id, request));
    }

    /** Tarefa 7: DELETE /api/carros/{id} — excluir. */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        carroService.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
