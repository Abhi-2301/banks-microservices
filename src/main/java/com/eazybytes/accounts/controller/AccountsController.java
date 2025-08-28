package com.eazybytes.accounts.controller;

import com.eazybytes.accounts.constants.AccountsConstants;
import com.eazybytes.accounts.dto.CustomerDto;
import com.eazybytes.accounts.dto.ErrorResponseDto;
import com.eazybytes.accounts.dto.ResponseDto;
import com.eazybytes.accounts.entity.Accounts;
import com.eazybytes.accounts.repo.AccountRepository;
import com.eazybytes.accounts.service.IAccountsService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;

import org.springframework.context.annotation.Description;
import org.springframework.http.HttpStatus;import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Tag(
		name="CRUD REST APIS for Accounts in EazyBank",
		description = "CRUD REST API in EazyBank to create,update,delete, and fetch account details"
		)
@RestController
@RequestMapping("/accounts")
@AllArgsConstructor
@Validated
public class AccountsController {


    private IAccountsService iAccountsService;


    @Operation(
    		summary="create account for REST API",
    		description = "REST API to create new customer and account inside eazybank"
    )
    @ApiResponse(
    		responseCode = "201",
    		description = "HttpStatus.CREATED"
    		)
    @PostMapping("/create")
    public ResponseEntity<ResponseDto> createAccounts(@Valid @RequestBody CustomerDto customerDto)
    {
        iAccountsService.createAccount(customerDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseDto(AccountsConstants.STATUS_201,AccountsConstants.MESSAGE_201));
    }
    
    
    @Operation(
    		summary = "fetch account details for REST API",
    		description= "REST API TO fetch account details inside eazybank"
    		)
    @ApiResponse(
    		responseCode = "200",
    		description = "Http Status OK"
    		)
    @GetMapping("/fetch/{mobileNumber}")
    public ResponseEntity<CustomerDto> fetchAccountDetails(@PathVariable 	
    									@Pattern(regexp= "(^$|[0-9]{10})", message = "Mobile number must be 10 digits")
    									String mobileNumber)
    {
    	CustomerDto customerdto = iAccountsService.fetchAccount(mobileNumber);
    	return ResponseEntity.status(HttpStatus.OK).body(customerdto);
    }
    
    
    @Operation(
    		summary = "update account details for REST API",
    		description= "REST API TO update account details inside eazybank"
    		)
    @ApiResponses({
    		@ApiResponse(
    	    		responseCode = "200",
    	    		description = "Http Status OK"
    	    		),
    		@ApiResponse(
    					responseCode = "417",
    					description = "expectation failed"
    				),
    		
    		@ApiResponse(
    				responseCode = "500",
    				description = "Http Status Internal Server Error",
    				content=@Content(
    					schema = @Schema(implementation = ErrorResponseDto.class)
    						)
    				)
 
    	}
    )
    @PutMapping("/update")
    public ResponseEntity<ResponseDto> updateAccountDetails(@Valid @RequestBody CustomerDto customerDto)
    {
    	boolean isUpdated=iAccountsService.updateAccount(customerDto);
    	if(isUpdated)
    	{
    		return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(AccountsConstants.STATUS_200, AccountsConstants.STATUS_200));
    	}
    	else
    	{
    		return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body(new ResponseDto(AccountsConstants.STATUS_417,AccountsConstants.MESSAGE_417_UPDATE));
    	}
    }
    
    
    @Operation(
    		summary = "delete account details for REST API",
    		description= "REST API TO delete account details inside eazybank"
    		)
    @ApiResponses({
    		@ApiResponse(
    	    		responseCode = "200",
    	    		description = "Http Status OK"
    	    		),
    		@ApiResponse(
					responseCode = "417",
					description = "expectation failed"
				),
    		
    		@ApiResponse(
    				responseCode = "500",
    				description = "Http Status Internal Server Error",
    				content=@Content(
        					schema = @Schema(implementation = ErrorResponseDto.class)
        						)
        				)
    	}
    )
    @DeleteMapping("/delete/{mobileNumber}")
    public ResponseEntity<ResponseDto> deleteAccountDetails(@PathVariable 
    							@Pattern(regexp= "(^$|[0-9]{10})", message = "Mobile number must be 10 digits")
    							String mobileNumber)
    {
    	boolean isDeleted=iAccountsService.deleteAccount(mobileNumber);
    	if(isDeleted)
    	{
    		return ResponseEntity.status(HttpStatus.OK).body(new ResponseDto(AccountsConstants.STATUS_200,AccountsConstants.MESSAGE_200));
    	}
    	else
    	{
    		return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED).body(new ResponseDto(AccountsConstants.STATUS_417, AccountsConstants.MESSAGE_417_DELETE));
    	}
    }
}
