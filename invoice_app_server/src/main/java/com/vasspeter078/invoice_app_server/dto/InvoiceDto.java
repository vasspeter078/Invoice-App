package com.vasspeter078.invoice_app_server.dto;

import java.util.Date;

public class InvoiceDto {

    private Long id;

    private String customerName;

    private Date issueDate;

    private Date dueDate;

    private String itemName;

    private String comment;

    private double price;

    public InvoiceDto() {
    }

    public InvoiceDto(Long id, String customerName, Date issueDate, Date dueDate, String itemName, String comment, double price) {
        this.id = id;
        this.customerName = customerName;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
        this.itemName = itemName;
        this.comment = comment;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Date getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(Date issueDate) {
        this.issueDate = issueDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
