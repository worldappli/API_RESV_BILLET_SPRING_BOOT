package com.worldappli.reservation_billet;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ReservationBilletApplication {

	public static void main(String[] args) {
		SpringApplication.run(ReservationBilletApplication.class, args);
	}

}
