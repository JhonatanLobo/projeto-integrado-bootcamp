# Projeto Integrado - Bootcamp 2026
**Estudante:** Jhonatan Teixeira Lôbo

## 🧩 Arquitetura do Sistema
![Arquitetura](./diagrama.png)

## 🚀 Status das Integrações

### 1. Commerce → AEM (Dia 15)
* **Objetivo**: Consumo de catálogo via API REST.
* **Implementação**: Sling Model Java utilizando `HttpURLConnection` e parsing com **Gson**.
* **Endpoint**: `GET /V1/bootcamp/products`
* **Status Técnico**: Código implementado e **Build SUCCESS** via Maven.
* **Nota**: Camada de dados processada no servidor (Server-Side Integration) para ganhos de SEO e segurança.

### 2. Shopify → Hydrogen (Dia 16 - Planejado)
* **Descrição**: Storefront headless utilizando Storefront API (GraphQL).

### 3. AEM → Hydrogen (Dia 17 - Planejado)
* **Descrição**: AEM servindo Content Fragments via GraphQL.

### 4. AEM → Commerce (Dia 17 - Planejado)
* **Descrição**: Exportação de banners via JSON Export.

## 📊 Tabela de Endpoints

| Plataforma | Tipo | Descrição | Status |
|-----------|------|-----------|--------|
| Commerce | REST | `/V1/bootcamp/products` | Validado (API) |
| AEM | GraphQL | `/content/graphql/global` | Planejado |
| AEM | JSON | `.../master.model.json` | Planejado |
| Shopify | GraphQL | `Storefront API` | Planejado |