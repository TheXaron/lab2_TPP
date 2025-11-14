package hello;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@Controller
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @GetMapping("/")
    public String form(Model model) {
        return "calculator";
    }

    @PostMapping("/")
    public String calc(@RequestParam String expression, Model model) {
        String result;
        try {
            Expression e = new ExpressionBuilder(expression).build();
            double val = e.evaluate();
            result = (val == (int)val) ? String.valueOf((int)val) : String.valueOf(val);
        } catch (Exception ex) {
            result = "Помилка: " + ex.getMessage();
        }
        model.addAttribute("expression", expression);
        model.addAttribute("result", result);
        return "calculator";
    }
}