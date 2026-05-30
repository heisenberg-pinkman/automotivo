package com.example.automotivo.controller;

import com.example.automotivo.entity.Veiculo;
import com.example.automotivo.service.VeiculoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/veiculos")
@CrossOrigin("*")
public class VeiculoController {

    private final VeiculoService veiculoService;

    public VeiculoController(VeiculoService veiculoService) {
        this.veiculoService = veiculoService;
    }

    @GetMapping
    public List<Veiculo> listarTodos() {
        return veiculoService.listarTodos();
    }

    @PostMapping
    public Veiculo cadastrar(@RequestBody Veiculo veiculo) {
        return veiculoService.salvar(veiculo);
    }

    @GetMapping("/{id}")
    public Optional<Veiculo> buscarPorId(@PathVariable Long id) {
        return veiculoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Veiculo atualizar(@PathVariable Long id, @RequestBody Veiculo veiculo) {
        return veiculoService.atualizar(id, veiculo);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        veiculoService.deletar(id);
    }

    @GetMapping("/modelo/{modelo}")
    public List<Veiculo> buscarPorModelo(@PathVariable String modelo) {
        return veiculoService.buscarPorModelo(modelo);
    }

    @GetMapping("/ano/{ano}")
    public List<Veiculo> buscarPorAno(@PathVariable Integer ano) {
        return veiculoService.buscarPorAno(ano);
    }

    @GetMapping("/status/{status}")
    public List<Veiculo> buscarPorStatus(@PathVariable String status) {
        return veiculoService.buscarPorStatus(status);
    }

    @GetMapping("/marca/{marca}")
    public List<Veiculo> buscarPorMarca(@PathVariable String marca) {
        return veiculoService.buscarPorMarca(marca);
    }
}