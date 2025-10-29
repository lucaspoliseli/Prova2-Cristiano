package empresaSpring.controllers;

import empresaSpring.entities.Setor;
import empresaSpring.services.SetorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/setores")
public class SetorController {

    private final SetorService service;

    public SetorController(SetorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Setor> listar() {
        return service.findAll();
    }

    @PostMapping
    public Setor criar(@RequestBody Setor setor) {
        return service.create(setor);
    }
}


