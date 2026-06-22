package com.superTerminais.terminaisBack.repository;

import com.superTerminais.terminaisBack.model.empresa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpresaRepository extends JpaRepository<empresa, Long> {
}