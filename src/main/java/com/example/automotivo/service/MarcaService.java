package com.example.automotivo.service;

import com.example.automotivo.entity.Marca;
import com.example.automotivo.repository.MarcaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MarcaService {

    private final MarcaRepository marcaRepository;

    public MarcaService(MarcaRepository marcaRepository) {
        this.marcaRepository = marcaRepository;
    }

    public List<Marca> listarTodas() {
        return marcaRepository.findAll();
    }

    public Marca salvar(Marca marca) {
        return marcaRepository.save(marca);
    }

    public Optional<Marca> buscarPorId(Long id) {
        return marcaRepository.findById(id);
    }

    public void deletar(Long id) {
        marcaRepository.deleteById(id);
    }
}