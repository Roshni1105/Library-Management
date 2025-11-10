package com.library.management.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class TransactionRecord {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String memberName;
    private String bookTitle;
    private LocalDate issueDate;
    private LocalDate returnDate;
    public TransactionRecord() {}
    public TransactionRecord(String memberName, String bookTitle, LocalDate issueDate) {
        this.memberName = memberName; this.bookTitle = bookTitle; this.issueDate = issueDate;
    }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getMemberName() { return memberName; } public void setMemberName(String memberName) { this.memberName = memberName; }
    public String getBookTitle() { return bookTitle; } public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }
    public LocalDate getIssueDate() { return issueDate; } public void setIssueDate(LocalDate issueDate) { this.issueDate = issueDate; }
    public LocalDate getReturnDate() { return returnDate; } public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }
}
