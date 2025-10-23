# 🚀 BIP API Simple - Sistema de Benefícios

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://openjdk.java.net/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.5-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Maven](https://img.shields.io/badge/Maven-3.9+-blue.svg)](https://maven.apache.org/)
[![License](https://img.shields.io/badge/License-MIT-green.svg)](LICENSE)

Sistema de gerenciamento de benefícios corporativos com arquitetura DDD (Domain-Driven Design) e Clean Architecture, desenvolvido com Spring Boot. Inclui correção de bugs críticos de concorrência e implementação de transferências thread-safe.

## 📋 Índice

- [Sobre o Projeto](#-sobre-o-projeto)
- [Arquitetura](#-arquitetura)
- [Tecnologias](#-tecnologias)
- [Pré-requisitos](#-pré-requisitos)
- [Instalação](#-instalação)
- [Uso](#-uso)
- [API Documentation](#-api-documentation)
- [Contribuição](#-contribuição)

## 🎯 Sobre o Projeto

O **BIP API Simple** é uma versão modernizada de um sistema EJB legado, focando na correção de bugs críticos de concorrência em transferências monetárias entre benefícios. O projeto implementa:

### ✨ Principais Funcionalidades

- ✅ **CRUD completo** de benefícios corporativos
- ✅ **Transferências seguras** entre benefícios com controle de concorrência
- ✅ **Validações rigorosas** de saldo e regras de negócio
- ✅ **Controle de concorrência** pessimista e otimista
- ✅ **Transações ACID** para garantir consistência
- ✅ **API REST** moderna com documentação OpenAPI
- ✅ **Monitoramento** com Spring Boot Actuator

### 🐛 Correções Implementadas

| Problema Original (EJB) | Solução Implementada |
|------------------------|---------------------|
| ❌ Race conditions | ✅ `@Lock(PESSIMISTIC_WRITE)` |
| ❌ Saldo negativo | ✅ Validações de saldo |
| ❌ Sem transações | ✅ `@Transactional` |
| ❌ Sem versionamento | ✅ `@Version` para controle otimista |
| ❌ Deadlocks | ✅ Ordenação determinística de IDs |

## 🏗️ Arquitetura

O projeto segue os princípios de **Domain-Driven Design (DDD)** e **Clean Architecture**:

```
📁 src/main/java/com/bip/
├── 🚀 api/                          # Entry Point
│   └── BipApiApplication.java
├── 🏛️ domain/                       # Camada de Domínio
│   ├── entities/                    # Entidades de negócio
│   ├── repositories/                # Interfaces de repositório
│   ├── services/                    # Serviços de domínio
│   └── valueobjects/                # Objetos de valor
├── 🔄 application/                  # Camada de Aplicação
│   ├── dtos/                        # Data Transfer Objects
│   ├── mappers/                     # Mapeadores entre camadas
│   └── usecases/                    # Casos de uso
├── 🏭 infrastructure/               # Camada de Infraestrutura
│   ├── configuration/               # Configurações Spring
│   └── repositories/                # Implementações JPA
└── 🌐 presentation/                 # Camada de Apresentação
    ├── controllers/                 # REST Controllers
    └── handlers/                    # Exception Handlers
```

## 🛠️ Tecnologias

### Backend
- **Java 17** - Linguagem principal
- **Spring Boot 3.2.5** - Framework principal
- **Spring Data JPA** - Persistência de dados
- **Spring Security** - Segurança (configuração básica)
- **Hibernate** - ORM
- **H2 Database** - Banco de dados em memória
- **Maven** - Gerenciamento de dependências

### Documentação e Monitoramento
- **OpenAPI 3** - Documentação da API
- **Swagger UI** - Interface de documentação
- **Spring Boot Actuator** - Monitoramento e métricas

### Testes
- **JUnit 5** - Framework de testes
- **Spring Boot Test** - Testes de integração
- **H2** - Banco de dados para testes

## 📋 Pré-requisitos

Antes de executar o projeto, certifique-se de ter instalado:

- **Java 17** ou superior
- **Maven 3.9+** 
- **Git** (para clonar o repositório)

### Verificar Instalações

```bash
# Verificar Java
java -version

# Verificar Maven
mvn -version

# Verificar Git
git --version
```

## ⚡ Instalação

### 1. Clonar o Repositório

```bash
git clone https://github.com/seu-usuario/bip-java-simple.git
cd bip-java-simple/bip-api-simple
```

### 2. Compilar o Projeto

```bash
mvn clean compile
```

### 3. Executar Testes (quando implementados)

```bash
mvn test
```

### 4. Executar a Aplicação

```bash
mvn spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8080`

## 🚀 Uso

### Endpoints Principais

#### Status da Aplicação
```http
GET /api/beneficios/status
```

#### Listar Benefícios
```http
GET /api/beneficios
GET /api/beneficios/ativos
GET /api/beneficios/{id}
```

#### Criar Benefício
```http
POST /api/beneficios
Content-Type: application/json

{
  "nome": "Plano Saúde Premium",
  "descricao": "Cobertura completa nacional",
  "valor": 1500.00
}
```

#### Transferência Segura (Correção do Bug EJB)
```http
POST /api/beneficios/transferir
Content-Type: application/json

{
  "beneficioOrigemId": 1,
  "beneficioDestinoId": 2,
  "valor": 100.00,
  "descricao": "Transferência teste"
}
```

#### Gerenciar Benefícios
```http
PUT /api/beneficios/{id}/ativar
PUT /api/beneficios/{id}/desativar
```

### Exemplos com cURL

#### Listar todos os benefícios
```bash
curl -X GET "http://localhost:8080/api/beneficios" \
     -H "Accept: application/json"
```

#### Realizar transferência
```bash
curl -X POST "http://localhost:8080/api/beneficios/transferir" \
     -H "Content-Type: application/json" \
     -d '{
       "beneficioOrigemId": 1,
       "beneficioDestinoId": 2,
       "valor": 50.00,
       "descricao": "Transferência de teste"
     }'
```

## 📚 API Documentation

### Swagger UI
Acesse a documentação interativa da API:
- **URL**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/api-docs

### H2 Database Console
Console para administração do banco H2:
- **URL**: http://localhost:8080/h2-console
- **JDBC URL**: `jdbc:h2:mem:testdb`
- **Username**: `sa`
- **Password**: *(em branco)*

### Actuator Endpoints
Monitoramento e métricas:
- **Health**: http://localhost:8080/actuator/health
- **Info**: http://localhost:8080/actuator/info
- **Metrics**: http://localhost:8080/actuator/metrics

## 🗃️ Dados de Teste

A aplicação carrega automaticamente dados de teste na inicialização:

| ID | Nome | Descrição | Valor | Status |
|----|------|-----------|-------|---------|
| 1 | Plano Saúde Premium | Cobertura completa nacional | R$ 1.500,00 | Ativo |
| 2 | Vale Alimentação | Auxílio para alimentação mensal | R$ 800,00 | Ativo |
| 3 | Auxílio Transporte | Subsídio para deslocamento | R$ 250,00 | Ativo |
| 4 | Plano Dental | Cobertura odontológica familiar | R$ 150,00 | Ativo |
| 5 | Seguro de Vida | Proteção familiar | R$ 75,00 | Ativo |

## 🔧 Configuração

### Profiles de Ambiente

```properties
# Desenvolvimento (padrão)
server.port=8080
spring.profiles.active=dev

# Produção
spring.profiles.active=prod
```

### Configurações Principais

```properties
# Banco de Dados H2
spring.datasource.url=jdbc:h2:mem:testdb
spring.h2.console.enabled=true

# JPA/Hibernate
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.show-sql=false

# Logging
logging.level.com.bip=INFO

# Actuator
management.endpoints.web.exposure.include=health,info,metrics
```

## 🧪 Testes

### Executar Testes Unitários
```bash
mvn test
```

### Executar Testes de Integração
```bash
mvn verify
```

### Gerar Relatório de Cobertura
```bash
mvn jacoco:report
```

## 📦 Build e Deploy

### Gerar JAR Executável
```bash
mvn clean package
```

### Executar JAR
```bash
java -jar target/bip-api-simple-1.0.0-SNAPSHOT.jar
```

### Docker (futuro)
```bash
# Build da imagem
docker build -t bip-api-simple .

# Executar container
docker run -p 8080:8080 bip-api-simple
```

## 🤝 Contribuição

1. Fork o projeto
2. Crie uma branch para sua feature (`git checkout -b feature/nova-feature`)
3. Commit suas mudanças (`git commit -m 'Adiciona nova feature'`)
4. Push para a branch (`git push origin feature/nova-feature`)
5. Abra um Pull Request

### Padrões de Código

- Seguir convenções do **Google Java Style Guide**
- Usar **Clean Code** principles
- Implementar testes para novas funcionalidades
- Documentar APIs com **OpenAPI/Swagger**

## 📄 Licença

Este projeto está licenciado sob a Licença MIT - veja o arquivo [LICENSE](LICENSE) para detalhes.

## 👥 Autores

- **Desenvolvedor Principal** - Correção do bug EJB e implementação da arquitetura DDD

## 🆘 Suporte

Para reportar bugs ou solicitar novas funcionalidades:

1. Verifique se já existe uma issue similar
2. Crie uma nova issue com:
   - Descrição detalhada do problema
   - Passos para reproduzir
   - Ambiente utilizado
   - Logs relevantes

## 📈 Roadmap

- [ ] Implementar testes unitários e de integração
- [ ] Adicionar frontend Angular
- [ ] Containerização com Docker
- [ ] Pipeline CI/CD
- [ ] Cache distribuído (Redis)
- [ ] Métricas avançadas
- [ ] Autenticação JWT
- [ ] Deploy em cloud

---

**⭐ Se este projeto foi útil, não esqueça de dar uma estrela no repositório!**