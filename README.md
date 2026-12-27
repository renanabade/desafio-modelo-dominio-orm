# Desafio: Modelo de domínio e ORM

Desafio do curso Java Spring Professional, da [DevSuperior](https://devsuperior.com.br).

Mapeamento objeto-relacional com JPA de um sistema para gerenciar os participantes das atividades de um evento acadêmico, com seeding em banco de dados H2.

## Modelo

- `Categoria` 1 — * `Atividade`
- `Atividade` 1 — * `Bloco`
- `Atividade` * — * `Participante` (tabela `tb_atividade_participante`)

O script de seeding está em `src/main/resources/import.sql`.

## Como executar

Requisito: Java 21 ou superior.

```bash
./mvnw spring-boot:run
```

Depois, acesse o H2 Console em http://localhost:8080/h2-console:

- JDBC URL: `jdbc:h2:mem:testdb`
- User Name: `sa`
- Password: (em branco)
