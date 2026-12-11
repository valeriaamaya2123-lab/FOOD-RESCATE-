package com.sena.controllabs.controller;

public class RestauranteController {
    
package com.foodrescate.controller;

import com.foodrescate.service.RestauranteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/restaurantes")
@CrossOrigin(origins = "*")
public class RestauranteController {

    @Autowired
    private RestauranteService restauranteService;

    @PostMapping
    public ResponseEntity<?> registrarRestaurante(
            @RequestBody Object datos) {
        return ResponseEntity.ok(
            restauranteService.registrarRestaurante(datos)
        );
    }

    @GetMapping
    public ResponseEntity<?> listarRestaurantes() {
        return ResponseEntity.ok(
            restauranteService.listarRestaurantes()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarRestaurante(@PathVariable Long id) {
        return ResponseEntity.ok(
            restauranteService.buscarRestaurante(id)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarRestaurante(
            @PathVariable Long id,
            @RequestBody Object datos) {
        return ResponseEntity.ok(
            restauranteService.actualizarRestaurante(id, datos)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarRestaurante(@PathVariable Long id) {
        restauranteService.eliminarRestaurante(id);
        return ResponseEntity.ok("Restaurante eliminado correctamente");
    }
}
}
