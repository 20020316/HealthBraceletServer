package com.example.healthbraceletserver.Service;

import com.example.healthbraceletserver.Repository.PatientRepository;
import com.example.healthbraceletserver.Repository.UserRepository;
import com.example.healthbraceletserver.Security.Encrypt;
import com.example.healthbraceletserver.dto.CreatePatientInput;
import com.example.healthbraceletserver.dto.LoginClientInput;
import com.example.healthbraceletserver.dto.RegisterClientInput;
import com.example.healthbraceletserver.model.Client;
import com.example.healthbraceletserver.model.Patient;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClientService {
    private final UserRepository userRepository;
    private final PatientRepository patientRepository;
    private final PasswordEncoder passwordEncoder;

    public String loginUser(LoginClientInput input) {
        Client client = userRepository.findByUsername(input.username()).orElse(null);
        if(client == null){
            return "client not found";
        }
        if(!passwordEncoder.matches(input.password(), client.getPassword())){
            return "invalid credentials";
        }
        return "success";

    }

    public String registerUser(RegisterClientInput input) {
        if(userRepository.findByUsername(input.username()).isPresent()){
            return "username already taken";
        }
        Client client = Client.builder()
                .username(input.username())
                .password(passwordEncoder.encode(input.password()))
                .build();
        userRepository.save(client);
        return "success";
    }

    public boolean CheckUser(Client user){
        HashMap<String, String> registerCheck = new HashMap<>();
        ArrayList<String> passwd = userRepository.getPasswords();
        ArrayList<String> usernames = userRepository.getUsernames();
        for(int i = 0; i < passwd.size(); i++){
            registerCheck.put(passwd.get(i),usernames.get(i));
        }
        for(var check : registerCheck.entrySet()){
            if(check.getValue().equals(user.getUsername())){
                return false;
            }
        }
        return true;
    }

    public void saveUser(Client user) throws NoSuchAlgorithmException {
        String enc = Encrypt.encryptPass(user.getPassword());
        user.setPassword(enc);
        userRepository.save(user);
    }

    public boolean allowLogin(Client user) throws NoSuchAlgorithmException {
        HashMap<String, String> loginCheck = new HashMap<>();
        ArrayList<String> passwd = userRepository.getPasswords();
        ArrayList<String> usernames = userRepository.getUsernames();
        for(int i = 0; i < passwd.size(); i++){
            loginCheck.put(usernames.get(i),passwd.get(i));
        }
        for(var check : loginCheck.entrySet()){
            if(check.getKey().equals(user.getUsername())){
                if(check.getValue().equals(Encrypt.encryptPass(user.getPassword()))){
                    return true;
                }
            }
        }
        return false;
    }

    public void savePatient(CreatePatientInput input){
        Optional<Client> client = userRepository.findByUsername(input.username());
        if(client.isPresent()){
            Patient patient = Patient.builder()
                    .name(input.name())
                    .surname(input.surname())
                    .age(input.age())
                    .birthdate(input.birthdate())
                    .address(input.address())
                    .client(client.get()).build();
            patientRepository.save(patient);
        }
    }




}
