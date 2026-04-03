package dev.madiyar.paymenttestproject.controller;


import dev.madiyar.paymenttestproject.dto.PaymentDetailsResponseDto;
import dev.madiyar.paymenttestproject.dto.PaymentRequestDto;
import dev.madiyar.paymenttestproject.dto.PaymentResponseDto;
import dev.madiyar.paymenttestproject.entity.Payment;
import dev.madiyar.paymenttestproject.entity.enums.PaymentStatus;
import dev.madiyar.paymenttestproject.repository.PaymentRepository;
import dev.madiyar.paymenttestproject.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;


    @Autowired
    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public ResponseEntity<PaymentResponseDto> createPayment(@RequestBody PaymentRequestDto request){
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentService.create(request));
    }

    @GetMapping("/{paymentId}")
    public ResponseEntity<PaymentDetailsResponseDto> getPaymentStatus(
            @PathVariable(name = "paymentId")Long id){
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentService.getStatus(id));
    }

    @PatchMapping("/{paymentId}/{status}")
    public ResponseEntity<PaymentResponseDto> confirmStatus(@PathVariable(name="paymentId") Long id,
                                                            @PathVariable(name="status") String status){
        return ResponseEntity.status(HttpStatus.CREATED).body(paymentService.updateStatus(id, status));
    }


}
