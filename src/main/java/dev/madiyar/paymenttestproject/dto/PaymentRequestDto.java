package dev.madiyar.paymenttestproject.dto;

import dev.madiyar.paymenttestproject.entity.enums.Currency;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public class PaymentRequestDto {
    @NotNull
    @Positive
    private BigDecimal amount;

    @NotNull
    private Currency currency;

    private String description;

    @NotBlank
    private Long clientId;

    public PaymentRequestDto(BigDecimal amount, Currency currency,
                             String description, Long clientId) {
        this.amount = amount;
        this.currency = currency;
        this.description = description;
        this.clientId = clientId;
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
}
