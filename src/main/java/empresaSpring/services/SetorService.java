package empresaSpring.services;

import empresaSpring.entities.Setor;
import empresaSpring.repositories.SetorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SetorService {

    private final SetorRepository repository;

    public SetorService(SetorRepository repository) {
        this.repository = repository;
    }

    public List<Setor> findAll() {
        return repository.findAll();
    }

    public Setor create(Setor setor) {
        setor.setId(null);
        return repository.save(setor);
    }
}


