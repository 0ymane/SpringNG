package com.davi.shop.config;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.davi.shop.exceptions.ShopAPIException;
import com.stripe.Stripe;

class StripeConfigTest {

    @Test
    void acceptsSandboxKey() {
	StripeConfig config = assertDoesNotThrow(
		() -> new StripeConfig("sk_test_sandboxExampleKey"));
	assertTrue(config.isConfigured());
	assertDoesNotThrow(config::requireSandboxConfigured);
	assertEqualsSandboxKey("sk_test_sandboxExampleKey");
    }

    @Test
    void rejectsLiveKey() {
	assertThrows(IllegalStateException.class,
		() -> new StripeConfig("sk_live_productionExampleKey"));
    }

    @Test
    void allowsMissingKeyButBlocksPaymentIntent() {
	StripeConfig config = new StripeConfig("");
	assertFalse(config.isConfigured());
	assertThrows(ShopAPIException.class, config::requireSandboxConfigured);
    }

    private void assertEqualsSandboxKey(String expected) {
	org.junit.jupiter.api.Assertions.assertEquals(expected, Stripe.apiKey);
    }
}
