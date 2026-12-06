package br.com.condoconnect.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.condoconnect.model.Condominium;
import br.com.condoconnect.repository.CondominiumRepository;

/**
 * Camada de serviços responsável pelas regras de negócio
 * relacionadas aos condomínios.
 */
@Service
@Transactional
public class CondominiumService {

    private final CondominiumRepository condominiumRepository;

    public CondominiumService(CondominiumRepository condominiumRepository) {
        this.condominiumRepository = condominiumRepository;
    }

    public Condominium save(Condominium condominium) {
        return condominiumRepository.save(condominium);
    }

    @Transactional(readOnly = true)
    public List<Condominium> findAll() {
        return condominiumRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Condominium> findById(Long id) {
        return condominiumRepository.findById(id);
    }

    public void deleteById(Long id) {
        condominiumRepository.deleteById(id);
    }
}
