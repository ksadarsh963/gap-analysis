package com.example.fstpro.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.example.fstpro.model.OtpVerify;
import com.example.fstpro.model.UserCredentials;
import com.example.fstpro.repository.OtpRepository;
import com.example.fstpro.repository.UserRepository;
import com.example.fstpro.services.CustomUserDetail;

import jakarta.servlet.http.HttpSession;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Controller
public class MainController {
    
    @Autowired 
    private OtpRepository otpRepo;

    @Autowired 
    private UserRepository userRepository;

    @GetMapping("/")
    public String userDash(){
        return "redirect:/Login_page.xhtml";
    }

    @GetMapping("/otp-verification")
    public String otpPage(HttpSession session){
        if(session.getAttribute("pending_cpfNo")==null){
            return "redirect:/";
        }
        return "redirect:/otp_page.xhtml";
    }

    @PostMapping("/otp-verify")
    public String otpVerify(HttpSession session,@RequestParam("otp") String enteredOtp){
        Long cpfNo = (Long) session.getAttribute("pending_cpfNo");
        if(cpfNo==null){
            return "redirect:/";
        }
        else {
            UserCredentials user = userRepository.findById(cpfNo).orElse(null);
            Optional<OtpVerify> users = otpRepo.findByCpfNo(cpfNo);
            OtpVerify otpRecord = users.get();
            if(otpRecord.getCurrentOtp().equals(enteredOtp) && LocalDateTime.now().isBefore(otpRecord.getOtpExpiry())){
                CustomUserDetail userDetail = new CustomUserDetail(user);
                UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(userDetail, null, userDetail.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(auth);
                session.removeAttribute("pending_cpfNo");
                otpRecord.setCurrentOtp(null);
                return "redirect:/dashboard";
            }
            return "redirect:/otp-verification?error=true";
        }

    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication) throws Exception{
        String role = authentication.getAuthorities().iterator().next().getAuthority();
            if(role.equals("ADMIN") || role.equals("ROLE_ADMIN")){
                return "redirect:/admin_dashboard.xhtml";
            }
            else if(role.equals("RO") || role.equals("ROLE_RO") || role.equals("UH") || role.equals("ROLE_UH") || role.equals("HOHR") || role.equals("ROLE_HOHR")){
                return "redirect:/universal_dashboard.xhtml";
            }
            else if(role.equals("EMP") || role.equals("ROLE_EMP")){
                return "redirect:/employee_details.xhtml";
            }
            else{
                throw new Exception("Invalid User Role:"+ role);
    }
}

@GetMapping("/gap-analysis")
    public String gapAnalysis(Authentication authentication) throws Exception{
        String role = authentication.getAuthorities().iterator().next().getAuthority();
        if(role.equals("ADMIN") || role.equals("ROLE_ADMIN")){
            return "redirect:/universal_dashboard.xhtml";
        }
        else{
            return "redirect:/";
        }
    }
}

