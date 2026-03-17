package com.exemplo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.exemplo.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}