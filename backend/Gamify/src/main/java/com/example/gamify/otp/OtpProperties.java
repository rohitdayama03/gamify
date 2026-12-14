package com.example.gamify.otp;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;
import java.time.ZoneId;

/**
 * Sign-in codes (app.otp.*).
 *
 * @param fixedCode   when set and MSG91 isn't, every code is this value and nothing is sent; for local
 *                    testing only (OTP_FIXED_CODE). Ignored once app.msg91.* is set
 * @param reviewPhoneNumber the Play review account's number, which always takes [reviewCode] with nothing sent
 *                    and no daily limit, even with MSG91 on (REVIEW_PHONE_NUMBER). Blank turns it off
 * @param reviewCode  that account's code (REVIEW_OTP_CODE)
 * @param dailyLimit  most codes one phone number can request per day (MSG91's resends of a code aren't counted)
 * @param minInterval shortest wait between two code requests for the same number
 * @param validity    how long a code works after it is sent
 * @param maxAttempts wrong guesses allowed before a code stops working
 * @param zone        time zone whose midnight resets the daily limit
 */
@ConfigurationProperties(prefix = "app.otp")
public record OtpProperties(String fixedCode, String reviewPhoneNumber, String reviewCode, int dailyLimit, Duration minInterval, Duration validity, int maxAttempts, ZoneId zone) {

    /** Whether [phoneNumber] is the Play review account. Off unless both the number and a 6-digit code are set. */
    public boolean isReviewAccount(String phoneNumber) {
        return reviewPhoneNumber != null && !reviewPhoneNumber.isBlank()
                && reviewCode != null && reviewCode.trim().matches("\\d{6}")
                && reviewPhoneNumber.trim().equals(phoneNumber);
    }

    public boolean usesFixedCode() {
        return fixedCode != null && !fixedCode.isBlank();
    }
}
