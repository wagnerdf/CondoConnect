package br.com.condoconnect.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.condoconnect.model.Condominium;

/**
 * Repository responsável pelas operações de persistência
 * da entidade Condominium.
 */
@Repository
public interface CondominiumRepository extends JpaRepository<Condominium, Long> {

}
