package com.eazybytes.accounts.service.impl;

import com.eazybytes.accounts.constants.AccountsConstants;
import com.eazybytes.accounts.dto.AccountsDto;
import com.eazybytes.accounts.dto.CustomerDto;
import com.eazybytes.accounts.entity.Accounts;
import com.eazybytes.accounts.entity.Customer;
import com.eazybytes.accounts.exception.CustomerAlreadyExistsException;
import com.eazybytes.accounts.exception.ResourceNotFoundException;
import com.eazybytes.accounts.mapper.AccountMapper;
import com.eazybytes.accounts.mapper.CustomerMapper;
import com.eazybytes.accounts.repo.AccountRepository;
import com.eazybytes.accounts.repo.CustomerRepository;
import com.eazybytes.accounts.service.IAccountsService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class AccountsServiceImpl implements IAccountsService {

    private AccountRepository accountRepository;

    private CustomerRepository customerRepository;



    @Override
    public void createAccount(CustomerDto customerDto) {
        Customer customer=CustomerMapper.mapToCustomer(customerDto,new Customer());
        Optional<Customer> optionalCustomer = customerRepository.findByMobileNumber(customerDto.getMobileNumber());
        if(optionalCustomer.isPresent())
        {
            throw new CustomerAlreadyExistsException("Customer already exist with given mobile number"+customerDto.getMobileNumber());
        }
        customer.setCreatedAt(LocalDateTime.now());
        customer.setCreatedBy("Anonymous");
        Customer savedCustomer = customerRepository.save(customer);
        accountRepository.save(createNewAccount(savedCustomer));
    }


    private Accounts createNewAccount(Customer customer)
    {
        Accounts newAccount =new Accounts();
        newAccount.setCustomerId(customer.getCustomer_id());
        long randomAccNumber = 1000000000L + new Random().nextInt(900000000);

        newAccount.setAccountNumber(randomAccNumber);
        newAccount.setAccountType(AccountsConstants.SAVINGS);
        newAccount.setBranchAddress(AccountsConstants.ADDRESS);
        newAccount.setCreatedAt(LocalDateTime.now());
        newAccount.setCreatedBy("Anonymous");
        return newAccount;
    }


	@Override
	public CustomerDto fetchAccount(String mobileNumber) {
		// TODO Auto-generated method stub
		Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
				()->new ResourceNotFoundException("customer","mobileNumber",mobileNumber)
				);
		
		Accounts account = accountRepository.findByCustomerId(customer.getCustomer_id()).orElseThrow(
				()->new ResourceNotFoundException("Account","customerId",String.valueOf(customer.getCustomer_id()))
				);
		
		CustomerDto customerDto = CustomerMapper.mapToCustomerDto(customer, new CustomerDto());
		customerDto.setAccountsDto(AccountMapper.mapToAccountsDto(account, new AccountsDto()));
		return customerDto;
	}


	@Override
	public boolean updateAccount(CustomerDto customerDto) {
		// TODO Auto-generated method stub
		boolean isUpdated=false;
		AccountsDto accountsDto = customerDto.getAccountsDto();
		if(accountsDto!=null)
		{
			Accounts accounts = accountRepository.findById(accountsDto.getAccountNumber()).orElseThrow(
					()-> new ResourceNotFoundException("Account", "AccountNumber",accountsDto.getAccountNumber().toString())
			);
			
			AccountMapper.mapToAccounts(accounts, accountsDto);
			accounts=accountRepository.save(accounts);
			
			Long customerId=accounts.getCustomerId();
			Customer customer = customerRepository.findById(customerId).orElseThrow(
					()-> new ResourceNotFoundException("Customer", "customerId",customerId.toString())
			);
			
			CustomerMapper.mapToCustomer(customerDto, customer);
			customerRepository.save(customer);
			isUpdated=true;
		}
		return isUpdated; 
	}


	@Override
	public boolean deleteAccount(String mobileNumber) {
		// TODO Auto-generated method stub
		Customer customer = customerRepository.findByMobileNumber(mobileNumber).orElseThrow(
				()-> new ResourceNotFoundException("customer", "mobileNumber", mobileNumber)
		);
		
		accountRepository.deleteByCustomerId(customer.getCustomer_id());
		customerRepository.deleteById(customer.getCustomer_id());
		
		
		return true;
	}

}
