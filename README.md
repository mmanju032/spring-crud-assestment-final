## Table of Contents

## Introduction
* This is a Sample Spring Boot CRUD service for Managing User,Address,Pets Relationships developed using Java 17 and Spring Boot 3.5.4 version with H2 Database

## Features


* Add User API 					=>	 Adds new user with Address and Pets list in OWNER, ADDRESS,PET tables
* Delete User API 				=>  Deletes an user from DB and Also deletes the associated address and pets information	for managing death of owner
* Add PET API 					=>  Adds new pet entity in the PET Table
* Delete PET API 				=>  Deletes the PET from PET Table also removes the association of that pet from the Owner for managing death of a pet


* Retrieve by UserId  			=>  Fetches Pets information for a given UserId
* Retrieve by city  			=>  Fetches Pets information from a specific user city
* Retrieve by city  			=>  Fetches Pets information from a specific user city
* Retrieve by gender and city  	=>  Fetches Pets information for owner gender and user city
* Retrieve by type and city  	=>  Fetches Pets information for pet type and user city



## How To Use

See Below swagger API URL =>  http://localhost:9001/swagger-ui/index.html

For API documentation (OPEN API) refer this page => http://localhost:9001/api-docs  

H2 Database Console can be accessed here => http://localhost:9001/h2-console



## outstanding issues/pending items:

* JUnit and Integration test cases couldn't be completed due to local IDE issue  (Test cases are failing with StackOverFlow JVM issue, Needed more time to debug)   -- spent too much time on this! 
* Swagger Could have been updated with more information with different @Tags,@Operation and @ApiResponses etc
* update API was not handled (but can be managed with addUser endpoint)  

## Author

* Manjunath Acharya