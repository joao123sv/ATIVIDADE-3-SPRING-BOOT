package com.exemplo.contatos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
@RequestMapping("/contatos")
public class ContatosApplication {

    public static void main(String[] args) {
        SpringApplication.run(ContatosApplication.class, args);
    }

    // Endpoint para Criar (POST)
    @PostMapping
    public String criarContato() {
        return "Contato criado com sucesso!";
    }

    // Endpoint para Listar (GET)
    @GetMapping
    public String listarContatos() {
        return "Lista de contatos recuperada com sucesso!";
    }

    // Endpoint para Atualizar (PUT)
    @PutMapping
    public String atualizarContato() {
        return "Contato atualizado com sucesso!";
    }

    // Endpoint para Deletar (DELETE)
    @DeleteMapping
    public String deletarContato() {
        return "Contato removido com sucesso!";
    }
}