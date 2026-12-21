package com.lunisoft.javastarter.module.auth.service;

import com.lunisoft.javastarter.module.auth.AuthConstants;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;

/**
 * Generates the one-time numeric code an account signs in with. Every code, whether it follows a
 * sign-in or a registration, comes from here so they all share the same length.
 */
@Component
public class LoginCodeGenerator {

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    /** Exclusive upper bound of the drawn number: 1 000 000 for a 6-digit code. */
    private static final int UPPER_BOUND = (int) Math.pow(10, AuthConstants.LOGIN_CODE_LENGTH);

    /** Pads the drawn number with leading zeros, e.g. 42 becomes "000042". */
    private static final String CODE_FORMAT = "%%0%dd".formatted(AuthConstants.LOGIN_CODE_LENGTH);

    public String generate() {
        return CODE_FORMAT.formatted(SECURE_RANDOM.nextInt(UPPER_BOUND));
    }
}
