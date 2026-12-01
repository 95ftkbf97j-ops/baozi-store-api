package com.baozi.store.controller;
import com.baozi.store.model.Pedido;
import com.baozi.store.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    @Autowired private PedidoRepository r;
    @PostMapping public Pedido criar(@RequestBody Pedido x) { return r.save(x); }
    @GetMapping public List<Pedido> listar() { return r.findAll(); }
    @GetMapping("/{id}") public ResponseEntity<Pedido> buscar(@PathVariable Long id) { return r.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> deletar(@PathVariable Long id) { if(!r.existsById(id)) return ResponseEntity.notFound().build(); r.deleteById(id); return ResponseEntity.noContent().build(); }
}
