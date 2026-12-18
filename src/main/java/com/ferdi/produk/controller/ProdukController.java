package com.ferdi.produk.controller;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ferdi.produk.entity.Produk;
import com.ferdi.produk.service.ProdukService;

@RestController
@RequestMapping("/api/produk")
public class ProdukController {
    private static final Logger log = LoggerFactory.getLogger(ProdukController.class);
    private final ProdukService produkService;

    public ProdukController(ProdukService produkService) {
        this.produkService = produkService;
    }

    @GetMapping
    public ResponseEntity<List<Produk>> getAllProduk() {
        List<Produk> produkList = produkService.getAllProduk();
        log.info("GET /api/produk returned count={}", produkList.size());
        return ResponseEntity.ok(produkList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produk> getProdukById(@PathVariable int id) {
        return produkService.getProdukById(id)
            .map(produk -> {
                log.info("GET /api/produk/{} found nama={}", id, produk.getNama());
                return ResponseEntity.ok(produk);
            })
            .orElseGet(() -> {
                log.warn("GET /api/produk/{} not found", id);
                return ResponseEntity.notFound().build();
            });
    }

    @PostMapping
    public ResponseEntity<Produk> createProduk(@RequestBody Produk produk) {
        Produk created = produkService.createProduk(produk);
        log.info("POST /api/produk created id={} nama={}", created.getId(), created.getNama());
        return ResponseEntity.ok(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produk> updateProduk(
        @PathVariable int id,
        @RequestBody Produk produk
    ) {
        return produkService.updateProduk(id, produk)
            .map(updated -> {
                log.info("PUT /api/produk/{} updated nama={}", id, updated.getNama());
                return ResponseEntity.ok(updated);
            })
            .orElseGet(() -> {
                log.warn("PUT /api/produk/{} not found", id);
                return ResponseEntity.notFound().build();
            });
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduk(@PathVariable int id) {
        if (!produkService.deleteProduk(id)) {
            log.warn("DELETE /api/produk/{} not found", id);
            return ResponseEntity.notFound().build();
        }
        log.info("DELETE /api/produk/{} deleted", id);
        return ResponseEntity.noContent().build();
    }
}
