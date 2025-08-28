package com.eazybytes.accounts.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
@Schema(
		name="Accounts",
		description="schema to hold account information")

public class AccountsDto {



	@NotEmpty(message="AccountNumber can not be a null or empty")
	@Pattern(regexp= "(^$|[0-9]{10})", message = "Account number must be 10 digits")
	@Schema(
			description = "Account Number of eazybank account", example = "1234567890"
			)
	
    private Long accountNumber;

	@Schema(
			description = "Account Type of eazy bank account",example="savings"
			)
	@NotEmpty(message="AccountType can not be a null or empty")
    private String accountType;

	
	@Schema(
			description = "Address of eazybank account", example = "123 new york"
			)

	@NotEmpty(message="BranchAddress can not be a null or empty")
    private String branchAddress;
}
