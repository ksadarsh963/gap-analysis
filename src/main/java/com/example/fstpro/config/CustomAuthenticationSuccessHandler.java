package com.example.fstpro.config;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.example.fstpro.model.OtpVerify;
import com.example.fstpro.repository.OtpRepository;
import com.example.fstpro.services.CustomUserDetail;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Component 
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    @Autowired 
    private OtpRepository otpRepo;
    
    @Override 
    public void onAuthenticationSuccess(HttpServletRequest request,HttpServletResponse response,Authentication authentication) throws IOException{
        CustomUserDetail userDetail = (CustomUserDetail) authentication.getPrincipal();
        Long cpfNo = userDetail.getCpfNo();

        String otp = String.format("%06d",new Random().nextInt(999999));

        Optional<OtpVerify> users = otpRepo.findByCpfNo(cpfNo);
        if(users.isPresent()){
            OtpVerify user = users.get();
            if(user!=null){
            user.setCurrentOtp(otp);
            user.setOtpExpiry(LocalDateTime.now().plusMinutes(5));
            user.setAttempts(0L);
            otpRepo.save(user);
            
        }
        }else{
        OtpVerify user = users.orElse(new OtpVerify());
            user.setCpfNo(cpfNo);
            user.setCurrentOtp(otp);
            user.setOtpExpiry(LocalDateTime.now().plusMinutes(5));
            user.setAttempts(0L );
            otpRepo.save(user);
        }
        System.out.println("otp: " +otp+ " send to "+cpfNo);
        
        HttpSession session = request.getSession();
        session.setAttribute("pending_cpfNo",cpfNo);

        SecurityContextHolder.clearContext();

        response.sendRedirect("/otp-verification");
       
    }
    
}
