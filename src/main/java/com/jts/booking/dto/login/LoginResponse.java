package com.jts.booking.dto.login;

import com.jts.booking.entity.User;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class LoginResponse {

	private String token;
	private User user;

}
