# TP4 Integrado

Projeto de integracao dos sistemas de produtos (TP1) e pedidos (TP3), com foco em refatoracao, modularidade e automacao CI/CD.

## Arquitetura Inicial

- core-produtos: dominio e servicos de produtos
- core-pedidos: dominio e servicos de pedidos
- app-integrado: camada web e orquestracao entre modulos

## Endpoints Principais

- Produtos: `GET/POST/PUT/DELETE /api/produtos`
- Pedidos: `GET/POST/PUT/DELETE /api/pedidos`
- Integracao pedido + estoque: `POST /api/integrado/pedidos`

### Exemplo de payload integrado

```json
{
	"produtoId": "uuid-do-produto",
	"quantidade": 2,
	"nomeCliente": "Cliente Exemplo",
	"observacao": "Entrega normal",
	"status": "ABERTO"
}
```

Esse endpoint cria o pedido e reduz o estoque do produto no mesmo fluxo de aplicacao.
Se a criacao do pedido falhar apos reduzir estoque, o sistema tenta rollback do estoque.

## Stack

- Java 17
- Maven multi-modulo
- PostgreSQL
- Javalin
- JUnit 5 + JaCoCo

## Meta de Qualidade

- Cobertura minima: 85%
- Refatoracao guiada por testes
- Integracao interna entre modulos (sem separar em dois apps)
