package com.example.fstpro.model;

import jakarta.persistence.*;

@Entity
@Table(name="INSTP_TNA_APP_USERS_OTP")
public class OtpVerify {
    
    @Id 
    @GeneratedValue(strategy=GenerationType.SEQUENCE,generator="otp_gen")
    @SequenceGenerator(name="otp_gen",sequenceName="OTP_GEN",allocationSize=1)
    @Column(name="OTP_ID")
    private Long otpId;

    @Column(name="CPF_NO")
    private long cpfNo;

    @Column(name="CURR_OTP")
    private String currentOtp;

    @Column(name="OTP_EXPIRY")
    private java.time.LocalDateTime otpExpiry;

    @Column(name="ATTEMPTS")
    private Long attempts;

    public OtpVerify(){}

    public Long getOtpId(){return otpId;}
    public void setOtpId(Long otpId){this.otpId=otpId;}

    public Long getCpfNo(){return cpfNo;}
    public void setCpfNo(Long cpfNo){this.cpfNo=cpfNo;}

    public String getCurrentOtp(){return currentOtp;}
    public void setCurrentOtp(String currentOtp){this.currentOtp=currentOtp;}

    public java.time.LocalDateTime getOtpExpiry(){return otpExpiry;}
    public void setOtpExpiry(java.time.LocalDateTime otpExpiry){this.otpExpiry=otpExpiry;}

    public Long getAttempts(){return attempts;}
    public void setAttempts(Long attempts){this.attempts=attempts;}

    
}
