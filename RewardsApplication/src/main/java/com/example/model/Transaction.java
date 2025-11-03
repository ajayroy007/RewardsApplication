package com.example.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Transaction {

	private String customerId;

	private BigDecimal transactionAmount;

	private LocalDate transactionDate;

	public Transaction(@NotBlank String customerId,
			@NotNull @DecimalMin(value = "0.00", inclusive = false, message = "Transaction Amount must be > 0") BigDecimal transactionAmount,
			@NotNull LocalDate transactionDate) {
		this.customerId = customerId;
		this.transactionAmount = transactionAmount;
		this.transactionDate = transactionDate;
	}

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public BigDecimal getTransactionAmount() {
		return transactionAmount;
	}

	public void setTransactionAmount(BigDecimal transactionAmount) {
		this.transactionAmount = transactionAmount;
	}

	public LocalDate getTransactionDate() {
		return transactionDate;
	}

	public void setTransactionDate(LocalDate transactionDate) {
		this.transactionDate = transactionDate;
	}

}
