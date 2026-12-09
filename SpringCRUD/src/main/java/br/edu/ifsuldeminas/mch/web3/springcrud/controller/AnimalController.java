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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.Adotante;
import br.edu.ifsuldeminas.mch.web3.springcrud.model.Animal;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.AdotanteRepository;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.AnimalRepository;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/animais")
public class AnimalController {

	@Autowired
	private AnimalRepository animalRepo;

	@Autowired
	private AdotanteRepository adotanteRepo;

	@GetMapping
	public String listar(Model model) {
		List<Animal> animais = animalRepo.findAll();
		model.addAttribute("animaisList", animais);
		return "animais";
	}

	@GetMapping("/form")
	public String form(@ModelAttribute("animal") Animal animal, Model model) {
		carregarAdotantes(model);
		return "animal_form";
	}

	@PostMapping("/salvar")
	public String salvar(@Valid @ModelAttribute("animal") Animal animal,
	                     BindingResult result,
	                     @RequestParam(value = "adotanteId", required = false) Integer adotanteId,
	                     Model model,
	                     RedirectAttributes attrs) {

		Adotante adotante = null;
		if (adotanteId != null) {
			adotante = adotanteRepo.findById(adotanteId).orElse(null);
		}
		animal.setAdotante(adotante);

		if (result.hasErrors()) {
			carregarAdotantes(model);
			return "animal_form";
		}

		animalRepo.save(animal);
		attrs.addFlashAttribute("mensagemSucesso", "Animal salvo.");
		return "redirect:/animais";
	}

	@GetMapping("/editar/{id}")
	public String editar(@PathVariable("id") Integer id,
	                     Model model,
	                     RedirectAttributes attrs) {

		Optional<Animal> animalOpt = animalRepo.findById(id);

		if (animalOpt.isEmpty()) {
			attrs.addFlashAttribute("mensagemErro", "Animal não encontrado.");
			return "redirect:/animais";
		}

		model.addAttribute("animal", animalOpt.get());
		carregarAdotantes(model);
		return "animal_form";
	}

	@PostMapping("/excluir/{id}")
	public String excluir(@PathVariable("id") Integer id,
	                      RedirectAttributes attrs) {

		if (!animalRepo.existsById(id)) {
			attrs.addFlashAttribute("mensagemErro", "Animal não encontrado.");
			return "redirect:/animais";
		}

		animalRepo.deleteById(id);
		attrs.addFlashAttribute("mensagemSucesso", "Animal excluído.");
		return "redirect:/animais";
	}

	private void carregarAdotantes(Model model) {
		model.addAttribute("adotantesList", adotanteRepo.findAll());
	}
}
