package com.baozistore.baoziapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.baozistore.baoziapi.model.Produto;


public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}