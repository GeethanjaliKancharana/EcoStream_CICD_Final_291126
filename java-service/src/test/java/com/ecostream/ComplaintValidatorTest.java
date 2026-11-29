package com.ecostream;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ComplaintValidatorTest {

    @Test
    void validComplaint() {
        assertTrue(
                ComplaintValidator.isValid(
                        "EC001",
                        "Waste near the road"
                )
        );
    }

    @Test
    void emptyComplaint() {
        assertFalse(
                ComplaintValidator.isValid(
                        "",
                        "Waste near the road"
                )
        );
    }

    @Test
    void missingDescription() {
        assertFalse(
                ComplaintValidator.isValid(
                        "EC001",
                        ""
                )
        );
    }
}
