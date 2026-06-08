# Trabalho: Concorrência em Banco de Dados com Spring Boot

## Integrantes
- Ana Beatriz Da silva Pereira — Parte 1: Problema da Concorrência
- Cauê de Souza Teixeira — Parte 2: Solução com @Version

## Como rodar

1. Clone o repositório:
   git clone https://github.com/CaueSTeixeira/contabancaria.git

2. Entre na pasta:
   cd contabancaria

3. Execute:
   ./mvnw spring-boot:run

4. Acesse o console H2:
   http://localhost:8080/h2-console
   JDBC URL: jdbc:h2:mem:bancodb
s
## 📊 Relatório de Conclusão

### Parte 1 — Sem controle de concorrência
Com 50 threads simultâneas fazendo depósitos de R$10,00 em loop,
o saldo final foi incorreto, provando o problema do Lost Update.
https://postimg.cc/9rQvMzvf

### Parte 2 — Com @Version (Controle Otimista)
Com @Version, o Hibernate detectou conflitos e retornou HTTP 409,
protegendo a integridade dos dados.
https://postimg.cc/mhQnV7GB