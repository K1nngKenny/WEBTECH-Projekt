package de.webtech.backend;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Erlaubt dem Frontend (lokal und auf Render), diese Routen aus dem Browser aufzurufen.
@CrossOrigin(originPatterns = {"http://localhost:*", "https://*.onrender.com"})
@RestController
public class ExerciseController {

    @Autowired
    private ExerciseService service;

    // Alle Übungen aus der Datenbank
    @GetMapping("/api/exercises")
    public List<Exercise> getExercises() {
        return service.getAll();
    }

    // Neue Übung in der Datenbank speichern
    @PostMapping("/api/exercises")
    public ResponseEntity<Exercise> createExercise(@RequestBody Exercise exercise) {
        Exercise saved = service.save(exercise);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}
