package com.ferdi.produk.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.ferdi.produk.entity.JenisProduk;
import com.ferdi.produk.repository.JenisRepository;

@Service
public class JenisService {
    private final JenisRepository jenisRepository;

    public JenisService(JenisRepository jenisRepository) {
        this.jenisRepository = jenisRepository;
    }

    public List<JenisProduk> getAllJenis() {
        return jenisRepository.findAll();
    }

    public Optional<JenisProduk> getJenisById(int id) {
        return jenisRepository.findById(id);
    }

    public JenisProduk createJenis(JenisProduk jenisProduk) {
        return jenisRepository.save(jenisProduk);
    }

    public Optional<JenisProduk> updateJenis(int id, JenisProduk jenisProduk) {
        if (!jenisRepository.existsById(id)) {
            return Optional.empty();
        }
        jenisProduk.setId(id);
        return Optional.of(jenisRepository.save(jenisProduk));
    }

    public boolean deleteJenis(int id) {
        if (!jenisRepository.existsById(id)) {
            return false;
        }
        jenisRepository.deleteById(id);
        return true;
    }
}
