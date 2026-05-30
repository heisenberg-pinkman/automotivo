package com.example.automotivo.controller;

import com.example.automotivo.entity.Marca;
import com.example.automotivo.service.MarcaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/marcas")
@CrossOrigin("*")
public class MarcaController {

    private final MarcaService marcaService;

    public MarcaController(MarcaService marcaService) {
        this.marcaService = marcaService;
    }

    @GetMapping
    public List<Marca> listarTodas() {
        return marcaService.listarTodas();
    }

    @PostMapping
    public Marca cadastrar(@RequestBody Marca marca) {
        return marcaService.salvar(marca);
    }

    @GetMapping("/{id}")
    public Optional<Marca> buscarPorId(@PathVariable Long id) {
        return marcaService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        marcaService.deletar(id);
    }
}