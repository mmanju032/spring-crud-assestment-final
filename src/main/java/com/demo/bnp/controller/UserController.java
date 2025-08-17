package com.demo.bnp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.bnp.entity.Owner;
import com.demo.bnp.model.request.AddUserRequest;
import com.demo.bnp.model.response.ApiResponse;
import com.demo.bnp.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	private UserService userService;

	@PostMapping(value = "/addUser", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<ApiResponse<Owner>> addUser(@RequestBody AddUserRequest userRequest) {

		ApiResponse<Owner> response = userService.addUser(userRequest);
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	@DeleteMapping(value = "/deleteUser/{userId}")
	public ResponseEntity<String> deleteUser(@PathVariable Long userId) {

		userService.deleteUser(userId);
		return new ResponseEntity<>("User Deleted", HttpStatus.OK);
	}

	@GetMapping(value = "/getAllUsers")
	public ResponseEntity<ApiResponse<List<Owner>>> getAllUsers() {

		ApiResponse<List<Owner>> response = userService.getAllUsers();
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	@GetMapping(value = "/petsByUserId/{userId}")
	public ResponseEntity<ApiResponse<Owner>> getAllPetsByUserId(@PathVariable Long userId) {

		ApiResponse<Owner> response = userService.getAllPetsByUserId(userId);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	@GetMapping(value = "/petsByCity/{city}")
	public ResponseEntity<ApiResponse<List<Owner>>> getAllPetsByCity(@PathVariable String city) {

		ApiResponse<List<Owner>> response = userService.getAllPetsByCity(city);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	@GetMapping(value = "/petsByGenderCity/{gender}/{city}")
	public ResponseEntity<ApiResponse<List<Owner>>> getAllPetsByGenderAndCity(@PathVariable String gender,
			@PathVariable String city) {

		ApiResponse<List<Owner>> response = userService.getAllPetsByGenderAndCity(gender, city);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

	@GetMapping(value = "/petsByTypeAndCity/{type}/{city}")
	public ResponseEntity<ApiResponse<List<Owner>>> petsByTypeAndCity(@PathVariable String type, @PathVariable String city) {

		ApiResponse<List<Owner>> response = userService.getAllPetsByTypeAndCity(type, city);
		return new ResponseEntity<>(response, HttpStatus.OK);
	}

}
