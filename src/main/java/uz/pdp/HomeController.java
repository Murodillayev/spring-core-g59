package uz.pdp;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.Random;

@Controller
public class HomeController {

    @GetMapping("/")
    public ModelAndView hello() {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("index");
        modelAndView.addObject("name", "Azizbek");
        modelAndView.addObject("user", new Person(null, null));
        modelAndView.addObject("inputType", "number");
        modelAndView.addObject("btnType", "danger");
        modelAndView.addObject("class", "btn-danger");
        modelAndView.addObject("isChecked", new Random().nextBoolean());
        modelAndView.addObject("isRequired", new Random().nextBoolean());
        modelAndView.addObject("isReadOnly", new Random().nextBoolean());
//        modelAndView.addObject("user", null);
        return modelAndView;
    }

}

@Getter
@Setter
@AllArgsConstructor
class Person {
    String name;
    String role;
}

// servlet -> service -> dao
// controller -> service -> dao
