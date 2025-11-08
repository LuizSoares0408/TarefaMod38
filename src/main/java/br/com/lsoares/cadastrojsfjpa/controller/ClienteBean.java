package br.com.lsoares.cadastrojsfjpa.controller;

import br.com.lsoares.cadastrojsfjpa.domain.Cliente;
import br.com.lsoares.cadastrojsfjpa.repository.IClienteRepository;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@SessionScoped
public class ClienteBean implements Serializable {

    private static final long serialVersionUID = 1L;

    // Injete o Repositório Spring Data JPA aqui
    @Inject
    private IClienteRepository clienteRepository;

    private Cliente cliente;
    private List<Cliente> clientes;
    private String mensagem;

    @PostConstruct
    public void init() {
        // Inicializa o novo objeto Cliente e carrega a lista
        this.cliente = new Cliente();
        this.clientes = clienteRepository.findAll();
        this.mensagem = "";
    }

    public void salvar() {
        try {
            clienteRepository.save(this.cliente);
            this.mensagem = "Cliente " + this.cliente.getNome() + " salvo com sucesso!";
            this.cliente = new Cliente(); // Limpa o formulário
            this.clientes = clienteRepository.findAll(); // Atualiza a lista
        } catch (Exception e) {
            this.mensagem = "Erro ao salvar cliente: " + e.getMessage();
        }
    }

    // Getters e Setters
    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<Cliente> getClientes() {
        return clientes;
    }

    public void setClientes(List<Cliente> clientes) {
        this.clientes = clientes;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }
}