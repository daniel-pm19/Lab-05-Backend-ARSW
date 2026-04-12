package edu.eci.arsw.lab05.dto;

import jakarta.validation.constraints.NotBlank;

public record ClearBoardRequest(@NotBlank String userId) {
}
