package br.edu.ifsuldeminas.mch.web3.springcrud.repos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

	// Usado no login (pelo nome) e para não repetir nome.
	Optional<User> findByName(String name);
	
	// Usado para não repetir e-mail.
	Optional<User> findByEmail(String email);
}
