package com.example.gamify.otp;

import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.ZoneId;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OtpPropertiesTest {

    private static OtpProperties review(String phoneNumber, String code) {
        return new OtpProperties("", phoneNumber, code, 5, Duration.ofSeconds(30), Duration.ofMinutes(5), 5,
                ZoneId.of("Asia/Kolkata"));
    }

    @Test
    void onlyTheReviewNumberIsTheReviewAccount() {
        OtpProperties properties = review("+919000000001", "482913");
        assertTrue(properties.isReviewAccount("+919000000001"));
        assertFalse(properties.isReviewAccount("+919000000002"));
    }

    @Test
    void offWhenEitherSettingIsMissingOrTheCodeIsNotSixDigits() {
        assertFalse(review("", "482913").isReviewAccount(""));
        assertFalse(review(null, "482913").isReviewAccount("+919000000001"));
        assertFalse(review("+919000000001", "").isReviewAccount("+919000000001"));
        assertFalse(review("+919000000001", null).isReviewAccount("+919000000001"));
        assertFalse(review("+919000000001", "1234").isReviewAccount("+919000000001"));
        assertFalse(review("+919000000001", "abcdef").isReviewAccount("+919000000001"));
    }

    @Test
    void surroundingSpacesInTheSettingsAreIgnored() {
        assertTrue(review(" +919000000001 ", " 482913 ").isReviewAccount("+919000000001"));
    }
}
