package tn.tp.dev.Customer_service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customers")
public class Controller {

    @GetMapping("/{id}")
    public client getCustomer(@PathVariable String id) {
        return new client(id, "Nom", "Pays");
    }
}
