package br.com.condoconnect.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.condoconnect.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

}