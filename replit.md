# Workspace

## Overview

pnpm workspace monorepo using TypeScript. Each package manages its own dependencies.

## Stack

- **Monorepo tool**: pnpm workspaces
- **Node.js version**: 24
- **Package manager**: pnpm
- **TypeScript version**: 5.9
- **API framework**: Express 5
- **Database**: PostgreSQL + Drizzle ORM
- **Validation**: Zod (`zod/v4`), `drizzle-zod`
- **API codegen**: Orval (from OpenAPI spec)
- **Build**: esbuild (CJS bundle)

## Key Commands

- `pnpm run typecheck` — full typecheck across all packages
- `pnpm run build` — typecheck + build all packages
- `pnpm --filter @workspace/api-spec run codegen` — regenerate API hooks and Zod schemas from OpenAPI spec
- `pnpm --filter @workspace/db run push` — push DB schema changes (dev only)
- `pnpm --filter @workspace/api-server run dev` — run API server locally

See the `pnpm-workspace` skill for workspace structure, TypeScript setup, and package details.

## Java Spring Boot — API de Busca de Produtos

Localização: `java-spring-api/`

### Stack
- Java 19 (GraalVM 22.3)
- Spring Boot 3.2.5
- Maven 3.8.6

### Estrutura
```
java-spring-api/
├── pom.xml
└── src/main/java/com/example/products/
    ├── ProductsApiApplication.java   # Entry point
    ├── controller/ProductController.java
    ├── model/Product.java
    └── service/ProductService.java
```

### Endpoints
- `GET /products/search?term={termo}` — busca por nome, descrição ou categoria
- `GET /products` — lista todos os produtos

### Workflow
- Nome: `Spring Boot API`
- Porta: 8080
- Comando: `cd java-spring-api && mvn spring-boot:run`
