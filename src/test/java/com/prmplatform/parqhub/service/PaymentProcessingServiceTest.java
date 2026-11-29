package com.prmplatform.parqhub.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PaymentProcessingServiceTest {

    private final PaymentProcessingService service =
            new PaymentProcessingService();

    @Test
    void shouldAcceptCardPaymentMethod() {
        assertTrue(service.isValidPaymentMethod("card"));
    }

    @Test
    void shouldAcceptCashPaymentMethod() {
        assertTrue(service.isValidPaymentMethod("cash"));
    }

    @Test
    void shouldAcceptArrivalPaymentMethod() {
        assertTrue(service.isValidPaymentMethod("arrival"));
    }

    @Test
    void shouldRejectInvalidPaymentMethod() {
        assertFalse(service.isValidPaymentMethod("pix"));
    }

    @Test
    void shouldRejectNullPaymentMethod() {
        assertThrows(
                NullPointerException.class,
                () -> service.isValidPaymentMethod(null)
        );
    }

    @Test
    void shouldReturnThreeAvailableMethods() {
        assertEquals(
                3,
                service.getAvailablePaymentMethods().length
        );
    }
}
