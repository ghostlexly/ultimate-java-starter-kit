package com.lunisoft.javastarter.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Turns on the {@code @Scheduled} methods everywhere but in the integration tests: there, a
 * scheduler firing in the background would change the database behind the test's back. Tests call
 * {@code execute()} on the scheduler bean themselves.
 */
@Configuration
@EnableScheduling
@Profile("!test")
public class SchedulingConfig {}
