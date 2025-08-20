package com.worldappli.reservation_billet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.worldappli.reservation_billet.model.Gare;

public interface GareRepository extends JpaRepository<Gare, Long> {

}
