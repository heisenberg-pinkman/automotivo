package com.example.automotivo.service;

import com.example.automotivo.entity.Veiculo;
import com.example.automotivo.repository.VeiculoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VeiculoService {

    private final VeiculoRepository veiculoRepository;

    public VeiculoService(VeiculoRepository veiculoRepository) {
        this.veiculoRepository = veiculoRepository;
    }

    public List<Veiculo> listarTodos() {
        return veiculoRepository.findAll();
    }

    public Veiculo salvar(Veiculo veiculo) {
        return veiculoRepository.save(veiculo);
    }

    public Optional<Veiculo> buscarPorId(Long id) {
        return veiculoRepository.findById(id);
    }

    public Veiculo atualizar(Long id, Veiculo veiculo) {
        veiculo.setId(id);
        return veiculoRepository.save(veiculo);
    }

    public void deletar(Long id) {
        veiculoRepository.deleteById(id);
    }

    public List<Veiculo> buscarPorModelo(String modelo) {
        return veiculoRepository.findByModeloContainingIgnoreCase(modelo);
    }

    public List<Veiculo> buscarPorAno(Integer ano) {
        return veiculoRepository.findByAno(ano);
    }

    public List<Veiculo> buscarPorStatus(String status) {
        return veiculoRepository.findByStatusIgnoreCase(status);
    }

    public List<Veiculo> buscarPorMarca(String marca) {
        return veiculoRepository.findByMarcaNomeContainingIgnoreCase(marca);
    }
}
