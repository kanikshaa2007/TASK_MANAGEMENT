package com.TaskManagement2.DTO;

import lombok.Data;

@Data
public class ResetPasswordRequestDTO {
    public String token;
    public String newPassword;
}