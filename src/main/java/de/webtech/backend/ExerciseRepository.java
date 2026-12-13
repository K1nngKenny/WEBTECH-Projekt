package de.webtech.backend;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

// Stellt Standard-Methoden wie findAll() und save() bereit – SQL schreibt Hibernate.
@Repository
public interface ExerciseRepository extends CrudRepository<Exercise, Long> {
}
