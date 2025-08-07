package com.example.feedback;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class FeedbackController {

    @Autowired
    private FeedbackRepository repository;

    @GetMapping("/")
    public String home() {
        return "feedback";
    }

    @PostMapping("/submit")
    public String submitFeedback(@RequestParam String name, @RequestParam String email, @RequestParam String message, Model model) {
        Feedback feedback = new Feedback();
        feedback.setName(name);
        feedback.setEmail(email);
        feedback.setMessage(message);
        repository.save(feedback);
        model.addAttribute("msg", "Feedback submitted successfully!");
        return "feedback";
    }
}
