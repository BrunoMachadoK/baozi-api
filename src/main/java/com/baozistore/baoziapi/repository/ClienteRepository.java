package com.baozistore.baoziapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.baozistore.baoziapi.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}