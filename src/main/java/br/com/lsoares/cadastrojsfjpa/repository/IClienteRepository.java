package br.com.lsoares.cadastrojsfjpa.repository;

import br.com.lsoares.cadastrojsfjpa.domain.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IClienteRepository extends JpaRepository<Cliente, Long> {

    // O método findByCpf deve aceitar String, que agora é o tipo correto para o CPF
    Cliente findByCpf(String cpf); // <-- Tipo de retorno e argumento corrigidos para String

}