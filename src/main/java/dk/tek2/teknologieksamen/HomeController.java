package dk.tek2.teknologieksamen;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Velkommen til Teknologi 2!";
    }

    @GetMapping("/produkter")
    public String produkter() {
        return "Computer, Mus, Tastatur, Headset - Version 2";
    }

    @GetMapping("/kontakt")
    public String kontakt() {
        return "Kontakt os på:mail";
    }


}