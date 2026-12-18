package com.ferdi.produk.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ferdi.produk.entity.JenisProduk;

@Repository
public interface JenisRepository extends JpaRepository<JenisProduk, Integer> {
}
