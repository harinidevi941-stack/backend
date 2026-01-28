package com.examly.springapp.service;

import com.examly.springapp.model.Ticket;
import com.examly.springapp.repository.TicketRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TicketService {

    @Autowired
    private TicketRepo ticketRepo;

    // For POST /api/tickets
    public Ticket addTicket(Ticket ticket) {
        return ticketRepo.save(ticket);
    }

    // For GET /api/tickets
    public List<Ticket> getAllTickets() {
        return ticketRepo.findAll();
    }

    // For GET /api/tickets/{id}
    public Ticket getTicketById(Long id) {
        return ticketRepo.findById(id).orElse(null);
    }

    // For PUT /api/tickets/{id}
    public Ticket updateTicket(Long id, Ticket ticket) {
        Optional<Ticket> existingOpt = ticketRepo.findById(id);
        if (existingOpt.isEmpty()) {
            return null;
        }
        Ticket existing = existingOpt.get();
        existing.setSubject(ticket.getSubject());
        existing.setDescription(ticket.getDescription());
        existing.setStatus(ticket.getStatus());
        existing.setAssignedTo(ticket.getAssignedTo());
        existing.setProject(ticket.getProject());
        existing.setCategory(ticket.getCategory());
        return ticketRepo.save(existing);
    }
}
