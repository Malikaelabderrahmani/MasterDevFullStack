package univ.master.demoaop.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import univ.master.demoaop.service.CommandeService;


@RestController
@RequestMapping("/api/commandes")
public class CommandeController {

    private final CommandeService service;

    public CommandeController(CommandeService service) {
        this.service = service;
    }

    @GetMapping("/passer")
    public String passer(@RequestParam long produit, @RequestParam int quantite) {
        return service.passer(produit, quantite);
    }
}
