package com.bip.domain.services;

import com.bip.domain.entities.Beneficio;
import com.bip.domain.valueobjects.Money;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;

/**
 * Domain Service para transferências entre benefícios.
 * 
 * <p>Implementa operações complexas que envolvem múltiplas entidades seguindo princípios DDD.
 * Este serviço corrige problemas de concorrência encontrados em implementações EJB anteriores.</p>
 * 
 * <p><strong>Thread Safety:</strong> Este serviço é stateless e thread-safe quando usado com 
 * locks pessimistas nos benefícios envolvidos.</p>
 * 
 * @author Sistema BIP
 * @since 1.0
 */
public class TransferenciaService {
    
    private static final Logger logger = LoggerFactory.getLogger(TransferenciaService.class);
    
    // Constantes para limites de negócio
    private static final Money VALOR_MINIMO_TRANSFERENCIA = new Money(BigDecimal.valueOf(0.01));
    private static final Money VALOR_MAXIMO_TRANSFERENCIA = new Money(BigDecimal.valueOf(999999.99));
    
    /**
     * Executa transferência entre benefícios com controle rigoroso de concorrência.
     * 
     * <p><strong>Pré-requisitos críticos:</strong></p>
     * <ul>
     *   <li>Benefícios devem estar carregados com lock pessimista (PESSIMISTIC_WRITE)</li>
     *   <li>Operação deve ser executada dentro de transação ativa</li>
     *   <li>IDs dos benefícios devem estar ordenados para evitar deadlocks</li>
     * </ul>
     * 
     * @param origem Benefício de origem (obrigatório, com lock pessimista)
     * @param destino Benefício de destino (obrigatório, com lock pessimista)
     * @param valor Valor a ser transferido (obrigatório, positivo)
     * @param descricao Descrição da operação (opcional)
     * 
     * @return Resultado detalhado da transferência com estados anterior/posterior
     * @throws IllegalArgumentException se parâmetros inválidos
     * @throws IllegalStateException se benefícios em estado inadequado
     */
    public TransferenciaResultado executarTransferencia(
            Beneficio origem, Beneficio destino, Money valor, String descricao) {
        
        logger.info("Iniciando transferência: {} -> {} | Valor: {}", 
                   origem != null ? origem.getId() : "null",
                   destino != null ? destino.getId() : "null", 
                   valor);
        
        // Validações de entrada rigorosas
        validarParametrosTransferencia(origem, destino, valor);
        validarRegrasNegocio(origem, destino, valor);
        
        // Captura do estado anterior para auditoria completa
        final Money saldoAnteriorOrigem = origem.getValor();
        final Money saldoAnteriorDestino = destino.getValor();
        
        try {
            // Operação atômica: débito seguido de crédito
            origem.debitar(valor);
            logger.debug("Débito realizado: {} - {}", origem.getId(), valor);
            
            destino.creditar(valor);
            logger.debug("Crédito realizado: {} + {}", destino.getId(), valor);
            
            // Resultado de sucesso
            TransferenciaResultado resultado = TransferenciaResultado.sucesso(
                saldoAnteriorOrigem, origem.getValor(),
                saldoAnteriorDestino, destino.getValor(),
                valor, descricao
            );
            
            logger.info("Transferência concluída com sucesso: {} | Saldo origem: {} -> {} | Saldo destino: {} -> {}",
                       valor, saldoAnteriorOrigem, origem.getValor(), 
                       saldoAnteriorDestino, destino.getValor());
            
            return resultado;
            
        } catch (IllegalArgumentException | IllegalStateException e) {
            // Erros de validação de negócio (saldo, estado, etc.)
            logger.warn("Erro de validação na transferência: {}", e.getMessage());
            
            return TransferenciaResultado.erro(
                e.getMessage(),
                saldoAnteriorOrigem, saldoAnteriorOrigem,
                saldoAnteriorDestino, saldoAnteriorDestino,
                valor, descricao
            );
            
        } catch (Exception e) {
            // Erros inesperados do sistema
            logger.error("Erro inesperado durante transferência", e);
            
            return TransferenciaResultado.erro(
                "Erro interno durante a transferência: " + e.getMessage(),
                saldoAnteriorOrigem, saldoAnteriorOrigem,
                saldoAnteriorDestino, saldoAnteriorDestino,
                valor, descricao
            );
        }
    }
    
    /**
     * Valida parâmetros de entrada da transferência.
     */
    private void validarParametrosTransferencia(Beneficio origem, Beneficio destino, Money valor) {
        if (origem == null) {
            throw new IllegalArgumentException("Benefício de origem é obrigatório");
        }
        if (destino == null) {
            throw new IllegalArgumentException("Benefício de destino é obrigatório");
        }
        if (valor == null) {
            throw new IllegalArgumentException("Valor da transferência é obrigatório");
        }
        if (valor.isNegativeOrZero()) {
            throw new IllegalArgumentException("Valor da transferência deve ser positivo");
        }
        if (valor.isLessThan(VALOR_MINIMO_TRANSFERENCIA)) {
            throw new IllegalArgumentException(
                String.format("Valor mínimo para transferência é %s", VALOR_MINIMO_TRANSFERENCIA));
        }
        if (valor.isGreaterThan(VALOR_MAXIMO_TRANSFERENCIA)) {
            throw new IllegalArgumentException(
                String.format("Valor máximo para transferência é %s", VALOR_MAXIMO_TRANSFERENCIA));
        }
    }
    
    /**
     * Valida regras de negócio específicas da transferência.
     */
    private void validarRegrasNegocio(Beneficio origem, Beneficio destino, Money valor) {
        if (origem.getId().equals(destino.getId())) {
            throw new IllegalArgumentException("Benefícios de origem e destino devem ser diferentes");
        }
        if (!origem.isAtivo()) {
            throw new IllegalStateException(
                String.format("Benefício de origem não está ativo: %s", origem.getNome()));
        }
        if (!destino.isAtivo()) {
            throw new IllegalStateException(
                String.format("Benefício de destino não está ativo: %s", destino.getNome()));
        }
        if (!origem.possuiSaldoSuficiente(valor)) {
            throw new IllegalArgumentException(
                String.format("Saldo insuficiente no benefício '%s'. Saldo atual: %s, Valor solicitado: %s",
                    origem.getNome(), origem.getValor(), valor));
        }
    }
    
    /**
     * Result object para transferências com factory methods e melhor encapsulamento.
     * 
     * <p>Implementa o padrão Result Object para operações que podem falhar,
     * fornecendo informações detalhadas sobre o resultado da operação.</p>
     */
    public static class TransferenciaResultado {
        private final boolean sucesso;
        private final String mensagem;
        private final Money saldoAnteriorOrigem;
        private final Money saldoPosteriorOrigem;
        private final Money saldoAnteriorDestino;
        private final Money saldoPosteriorDestino;
        private final Money valorTransferido;
        private final String descricao;
        
        private TransferenciaResultado(boolean sucesso, String mensagem,
                                     Money saldoAnteriorOrigem, Money saldoPosteriorOrigem,
                                     Money saldoAnteriorDestino, Money saldoPosteriorDestino,
                                     Money valorTransferido, String descricao) {
            this.sucesso = sucesso;
            this.mensagem = mensagem;
            this.saldoAnteriorOrigem = saldoAnteriorOrigem;
            this.saldoPosteriorOrigem = saldoPosteriorOrigem;
            this.saldoAnteriorDestino = saldoAnteriorDestino;
            this.saldoPosteriorDestino = saldoPosteriorDestino;
            this.valorTransferido = valorTransferido;
            this.descricao = descricao;
        }
        
        /**
         * Factory method para resultado de sucesso.
         */
        public static TransferenciaResultado sucesso(Money saldoAnteriorOrigem, Money saldoPosteriorOrigem,
                                                    Money saldoAnteriorDestino, Money saldoPosteriorDestino,
                                                    Money valorTransferido, String descricao) {
            return new TransferenciaResultado(true, "Transferência realizada com sucesso",
                                            saldoAnteriorOrigem, saldoPosteriorOrigem,
                                            saldoAnteriorDestino, saldoPosteriorDestino,
                                            valorTransferido, descricao);
        }
        
        /**
         * Factory method para resultado de erro.
         */
        public static TransferenciaResultado erro(String mensagem,
                                                 Money saldoAnteriorOrigem, Money saldoPosteriorOrigem,
                                                 Money saldoAnteriorDestino, Money saldoPosteriorDestino,
                                                 Money valorTransferido, String descricao) {
            return new TransferenciaResultado(false, mensagem,
                                            saldoAnteriorOrigem, saldoPosteriorOrigem,
                                            saldoAnteriorDestino, saldoPosteriorDestino,
                                            valorTransferido, descricao);
        }
        
        // Getters with better naming and documentation
        
        /**
         * @return true se a transferência foi bem-sucedida
         */
        public boolean isSucesso() { return sucesso; }
        
        /**
         * @return true se houve erro na transferência
         */
        public boolean isErro() { return !sucesso; }
        
        /**
         * @return mensagem descritiva do resultado
         */
        public String getMensagem() { return mensagem; }
        
        /**
         * @return saldo do benefício de origem antes da transferência
         */
        public Money getSaldoAnteriorOrigem() { return saldoAnteriorOrigem; }
        
        /**
         * @return saldo do benefício de origem após a transferência
         */
        public Money getSaldoPosteriorOrigem() { return saldoPosteriorOrigem; }
        
        /**
         * @return saldo do benefício de destino antes da transferência
         */
        public Money getSaldoAnteriorDestino() { return saldoAnteriorDestino; }
        
        /**
         * @return saldo do benefício de destino após a transferência
         */
        public Money getSaldoPosteriorDestino() { return saldoPosteriorDestino; }
        
        /**
         * @return valor que foi transferido
         */
        public Money getValorTransferido() { return valorTransferido; }
        
        /**
         * @return descrição opcional da transferência
         */
        public String getDescricao() { return descricao; }
        
        /**
         * @return representação textual detalhada do resultado
         */
        @Override
        public String toString() {
            if (sucesso) {
                return String.format("TransferenciaResultado{sucesso=true, valor=%s, origem=%s->%s, destino=%s->%s}",
                                   valorTransferido, saldoAnteriorOrigem, saldoPosteriorOrigem,
                                   saldoAnteriorDestino, saldoPosteriorDestino);
            } else {
                return String.format("TransferenciaResultado{sucesso=false, erro='%s'}", mensagem);
            }
        }
    }
}