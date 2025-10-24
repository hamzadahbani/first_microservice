package com.example.bankaccountservice.services;

import com.example.bankaccountservice.dtos.BankAccountRequestDTO;
import com.example.bankaccountservice.dtos.BankAccountResponseDTO;

public interface AccountService {
    BankAccountResponseDTO addAccount(BankAccountRequestDTO bankAccountDTO);

    BankAccountResponseDTO updateAccount(String id, BankAccountRequestDTO bankAccountDTO);
}
