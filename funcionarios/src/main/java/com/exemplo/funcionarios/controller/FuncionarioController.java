package com.exemplo.funcionarios.controller;

import com.exemplo.funcionarios.model.Funcionario;
import com.exemplo.funcionarios.service.FuncionarioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/funcionarios")
@CrossOrigin(origins = "*")
public class FuncionarioController {

    @Autowired
    private FuncionarioService service;

    // GET /api/funcionarios → lista todos
    @GetMapping
    public ResponseEntity<List<Funcionario>> listarTodos(
            @RequestParam(required = false) String busca) {
        List<Funcionario> lista = service.buscar(busca);
        return ResponseEntity.ok(lista);
    }

    // GET /api/funcionarios/{id} → busca por id
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/funcionarios → cadastra novo
    @PostMapping
    public ResponseEntity<?> cadastrar(@Valid @RequestBody Funcionario funcionario) {
        try {
            Funcionario salvo = service.salvar(funcionario);
            return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    // PUT /api/funcionarios/{id} → atualiza
    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id,
                                        @Valid @RequestBody Funcionario funcionario) {
        try {
            Funcionario atualizado = service.atualizar(id, funcionario);
            return ResponseEntity.ok(atualizado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    // DELETE /api/funcionarios/{id} → remove
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {
        try {
            service.deletar(id);
            return ResponseEntity.ok(Map.of("mensagem", "Funcionário removido com sucesso."));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }
}
