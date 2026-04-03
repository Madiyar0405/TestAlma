package dev.madiyar.paymenttestproject.dto;

import dev.madiyar.paymenttestproject.entity.enums.Currency;
import dev.madiyar.paymenttestproject.entity.enums.PaymentStatus;

import java.math.BigDecimal;

public class PaymentDetailsResponseDto {
    private Long paymentId;
    private BigDecimal amount;
    private Currency currency;
    private String description;
    private Long clientId;
    private PaymentStatus status;

    public PaymentDetailsResponseDto(Long paymentId, BigDecimal amount, Currency currency,
                                     String description, Long clientId, PaymentStatus status) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.currency = currency;
        this.description = description;
        this.clientId = clientId;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }
}
