package com.worldappli.reservation_billet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.worldappli.reservation_billet.model.Billet;

public interface BilletRepository extends JpaRepository<Billet, Long>{

}
