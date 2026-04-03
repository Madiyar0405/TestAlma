package dev.madiyar.paymenttestproject.service;


import dev.madiyar.paymenttestproject.dto.ClientsPaymentDto;
import dev.madiyar.paymenttestproject.entity.Payment;
import dev.madiyar.paymenttestproject.repository.PaymentRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ClientService {
    private final PaymentRepository paymentRepository;



    @Autowired
    public ClientService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }


    public List<ClientsPaymentDto> clientsPayments(Long id) {
        List<Payment> payments = paymentRepository.findAllByClientId(id);

        if (payments.isEmpty()) {
            throw new EntityNotFoundException("Payments not found for client: " + id);
        }
        return payments.stream()
                .map(payment -> new ClientsPaymentDto(
                        payment.getId(),
                        payment.getAmount(),
                        payment.getCurrency(),
                        payment.getStatus()
                ))
                .collect(Collectors.toList());
    }
}
