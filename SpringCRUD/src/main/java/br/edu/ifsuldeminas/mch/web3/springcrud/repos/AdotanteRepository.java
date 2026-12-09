package br.edu.ifsuldeminas.mch.web3.springcrud.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.Adotante;

@Repository
public interface AdotanteRepository extends JpaRepository<Adotante, Integer> {

	boolean existsByCpf(String cpf);

	boolean existsByCpfAndIdNot(String cpf, Integer id);

	boolean existsByEmail(String email);

	boolean existsByEmailAndIdNot(String email, Integer id);
}