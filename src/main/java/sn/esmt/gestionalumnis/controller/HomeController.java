package sn.esmt.gestionalumnis.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import sn.esmt.gestionalumnis.repository.AlumniRepository;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/home")
public class HomeController {

    @Autowired
    private AlumniRepository alumniRepository;

    @GetMapping
    public String home(Model model) {
        List<Object[]> stats = alumniRepository.countAlumniByPromotion();
        List<String> promotions = new ArrayList<>();
        List<Long> counts = new ArrayList<>();

        for (Object[] row : stats) {
            promotions.add((String) row[0]);
            counts.add((Long) row[1]);
        }

        model.addAttribute("promotions", promotions);
        model.addAttribute("counts", counts);
        return "home";
    }
}
