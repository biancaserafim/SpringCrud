package br.edu.ifsuldeminas.mch.web3.springcrud.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import br.edu.ifsuldeminas.mch.web3.springcrud.model.User;
import br.edu.ifsuldeminas.mch.web3.springcrud.repos.UserRepository;

@Configuration
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
			.authorizeHttpRequests(auth -> auth
				// "/error" liberado para o erro real aparecer, em vez de voltar ao login
				.requestMatchers("/login", "/error", "/css/**", "/js/**").permitAll()
				.anyRequest().authenticated())
			.formLogin(form -> form
				.loginPage("/login")
				// sem o "true": depois do login volta para a página que a pessoa tentou abrir
				.defaultSuccessUrl("/")
				.permitAll())
			.logout(logout -> logout
				.logoutSuccessUrl("/login?logout")
				.permitAll());

		return http.build();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	// Busca o usuário no banco pelo nome digitado na tela de login
	@Bean
	public UserDetailsService userDetailsService(UserRepository userRepo) {
		return nome -> {
			User user = userRepo.findByName(nome)
					.orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado."));

			if (user.getPassword() == null || user.getPassword().isBlank()) {
				throw new UsernameNotFoundException("Usuário sem senha cadastrada.");
			}

			return org.springframework.security.core.userdetails.User
					.withUsername(user.getName())
					.password(user.getPassword())
					.roles("USER")
					.build();
		};
	}
}
