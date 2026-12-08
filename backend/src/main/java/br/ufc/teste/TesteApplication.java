package br.ufc.teste;

import java.time.Duration;
import java.time.Instant;
import java.util.Map;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class TesteApplication {
	private static final Instant STARTED = Instant.now();

	private final VisitRepository visits;

	public TesteApplication(VisitRepository visits) {
		this.visits = visits;
	}

	public static void main(String[] args) {
		SpringApplication.run(TesteApplication.class, args);
	}

	@GetMapping("/")
	public Map<String, Object> home() {
		return Map.of(
				"app", "vercel-spring-teste",
				"java", System.getProperty("java.version"),
				"upSeconds", Duration.between(STARTED, Instant.now()).toSeconds());
	}

	@GetMapping("/api/hello")
	public Map<String, String> hello(@RequestParam(defaultValue = "mundo") String nome) {
		return Map.of("mensagem", "Olá, " + nome + "!");
	}

	@PostMapping("/api/visitas")
	public Map<String, Object> visit() {
		var visit = visits.save(new Visit());
		return Map.of("visita", visit.getId(), "total", visits.count());
	}
}
