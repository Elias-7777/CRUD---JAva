package com.exemplo.funcionarios.service;

import com.exemplo.funcionarios.model.Funcionario;
import com.exemplo.funcionarios.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FuncionarioService {

    @Autowired
    private FuncionarioRepository repository;

    public List<Funcionario> listarTodos() {
        return repository.findAll();
    }

    public Optional<Funcionario> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Funcionario salvar(Funcionario funcionario) {
        // Validação de CPF duplicado
        if (repository.existsByCpf(funcionario.getCpf())) {
            throw new IllegalArgumentException("Já existe um funcionário com este CPF.");
        }
        // Validação de email duplicado
        if (repository.existsByEmail(funcionario.getEmail())) {
            throw new IllegalArgumentException("Já existe um funcionário com este email.");
        }
        return repository.save(funcionario);
    }

    public Funcionario atualizar(Long id, Funcionario dadosNovos) {
        Funcionario existente = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Funcionário não encontrado com ID: " + id));

        existente.setNome(dadosNovos.getNome());
        existente.setEmail(dadosNovos.getEmail());
        existente.setCargo(dadosNovos.getCargo());
        existente.setSalario(dadosNovos.getSalario());
        existente.setDepartamento(dadosNovos.getDepartamento());
        existente.setTelefone(dadosNovos.getTelefone());
        existente.setDataAdmissao(dadosNovos.getDataAdmissao());

        return repository.save(existente);
    }

    public void deletar(Long id) {
        if (!repository.existsById(id)) {
            throw new IllegalArgumentException("Funcionário não encontrado com ID: " + id);
        }
        repository.deleteById(id);
    }

    public List<Funcionario> buscar(String termo) {
        if (termo == null || termo.isBlank()) {
            return repository.findAll();
        }
        return repository.buscarPorTermo(termo);
    }
}
