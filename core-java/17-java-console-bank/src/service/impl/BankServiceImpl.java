package service.impl;

import java.util.List;
import java.util.UUID;
import domain.Account;
import repository.AccountRepository;
import service.BankService;

public class BankServiceImpl implements BankService {
	private final AccountRepository accountRepository = new AccountRepository();

	@Override
	public String openAccount(String name, String email, String accountType) {
//		changing later
		String customerId = UUID.randomUUID().toString();
//		String accountNumber = UUID.randomUUID().toString();
		
		String accountNumber = getAccountNumber();
		
		Account account = new Account(accountNumber, accountType,(double) 0, customerId);
//		save
		accountRepository.save(account);
		return accountNumber;
	}

	private String getAccountNumber() {
		int temp = accountRepository.findAll().size() + 1;
		String accountNumber = String.format("AC%06d", temp);
		return accountNumber;
	}

	@Override
	public List<Account> listOfAccounts() {
		return accountRepository.findAll().stream()
				.sorted();
	}

}
  