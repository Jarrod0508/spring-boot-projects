package com.covid.demo.services;

import com.covid.demo.model.Covid;
import com.covid.demo.repository.CovidRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CovidService {
    private final CovidRepository covidRepository;

    public List<Covid> getAllCovid(){
        return covidRepository.findByDeletedFalse();
    }

    public Covid getCovidById(Long id){
        return covidRepository.findByIdAndDeletedFalse(id).orElse(null);
    }

    public Covid createNewCovid(Covid covid){
        return  covidRepository.save(covid);
    }

    public List<Covid> getTopBy(String by,int limit){
        List<Covid> list = covidRepository.findAll();

        Comparator<Covid> comparator = switch (by.toLowerCase()) {
            case "death" -> Comparator.comparingInt(Covid::getDeath).reversed();
            case "active" -> Comparator.comparingInt(Covid::getActive).reversed();
            case "recover" -> Comparator.comparingInt(Covid::getRecover).reversed();
            default -> throw new IllegalArgumentException("Invalid 'by' field: " + by);
        };

        return list.stream().sorted(comparator).limit(limit).collect(Collectors.toList());
    }

    public long getTotalBy(String by){
        List<Covid> list = covidRepository.findAll();

        return switch (by.toLowerCase()){
            case "death" -> list.stream().mapToLong(Covid::getDeath).sum();
            case "active" -> list.stream().mapToLong(Covid::getActive).sum();
            case "recover" -> list.stream().mapToLong(Covid::getRecover).sum();
            default -> throw new IllegalArgumentException("Invalid 'by' field: " + by);
        };
    }

    public Map<String, Integer> getSummary() {
        List<Covid> all = covidRepository.findAll();

        int totalActive = all.stream().mapToInt(Covid::getActive).sum();
        int totalDeath = all.stream().mapToInt(Covid::getDeath).sum();
        int totalRecover = all.stream().mapToInt(Covid::getRecover).sum();

        Map<String, Integer> summary = new LinkedHashMap<>();
        summary.put("totalActive", totalActive);
        summary.put("totalDeath", totalDeath);
        summary.put("totalRecover", totalRecover);
        summary.put("totalCountries",all.size());

        return summary;
    }

    public Covid updateCovid(Long id, Covid updatedData) {
        return covidRepository.findById(id)
                .map(existing -> {
                    existing.setCountry(updatedData.getCountry());
                    existing.setActive(updatedData.getActive());
                    existing.setDeath(updatedData.getDeath());
                    existing.setRecover(updatedData.getRecover());
                    return covidRepository.save(existing);
                })
                .orElseThrow(() -> new IllegalArgumentException("Record with ID " + id + " not found"));
    }

    public List<Covid> updateBulk(List<Covid> covidList){
        List<Covid> updated = new ArrayList<>();

        for (Covid covid : covidList){
            Covid existing = covidRepository.findById(covid.getId())
                    .orElseThrow(() -> new RuntimeException("Record not found: " + covid.getId()));

            existing.setCountry(covid.getCountry());
            existing.setActive(covid.getActive());
            existing.setDeath(covid.getDeath());
            existing.setRecover(covid.getRecover());

            updated.add(covidRepository.save(existing));
        }
        return updated;
    }

    public List<Covid> saveAll(List<Covid> covid) {
        return covidRepository.saveAll(covid);
    }

    public boolean deleteCovid(Long id) {
        return covidRepository.findById(id)
                .map(covid -> {
                    covid.setDeleted(true);
                    covidRepository.save(covid);
                    return true;
                })
                .orElse(false);
    }

    public boolean restoreCovid(Long id){
        return covidRepository.findById(id)
                .map(covid -> {
                    covid.setDeleted(false);
                    covidRepository.save(covid);
                    return true;
                })
                .orElse(false);
    }
}
