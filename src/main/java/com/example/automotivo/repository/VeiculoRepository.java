package com.example.automotivo.repository;

import com.example.automotivo.entity.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {

    List<Veiculo> findByModeloContainingIgnoreCase(String modelo);

    List<Veiculo> findByAno(Integer ano);

    List<Veiculo> findByStatusIgnoreCase(String status);

    List<Veiculo> findByMarcaNomeContainingIgnoreCase(String nomeMarca);
}