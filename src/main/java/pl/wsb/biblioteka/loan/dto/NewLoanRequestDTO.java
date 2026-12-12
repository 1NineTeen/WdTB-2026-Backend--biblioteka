package pl.wsb.biblioteka.loan.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.Set;

public record NewLoanRequestDTO(
        @NotNull
        @Positive
        Long readerId,

        @NotEmpty
        Set<@NotNull @Positive Long> bookIds,

        @NotNull
        @Future
        LocalDate dueDate
) {}