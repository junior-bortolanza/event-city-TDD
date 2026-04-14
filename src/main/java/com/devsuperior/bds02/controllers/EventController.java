package com.devsuperior.bds02.controllers;


import com.devsuperior.bds02.dto.EventDTO;

import com.devsuperior.bds02.services.EventService;

import com.devsuperior.bds02.services.exceptions.ResourceNotFoundException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping(value = "/events")
public class EventController {

    @Autowired
    private EventService eventService;

    @PutMapping(value = "/{id}")
    public ResponseEntity<EventDTO> update(@PathVariable Long id, @RequestBody EventDTO dto) {
        try {
            dto = eventService.update(id, dto);
            return ResponseEntity.ok().body(dto);

        } catch (EntityNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
