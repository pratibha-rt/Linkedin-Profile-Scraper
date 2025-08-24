package com.example.centralapi.DTOs;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class PhantomSearchQuery {
    public String search;
    private String sessionCookie;
    private int numberOfResults;
}
