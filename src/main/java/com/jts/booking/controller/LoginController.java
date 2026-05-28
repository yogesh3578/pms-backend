package com.jts.booking.controller;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.jts.booking.config.JWTService;
import com.jts.booking.dto.dashboard.DashboardResponse;
import com.jts.booking.dto.login.LoginRequest;
import com.jts.booking.dto.login.LoginResponse;
import com.jts.booking.dto.register.SignupRequest;
import com.jts.booking.dto.register.SignupResponse;
import com.jts.booking.entity.User;
import com.jts.booking.repo.LoginRepository;
import com.jts.booking.service.DashboardService;
import com.jts.booking.service.LoginService;

@RestController
@RequestMapping("/api")
public class LoginController {

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private JWTService jwtService;
	
	@Autowired
	private LoginService loginService;
	
	@Autowired
	private DashboardService dashboardService;
	
	@Autowired
	private LoginRepository loginRepository;

	@PostMapping("/doLogin")
	public ResponseEntity<LoginResponse> doLogin(@RequestBody LoginRequest request) {
		LoginResponse response = new LoginResponse();

		Authentication authentication = authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
		Optional<User> userOptional =loginRepository.findByUsername(request.getUsername());
		if (authentication.isAuthenticated()) {
			response.setToken(jwtService.generateToken(request.getUsername()));
			userOptional.ifPresent(response::setUser);
		}

		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	@GetMapping("/dashboard")
	public ResponseEntity<DashboardResponse> dashboard() {
		return new ResponseEntity<>(dashboardService.getDashboardData(), HttpStatus.OK);
	}
	
	@PostMapping("/doRegister")
	public ResponseEntity<SignupResponse> doRegister(@RequestBody SignupRequest request) {
		return new ResponseEntity<>(loginService.doRegister(request), HttpStatus.CREATED);
	}
}
