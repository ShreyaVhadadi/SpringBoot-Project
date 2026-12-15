package com.pm.patientservice.controller;

import com.pm.patientservice.dto.PatientResponseDTO;
import com.pm.patientservice.service.PatientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/patients")//http://localhost:4000/patients
public class PatientController {
    private final PatientService patientservice;
    //dependency injection
    public PatientController(PatientService patientservice) {
        this.patientservice = patientservice;
    }
    @GetMapping // tells spring for handling get request
    public ResponseEntity<List<PatientResponseDTO>> getPatients()//reponse entity creates a HTTP response
    {
        List<PatientResponseDTO> patients = patientservice.getPatients();
        return ResponseEntity.ok().body(patients);//sends an HTTP 200 OK response with the patients data as the response body. It's usually returned as JSON.
    }
}
