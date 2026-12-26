package com.example.fstpro.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="APP_USERS")
public class UserCredentials {

    @Id 
    @Column(name="CPF_NO")
    private Long cpfNo;

    @Column(name="PASS_WORD",nullable=false)
    private String password;

    @Column(name="EMP_ROLE",nullable=false)
    private String role;

    @Column(name="USERNAME")
    private String username;
    

    @Column(name="MOB_NUM",nullable=false)
    private String mobileNumber;

    public UserCredentials(){}

    public UserCredentials(Long id,String password,String role){
        this.cpfNo=id;
        this.password=password;
        this.role=role;
    }

    public Long getCpfNo(){return cpfNo;}
    public void setCpfNo(Long cpfNo){this.cpfNo=cpfNo;}

    public String getPassword(){return password;}
    public void setPassword(String password){this.password=password;}

    public String getRole(){return role;}
    public void setRole(String role){this.role=role;}
    
    public String getUsername(){return username;}
    public void setUsername(String username){this.username=username;}

    public String getMobileNumber(){return mobileNumber;}
    public void setMobileNumber(String mobileNumber){this.mobileNumber=mobileNumber;}
}
