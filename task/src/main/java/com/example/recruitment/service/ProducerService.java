package com.example.recruitment.service;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.recruitment.dto.GetAllProducersDto;
import com.example.recruitment.model.Producer;
import com.example.recruitment.records.producer.ProducerRecord;
import com.example.recruitment.records.producer.UpdateProducerRecord;
import com.example.recruitment.repository.ProducerRepository;


@Service
public class ProducerService {
    private final ProducerRepository producerRepository;

    public ProducerService(ProducerRepository producerRepository){
        this.producerRepository = producerRepository;
    }
    
    @Transactional(readOnly = true)
    public List<GetAllProducersDto> getAllProducers(){
        List<Producer> producers = this.producerRepository.findAll();
        List<GetAllProducersDto> response = new ArrayList<>();

        // Could have been replaced with .stream() method, but this is more readble
        for(Producer p : producers){
            GetAllProducersDto dto = new GetAllProducersDto();
            dto.setName(p.getName());
            response.add(dto);
        }
        return response;
    }

    @Transactional
    public UUID addProducer(ProducerRecord producerRecord){
        if(this.producerRepository.findByName(producerRecord.name()) != null){
            throw new IllegalArgumentException("Producer already exists: " + producerRecord.name());
        }
        Producer producer = new Producer();
        producer.setName(producerRecord.name());
        this.producerRepository.save(producer);

        return producer.getId();
    }

    @Transactional
    public void updateProducer(UpdateProducerRecord updateProducerRecord){
        Producer producer = this.producerRepository.findByName(updateProducerRecord.oldName());

        if(producer == null) {
            throw new NoSuchElementException("Producer not found: " + updateProducerRecord.oldName());
        }
        if(this.producerRepository.findByName(updateProducerRecord.newName()) != null){
            throw new IllegalArgumentException("Name already taken: " + updateProducerRecord.newName());
        }

        producer.setName(updateProducerRecord.newName());
        this.producerRepository.save(producer);
    }

    @Transactional
    public void deleteProducer(ProducerRecord producerRecord){
        Producer producer = this.producerRepository.findByName(producerRecord.name());
        if(producer == null){
            throw new NoSuchElementException("Producer not found: " + producerRecord.name());
        }
        this.producerRepository.delete(producer);
    }
}
