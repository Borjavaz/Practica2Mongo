package org.example.service;

import org.example.model.Presidente;
import org.example.repository.PresidenteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PresidenteService {

    private final PresidenteRepository presidenteRepository;

    public PresidenteService(PresidenteRepository presidenteRepository) {
        this.presidenteRepository = presidenteRepository;
    }

    // Crear presidente
    public Presidente crearPresidente(Presidente presidente) {
        return presidenteRepository.save(presidente);
    }

    // Buscar presidente por ID
    public Presidente buscarPresidente(String id) {
        return presidenteRepository.findById(id).orElse(null);
    }

    // Buscar todos los presidentes
    public List<Presidente> buscarTodosPresidentes() {
        return presidenteRepository.findAll();
    }

    // Modificar presidente
    public Presidente modificarPresidente(String id, Presidente presidenteActualizado) {
        Optional<Presidente> presidenteOptional = presidenteRepository.findById(id);
        if (presidenteOptional.isPresent()) {
            Presidente presidenteExistente = presidenteOptional.get();

            if (presidenteActualizado.getNome() != null) {
                presidenteExistente.setNome(presidenteActualizado.getNome());
            }
            if (presidenteActualizado.getIdade() > 0) {
                presidenteExistente.setIdade(presidenteActualizado.getIdade());
            }
            if (presidenteActualizado.getPartido() != null) {
                presidenteExistente.setPartido(presidenteActualizado.getPartido());
            }

            return presidenteRepository.save(presidenteExistente);
        }
        return null;
    }

    // Eliminar presidente
    public boolean eliminarPresidente(String id) {
        if (presidenteRepository.existsById(id)) {
            presidenteRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Eliminar todos los presidentes
    public void eliminarTodosPresidentes() {
        presidenteRepository.deleteAll();
    }
}