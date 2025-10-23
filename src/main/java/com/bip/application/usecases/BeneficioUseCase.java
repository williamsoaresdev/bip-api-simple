package com.bip.application.usecases;

import com.bip.application.dtos.BeneficioDto;
import com.bip.application.dtos.CriarBeneficioDto;
import com.bip.application.mappers.BeneficioMapper;
import com.bip.domain.entities.Beneficio;
import com.bip.domain.repositories.BeneficioRepository;
import com.bip.domain.valueobjects.BeneficioId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class BeneficioUseCase {
    
    private final BeneficioRepository beneficioRepository;
    
    public BeneficioUseCase(BeneficioRepository beneficioRepository) {
        this.beneficioRepository = beneficioRepository;
    }
    
    @Transactional(readOnly = true)
    public List<BeneficioDto> listarTodos() {
        return beneficioRepository.findAll()
            .stream()
            .map(BeneficioMapper::toDto)
            .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public List<BeneficioDto> listarAtivos() {
        return beneficioRepository.findAllActive()
            .stream()
            .map(BeneficioMapper::toDto)
            .collect(Collectors.toList());
    }
    
    @Transactional(readOnly = true)
    public Optional<BeneficioDto> buscarPorId(Long id) {
        return beneficioRepository.findById(new BeneficioId(id))
            .map(BeneficioMapper::toDto);
    }
    
    public BeneficioDto criar(CriarBeneficioDto dto) {
        if (beneficioRepository.existsByNome(dto.getNome())) {
            throw new IllegalArgumentException("Já existe um benefício com o nome: " + dto.getNome());
        }
        
        Beneficio beneficio = BeneficioMapper.toEntityFromCreateDto(dto);
        Beneficio salvo = beneficioRepository.save(beneficio);
        
        return BeneficioMapper.toDto(salvo);
    }
    
    public BeneficioDto atualizar(Long id, String nome, String descricao) {
        Beneficio beneficio = beneficioRepository.findById(new BeneficioId(id))
            .orElseThrow(() -> new IllegalArgumentException("Benefício não encontrado: " + id));
        
        Optional<Beneficio> existente = beneficioRepository.findByNome(nome);
        if (existente.isPresent() && !existente.get().getId().equals(beneficio.getId())) {
            throw new IllegalArgumentException("Já existe um benefício com o nome: " + nome);
        }
        
        beneficio.atualizar(nome, descricao);
        Beneficio salvo = beneficioRepository.save(beneficio);
        
        return BeneficioMapper.toDto(salvo);
    }
    
    public void ativar(Long id) {
        Beneficio beneficio = beneficioRepository.findById(new BeneficioId(id))
            .orElseThrow(() -> new IllegalArgumentException("Benefício não encontrado: " + id));
        
        beneficio.ativar();
        beneficioRepository.save(beneficio);
    }
    
    public void desativar(Long id) {
        Beneficio beneficio = beneficioRepository.findById(new BeneficioId(id))
            .orElseThrow(() -> new IllegalArgumentException("Benefício não encontrado: " + id));
        
        beneficio.desativar();
        beneficioRepository.save(beneficio);
    }
    
    public void remover(Long id) {
        BeneficioId beneficioId = new BeneficioId(id);
        if (!beneficioRepository.findById(beneficioId).isPresent()) {
            throw new IllegalArgumentException("Benefício não encontrado: " + id);
        }
        
        beneficioRepository.deleteById(beneficioId);
    }
}