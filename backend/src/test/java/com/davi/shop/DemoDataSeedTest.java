package com.davi.shop;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootTest
class DemoDataSeedTest {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Test
	void seededDemoDataIsCompleteAndAllProductImagesExist() {
		assertThat(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM product_categories", Integer.class)).isEqualTo(4);
		assertThat(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM products", Integer.class)).isEqualTo(100);
		assertThat(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM users", Integer.class)).isEqualTo(2);
		assertThat(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM addresses", Integer.class)).isEqualTo(6);
		assertThat(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM orders", Integer.class)).isEqualTo(8);
		assertThat(jdbcTemplate.queryForObject("SELECT COUNT(*) FROM order_items", Integer.class)).isEqualTo(18);

		Path imageRoot = Path.of("../frontend/src/assets/images/products");
		List<String> imageUrls = jdbcTemplate.queryForList("SELECT image_url FROM products", String.class);
		assertThat(imageUrls).hasSize(100).doesNotHaveDuplicates();
		for (String imageUrl : imageUrls) {
			assertThat(Files.isRegularFile(imageRoot.resolve(imageUrl.substring("assets/images/products/".length()))))
				.as("Missing product image: %s", imageUrl)
				.isTrue();
		}

		List<Map<String, Object>> orders = jdbcTemplate.queryForList(
			"SELECT id, total_quantity, total_price FROM orders");
		for (Map<String, Object> order : orders) {
			Number orderId = (Number) order.get("id");
			Map<String, Object> totals = jdbcTemplate.queryForMap(
				"SELECT COALESCE(SUM(quantity), 0) AS quantity, COALESCE(SUM(quantity * unit_price), 0) AS price "
					+ "FROM order_items WHERE order_id = ?", orderId.longValue());
			assertThat(((Number) order.get("total_quantity")).intValue())
				.isEqualTo(((Number) totals.get("quantity")).intValue());
			assertThat((BigDecimal) order.get("total_price"))
				.isEqualByComparingTo((BigDecimal) totals.get("price"));
		}

		List<String> orderItemImages = jdbcTemplate.queryForList("SELECT image_url FROM order_items", String.class);
		for (String imageUrl : orderItemImages) {
			assertThat(Files.isRegularFile(imageRoot.resolve(imageUrl.substring("assets/images/products/".length()))))
				.as("Missing order item image: %s", imageUrl)
				.isTrue();
		}
	}

}
