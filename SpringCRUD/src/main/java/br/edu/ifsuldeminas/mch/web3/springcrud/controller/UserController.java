package br.edu.ifsuldeminas.mch.web3.springcrud.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.User;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.UserRepository;
import jakarta.validation.Valid;

@Controller
public class UserController {

	@Autowired
	private UserRepository userRepo;
	
	@GetMapping("/users")
	public String listUsers(Model model) {
		List<User> users = userRepo.findAll();
		model.addAttribute("usuariosList", users);
		return "usuarios";
	}
	
	@GetMapping("/users/form")
	public String userForm(@ModelAttribute("usuario")
	                       User user) {
		return "user_form";
	}
	
	@PostMapping("/users/save")
	public String userSave(@Valid @ModelAttribute("usuario")
                          User user,
                          BindingResult result) {

		if (result.hasErrors()) {
			return "user_form";
		}

		userRepo.save(user);
		
		return "redirect:/users";
	}
	
	@GetMapping("/users/update/{id}")
	public String userUpdate(@PathVariable("id")
	                         Integer id,
	                         Model model) {
		
		Optional<User> userOpt  = userRepo.findById(id);
		User user = null;
		if (userOpt.isPresent()) {
			user = userOpt.get();
		} else {
			throw new IllegalArgumentException("Id de usuário inválido.");
		}
		
		model.addAttribute("usuario", user);
		return "user_form";
	}
	
    @PostMapping("/users/delete/{id}")
	public String userDelete(@PathVariable("id")
	                         Integer id) {
		
    	Optional<User> userOpt  = userRepo.findById(id);
		User user = null;
		if (userOpt.isPresent()) {
			user = userOpt.get();
		} else {
			throw new IllegalArgumentException("Id de usuário inválido.");
		}
    	
    	userRepo.delete(user); 	
    	return "redirect:/users";
	}
}
