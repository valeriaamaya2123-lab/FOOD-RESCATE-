package com.sena.controllabs.controller;

public class ProvedorController {
    
package com.foodrescate.controller;

import com.foodrescate.service.ProveedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/proveedores")
@CrossOrigin(origins = "*")
public class ProveedorController {

    @Autowired
    private ProveedorService proveedorService;

    @PostMapping
    public ResponseEntity<?> registrarProveedor(
            @RequestBody Object datos) {
        return ResponseEntity.ok(
            proveedorService.registrarProveedor(datos)
        );
    }

    @GetMapping
    public ResponseEntity<?> listarProveedores() {
        return ResponseEntity.ok(
            proveedorService.listarProveedores()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarProveedor(@PathVariable Long id) {
        return ResponseEntity.ok(
            proveedorService.buscarProveedor(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarProveedor(
            @PathVariable Long id,
            @RequestBody Object datos) {
        return ResponseEntity.ok(
            proveedorService.actualizarProveedor(id, datos)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarProveedor(@PathVariable Long id) {
        proveedorService.eliminarProveedor(id);
        return ResponseEntity.ok("Proveedor eliminado correctamente");
    }
}
}
