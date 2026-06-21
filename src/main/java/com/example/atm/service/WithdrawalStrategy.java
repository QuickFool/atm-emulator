package com.example.atm.service;

import com.example.atm.model.Cell;
import com.example.atm.model.Denomination;

import java.util.Map;

public interface WithdrawalStrategy {

    /**
     * Возвращает карту: сколько банкнот каждого номинала нужно выдать
     */
    Map<Denomination, Integer> calculate(Map<Denomination, Cell> cells, int amount);
}