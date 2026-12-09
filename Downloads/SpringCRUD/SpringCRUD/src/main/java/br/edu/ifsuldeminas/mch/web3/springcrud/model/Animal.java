package br.edu.ifsuldeminas.mch.web3.springcrud.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "animais")
public class Animal {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;

	@NotBlank(message = "O nome é obrigatório.")
	@Size(min = 2, max = 50, message = "O nome deve ter entre 2 e 50 caracteres.")
	private String nome;

	@NotBlank(message = "A espécie é obrigatória.")
	@Size(max = 30, message = "A espécie deve ter no máximo 30 caracteres.")
	private String especie;

	@NotNull(message = "A idade é obrigatória.")
	@Min(value = 1, message = "A idade deve ser no mínimo 1.")
	@Max(value = 30, message = "A idade deve ser no máximo 30.")
	private Integer idade;

	@NotBlank(message = "Selecione meses ou anos.")
	@Pattern(regexp = "meses|anos", message = "Escolha meses ou anos.")
	private String unidadeIdade;

	@NotBlank(message = "Selecione o sexo.")
	@Pattern(regexp = "Macho|Fêmea", message = "Escolha Macho ou Fêmea.")
	private String sexo;

	@ManyToOne(optional = true)
	@JoinColumn(name = "adotante_id")
	private Adotante adotante;

	public Animal() {
	}

	public String getIdadeFormatada() {
		if (idade == null || unidadeIdade == null) {
			return "";
		}
		if (idade == 1) {
			return unidadeIdade.equals("meses") ? "1 mês" : "1 ano";
		}
		return idade + " " + unidadeIdade;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEspecie() {
		return especie;
	}

	public void setEspecie(String especie) {
		this.especie = especie;
	}

	public Integer getIdade() {
		return idade;
	}

	public void setIdade(Integer idade) {
		this.idade = idade;
	}

	public String getUnidadeIdade() {
		return unidadeIdade;
	}

	public void setUnidadeIdade(String unidadeIdade) {
		this.unidadeIdade = unidadeIdade;
	}

	public String getSexo() {
		return sexo;
	}

	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public Adotante getAdotante() {
		return adotante;
	}

	public void setAdotante(Adotante adotante) {
		this.adotante = adotante;
	}
}