package com.example.encurtador_de_link.dto;

import jakarta.validation.constraints.NotBlank;

public record URLShortnerRequestDTO(Long id,

                                    @NotBlank
                                    String urlName,
                                    @NotBlank
                                    String description,
                                    @NotBlank
                                    String longUrl,
                                    String shortUrl ) {
}
