package com.example.ex_14_1;

import com.example.ex_14_1.model.Account;
import com.example.ex_14_1.repository.AccountRepository;
import com.example.ex_14_1.service.TransferService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.BDDMockito;
import org.mockito.Mockito;

import java.math.BigDecimal;
import java.util.Optional;

import static org.awaitility.Awaitility.given;
import static org.mockito.BDDMockito.willReturn;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

public class TransferServiceUnitTests {

    @Test
    @DisplayName("Test the amount is transferred " +
    " from one account to another")
    public void moneyTransferHappyFlow() {

        AccountRepository accountRepository = mock(AccountRepository.class);
        TransferService transferService = new TransferService(accountRepository);

        Account sender = new Account();
        sender.setId(1L);
        sender.setAmount(new BigDecimal(1000));

        Account destination = new Account();
        destination.setId(2L);
        destination.setAmount(new BigDecimal(1000));

        BDDMockito.given(accountRepository.findById(sender.getId()))
            .willReturn(Optional.of(sender));
        BDDMockito.given(accountRepository.findById(destination.getId()))
            .willReturn(Optional.of(destination));

        transferService.transferMoney(
                sender.getId(),
                destination.getId(),
                new BigDecimal(100)
        );

        verify(accountRepository)
                .changeAmount(1L, new BigDecimal(900));
        verify(accountRepository)
                .changeAmount(2L, new BigDecimal(1100));

    }

}
