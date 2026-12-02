package com.fcrapid.auth.service;
import com.fcrapid.auth.dto.AuthResponse;
import com.fcrapid.auth.model.User;
import com.fcrapid.auth.repository.AuthRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class AuthService {
    private AuthRepository repository;
    private BCryptPasswordEncoder encoder;
    public AuthService(AuthRepository repository, BCryptPasswordEncoder encoder){
        this.repository = repository;
        this.encoder = encoder;
    }
    public User registerUser(String email, String passsword, String username, String imageURL){
        if(repository.findByEmail(email) != null){
            return null;
        }
        String hiddenPassword = encoder.encode(passsword);
        User user = new User(email, username, hiddenPassword, imageURL);
        repository.save(user);
        return user;
    }
    public User login(String email, String password){
        User user = repository.findByEmail(email);
        if(user == null){
            return null;
        }
        if(!encoder.matches(password, user.getPassword())){
            return null;
        }
        return user;
    }
    public void deleteUser(String email){
        repository.deleteByEmail(email);
    }

    public User updateUser(String currentEmail, String newUsername, String newEmail, String imageURL){
        User user = repository.findByEmail(currentEmail);
        user.setEmail(newEmail);
        user.setUsername(newUsername);
        user.setImageURL(imageURL);
        repository.save(user);
        return user;
    }
}
