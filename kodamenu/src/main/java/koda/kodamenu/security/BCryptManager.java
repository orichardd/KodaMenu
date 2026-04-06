package koda.kodamenu.security;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public interface BCryptManager {

    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    static String EncryptPassword(String password){
        return encoder.encode(password);
    }

    static Boolean VerifyPassword(String loginPassword, String encyptedPassword){
        return encoder.matches(loginPassword, encyptedPassword);
    }

}
