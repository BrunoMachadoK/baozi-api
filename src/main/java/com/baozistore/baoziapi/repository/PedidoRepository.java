package com.baozistore.baoziapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.baozistore.baoziapi.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}