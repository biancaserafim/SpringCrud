package br.edu.ifsuldeminas.mch.web3.springcrud.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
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

	@Autowired
	private PasswordEncoder passwordEncoder;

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

		// Se o id já existe no banco, é edição; senão, é cadastro novo
		Optional<User> existente = (user.getId() == null)
				? Optional.empty()
				: userRepo.findById(user.getId());

		// O nome é o login, então não pode repetir
		Optional<User> mesmoNome = userRepo.findByName(user.getName());
		if (mesmoNome.isPresent() && !mesmoNome.get().getId().equals(user.getId())) {
			result.rejectValue("name", "nome.duplicado", "Já existe um usuário com este nome.");
		}

		// E-mail também não pode repetir
		Optional<User> mesmoEmail = userRepo.findByEmail(user.getEmail());
		if (mesmoEmail.isPresent() && !mesmoEmail.get().getId().equals(user.getId())) {
			result.rejectValue("email", "email.duplicado", "Já existe um usuário com este e-mail.");
		}

		// Senha: obrigatória no cadastro; na edição, em branco = manter a atual
		String senha = user.getPassword();
		boolean senhaVazia = (senha == null || senha.isBlank());
		if (existente.isEmpty() && senhaVazia) {
			result.rejectValue("password", "senha.obrigatoria", "A senha é obrigatória.");
		} else if (!senhaVazia && senha.length() < 6) {
			result.rejectValue("password", "senha.curta", "A senha deve ter no mínimo 6 caracteres.");
		}

		if (result.hasErrors()) {
			return "user_form";
		}

		if (senhaVazia) {
			user.setPassword(existente.get().getPassword());
		} else {
			user.setPassword(passwordEncoder.encode(senha));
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