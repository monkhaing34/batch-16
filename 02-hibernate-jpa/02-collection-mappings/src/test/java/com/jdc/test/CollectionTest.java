package com.jdc.test;

import java.beans.PersistenceDelegate;

import org.junit.jupiter.api.Test;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class CollectionTest {
  EntityManagerFactory emf;
  EntityManager em;
  
  @Test
  void test() {
    emf = Persistence.createEntityManagerFactory("02-collection-mappings");
  }

}