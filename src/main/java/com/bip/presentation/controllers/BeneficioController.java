package com.bip.presentation.controllers;

import com.bip.application.dtos.BeneficioDto;
import com.bip.application.dtos.CriarBeneficioDto;
import com.bip.application.dtos.TransferenciaDto;
import com.bip.application.usecases.BeneficioUseCase;
import com.bip.application.usecases.TransferenciaUseCase;
import com.bip.domain.services.TransferenciaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/beneficios")
@Tag(name = "Benefícios", description = "API para gerenciamento de benefícios com DDD e Clean Architecture")
public class BeneficioController {
    
    private final BeneficioUseCase beneficioUseCase;
    private final TransferenciaUseCase transferenciaUseCase;
    
    public BeneficioController(BeneficioUseCase beneficioUseCase, TransferenciaUseCase transferenciaUseCase) {
        this.beneficioUseCase = beneficioUseCase;
        this.transferenciaUseCase = transferenciaUseCase;
    }
    
    @Operation(summary = "Status da aplicação")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Aplicação funcionando")
    })
    @GetMapping("/status")
    public ResponseEntity<Map<String, String>> status() {
        return ResponseEntity.ok(Map.of(
            "status", "ATIVO",
            "versao", "2.0.0-DDD",
            "descricao", "API de Benefícios - Arquitetura DDD com Clean Architecture",
            "bugEjbCorrigido", "SIM - Transferências thread-safe implementadas",
            "documentacao", "http://localhost:8080/swagger-ui.html"
        ));
    }
    
    @Operation(summary = "Listar todos os benefícios")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de benefícios retornada com sucesso")
    })
    @GetMapping
    public ResponseEntity<List<BeneficioDto>> listarTodos() {
        List<BeneficioDto> beneficios = beneficioUseCase.listarTodos();
        return ResponseEntity.ok(beneficios);
    }
    
    @Operation(summary = "Listar apenas benefícios ativos")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de benefícios ativos retornada com sucesso")
    })
    @GetMapping("/ativos")
    public ResponseEntity<List<BeneficioDto>> listarAtivos() {
        List<BeneficioDto> beneficios = beneficioUseCase.listarAtivos();
        return ResponseEntity.ok(beneficios);
    }
    
    @Operation(summary = "Buscar benefício por ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Benefício encontrado"),
        @ApiResponse(responseCode = "404", description = "Benefício não encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<BeneficioDto> buscarPorId(
            @Parameter(description = "ID do benefício") @PathVariable Long id) {
        
        Optional<BeneficioDto> beneficio = beneficioUseCase.buscarPorId(id);
        return beneficio.map(ResponseEntity::ok)
                       .orElse(ResponseEntity.notFound().build());
    }
    
    @Operation(summary = "Criar novo benefício")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Benefício criado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos")
    })
    @PostMapping
    public ResponseEntity<BeneficioDto> criar(@Valid @RequestBody CriarBeneficioDto dto) {
        BeneficioDto beneficioCriado = beneficioUseCase.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(beneficioCriado);
    }
    
    @Operation(summary = "Ativar benefício")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Benefício ativado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Benefício não encontrado"),
        @ApiResponse(responseCode = "409", description = "Benefício já está ativo")
    })
    @PutMapping("/{id}/ativar")
    public ResponseEntity<Void> ativar(
            @Parameter(description = "ID do benefício") @PathVariable Long id) {
        
        beneficioUseCase.ativar(id);
        return ResponseEntity.ok().build();
    }
    
    @Operation(summary = "Desativar benefício")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Benefício desativado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Benefício não encontrado"),
        @ApiResponse(responseCode = "409", description = "Benefício já está inativo")
    })
    @PutMapping("/{id}/desativar")
    public ResponseEntity<Void> desativar(
            @Parameter(description = "ID do benefício") @PathVariable Long id) {
        
        beneficioUseCase.desativar(id);
        return ResponseEntity.ok().build();
    }
    
    @Operation(summary = "Realizar transferência entre benefícios")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Transferência realizada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados de transferência inválidos"),
        @ApiResponse(responseCode = "404", description = "Benefício não encontrado"),
        @ApiResponse(responseCode = "409", description = "Saldo insuficiente ou benefício inativo")
    })
    @PostMapping("/transferir")
    public ResponseEntity<?> transferir(@Valid @RequestBody TransferenciaDto dto) {
        try {
            TransferenciaService.TransferenciaResultado resultado = 
                transferenciaUseCase.executarTransferencia(dto);
            
            if (resultado.isSucesso()) {
                return ResponseEntity.ok(Map.of(
                    "sucesso", true,
                    "mensagem", resultado.getMensagem(),
                    "valorTransferido", resultado.getValorTransferido().toString(),
                    "saldoAnteriorOrigem", resultado.getSaldoAnteriorOrigem().toString(),
                    "saldoPosteriorOrigem", resultado.getSaldoPosteriorOrigem().toString(),
                    "saldoAnteriorDestino", resultado.getSaldoAnteriorDestino().toString(),
                    "saldoPosteriorDestino", resultado.getSaldoPosteriorDestino().toString()
                ));
            } else {
                return ResponseEntity.badRequest().body(Map.of(
                    "sucesso", false,
                    "mensagem", resultado.getMensagem(),
                    "codigo", "TRANSFERENCIA_ERRO"
                ));
            }
            
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of(
                "sucesso", false,
                "mensagem", "Erro de validação: " + e.getMessage(),
                "codigo", "VALIDACAO_ERRO"
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                "sucesso", false,
                "mensagem", "Erro interno: " + e.getMessage(),
                "codigo", "INTERNO_ERRO"
            ));
        }
    }
}