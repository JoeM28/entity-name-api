package com.company.nameapi.controller;

import com.company.nameapi.model.NameRequest;
import com.company.nameapi.model.NameResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/name")
public class NameController {

    /**
     * POST /name/capitalize
     * Receives a legalName and returns it in uppercase.
     *
     * Request:  { "legalName": "acme corp" }
     * Response: { "legalName": "ACME CORP" }
     */
    @PostMapping("/capitalize")
    public ResponseEntity<NameResponse> capitalize(@RequestBody NameRequest request) {
        String upper = request.getLegalName() == null
                ? ""
                : request.getLegalName().toUpperCase();
        return ResponseEntity.ok(new NameResponse(upper));
    }
}
