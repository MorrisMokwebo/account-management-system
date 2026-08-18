package com.mainstream.accountmanagementsystem.strategy;

import com.mainstream.accountmanagementsystem.common.TransactionType;
import com.mainstream.accountmanagementsystem.exception.AccountTransactionStrategyNotFoundException;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class AccountTransactionContext {

    private final Map<TransactionType, AccountTransactionStrategy> strategyMap;

    public AccountTransactionContext(List<AccountTransactionStrategy> strategies) {
        this.strategyMap = strategies.stream().collect(Collectors.toMap(AccountTransactionStrategy::getTransactionType, Function.identity()));
    }

    public AccountTransactionStrategy getStrategy(TransactionType type) {
        AccountTransactionStrategy strategy = strategyMap.get(type);

        if (strategy == null) {
            throw new AccountTransactionStrategyNotFoundException("Transaction type not supported");
        }

        return strategy;
    }

}
