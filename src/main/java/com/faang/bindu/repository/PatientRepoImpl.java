package com.faang.bindu.repository;

import com.faang.bindu.entity.Patient;
import com.faang.bindu.entity.PatientStatus;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository("coronaPatientDao")
public class PatientRepoImpl implements PatientRepo{

private  static List<Patient> coronaPatient =new ArrayList<>();

    @Override
    public int addPatient(UUID id, Patient patient) {
        coronaPatient.add(new Patient(id,patient.getName(),patient.getGender(), PatientStatus.SUSPECT));
        return 1;
    }

    @Override
    public List<Patient> getAllPatients() {
        return coronaPatient;
    }

    @Override
    public Optional<Patient> getPaitentById(UUID id) {
        return coronaPatient.stream()
                .filter(patient -> patient.getClass().equals(id))
                .findFirst();
    }

    @Override
    public List<Patient> getAllNagitiveStatusPatients() {
        return coronaPatient.stream()
                .filter(patient -> patient.getPatientStatus().equals(PatientStatus.NEGATIVE))
                .collect(Collectors.toList());
    }

    @Override
    public List<Patient> getAllPositiveStatusPatients() {
        return coronaPatient.stream()
                .filter(patient -> patient.getPatientStatus().equals(PatientStatus.POSITIVE))
                .collect(Collectors .toList());
    }

    @Override
    public int removePatientById(UUID id) {
        Optional<Patient> patient=getPaitentById(id);
        if(patient.isEmpty())
            return 0;
        else{
            coronaPatient.remove(patient);
            return 1;
        }
    }

    @Override
    public int updatePatientDetailById(UUID id, Patient newDetail) {
        Optional<Patient> patient=getPaitentById(id);
        if (patient.isEmpty()){
           coronaPatient.add(newDetail);
        }
        else {
            int i=coronaPatient.indexOf(patient.get());
            coronaPatient.remove(patient.get());
            coronaPatient.add(i,newDetail);
        }
        return 0;
    }

//    @Override
//    public int removeAllNegativeStatusPatients() {
//
//    }
}
