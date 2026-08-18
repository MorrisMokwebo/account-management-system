package com.mainstream.accountmanagementsystem.common.util;

import java.math.BigDecimal;

public class AccountUtil {

    public static boolean isAmountGreaterThanZero(BigDecimal amount) {
        return amount.compareTo(new BigDecimal(0)) > 0;
    }


    public static boolean hasSufficientFunds(BigDecimal amount, BigDecimal balance){
        return  balance.compareTo(new BigDecimal(0)) > 0 && balance.compareTo(amount) > 0;
    }



}
