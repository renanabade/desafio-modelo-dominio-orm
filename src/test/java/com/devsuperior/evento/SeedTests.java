package com.devsuperior.evento;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Set;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.devsuperior.evento.entities.Atividade;

import jakarta.persistence.EntityManager;

@SpringBootTest
@Transactional
class SeedTests {

	@Autowired
	private EntityManager entityManager;

	@Test
	void cursoDeHtmlShouldHaveSeededRelationships() {
		Atividade atividade = entityManager.find(Atividade.class, 1);

		assertEquals("Curso de HTML", atividade.getNome());
		assertEquals("Aprenda HTML de forma prática", atividade.getDescricao());
		assertEquals(80.0, atividade.getPreco());
		assertEquals("Curso", atividade.getCategoria().getDescricao());
		assertEquals(1, atividade.getBlocos().size());
		assertEquals(Set.of("José Silva", "Tiago Faria", "Maria do Rosário"), nomesDosParticipantes(atividade));
	}

	@Test
	void oficinaDeGithubShouldHaveSeededRelationships() {
		Atividade atividade = entityManager.find(Atividade.class, 2);

		assertEquals("Oficina de Github", atividade.getNome());
		assertEquals("Oficina", atividade.getCategoria().getDescricao());
		assertEquals(2, atividade.getBlocos().size());
		assertEquals(Set.of("José Silva", "Maria do Rosário", "Teresa Silva"), nomesDosParticipantes(atividade));
	}

	private Set<String> nomesDosParticipantes(Atividade atividade) {
		return atividade.getParticipantes().stream().map(x -> x.getNome()).collect(Collectors.toSet());
	}
}
