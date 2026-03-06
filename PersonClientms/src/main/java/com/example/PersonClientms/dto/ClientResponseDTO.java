package com.example.PersonClientms.dto;

import lombok.Data;

@Data
public class ClientResponseDTO {

    private Long id;
    private String clientId;
    private String name;
    private String gender;
    private Integer age;
    private String identification;
    private String address;
    private String phone;
    private Boolean status;
}