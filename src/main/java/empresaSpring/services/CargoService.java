package empresaSpring.services;

import empresaSpring.entities.Cargo;
import empresaSpring.repositories.CargoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CargoService {

    private final CargoRepository repository;

    public CargoService(CargoRepository repository) {
        this.repository = repository;
    }

    public List<Cargo> findAll() {
        return repository.findAll();
    }

    public Cargo create(Cargo cargo) {
        cargo.setId(null);
        return repository.save(cargo);
    }
}


