package com.examly.springapp.controller;

import com.examly.springapp.model.Ticket;
import com.examly.springapp.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    
    @PostMapping
    public ResponseEntity<Ticket> addTicket(@RequestBody Ticket ticket) {
        Ticket saved = ticketService.addTicket(ticket);
       return new ResponseEntity<>(saved, HttpStatus.CREATED);


    }

    
   @GetMapping
public ResponseEntity<List<Ticket>> getAllTickets() {

    List<Ticket> tickets = ticketService.getAllTickets();

    return new ResponseEntity<>(tickets, HttpStatus.OK);
}


   
   @GetMapping("/{id}")
public ResponseEntity<Ticket> getTicketById(@PathVariable Long id) {

    Ticket t = ticketService.getTicketById(id);

    if (t == null) {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    return new ResponseEntity<>(t, HttpStatus.OK);
}



@PutMapping("/{id}")
public ResponseEntity<Ticket> updateTicket(@PathVariable Long id,
                                           @RequestBody Ticket ticket) {

    Ticket updated = ticketService.updateTicket(id, ticket);

    if (updated == null) {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    return new ResponseEntity<>(updated, HttpStatus.OK);
}


}

