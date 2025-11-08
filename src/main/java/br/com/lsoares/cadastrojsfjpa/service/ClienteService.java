package br.com.lsoares.cadastrojsfjpa.service;

import br.com.lsoares.cadastrojsfjpa.domain.Cliente;
import br.com.lsoares.cadastrojsfjpa.repository.IClienteRepository;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

// Usando @Named para que o CDI possa injetar em outros beans (como o ClienteBean)
@Named
public class ClienteService implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private IClienteRepository clienteRepository;

    public void salvar(Cliente cliente) {
        clienteRepository.save(cliente);
    }

    public List<Cliente> buscarTodos() {
        return clienteRepository.findAll();
    }

    // Método corrigido para aceitar String
    public Cliente buscarPorCpf(String cpf) {
        // LINHA 40 (aproximadamente): A chamada ao repositório agora passa String
        return clienteRepository.findByCpf(cpf); 
    }
    
    // Você pode adicionar mais lógica de negócio aqui, como deletar ou atualizar.
}