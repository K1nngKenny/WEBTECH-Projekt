package de.webtech.backend;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ExerciseService {

    @Autowired
    private ExerciseRepository repository;

    public List<Exercise> getAll() {
        List<Exercise> exercises = new ArrayList<>();
        repository.findAll().forEach(exercises::add);
        return exercises;
    }

    public Exercise save(Exercise exercise) {
        return repository.save(exercise);
    }
}
