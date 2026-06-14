package com.aiAppBuilder.account_service.account_service.service;

import com.aiAppBuilder.account_service.account_service.dto.subscription.CheckoutRequest;
import com.aiAppBuilder.account_service.account_service.dto.subscription.CheckoutResponse;
import com.aiAppBuilder.account_service.account_service.dto.subscription.PortalResponse;
import com.stripe.model.StripeObject;

import java.util.Map;

public interface PaymentProcessor {

    CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request);

    PortalResponse openCustomerPortal();

    void handleWebhookEvent(String type, StripeObject stripeObject, Map<String, String> metadata);
}
