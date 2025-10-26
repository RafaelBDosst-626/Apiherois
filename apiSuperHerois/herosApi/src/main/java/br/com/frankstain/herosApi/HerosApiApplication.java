package br.com.frankstain.herosApi;


import br.com.frankstain.herosApi.principal.Principal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HerosApiApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(HerosApiApplication.class, args);
	}

	@Override
	public void run(String... args){
		new Principal().exibirMenu();
	}
}
