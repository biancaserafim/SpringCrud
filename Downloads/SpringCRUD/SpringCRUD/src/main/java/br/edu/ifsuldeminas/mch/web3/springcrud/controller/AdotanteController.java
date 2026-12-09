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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.Adotante;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.AdotanteRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.AnimalRepository;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/adotantes")
public class AdotanteController {

	@Autowired
	private AdotanteRepository adotanteRepo;

	@Autowired
	private AnimalRepository animalRepo;

	@GetMapping
	public String listar(Model model) {
		List<Adotante> adotantes = adotanteRepo.findAll();
		model.addAttribute("adotantesList", adotantes);
		return "adotantes";
	}

	@GetMapping("/form")
	public String form(@ModelAttribute("adotante") Adotante adotante) {
		return "adotante_form";
	}

	@PostMapping("/salvar")
	public String salvar(@Valid @ModelAttribute("adotante") Adotante adotante,
	                     BindingResult result,
	                     RedirectAttributes attrs) {

		boolean novo = adotante.getId() == null;

		boolean cpfRepetido = novo
				? adotanteRepo.existsByCpf(adotante.getCpf())
				: adotanteRepo.existsByCpfAndIdNot(adotante.getCpf(), adotante.getId());
		if (cpfRepetido) {
			result.rejectValue("cpf", "cpf.duplicado", "Já existe um adotante com este CPF.");
		}

		boolean emailRepetido = novo
				? adotanteRepo.existsByEmail(adotante.getEmail())
				: adotanteRepo.existsByEmailAndIdNot(adotante.getEmail(), adotante.getId());
		if (emailRepetido) {
			result.rejectValue("email", "email.duplicado", "Já existe um adotante com este e-mail.");
		}

		if (result.hasErrors()) {
			return "adotante_form";
		}

		adotanteRepo.save(adotante);
		attrs.addFlashAttribute("mensagemSucesso", "Adotante salvo.");
		return "redirect:/adotantes";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable("id") Integer id,
	                     Model model,
	                     RedirectAttributes attrs) {

		Optional<Adotante> adotanteOpt = adotanteRepo.findById(id);

		if (adotanteOpt.isEmpty()) {
			attrs.addFlashAttribute("mensagemErro", "Adotante não encontrado.");
			return "redirect:/adotantes";
		}

		model.addAttribute("adotante", adotanteOpt.get());
		return "adotante_form";
	}

	@PostMapping("/excluir/{id}")
	public String excluir(@PathVariable("id") Integer id,
	                      RedirectAttributes attrs) {

		if (!adotanteRepo.existsById(id)) {
			attrs.addFlashAttribute("mensagemErro", "Adotante não encontrado.");
			return "redirect:/adotantes";
		}

		if (animalRepo.existsByAdotanteId(id)) {
			attrs.addFlashAttribute("mensagemErro",
					"Não é possível excluir: este adotante tem animais vinculados.");
			return "redirect:/adotantes";
		}

		adotanteRepo.deleteById(id);
		attrs.addFlashAttribute("mensagemSucesso", "Adotante excluído.");
		return "redirect:/adotantes";
	}
}