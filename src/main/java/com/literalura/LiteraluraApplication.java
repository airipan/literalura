package com.literalura;

import com.literalura.model.Autor;
import com.literalura.model.Libro;
import com.literalura.repository.AutorRepository;
import com.literalura.repository.LibroRepository;
import com.literalura.service.GutendexClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {

	@Autowired
	private GutendexClient gutendexClient;

	@Autowired
	private LibroRepository libroRepo;

	@Autowired
	private AutorRepository autorRepo;

	public static void main(String[] args) {
		SpringApplication.run(LiteraluraApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("""
                \n--- MENÚ LITERALURA ---
                1. Buscar libro por título
                2. Listar todos los libros
                3. Listar todos los autores
                4. Listar autores vivos en un año
                5. Listar libros por idioma
                0. Salir
                """);

			int opcion = sc.nextInt();
			sc.nextLine();

			switch (opcion) {
				case 1 -> {
					System.out.print("Ingrese el título: ");
					String titulo = sc.nextLine();
					Libro libro = gutendexClient.buscarLibroPorTitulo(titulo);

					Autor autor = autorRepo.save(libro.getAutor());
					libro.setAutor(autor);
					libroRepo.save(libro);

					System.out.println("Libro guardado: " + libro);
				}
				case 2 -> libroRepo.findAll().forEach(System.out::println);
				case 3 -> autorRepo.findAll().forEach(System.out::println);
				case 4 -> {
					System.out.print("Ingrese el año: ");
					int year = sc.nextInt();
					List<Autor> autores = autorRepo.findByNacimientoLessThanEqualAndFallecimientoGreaterThanEqual(year, year);
					autores.forEach(System.out::println);
				}
				case 5 -> {
					System.out.print("Ingrese idioma (ej: en, es, fr): ");
					String idioma = sc.nextLine();
					libroRepo.findByIdioma(idioma).forEach(System.out::println);
				}
				case 0 -> {
					System.out.println("Saliendo...");
					return;
				}
				default -> System.out.println("Opción inválida");
			}
		}
	}
}
