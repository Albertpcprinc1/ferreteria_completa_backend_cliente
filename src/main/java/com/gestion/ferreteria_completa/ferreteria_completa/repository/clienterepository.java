package com.gestion.ferreteria_completa.ferreteria_completa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gestion.ferreteria_completa.ferreteria_completa.model.Cliente;

public interface clienterepository extends JpaRepository<Cliente,Long>{

}
