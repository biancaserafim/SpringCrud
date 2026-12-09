package br.edu.ifsuldeminas.mch.web3.springcrud.controller;

import java.security.Principal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

	// Principal = quem está logado; getName() devolve o nome usado no login
	@GetMapping("/")
	public String home(Principal principal, Model model) {
		model.addAttribute("nomeUsuario", principal.getName());
		return "home";
	}

	@GetMapping("/login")
	public String login() {
		return "login";
	}
}
