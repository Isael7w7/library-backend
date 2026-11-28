package com.merida.tecnm.mx.library.domain;

import java.time.LocalDateTime;
import java.util.List;

public class Loan {
    private Integer loanId;
    private Integer userId;
    private LocalDateTime loanDate;
    private LocalDateTime estimatedReturnDate;
    private String status;
    private List<LoanItem> items;

    public Integer getLoanId() {
        return loanId;
    }

    public void setLoanId(Integer loanId) {
        this.loanId = loanId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public LocalDateTime getLoanDate() {
        return loanDate;
    }

    public void setLoanDate(LocalDateTime loanDate) {
        this.loanDate = loanDate;
    }

    public LocalDateTime getEstimatedReturnDate() {
        return estimatedReturnDate;
    }

    public void setEstimatedReturnDate(LocalDateTime estimatedReturnDate) {
        this.estimatedReturnDate = estimatedReturnDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<LoanItem> getItems() {
        return items;
    }

    public void setItems(List<LoanItem> items) {
        this.items = items;
    }
}
