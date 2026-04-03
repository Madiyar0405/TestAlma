package dev.madiyar.paymenttestproject.service;


import dev.madiyar.paymenttestproject.dto.PaymentDetailsResponseDto;
import dev.madiyar.paymenttestproject.dto.PaymentRequestDto;
import dev.madiyar.paymenttestproject.dto.PaymentResponseDto;
import dev.madiyar.paymenttestproject.entity.Client;
import dev.madiyar.paymenttestproject.entity.Payment;
import dev.madiyar.paymenttestproject.entity.enums.PaymentStatus;
import dev.madiyar.paymenttestproject.repository.ClientRepository;
import dev.madiyar.paymenttestproject.repository.PaymentRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final ClientRepository clientRepository;



    @Autowired
    public PaymentService(PaymentRepository paymentRepository, ClientRepository clientRepository) {
        this.paymentRepository = paymentRepository;
        this.clientRepository = clientRepository;
    }


    public PaymentResponseDto create(PaymentRequestDto request){

        Client client = clientRepository.findById(request.getClientId())
                .orElseThrow(() -> new EntityNotFoundException("Client not found: " + request.getClientId()));
        Payment payment = new Payment();
        payment.setAmount(request.getAmount());
        payment.setClient(client);
        payment.setDescription(request.getDescription());
        payment.setCurrency(request.getCurrency());

        paymentRepository.save(payment);

        return new PaymentResponseDto(payment.getId(), payment.getStatus());
    }

    public PaymentDetailsResponseDto getStatus(Long id){
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() ->new EntityNotFoundException("Payment not found: " + id ));
        return new PaymentDetailsResponseDto(payment.getId(),payment.getAmount(), payment.getCurrency(),
                payment.getDescription(), payment.getClient().getId(),payment.getStatus());
    }

    public PaymentResponseDto updateStatus(Long id, String status) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() ->new EntityNotFoundException("Payment not found: " + id ));


        switch (status.toUpperCase()){
            case "CONFIRM" -> payment.setStatus(PaymentStatus.CONFIRMED);
            case "CANCEL" -> payment.setStatus(PaymentStatus.CANCELLED);
        }
        paymentRepository.save(payment);
        return new PaymentResponseDto(payment.getId(),payment.getStatus());
    }
}
