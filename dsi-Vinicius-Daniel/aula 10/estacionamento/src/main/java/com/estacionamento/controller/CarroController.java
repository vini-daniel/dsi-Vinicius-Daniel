package com.estacionamento.controller;

import com.estacionamento.model.Carro;
import com.estacionamento.repository.CarroRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class CarroController {

    private final CarroRepository carroRepository;

    public CarroController(CarroRepository carroRepository) {
        this.carroRepository = carroRepository;
    }

    // Listar todos os carros
    @GetMapping("/carros")
    public String listar(Model model) {
        model.addAttribute("carros", carroRepository.findAll());
        model.addAttribute("carro", new Carro());

        return "carros";
    }

    // Cadastrar ou atualizar um carro
    @PostMapping("/carros/salvar")
    public String salvar(@ModelAttribute Carro carro) {
        carroRepository.save(carro);

        return "redirect:/carros";
    }

    // Carregar um carro para edição
    @GetMapping("/carros/editar/{placa}")
    public String editar(@PathVariable String placa, Model model) {
        Carro carro = carroRepository.findById(placa)
                .orElseThrow(() -> new IllegalArgumentException("Carro não encontrado"));

        model.addAttribute("carro", carro);
        model.addAttribute("carros", carroRepository.findAll());

        return "carros";
    }

    // Excluir um carro
    @GetMapping("/carros/excluir/{placa}")
    public String excluir(@PathVariable String placa) {
        carroRepository.deleteById(placa);

        return "redirect:/carros";
    }
}
