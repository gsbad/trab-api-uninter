package br.com.gustavosa.baozistore.repository;

import br.com.gustavosa.baozistore.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}