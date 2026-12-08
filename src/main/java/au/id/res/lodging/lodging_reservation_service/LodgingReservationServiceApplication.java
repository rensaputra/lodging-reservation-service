package au.id.res.lodging.lodging_reservation_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication //Combines @Configuration + @EnableConfiguration + @ComponentScan
public class LodgingReservationServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(LodgingReservationServiceApplication.class, args);
	}

}
