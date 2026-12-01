package com.baozi.store.controller;
import com.baozi.store.model.Cliente;
import com.baozi.store.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/clientes")
public class ClienteController {
    @Autowired private ClienteRepository r;
    @PostMapping public Cliente criar(@RequestBody Cliente x) { return r.save(x); }
    @GetMapping public List<Cliente> listar() { return r.findAll(); }
    @GetMapping("/{id}") public ResponseEntity<Cliente> buscar(@PathVariable Long id) { return r.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> deletar(@PathVariable Long id) { if(!r.existsById(id)) return ResponseEntity.notFound().build(); r.deleteById(id); return ResponseEntity.noContent().build(); }
}
