package com.sena.controllabs.controller;

public class DashboardController {
    
package com.foodrescate.controller;

import com.foodrescate.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @GetMapping
    public ResponseEntity<?> obtenerResumen() {
        return ResponseEntity.ok(
            dashboardService.obtenerResumen()
        );
    }

    @GetMapping("/usuarios")
    public ResponseEntity<?> totalUsuarios() {
        return ResponseEntity.ok(
            dashboardService.totalUsuarios()
        );
    }

    @GetMapping("/proveedores")
    public ResponseEntity<?> totalProveedores() {
        return ResponseEntity.ok(
            dashboardService.totalProveedores()
        );
    }

    @GetMapping("/combos")
    public ResponseEntity<?> totalCombos() {
        return ResponseEntity.ok(
            dashboardService.totalCombos()
        );
    }

    @GetMapping("/pedidos")
    public ResponseEntity<?> totalPedidos() {
        return ResponseEntity.ok(
            dashboardService.totalPedidos()
        );
    }
}
}
