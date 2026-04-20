package pe.edu.upeu.ms_ubigeo.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.upeu.ms_ubigeo.dto.DepartamentoRequestDTO;
import pe.edu.upeu.ms_ubigeo.dto.DepartamentoResponseDTO;
import pe.edu.upeu.ms_ubigeo.service.DepartamentoService;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/ubigeo/departamentos")
@RequiredArgsConstructor
public class DepartamentoController {
    private final DepartamentoService departamentoService;

    @GetMapping
    public ResponseEntity<List<DepartamentoResponseDTO>> listar() {
        return ResponseEntity.ok(departamentoService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartamentoResponseDTO> buscarPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(departamentoService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<DepartamentoResponseDTO> guardar(@RequestBody DepartamentoRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(departamentoService.guardar(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DepartamentoResponseDTO> actualizar(@PathVariable Integer id, @RequestBody DepartamentoRequestDTO dto) {
        return ResponseEntity.ok(departamentoService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        departamentoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}