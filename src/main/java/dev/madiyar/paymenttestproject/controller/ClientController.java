package dev.madiyar.paymenttestproject.controller;

import dev.madiyar.paymenttestproject.dto.ClientsPaymentDto;
import dev.madiyar.paymenttestproject.repository.PaymentRepository;
import dev.madiyar.paymenttestproject.service.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/clients")
public class ClientController {

    private final ClientService clientService;

    @Autowired
    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping("/{clientId}/payments")
    public ResponseEntity<List<ClientsPaymentDto>> clientsPayments(@PathVariable("clientId") Long id) {
        return ResponseEntity.ok(clientService.clientsPayments(id));
    }

}
