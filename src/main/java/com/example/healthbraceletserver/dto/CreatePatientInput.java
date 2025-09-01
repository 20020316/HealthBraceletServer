package com.example.healthbraceletserver.dto;

public record CreatePatientInput(String name, String surname, String username, int age, String address, String birthdate) {
}