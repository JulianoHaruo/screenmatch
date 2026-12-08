package br.com.teste.screenmatch;

import br.com.teste.screenmatch.Model.DadosSerie;
import br.com.teste.screenmatch.Services.ConverteDados;
import br.com.teste.screenmatch.Services.SerieServices;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenmatchApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		var serieServices = new SerieServices();
		var json = serieServices.obterDados("https://www.omdbapi.com/?i=tt3896198&apikey=6b3e7389");
		System.out.println(json);


		ConverteDados conversor = new ConverteDados();
		DadosSerie dados = conversor.obterDados(json, DadosSerie.class);
		System.out.println(dados);
	}
}
