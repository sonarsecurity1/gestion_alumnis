package sn.esmt.gestionalumnis.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/home")
public class HomeController {

    @org.springframework.beans.factory.annotation.Autowired
    private sn.esmt.gestionalumnis.repository.AlumniRepository alumniRepository;

    @GetMapping
    public String home(org.springframework.ui.Model model) {
        java.util.List<Object[]> stats = alumniRepository.countAlumniByPromotion();
        java.util.List<String> promotions = new java.util.ArrayList<>();
        java.util.List<Long> counts = new java.util.ArrayList<>();

        for (Object[] row : stats) {
            promotions.add((String) row[0]);
            counts.add((Long) row[1]);
        }

        model.addAttribute("promotions", promotions);
        model.addAttribute("counts", counts);
        return "home";
    }
}
