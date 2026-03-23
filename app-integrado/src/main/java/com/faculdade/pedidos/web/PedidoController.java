package com.faculdade.pedidos.web;

import com.faculdade.pedidos.model.Pedido;
import com.faculdade.pedidos.service.PedidoService;
import io.javalin.http.Context;
import io.javalin.http.HttpStatus;

import java.util.List;

public final class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    public void listar(Context ctx) {
        List<Pedido> pedidos = pedidoService.listarTodos();
        ctx.json(pedidos.stream().map(PedidoDto::fromModel).toList());
    }

    public void criar(Context ctx) {
        PedidoRequest request = ctx.bodyAsClass(PedidoRequest.class);
        Pedido pedido = pedidoService.criar(request.nomeCliente(), request.observacao(), request.status());
        ctx.status(HttpStatus.CREATED);
        ctx.json(PedidoDto.fromModel(pedido));
    }

    public void atualizar(Context ctx) {
        String id = ctx.pathParam("id");
        PedidoRequest request = ctx.bodyAsClass(PedidoRequest.class);
        Pedido pedido = pedidoService.atualizar(id, request.nomeCliente(), request.observacao(), request.status());
        ctx.json(PedidoDto.fromModel(pedido));
    }

    public void excluir(Context ctx) {
        String id = ctx.pathParam("id");
        pedidoService.excluir(id);
        ctx.status(HttpStatus.NO_CONTENT);
    }
}
