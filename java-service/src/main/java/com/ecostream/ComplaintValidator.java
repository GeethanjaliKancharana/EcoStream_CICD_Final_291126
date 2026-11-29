package com.ecostream;

public class ComplaintValidator {

    public static boolean isValid(String id, String description) {

        if (id == null || description == null) {
            return false;
        }

        return !id.trim().isEmpty()
                && !description.trim().isEmpty();
    }

    public static void main(String[] args) {

        boolean result = isValid(
                "EC001",
                "Waste collected near the road"
        );

        System.out.println("Complaint valid: " + result);
    }
}
