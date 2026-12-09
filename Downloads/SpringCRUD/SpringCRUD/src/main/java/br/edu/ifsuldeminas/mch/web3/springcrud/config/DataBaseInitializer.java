package br.edu.ifsuldeminas.mch.web3.springcrud.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.User;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.UserRepository;
import jakarta.transaction.Transactional;

@Component
@Transactional
public class DataBaseInitializer implements CommandLineRunner {
	
	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Override
	public void run(String... args) throws Exception {
		if (userRepository.count() > 0) {
			return;
		}

		// Criando os objetos
		User emerson = new User();
		emerson.setName("Emerson Assis de Carvalho");
		emerson.setGender("M");
		emerson.setPassword(passwordEncoder.encode("123456"));
		emerson.setEmail("assisemerson@gmail.com");
		
		User luiza = new User();
		luiza.setName("Luiza Oliveira Carvalho");
		luiza.setGender("F");
		luiza.setPassword(passwordEncoder.encode("123456"));
		luiza.setEmail("lu@gmail.com");
		
		User elenice = new User();
		elenice.setName("Elenice Silva");
		elenice.setGender("F");
		elenice.setPassword(passwordEncoder.encode("123456"));
		elenice.setEmail("le@gmail.com");
		
		// Inserir dados no banco de dados
		userRepository.save(emerson);
		userRepository.save(luiza);
		userRepository.save(elenice);
		
		for (User user : userRepository.findAll()) {
			System.out.println(user.getName() + " " + user.getEmail());
		}
	}
}
