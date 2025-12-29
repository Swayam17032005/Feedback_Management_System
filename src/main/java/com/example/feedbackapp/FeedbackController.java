package com.example.feedbackapp;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/feedbacks")
@CrossOrigin
public class FeedbackController {

    private List<Feedback> feedbacks = new ArrayList<>();
    private int currentId = 1;

    // CREATE
    @PostMapping
    public Feedback addFeedback(@RequestBody Feedback feedback) {
        feedback.setId(currentId++);
        feedbacks.add(feedback);
        return feedback;
    }

    // READ
    @GetMapping
    public List<Feedback> getFeedbacks() {
        return feedbacks;
    }

    // UPDATE
    @PutMapping("/{id}")
    public Feedback updateFeedback(@PathVariable int id, @RequestBody Feedback updatedFeedback) {
        for (Feedback f : feedbacks) {
            if (f.getId() == id) {
                f.setStudentName(updatedFeedback.getStudentName());
                f.setMessage(updatedFeedback.getMessage());
                return f;
            }
        }
        return null;
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteFeedback(@PathVariable int id) {
        feedbacks.removeIf(f -> f.getId() == id);
        return "Deleted Successfully";
    }
}
