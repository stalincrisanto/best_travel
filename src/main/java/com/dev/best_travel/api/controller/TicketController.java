package com.dev.best_travel.api.controller;

import com.dev.best_travel.api.models.request.TicketRequest;
import com.dev.best_travel.api.models.response.TicketResponse;
import com.dev.best_travel.infraestructure.abstract_services.ITicketService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "ticket")
@AllArgsConstructor
public class TicketController {
    private final ITicketService ticketService;

    @PostMapping
    public ResponseEntity<TicketResponse> post (@RequestBody TicketRequest request) {
        return ResponseEntity.ok(ticketService.create(request));
    }
}
