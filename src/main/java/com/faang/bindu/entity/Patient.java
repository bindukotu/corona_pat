package com.faang.bindu.entity;


import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.lang.NonNull;

import java.util.UUID;

public class Patient {
    private final   UUID id;
    @NonNull
    private final String name;
     private  final Character gender;
     @NonNull
     private final PatientStatus patientStatus;

    public Patient(@JsonProperty("caseid") UUID id,
                   @JsonProperty("name") @NonNull String name,
                   @JsonProperty("gender") Character gender,
                   @JsonProperty("patientStatus") @NonNull PatientStatus patientStatus) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.patientStatus = patientStatus;
    }

    public UUID getId() {
        return id;
    }

    @NonNull
    public String getName() {
        return name;
    }

    public Character getGender() {
        return gender;
    }

    @NonNull
    public PatientStatus getPatientStatus() {
        return patientStatus;
    }
}
