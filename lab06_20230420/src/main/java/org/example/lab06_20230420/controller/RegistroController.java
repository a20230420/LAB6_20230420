package org.example.lab06_20230420.controller;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.lab06_20230420.entity.Role;
import org.example.lab06_20230420.entity.User;
import org.example.lab06_20230420.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/registro")
public class RegistroController {

    @Autowired
    private UserRepository userRepository;

    @Lazy
    @Autowired
    private PasswordEncoder passwordEncoder;

    @PersistenceContext
    private EntityManager em;

    @GetMapping
    public String mostrarFormulario(Model model) {
        model.addAttribute("user", new User());
        return "registro/form";
    }

    @PostMapping("/guardar")
    public String guardar(@RequestParam String username,
                          @RequestParam String password,
                          @RequestParam String rolNombre) {

        // Buscar el rol
        Role rol = em.createQuery("SELECT r FROM Role r WHERE r.name = :name", Role.class)
                .setParameter("name", rolNombre)
                .getSingleResult();

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setEnabled(true);
        user.setRole(rol);

        userRepository.save(user);
        return "redirect:/login";
    }
}