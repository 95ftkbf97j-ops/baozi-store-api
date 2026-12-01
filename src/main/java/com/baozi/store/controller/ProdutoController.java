package com.baozi.store.controller;
import com.baozi.store.model.Produto;
import com.baozi.store.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    @Autowired private ProdutoRepository r;
    @PostMapping public Produto criar(@RequestBody Produto x) { return r.save(x); }
    @GetMapping public List<Produto> listar() { return r.findAll(); }
    @GetMapping("/{id}") public ResponseEntity<Produto> buscar(@PathVariable Long id) { return r.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> deletar(@PathVariable Long id) { if(!r.existsById(id)) return ResponseEntity.notFound().build(); r.deleteById(id); return ResponseEntity.noContent().build(); }
}
