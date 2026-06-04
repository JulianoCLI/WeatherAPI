# Weather API Wrapper Service

Este é um serviço simples de Wrapper para API de Clima, construído com Spring Boot.

Ele fornece um endpoint para buscar dados meteorológicos de uma cidade específica, com suporte a cache e limitação de taxa (rate limiting).

Este projeto foi desenvolvido como parte do desafio [Weather API Wrapper Service do Roadmap.sh](https://roadmap.sh/projects/weather-api-wrapper-service).

## Funcionalidades

- Busca de dados meteorológicos de uma API de terceiros.
- Cache de dados para otimização usando Spring Cache.
- Limitação de taxa para evitar abusos no consumo da API.

## Endpoints da API

### Buscar Clima por Cidade
Retorna os dados meteorológicos atuais para a cidade informada.

- **URL:** `/api/weather/{cidade}`
- **Método:** `GET`
- **Exemplo:** `GET /api/weather/Sao-Paulo`

## Como executar

1. Clone o repositório.
2. Adicione sua chave de API no arquivo `src/main/resources/application.properties` (veja o modelo em `application.properties.example`).
3. Execute a aplicação usando `./mvnw spring-boot:run`.
