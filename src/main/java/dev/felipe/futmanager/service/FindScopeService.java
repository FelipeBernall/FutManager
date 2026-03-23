package dev.felipe.futmanager.service;

import dev.felipe.futmanager.entity.Scope;
import dev.felipe.futmanager.exceptions.ResourceNotFoundException;
import dev.felipe.futmanager.repository.ScopeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FindScopeService {

    private final ScopeRepository scopeRepository;

    public Scope findById(Long id) {
        return scopeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Permissão não encontrada"));
    }

}
