package com.generation.helloworld.controller;

import java.util.Arrays;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello-world") // Caminho base para acessar este controlador
public class HelloWorldController {

    // 1. Primeiro endpoint: Exibir a mensagem "Hello World!"
    @GetMapping
    public String helloWorld() {
        return "Hello World!";
    }

    // 2. Segundo endpoint: Exibir a lista de BSM's da Generation Brasil
    @GetMapping("/bsms")
    public List<String> listBsms() {
        return Arrays.asList(
            "Orientação ao Futuro",
            "Responsabilidade Pessoal",
            "Mentalidade de Crescimento",
            "Persistência",
            "Trabalho em Equipe",
            "Atenção aos Detalhes",
            "Proatividade",
            "Comunicação"
        );
    }

    // 3. Terceiro endpoint: Exibir a lista com os objetivos de aprendizagem da semana
    @GetMapping("/objetivos")
    public List<String> listObjetivos() {
        return Arrays.asList(
            "Compreender a arquitetura em camadas do Spring (Controller)",
            "Aprender a mapear rotas utilizando a anotação @GetMapping",
            "Dominar o conceito de APIs REST utilizando o formato JSON",
            "Aprender a inicializar e subir projetos Spring Boot para o GitHub"
        );
    }
}