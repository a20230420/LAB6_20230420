package org.example.lab06_20230420.controller;

import jakarta.servlet.http.HttpSession;
import org.example.lab06_20230420.entity.Cancion;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

public class CancionController {
    // Obtener lista de canciones de la sesión (o crear vacía)
    @SuppressWarnings("unchecked")
    private List<Cancion> getCancionesFromSession(HttpSession session) {
        List<Cancion> canciones = (List<Cancion>) session.getAttribute("canciones");
        if (canciones == null) {
            canciones = new ArrayList<>();
            session.setAttribute("canciones", canciones);
        }
        return canciones;
    }

    // LISTAR
    @GetMapping
    public String listar(HttpSession session, Model model) {
        model.addAttribute("canciones", getCancionesFromSession(session));
        model.addAttribute("cancion", new Cancion());
        return "canciones/lista";
    }

    // GUARDAR
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute("cancion") Cancion cancion,
                          HttpSession session) {

        List<Cancion> canciones = getCancionesFromSession(session);

        // Generar ID simple
        long nuevoId = canciones.size() + 1L;
        cancion.setId(nuevoId);

        canciones.add(cancion);
        session.setAttribute("canciones", canciones);

        return "redirect:/canciones";
    }
}
