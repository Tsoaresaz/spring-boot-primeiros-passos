# Projeto Spring Boot - API de Produtos

Este projeto é uma API de produtos desenvolvida com **Java e Spring Boot**. O objetivo é implementar funcionalidades avançadas para criar uma aplicação robusta e escalável, seguindo boas práticas de desenvolvimento.

## Contexto do Projeto

Este projeto faz parte de uma jornada de aprendizado em Spring Boot. Durante o desenvolvimento, utilizei a **inteligência artificial como ferramenta de estudo e apoio**. A IA me ajudou a entender conceitos, refatorar código e explorar diferentes abordagens para solucionar os desafios de implementação.

---

## Checklist de Funcionalidades

Use este checklist para acompanhar o progresso da implementação de cada funcionalidade.

- [x] **1. Filtro por campos específicos**
    - Implementar filtros na API para permitir a busca de produtos por nome, faixa de preço, categoria, etc.
    - Exemplo: `GET /produtos?nome=camisa&precoMin=50&precoMax=200`

- [x] **2. Validação e tratamento de erros**
    - Adicionar validação de dados de entrada nas requisições (por exemplo, `@NotNull`, `@Min`).
    - Criar um mecanismo global para tratamento de erros usando `@ControllerAdvice` para retornar respostas com códigos HTTP apropriados (400, 404, etc.).

- [ ] **3. Autenticação e autorização**
    - Proteger os endpoints da API com um mecanismo de segurança (por exemplo, JWT ou OAuth2).
    - Implementar controle de acesso baseado em papéis para que apenas usuários autorizados possam realizar certas ações (ex: apenas `admins` podem deletar produtos).

- [x] **4. Cache**
    - Utilizar o cache do Spring para armazenar resultados de consultas frequentes e melhorar a performance da API.
    - Usar anotações como `@Cacheable` nos métodos de serviço.

- [x] **5. Documentação da API**
    - Gerar documentação interativa da API usando **Swagger/OpenAPI**.
    - A documentação deve facilitar que outros desenvolvedores entendam e testem os endpoints.

- [ ] **6. Testes automatizados**
    - Escrever testes unitários para classes de serviço, controladores e repositórios.
    - Criar testes de integração para validar o fluxo completo das requisições.

- [ ] **7. Bulk Operations**
    - Adicionar endpoints que permitam a execução de operações em lote, como a criação ou exclusão de múltiplos produtos em uma única requisição.

- [ ] **8. Suporte a HATEOAS**
    - Enriquecer as respostas da API com links que ajudem na navegação, permitindo que os clientes descubram ações e recursos relacionados.

- [ ] **9. Internacionalização (i18n)**
    - Configurar a aplicação para suportar diferentes idiomas, traduzindo mensagens de erro e respostas da API.
    - Isso é essencial para um público internacional.

- [x] **10. Versionamento da API**
    - Implementar um esquema de versionamento para a API (por exemplo, via URL, header ou media type) para gerenciar mudanças sem quebrar clientes existentes.

- [x] **11. Logs e monitoramento**
    - Configurar logs detalhados para rastrear o comportamento da aplicação.
    - Integrar ferramentas de monitoramento para coletar métricas de desempenho e uso da API.

---

