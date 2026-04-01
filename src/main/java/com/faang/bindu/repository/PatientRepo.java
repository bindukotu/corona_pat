package com.faang.bindu.repository;

import com.faang.bindu.entity.Patient;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public interface PatientRepo {
    int addPatient(UUID id, Patient patient);
    default int addPatient(Patient patient){
        UUID id=UUID.randomUUID();
        return addPatient(id,patient);
    }
    List<Patient> getAllPatients();
    Optional<Patient> getPaitentById(UUID id);
    List<Patient> getAllNagitiveStatusPatients();
    List<Patient> getAllPositiveStatusPatients();
    int removePatientById(UUID id);
  //  int removeAllNegativeStatusPatients();
    int updatePatientDetailById(UUID id, Patient newDetail);

}
