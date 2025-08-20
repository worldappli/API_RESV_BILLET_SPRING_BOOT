package com.worldappli.reservation_billet.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.worldappli.reservation_billet.model.Transport;

public interface TransportRepository extends JpaRepository<Transport, Long>{

}
