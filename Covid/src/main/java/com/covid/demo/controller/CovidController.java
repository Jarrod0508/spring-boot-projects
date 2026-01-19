package com.covid.demo.controller;

import com.covid.demo.model.Covid;
import com.covid.demo.services.CovidService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/covid")
@RequiredArgsConstructor
public class CovidController {
    private final CovidService covidService;

    //Get All Covid records
    @GetMapping
    public List<Covid> getAllCovid(){
        return covidService.getAllCovid();
    }

    //Get record by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getCovidById(@PathVariable Long id){
        Covid covid = covidService.getCovidById(id);
        if (covid == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Record with ID " + id + " not found");
        }
        return ResponseEntity.ok(covid);
    }

    //Create new record
    @PostMapping
    public ResponseEntity<List<Covid>> createCovid(@RequestBody List<Covid> covid) {
        List<Covid> savedRecord = covidService.saveAll(covid);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedRecord);
    }

    //Get Top (flexible limit, e.g. /covid/top?by=death&limit=10)
    @GetMapping("/top")
    public ResponseEntity<?> getTopBy(
            @RequestParam String by,
            @RequestParam(required = false, defaultValue = "5") int limit) {
        try {
            return ResponseEntity.ok(covidService.getTopBy(by, limit));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    //Get total by field (e.g. /covid/total?by=recovered)
    @GetMapping("/total")
    public ResponseEntity<?> getTotalBy(@RequestParam String by) {
        try {
            long total = covidService.getTotalBy(by);
            String message = "Total " + by + " = " + total;
            return ResponseEntity.ok(message);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    //Summary Covid Result
    @GetMapping("/summary")
    public ResponseEntity<Map<String, Integer>> getSummary() {
        Map<String, Integer> summary = covidService.getSummary();
        return ResponseEntity.ok(summary);
    }

    //Put Method to Edit info
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCovid(
            @PathVariable Long id,
            @RequestBody Covid updatedData) {
        try {
            Covid updated = covidService.updateCovid(id, updatedData);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @PutMapping("/bulk")
    public ResponseEntity<?> updateBulk(@RequestBody List<Covid> covidList){
        try {
            List<Covid> updatedList = covidService.updateBulk(covidList);
            return ResponseEntity.ok(updatedList);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCovid(@PathVariable Long id){
        boolean deleted = covidService.deleteCovid(id);

        if(deleted){
            return ResponseEntity.ok("Record Successfully Deleted");
        }else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Covid record with Id " + id + " not found");
        }
    }

    @PutMapping("/{id}/restore")
    public ResponseEntity<?> restoreCovid(@PathVariable Long id){
        boolean restore = covidService.restoreCovid(id);

        if(restore){
            return ResponseEntity.ok("Record Successful Restore");
        }else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Covid record with Id " + id + " not found");
        }
    }
}