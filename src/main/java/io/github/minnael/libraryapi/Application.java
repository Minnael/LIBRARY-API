package io.github.minnael.libraryapi;

import io.github.minnael.libraryapi.model.Autor;
import io.github.minnael.libraryapi.repositories.AutorRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		var context = SpringApplication.run(Application.class, args);
		AutorRepository autorRepository = context.getBean(AutorRepository.class);

		exemploSalvarRegistro(autorRepository);
	}

	public static void exemploSalvarRegistro(AutorRepository autorRepository) {
		Autor autor  = new Autor();
		autor.setNome("Minnael");
		autor.setNacionalidade("Brasil");
		autor.setDataNascimento(LocalDate.of(2001, 02, 01));

		var autorSalvo = autorRepository.save(autor);
		System.out.println("Autor salvo: " + autorSalvo);
	}

}
