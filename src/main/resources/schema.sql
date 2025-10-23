-- Schema para a tabela de benefícios com controle de concorrência

CREATE TABLE IF NOT EXISTS beneficio (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL UNIQUE,
    descricao TEXT,
    valor DECIMAL(19,2) NOT NULL DEFAULT 0.00,
    ativo BOOLEAN NOT NULL DEFAULT true,
    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    atualizado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    versao BIGINT NOT NULL DEFAULT 0
);

CREATE INDEX IF NOT EXISTS idx_beneficio_ativo ON beneficio(ativo);
CREATE INDEX IF NOT EXISTS idx_beneficio_nome ON beneficio(nome);
CREATE INDEX IF NOT EXISTS idx_beneficio_valor ON beneficio(valor);