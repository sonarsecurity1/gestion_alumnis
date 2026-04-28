package sn.esmt.gestionalumnis.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import sn.esmt.gestionalumnis.model.Alumni;
import sn.esmt.gestionalumnis.service.IAlumniService;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/alumnis")
public class AlumniController {

    private static final String LIST_ALUMNIS = "alumnis";
    private static final String REDIRECT = "redirect:/alumnis";
    private static final String FORM = "form";

    private final IAlumniService alumniService;

    public AlumniController(IAlumniService alumniService) {
        this.alumniService = alumniService;
    }

    @GetMapping
    public String getAllAlumnis(Model model) {
        List<Alumni> alumnis = alumniService.getAllAlumnis();
        model.addAttribute(LIST_ALUMNIS, alumnis);
        return LIST_ALUMNIS;
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("alumni", new Alumni());
        return FORM;
    }

    @PostMapping("/save")
    public String saveAlumni(@ModelAttribute("alumni") Alumni alumni) {
        alumniService.newAlumni(alumni);
        return REDIRECT;
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model) {
        Optional<Alumni> alumni = alumniService.getAlumni(id);
        if (alumni.isPresent()) {
            model.addAttribute("alumni", alumni.get());
            return FORM;
        } else {
            return REDIRECT;
        }
    }

    @PostMapping("/update/{id}")
    public String updateAlumni(@PathVariable("id") int id, @ModelAttribute("alumni") Alumni alumni) {
        alumniService.updateAlumni(id, alumni);
        return REDIRECT;
    }

    @GetMapping("/delete/{id}")
    public String deleteAlumni(@PathVariable("id") int id) {
        alumniService.deleteAlumni(id);
        return REDIRECT;
    }
}
