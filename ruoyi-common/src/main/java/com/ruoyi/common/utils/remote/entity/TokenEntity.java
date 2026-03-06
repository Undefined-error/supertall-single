package com.ruoyi.common.utils.remote.entity;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class TokenEntity {

    private String accessToken;

    private String refreshToken;

    private Integer expiresIn;

}

