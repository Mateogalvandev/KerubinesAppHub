package com.kerubinesapp.mateogdev.repository;

import com.kerubinesapp.mateogdev.model.Gasto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GastoRepository extends JpaRepository<Gasto, Long> {
}
