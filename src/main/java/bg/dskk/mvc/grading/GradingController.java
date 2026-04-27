package bg.dskk.mvc.grading;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class GradingController {
    private final GradingService gradingService;

    public GradingController(GradingService gradingService) {
        this.gradingService = gradingService;
    }

    @GetMapping
    public String showForm(Model model) {
        if (!model.containsAttribute("studentGradeForm")) {
            model.addAttribute("studentGradeForm", new StudentGradeForm());
        }
        return "grade-form";
    }

    @PostMapping("grade")
    public String handleForm(
            @Valid @ModelAttribute("studentGradeForm") StudentGradeForm form,
            BindingResult bindingResult,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            return "grade-form";
        }

        if (form.getPointsEarned() > form.getPointsMax()) {
            bindingResult.rejectValue(
                    "pointsEarned",
                    "pointsEarned.gtMax",
                    "Получените точки не могат да са повече от максималните."
            );
            return "grade-form";
        }

        GradeResult result = gradingService.calculate(form);
        model.addAttribute("result", result);
        return "grade-result";
    }
}

