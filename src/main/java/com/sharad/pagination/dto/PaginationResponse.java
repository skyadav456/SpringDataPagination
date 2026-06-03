package com.sharad.pagination.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaginationResponse <T>{

    private List<T> data;
    private int currentPage;
    private int pageSize;
    private int totalPages;
    private int totalRecord;
    private boolean firstPage;
    private boolean lastPage;
}
