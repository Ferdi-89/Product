package com.ferdi.produk.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ferdi.produk.entity.JenisProduk;
import com.ferdi.produk.service.JenisService;

@RestController
@RequestMapping("/api/jenis")
public class JenisController {
    private final JenisService jenisService;

    public JenisController(JenisService jenisService) {
        this.jenisService = jenisService;
    }

    @GetMapping
    public ResponseEntity<List<JenisProduk>> getAllJenis() {
        return ResponseEntity.ok(jenisService.getAllJenis());
    }

    @GetMapping("/{id}")
    public ResponseEntity<JenisProduk> getJenisById(@PathVariable int id) {
        return jenisService.getJenisById(id)
            .map(ResponseEntity::ok)
            .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<JenisProduk> createJenis(@RequestBody JenisProduk jenisProduk) {
        return ResponseEntity.ok(jenisService.createJenis(jenisProduk));
    }

    @PutMapping("/{id}")
    public ResponseEntity<JenisProduk> updateJenis(
        @PathVariable int id,
        @RequestBody JenisProduk jenisProduk
    ) {
        return jenisService.updateJenis(id, jenisProduk)
            .map(ResponseEntity::ok)
            .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJenis(@PathVariable int id) {
        if (!jenisService.deleteJenis(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
