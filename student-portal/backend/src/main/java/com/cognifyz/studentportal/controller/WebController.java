package com.cognifyz.studentportal.controller;

import com.cognifyz.studentportal.dto.StudentResponseDTO;
import com.cognifyz.studentportal.model.Student;
import com.cognifyz.studentportal.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Web Controller — handles server-side rendered HTML pages via Thymeleaf.
 *
 * Replaces routes/studentRoutes.js + EJS templates from the Node.js version.
 *
 * Routes:
 *   GET  /              → Registration form (index.html)
 *   POST /register      → Handle form submission → redirect to /result
 *   GET  /result        → Show registration success (result.html)
 *   GET  /dashboard     → Show all students dashboard (dashboard.html)
 */
@Slf4j
@Controller
@RequiredArgsConstructor
public class WebController {

    private final StudentService studentService;

    // ── GET / ─────────────────────────────────────────────────────
    /**
     * Show the registration form.
     * Adds an empty Student object to the model so Thymeleaf can bind form fields.
     */
    @GetMapping("/")
    public String showRegistrationForm(Model model) {
        model.addAttribute("student", new Student());
        return "index";   // → templates/index.html
    }

    // ── POST /register ────────────────────────────────────────────
    /**
     * Handle form submission with server-side validation.
     *
     * @Valid        → triggers Jakarta Bean Validation on Student fields
     * BindingResult → captures validation errors without throwing exception
     *
     * If errors exist → re-render the form with error messages.
     * If valid        → register student → redirect to /result
     */
    @PostMapping("/register")
    public String handleRegistration(
            @Valid @ModelAttribute("student") Student student,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes,
            Model model) {

        // If validation failed → return to form with errors
        if (bindingResult.hasErrors()) {
            log.warn("Form validation failed: {} errors", bindingResult.getErrorCount());
            return "index";   // re-render form — Thymeleaf shows field errors automatically
        }

        // All valid → register and redirect
        StudentResponseDTO saved = studentService.register(student);
        log.info("Student registered via form: id={}", saved.getId());

        // Pass the saved student to result page via flash attribute
        redirectAttributes.addFlashAttribute("student", saved);
        return "redirect:/result";
    }

    // ── GET /result ───────────────────────────────────────────────
    /**
     * Show registration success page.
     * Student data comes from flash attributes set in handleRegistration.
     */
    @GetMapping("/result")
    public String showResult(Model model) {
        // If no flash attribute (direct URL access), redirect to home
        if (!model.containsAttribute("student")) {
            return "redirect:/";
        }
        return "result";   // → templates/result.html
    }

    // ── GET /dashboard ────────────────────────────────────────────
    /**
     * Show the admin dashboard with all student records.
     * The table data is also live-updated via Fetch API calls from dashboard.js.
     */
    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        List<StudentResponseDTO> students = studentService.getAllStudents();
        model.addAttribute("students", students);
        model.addAttribute("totalCount", students.size());
        model.addAttribute("cseCount",
                students.stream().filter(s -> "CSE".equals(s.getBranch())).count());
        model.addAttribute("activeCount",
                students.stream().filter(s -> !"None".equals(s.getActivity())).count());
        return "dashboard";   // → templates/dashboard.html
    }
}
