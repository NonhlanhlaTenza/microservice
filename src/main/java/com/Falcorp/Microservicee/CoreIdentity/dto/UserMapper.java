package com.Falcorp.Microservicee.CoreIdentity.dto;

import com.Falcorp.Microservicee.CoreIdentity.model.User;
import com.Falcorp.Microservicee.CoreIdentity.dto.UserDTO;

public class UserMapper {

    public static UserDTO toDTO(User user) {
        if (user == null) return null;
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setFullName(user.getFullName());
        dto.setCellNo(user.getCellNo());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        dto.setStatus(user.getStatus());
        dto.setBusinessUnit(user.getBusinessUnit());
        dto.setEmployeeId(user.getEmployeeId());
        dto.setEmployeeType(user.getEmployeeType());
        return dto;
    }

    public static User toEntity(UserDTO dto) {
        if (dto == null) return null;
        User user = new User();
        user.setId(dto.getId());
        user.setFullName(dto.getFullName());
        user.setCellNo(dto.getCellNo());
        user.setEmail(dto.getEmail());
        user.setRole(dto.getRole());
        user.setStatus(dto.getStatus());
        user.setBusinessUnit(dto.getBusinessUnit());
        user.setEmployeeId(dto.getEmployeeId());
        user.setEmployeeType(dto.getEmployeeType());
        return user;
    }
}
