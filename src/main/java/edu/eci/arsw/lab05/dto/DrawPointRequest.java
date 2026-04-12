package edu.eci.arsw.lab05.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DrawPointRequest(
        @NotBlank String userId,
        @NotNull @Min(0) @Max(700) Integer x,
        @NotNull @Min(0) @Max(410) Integer y,
        @NotNull @Min(2) @Max(40) Integer radius
) {
}
