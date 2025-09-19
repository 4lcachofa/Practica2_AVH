package com.upiiz.Practica.controllers;

import com.upiiz.Practica.models.Laboratorio;
import com.upiiz.Practica.models.Usuario;
import com.upiiz.Practica.services.LaboratorioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class LaboratorioController {

    private static final String SESSION_USER = "AUTH_USER";
    private final LaboratorioService laboratorioService;

    public LaboratorioController(LaboratorioService laboratorioService) {
        this.laboratorioService = laboratorioService;
    }

    // LISTAR (home)
    @GetMapping("/")
    public String index(Model model, HttpSession session) {
        Usuario u = getUser(session);
        if (u == null) return "redirect:/login";
        model.addAttribute("usuario", u);
        model.addAttribute("laboratorios", laboratorioService.findAllByUser(u.getEmail()));
        return "index";
    }

    @GetMapping("/agregar")
    public String nuevo(Model model, HttpSession session) {
        Usuario u = getUser(session);
        if (u == null) return "redirect:/login";
        model.addAttribute("usuario", u);
        model.addAttribute("laboratorio", new Laboratorio());
        return "agregar";
    }

    @PostMapping("/agregar")
    public String crear(@ModelAttribute("laboratorio") Laboratorio laboratorio,
                        HttpSession session,
                        RedirectAttributes ra) {
        Usuario u = getUser(session);
        if (u == null) return "redirect:/login";
        laboratorioService.save(u.getEmail(), laboratorio);
        ra.addFlashAttribute("ok", "Laboratorio creado");
        return "redirect:/";
    }

    @GetMapping("/actualizar/{id}")
    public String editar(@PathVariable int id, Model model, HttpSession session) {
        Usuario u = getUser(session);
        if (u == null) return "redirect:/login";
        Laboratorio l = laboratorioService.findById(u.getEmail(), id);
        if (l == null) return "redirect:/";
        model.addAttribute("usuario", u);
        model.addAttribute("laboratorio", l);
        return "actualizar";
    }

    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute("laboratorio") Laboratorio laboratorio,
                             HttpSession session,
                             RedirectAttributes ra) {
        Usuario u = getUser(session);
        if (u == null) return "redirect:/login";
        laboratorioService.update(u.getEmail(), laboratorio);
        ra.addFlashAttribute("ok", "Laboratorio actualizado");
        return "redirect:/";
    }

    @GetMapping("/eliminar/{id}")
    public String confirmarEliminar(@PathVariable int id, Model model, HttpSession session) {
        Usuario u = getUser(session);
        if (u == null) return "redirect:/login";
        Laboratorio l = laboratorioService.findById(u.getEmail(), id);
        if (l == null) return "redirect:/";
        model.addAttribute("usuario", u);
        model.addAttribute("laboratorio", l);
        return "eliminar";
    }

    // ELIMINAR (acción)
    @PostMapping("/eliminar")
    public String eliminar(@ModelAttribute("laboratorio") Laboratorio laboratorio,
                           HttpSession session,
                           RedirectAttributes ra) {
        Usuario u = getUser(session);
        if (u == null) return "redirect:/login";
        laboratorioService.delete(u.getEmail(), laboratorio.getId());
        ra.addFlashAttribute("ok", "Laboratorio eliminado");
        return "redirect:/";
    }

    private Usuario getUser(HttpSession session) {
        return (Usuario) session.getAttribute(SESSION_USER);
    }
}
