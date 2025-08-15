package com.example.encurtador_de_link.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;


@Entity(name = "url_mapping")
@Table(name = "url_mapping")
@EqualsAndHashCode(of = "id")
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class URLShortnerEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotEmpty
    private String longUrl;
    @NotEmpty
    private String shortUrl;
    @NotEmpty
    private String urlName;
    @NotNull
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate createdAt;


    private LocalDate updatedAt;
    @NotEmpty
    private String description;



}
