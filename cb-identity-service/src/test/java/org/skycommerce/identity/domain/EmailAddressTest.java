package org.skycommerce.identity.domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class EmailAddressTest {

    @Test
    void shouldNormalizeEmailAddress(){
       EmailAddress emailAddress = EmailAddress.of("   salman.xyz@gmail.com   ");
       assertThat(emailAddress.value()).isEqualTo("salman.xyz@gmail.com");
    }

    @Test
    void shouldPreserveAlreadyNormalizedEmailAddress() {
        EmailAddress emailAddress =
                EmailAddress.of("salman@example.com");

        assertThat(emailAddress.value())
                .isEqualTo("salman@example.com");
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {
            "",
            " ",
            "salman",
            "salman@",
            "@example.com",
            "salman@example",
            "sal man@example.com",
            "salman @example.com"
    })
    void shouldRejectInvalidEmailAddress(String invalidEmail) {
        assertThatThrownBy(() -> EmailAddress.of(invalidEmail))
                .isInstanceOf(InvalidEmailAddressException.class)
                .hasMessageContaining("Invalid email address");
    }

}