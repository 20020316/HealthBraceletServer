package com.example.healthbraceletserver.Repository;

import com.example.healthbraceletserver.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<Client, Integer> {

    @Query("SELECT DISTINCT c.username FROM Client c")
    ArrayList<String> getUsernames();

    @Query("SELECT DISTINCT c.password FROM Client c")
    ArrayList<String> getPasswords();

    @Query("SELECT DISTINCT c from Client c WHERE c.username = :username")
    Optional<Client> findByUsername(String username);
}
