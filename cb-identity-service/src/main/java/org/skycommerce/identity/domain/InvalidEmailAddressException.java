package org.skycommerce.identity.domain;

public final class InvalidEmailAddressException extends RuntimeException {

    public InvalidEmailAddressException(String ex) {
        super("Invalid email address: " + ex);
    }
}