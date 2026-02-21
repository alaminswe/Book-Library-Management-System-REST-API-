package com.example.LibraryManagement;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PublicationSummary {

    private String publication;
    private long totalBooks;
    private long totalAvailableCopies;
}