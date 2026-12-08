package br.ufc.teste;

import java.time.Instant;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Visit {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private Instant visitedAt = Instant.now();

	public Long getId() {
		return id;
	}

	public Instant getVisitedAt() {
		return visitedAt;
	}
}
