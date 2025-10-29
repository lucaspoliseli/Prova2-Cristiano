package empresaSpring.controllers;

import empresaSpring.entities.Cargo;
import empresaSpring.services.CargoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cargos")
public class CargoController {

    private final CargoService service;

    public CargoController(CargoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Cargo> listar() {
        return service.findAll();
    }

    @PostMapping
    public Cargo criar(@RequestBody Cargo cargo) {
        return service.create(cargo);
    }
}


