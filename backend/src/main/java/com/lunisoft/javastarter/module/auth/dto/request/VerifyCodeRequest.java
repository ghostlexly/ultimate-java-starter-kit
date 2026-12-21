package com.lunisoft.javastarter.module.auth.dto.request;

import com.lunisoft.javastarter.module.auth.AuthConstants;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record VerifyCodeRequest(
        @NotBlank @Email String email,

        @NotBlank @Size(min = AuthConstants.LOGIN_CODE_LENGTH, max = AuthConstants.LOGIN_CODE_LENGTH)
        String code) {}
