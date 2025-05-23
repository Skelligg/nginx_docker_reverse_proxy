package be.kdg.prog5.prog5project.presentation.mvc;

import be.kdg.prog5.prog5project.exceptions.EntityNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class DatabaseExceptionHandler {
    private static final Logger logger = LoggerFactory.getLogger(DatabaseExceptionHandler.class);

//    @ExceptionHandler(EntityNotFoundException.class)
//    public String handleEntityNotFoundException(EntityNotFoundException ex, Model model) {
//        logger.error("Database error occurred: {}", ex.getMessage(), ex);
//        model.addAttribute("timestamp", java.time.LocalDateTime.now());
//        model.addAttribute("status", 500);
//        model.addAttribute("error", "A database error occurred");
//        return "databaseError"; // Return a custom error page, for example
//    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<String> handleEntityNotFoundException(EntityNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }
}
