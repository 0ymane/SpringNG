package com.davi.shop.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;

import com.davi.shop.exceptions.ShopAPIException;
import com.stripe.Stripe;

@Configuration
public class StripeConfig {

    public static final String SANDBOX_KEY_PREFIX = "sk_test_";

    private final String secretKey;

    public StripeConfig(@Value("${stripe.key.secret:}") String secretKey) {
	this.secretKey = secretKey == null ? "" : secretKey.trim();
	if (this.secretKey.isEmpty()) {
	    return;
	}
	if (!this.secretKey.startsWith(SANDBOX_KEY_PREFIX)) {
	    throw new IllegalStateException(
		    "Stripe live keys are not allowed. Set STRIPE_SECRET_KEY to a sandbox key starting with sk_test_.");
	}
	Stripe.apiKey = this.secretKey;
    }

    public boolean isConfigured() {
	return !secretKey.isEmpty();
    }

    public void requireSandboxConfigured() {
	if (!isConfigured()) {
	    throw new ShopAPIException(HttpStatus.SERVICE_UNAVAILABLE,
		    "Stripe sandbox payment is not configured. Set STRIPE_SECRET_KEY to an sk_test_ key.");
	}
    }
}
