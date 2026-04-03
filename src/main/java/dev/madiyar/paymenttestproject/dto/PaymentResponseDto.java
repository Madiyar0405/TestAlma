package dev.madiyar.paymenttestproject.dto;

import dev.madiyar.paymenttestproject.entity.enums.PaymentStatus;

public class PaymentResponseDto {

    private Long paymentId;
    private PaymentStatus status;


    public PaymentResponseDto(Long paymentId,
                              PaymentStatus status) {
        this.paymentId = paymentId;
        this.status = status;
    }

    public Long getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Long paymentId) {
        this.paymentId = paymentId;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }
}
