package com.sena.controllabs.controller;

public class PedidoController {
    
package com.foodrescate.controller;

import com.foodrescate.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pedidos")
@CrossOrigin(origins = "*")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @PostMapping
    public ResponseEntity<?> crearPedido(
            @RequestBody Object datos) {
        return ResponseEntity.ok(pedidoService.crearPedido(datos));
    }

    @GetMapping
    public ResponseEntity<?> listarPedidos() {
        return ResponseEntity.ok(pedidoService.listarPedidos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPedido(@PathVariable Long id) {
        return ResponseEntity.ok(pedidoService.buscarPedido(id));
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<?> pedidosPorUsuario(
            @PathVariable Long usuarioId) {
        return ResponseEntity.ok(
            pedidoService.pedidosPorUsuario(usuarioId)
        );
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<?> actualizarEstado(
            @PathVariable Long id,
            @RequestParam String estado) {
        return ResponseEntity.ok(
            pedidoService.actualizarEstado(id, estado)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> cancelarPedido(@PathVariable Long id) {
        pedidoService.cancelarPedido(id);
        return ResponseEntity.ok("Pedido cancelado correctamente");
    }
}
}
