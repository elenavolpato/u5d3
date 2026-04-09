package raposinha.u5d1;
import entities.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.util.AssertionErrors.assertEquals;

@SpringBootTest
class U5d1ApplicationTests {
	@Value("${cover.charge}")
	private double coverChargeFromProps;
	private final ApplicationContext ctx;

	public U5d1ApplicationTests(ApplicationContext ctx){this.ctx = ctx;};
	@Test
	void totalPriceSum() {
		System.out.println("Total price test: ");
		Table table = new Table(1, 4, TableStatus.FREE);
		Order order = new Order(102, table, 2, coverChargeFromProps);

		order.getOrderItems().addAll(List.of(
				ctx.getBean("margheritaPizza", Pizza.class),
				ctx.getBean("wine", Drink.class)
		));

		double result = order.getTotalPrice();
		System.out.println(result);
		assertEquals("Total price should be pizza + cover ", 16.48, result);
		
		//assertEquals("Order didn't cost 52", 52, result);
	}

	@Test
	void testSeatingBoundaries() {
		Table table = new Table(1, 4, TableStatus.FREE);

		assertDoesNotThrow(() -> new Order(103, table, 2, coverChargeFromProps),
				"Seating 2 people at a 4-person table should be fine.");

		// expects an error. so if it passes, it means it is correct.
		assertThrows(IllegalArgumentException.class, () -> {
			new Order(101, table, 5, coverChargeFromProps);
		}, "Seating 5 people at a 4-person table must throw an exception.");
	}

	@Test
	void testCoverChargePropertyIsLoaded() {
		assertTrue(coverChargeFromProps > 0, "Cover charge should be loaded from properties file");
		assertEquals("",2.0, coverChargeFromProps);
	}

}
