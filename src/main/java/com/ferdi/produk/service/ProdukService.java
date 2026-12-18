package com.ferdi.produk.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.ferdi.produk.entity.Produk;
import com.ferdi.produk.repository.ProdukRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ProdukService {
    private final ProdukRepository produkRepository;

    public ProdukService(ProdukRepository produkRepository) {
        this.produkRepository = produkRepository;
    }

    public List<Produk> getAllProduk() {
        log.info("Mengambil semua produk");
        return produkRepository.findAllProduk();
    }

    public Optional<Produk> getProdukById(int id) {
        log.info("Mengambil produk dengan id: {}", id);
        return produkRepository.findById(id);
    }

    public Produk createProduk(Produk produk) {
        log.info("Membuat produk: {}", produk);
        return produkRepository.save(produk);
    }

    public Optional<Produk> updateProduk(int id, Produk produk) {
        log.info("Memperbarui produk dengan id: {}", id);
        if (!produkRepository.existsById(id)) {
            log.info("Produk dengan id {} tidak ditemukan", id);
            return Optional.empty();
        }
        produk.setId(id);
        return Optional.of(produkRepository.save(produk));
    }

    public boolean deleteProduk(int id) {
        log.info("Menghapus produk dengan id: {}", id);
        if (!produkRepository.existsById(id)) {
            log.info("Produk dengan id {} tidak ditemukan", id);
            return false;
        }
        produkRepository.deleteById(id);
        return true;
    }
}
