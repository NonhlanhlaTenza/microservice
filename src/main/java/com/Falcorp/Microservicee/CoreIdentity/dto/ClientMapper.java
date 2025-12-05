package com.Falcorp.Microservicee.CoreIdentity.dto;

import com.Falcorp.Microservicee.CoreIdentity.model.Client;
import com.Falcorp.Microservicee.CoreIdentity.dto.ClientDTO;

public class ClientMapper {

    public static ClientDTO toDTO(Client client) {
        if (client == null) return null;
        ClientDTO dto = new ClientDTO();
        dto.setId(client.getId());
        dto.setFullName(client.getFullName());
        dto.setCellNo(client.getCellNo());
        dto.setEmail(client.getEmail());
        dto.setRole(client.getRole());
        dto.setStatus(client.getStatus());
        dto.setCompanyName(client.getCompanyName());
        dto.setDepartment(client.getDepartment());
        return dto;
    }

    public static Client toEntity(ClientDTO dto) {
        if (dto == null) return null;
        Client client = new Client();
        client.setId(dto.getId());
        client.setFullName(dto.getFullName());
        client.setCellNo(dto.getCellNo());
        client.setEmail(dto.getEmail());
        client.setRole(dto.getRole());
        client.setStatus(dto.getStatus());
        client.setCompanyName(dto.getCompanyName());
        client.setDepartment(dto.getDepartment());
        return client;
    }
}
