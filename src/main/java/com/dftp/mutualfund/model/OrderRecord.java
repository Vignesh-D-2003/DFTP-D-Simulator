package com.dftp.mutualfund.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class OrderRecord {
    private String orderId;
    private String clientId;
    private String fundCode;
    private String transType;
    private BigDecimal amount;
    private LocalDate tradeDate;
    private String accountNo;

    public OrderRecord() {}

    public OrderRecord(String orderId, String clientId, String fundCode,
                       String transType, BigDecimal amount, LocalDate tradeDate,
                       String accountNo) {
        this.orderId = orderId;
        this.clientId = clientId;
        this.fundCode = fundCode;
        this.transType = transType;
        this.amount = amount;
        this.tradeDate = tradeDate;
        this.accountNo = accountNo;
    }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public String getClientId() { return clientId; }
    public void setClientId(String clientId) { this.clientId = clientId; }

    public String getFundCode() { return fundCode; }
    public void setFundCode(String fundCode) { this.fundCode = fundCode; }

    public String getTransType() { return transType; }
    public void setTransType(String transType) { this.transType = transType; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public LocalDate getTradeDate() { return tradeDate; }
    public void setTradeDate(LocalDate tradeDate) { this.tradeDate = tradeDate; }

    public String getAccountNo() { return accountNo; }
    public void setAccountNo(String accountNo) { this.accountNo = accountNo; }

    @Override
    public String toString() {
        return "OrderRecord{" +
                "orderId='" + orderId + '\'' +
                ", clientId='" + clientId + '\'' +
                ", fundCode='" + fundCode + '\'' +
                ", transType='" + transType + '\'' +
                ", amount=" + amount +
                ", tradeDate=" + tradeDate +
                ", accountNo='" + accountNo + '\'' +
                '}';
    }
}
