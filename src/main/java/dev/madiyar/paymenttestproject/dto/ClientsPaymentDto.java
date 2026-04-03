package dev.madiyar.paymenttestproject.dto;

import dev.madiyar.paymenttestproject.entity.enums.Currency;
import dev.madiyar.paymenttestproject.entity.enums.PaymentStatus;

import java.math.BigDecimal;

public class ClientsPaymentDto {
    private Long paymentId;
    private BigDecimal amount;
    private Currency currency;
    private PaymentStatus status;

    public ClientsPaymentDto(Long paymentId, BigDecimal amount, Currency currency, PaymentStatus status) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.currency = currency;
        this.status = status;
    }

    public Long getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Long paymentId) {
        this.paymentId = paymentId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Currency getCurrency() {
        return currency;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }
}
