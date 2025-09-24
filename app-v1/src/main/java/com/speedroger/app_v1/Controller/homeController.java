package com.speedroger.app_v1.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;



@Controller
@RequestMapping("/")
public class homeController {

    @GetMapping("home")
    public String home() {
        return "home";
    }
    
    @GetMapping("conocenos")
    public String conocenos() {
        return "/conocenos/conocenos";
    }

    @GetMapping("valores")
    public String valores() {
        return "/valores/valores";
    }

    @GetMapping("objetivos")
    public String objetivos() {
        return "/valores/objetivos";
    }
    
    @GetMapping("registro-estudiante")
    public String registroEstudiante() {
        return "registro/registro-estudiante";
    }

    @GetMapping("registro-instructor")
    public String registroInstructor() {
        return "registro/registro-instructor";
    }

    @GetMapping("login")
    public String login() {
        return "login/login";
    }

    @GetMapping("servicios")
    public String servicios() {
        return "servicios/servicios";
    }
}



