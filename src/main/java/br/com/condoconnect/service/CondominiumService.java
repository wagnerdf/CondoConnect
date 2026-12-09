package br.com.condoconnect.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.condoconnect.dto.CondominiumRequest;
import br.com.condoconnect.dto.CondominiumResponse;
import br.com.condoconnect.exception.ResourceNotFoundException;
import br.com.condoconnect.model.Condominium;
import br.com.condoconnect.repository.CondominiumRepository;

/**
 * Handles condominium business operations.
 */
@Service
@Transactional
public class CondominiumService {

    private final CondominiumRepository condominiumRepository;

    public CondominiumService(CondominiumRepository condominiumRepository) {
        this.condominiumRepository = condominiumRepository;
    }

    /**
     * Creates a new condominium.
     */
    public CondominiumResponse create(CondominiumRequest request) {

        Condominium condominium = new Condominium();

        condominium.setName(request.getName());
        condominium.setCnpj(request.getCnpj());
        condominium.setPhone(request.getPhone());
        condominium.setEmail(request.getEmail());
        condominium.setZipCode(request.getZipCode());
        condominium.setStreet(request.getStreet());
        condominium.setNumber(request.getNumber());
        condominium.setComplement(request.getComplement());
        condominium.setNeighborhood(request.getNeighborhood());
        condominium.setCity(request.getCity());
        condominium.setState(request.getState());

        Condominium saved = condominiumRepository.save(condominium);

        return new CondominiumResponse(saved);
    }
    
    /**
     * Retrieves all registered condominiums.
     *
     * @return list of condominium responses
     */
    @Transactional(readOnly = true)
    public List<CondominiumResponse> findAll() {

        return condominiumRepository.findAll()
                .stream()
                .map(CondominiumResponse::new)
                .toList();
    }
    
    /**
     * Retrieves a condominium by its ID.
     *
     * @param id condominium identifier
     * @return condominium response
     */
    @Transactional(readOnly = true)
    public CondominiumResponse findById(Long id) {

        Condominium condominium = condominiumRepository.findById(id)
        		.orElseThrow(() -> new ResourceNotFoundException(
        		        "Condominium not found with ID: " + id));

        return new CondominiumResponse(condominium);
    }
    
    /**
     * Updates an existing condominium.
     *
     * @param id condominium identifier
     * @param request condominium data to update
     * @return updated condominium response
     */
    public CondominiumResponse update(Long id, CondominiumRequest request) {

        Condominium condominium = condominiumRepository.findById(id)
        		.orElseThrow(() -> new ResourceNotFoundException(
        		        "Condominium not found with ID: " + id));

        condominium.setName(request.getName());
        condominium.setCnpj(request.getCnpj());
        condominium.setPhone(request.getPhone());
        condominium.setEmail(request.getEmail());
        condominium.setZipCode(request.getZipCode());
        condominium.setStreet(request.getStreet());
        condominium.setNumber(request.getNumber());
        condominium.setComplement(request.getComplement());
        condominium.setNeighborhood(request.getNeighborhood());
        condominium.setCity(request.getCity());
        condominium.setState(request.getState());

        Condominium updated = condominiumRepository.save(condominium);

        return new CondominiumResponse(updated);
    }
    
    /**
     * Deletes an existing condominium by its ID.
     *
     * @param id condominium identifier
     */
    public void delete(Long id) {
        Condominium condominium = condominiumRepository.findById(id)
        		.orElseThrow(() -> new ResourceNotFoundException(
        		        "Condominium not found with ID: " + id));

        condominiumRepository.delete(condominium);
    }
}