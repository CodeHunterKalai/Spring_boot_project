package com.backend_project.backend_project.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class emailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendOtp(String to, String otp) {
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(to);
        msg.setSubject("Code Hunder Website Verification");
        msg.setText("Your verification code is: " + otp + "\nIt expires in 5 minutes. \nThank you for using Code Hunder!");

        System.out.println("==================================================");
        System.out.println("DEV MODE: Sending OTP to " + to + ": " + otp);
        System.out.println("==================================================");

        try {
            mailSender.send(msg);
        } catch (Exception e) {
            System.err.println("Failed to send email (likely due to missing credentials). ignoring for dev mode.");
            System.err.println("Error: " + e.getMessage());
        }
    }
}
