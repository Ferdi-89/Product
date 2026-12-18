package com.ferdi.produk.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.ferdi.produk.entity.Produk;

@Repository
public interface ProdukRepository extends JpaRepository<Produk, Integer> {
	@Query("SELECT p FROM Produk p")
	List<Produk> findAllProduk();

	List<Produk> findByJenisIgnoreCaseContaining(String jenis);
}
