package com.jdc;

import org.junit.jupiter.api.Test;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JpaFactory {
	EntityManagerFactory Emf;
	EntityManager em;
	
	@Test
	void test() {
		Emf = Persistence.createEntityManagerFactory("03-relation-mappings");
	}

}
