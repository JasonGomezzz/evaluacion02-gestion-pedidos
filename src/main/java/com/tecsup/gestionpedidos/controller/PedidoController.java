package com.tecsup.gestionpedidos.controller;

import com.tecsup.gestionpedidos.model.DetallePedido;
import com.tecsup.gestionpedidos.model.Pedido;
import com.tecsup.gestionpedidos.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @GetMapping
    public List<Pedido> listar() {
        return pedidoService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Pedido> registrar(@RequestBody Map<String, Object> body) {
        Long clienteId = Long.valueOf(body.get("clienteId").toString());
        List<DetallePedido> detalles = new java.util.ArrayList<>();

        List<Map<String, Object>> detallesRaw = (List<Map<String, Object>>) body.get("detalles");
        for (Map<String, Object> d : detallesRaw) {
            DetallePedido detalle = new DetallePedido();
            detalle.setCantidad(Integer.valueOf(d.get("cantidad").toString()));
            com.tecsup.gestionpedidos.model.Producto p = new com.tecsup.gestionpedidos.model.Producto();
            p.setId(Long.valueOf(d.get("productoId").toString()));
            detalle.setProducto(p);
            detalles.add(detalle);
        }

        return ResponseEntity.ok(pedidoService.registrar(clienteId, detalles));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        pedidoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}