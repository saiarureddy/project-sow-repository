package com.resourcemanagement.project_sow_service.dto;

import lombok.Data;

@Data
public class ClientRequest {
    private String name;
    private String code;
    private String contactEmail;
    private String contactPhone;

    public ClientRequest() {
    }

}