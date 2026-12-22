package com.exemplo.funcionarios.repository;

import com.exemplo.funcionarios.model.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {

    // Busca por nome (ignorando maiúsculas/minúsculas)
    List<Funcionario> findByNomeContainingIgnoreCase(String nome);

    // Busca por departamento
    List<Funcionario> findByDepartamentoIgnoreCase(String departamento);

    // Verifica se já existe CPF cadastrado
    boolean existsByCpf(String cpf);

    // Verifica se já existe email cadastrado
    boolean existsByEmail(String email);

    // Busca por CPF
    Optional<Funcionario> findByCpf(String cpf);

    // Busca personalizada por nome ou cargo
    @Query("SELECT f FROM Funcionario f WHERE " +
           "LOWER(f.nome) LIKE LOWER(CONCAT('%', :termo, '%')) OR " +
           "LOWER(f.cargo) LIKE LOWER(CONCAT('%', :termo, '%')) OR " +
           "LOWER(f.departamento) LIKE LOWER(CONCAT('%', :termo, '%'))")
    List<Funcionario> buscarPorTermo(@Param("termo") String termo);
}
