package com.altocas.aulas;

import com.altocas.aulas.entities.Order;
import com.altocas.aulas.service.OrderService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AulasApplication implements CommandLineRunner {

	private OrderService orderService;

	public AulasApplication(OrderService orderService) {
		this.orderService = orderService;
	}

	public static void main(String[] args) {

		SpringApplication.run(AulasApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Order order =new Order(2282,800,10);
		System.out.println("pedido codigo "+ order.getCode()+
				" valor total R$ "+
				orderService.total(order));
	}
}
