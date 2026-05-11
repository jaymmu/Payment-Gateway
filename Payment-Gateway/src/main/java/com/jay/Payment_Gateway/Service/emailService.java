package com.jay.Payment_Gateway.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service

public class emailService {
 @Autowired
    private JavaMailSender javaMailSender;

 public void sendEmail(String toEmail,String Name,String Course,Double amount){
     SimpleMailMessage simpleMailMessage=new SimpleMailMessage();
     simpleMailMessage.setTo(toEmail);
     simpleMailMessage.setSubject("payment successful-"+Course);
     simpleMailMessage.setText("hi"+Name+"thank u\n\n"+
             "thank you for enrollment in -"+Course+"\n\n"+
             "this is a test email.");
     javaMailSender.send(simpleMailMessage);
 }

}
