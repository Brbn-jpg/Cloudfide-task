package com.example.recruitment.controller;

import java.net.URI;
import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.example.recruitment.dto.GetAllProducersDto;
import com.example.recruitment.records.producer.ProducerRecord;
import com.example.recruitment.records.producer.UpdateProducerRecord;
import com.example.recruitment.service.ProducerService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/producer")
public class ProducerController {
    private final ProducerService producerService;

    public ProducerController(ProducerService producerService){
        this.producerService = producerService;
    }

    @GetMapping
    public ResponseEntity<List<GetAllProducersDto>> getAllProducers(){
        List<GetAllProducersDto> producers = this.producerService.getAllProducers();
        return ResponseEntity.ok(producers);
    }

    @PostMapping
    public ResponseEntity<Void> addProducer(@RequestBody @Valid ProducerRecord producerRecord) {
        UUID id = this.producerService.addProducer(producerRecord);
        URI location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(id)
            .toUri();

        return ResponseEntity.created(location).build();
    }

    @PatchMapping
    public ResponseEntity<Void> updateProducer(@RequestBody @Valid UpdateProducerRecord updateProducerRecord){
        this.producerService.updateProducer(updateProducerRecord);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteProducer(@RequestBody @Valid ProducerRecord producerRecord){
        this.producerService.deleteProducer(producerRecord);
        return ResponseEntity.noContent().build();
    }
    
}
