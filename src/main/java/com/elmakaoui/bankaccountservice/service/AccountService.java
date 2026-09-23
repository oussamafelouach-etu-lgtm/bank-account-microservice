package com.elmakaoui.bankaccountservice.service;

import com.elmakaoui.bankaccountservice.dto.BankAccountRequestDTO;
import com.elmakaoui.bankaccountservice.dto.BankAccountResponseDTO;
import com.elmakaoui.bankaccountservice.entities.BankAccount;

public interface AccountService {
    BankAccountResponseDTO addAccount(BankAccountRequestDTO bankAccountDTO);
}
