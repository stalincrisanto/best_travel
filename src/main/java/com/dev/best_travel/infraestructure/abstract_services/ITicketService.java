package com.dev.best_travel.infraestructure.abstract_services;

import com.dev.best_travel.api.models.request.TicketRequest;
import com.dev.best_travel.api.models.response.TicketResponse;

import java.util.UUID;

public interface ITicketService extends CrudService<TicketRequest, TicketResponse, UUID>{
}
