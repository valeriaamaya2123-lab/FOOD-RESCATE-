package com.sena.controllabs.controller;

public class ComboController {
    
package com.foodrescate.controller;

import com.foodrescate.service.ComboService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/combos")
@CrossOrigin(origins = "*")
public class ComboController {

    @Autowired
    private ComboService comboService;

    @PostMapping
    public ResponseEntity<?> crearCombo(
            @RequestBody Object datos) {
        return ResponseEntity.ok(comboService.crearCombo(datos));
    }

    @GetMapping
    public ResponseEntity<?> listarCombos() {
        return ResponseEntity.ok(comboService.listarCombos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarCombo(@PathVariable Long id) {
        return ResponseEntity.ok(comboService.buscarCombo(id));
    }

    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<?> buscarPorCategoria(
            @PathVariable String categoria) {
        return ResponseEntity.ok(
            comboService.buscarPorCategoria(categoria)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarCombo(
            @PathVariable Long id,
            @RequestBody Object datos) {
        return ResponseEntity.ok(
            comboService.actualizarCombo(id, datos)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarCombo(@PathVariable Long id) {
        comboService.eliminarCombo(id);
        return ResponseEntity.ok("Combo eliminado correctamente");
    }
}
}
