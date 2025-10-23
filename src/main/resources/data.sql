-- Dados iniciais para demonstração da correção do bug do EJB

-- Benefícios para teste
INSERT INTO beneficio (nome, descricao, valor, ativo, criado_em, atualizado_em, versao) 
VALUES 
    ('Plano Saúde Premium', 'Cobertura completa nacional', 1500.00, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    ('Vale Alimentação', 'Auxílio para alimentação mensal', 800.00, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    ('Auxílio Transporte', 'Subsídio para deslocamento', 250.00, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    ('Plano Dental', 'Cobertura odontológica familiar', 150.00, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    ('Seguro de Vida', 'Proteção familiar', 75.00, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    ('Cesta Básica', 'Auxílio alimentação familiar', 200.00, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0),
    ('Plano Inativo', 'Benefício desativado para teste', 0.00, false, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);

-- Log de inicialização
INSERT INTO beneficio (nome, descricao, valor, ativo, criado_em, atualizado_em, versao) 
VALUES ('LOG_SISTEMA', '=== SISTEMA INICIALIZADO - BUG DO EJB CORRIGIDO ===', 0.01, true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 0);