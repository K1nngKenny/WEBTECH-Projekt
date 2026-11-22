package de.webtech.backend;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

// Erlaubt dem Frontend (lokal und auf Render), diese Route aus dem Browser aufzurufen.
@CrossOrigin(originPatterns = {"http://localhost:*", "https://*.onrender.com"})
@RestController
public class ExerciseController {

    @GetMapping("/api/exercises")
    public List<Exercise> getExercises() {

        return List.of(
            new Exercise(1L, "Bankdrücken", "Kraft"),
            new Exercise(2L, "Joggen", "Cardio"),
            new Exercise(3L, "Plank", "Isometric Hold")
        );
    }
}
