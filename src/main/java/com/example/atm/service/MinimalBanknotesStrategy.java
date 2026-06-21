package com.example.atm.service;

import com.example.atm.model.Cell;
import com.example.atm.model.Denomination;

import java.util.*;

public class MinimalBanknotesStrategy implements WithdrawalStrategy {

    @Override
    public Map<Denomination, Integer> calculate(Map<Denomination, Cell> cells, int amount) {
        Map<Denomination, Integer> result = new LinkedHashMap<>();
        int remaining = amount;

        // Сортируем номиналы от большего к меньшему
        List<Denomination> denominations = Arrays.stream(Denomination.values())
                .sorted((a, b) -> b.getValue() - a.getValue())
                .toList();

        for (Denomination den : denominations) {
            Cell cell = cells.get(den);
            if (cell.getCount() == 0) continue;

            int nominal = den.getValue();
            int canTake = Math.min(remaining / nominal, cell.getCount());

            if (canTake > 0) {
                result.put(den, canTake);
                remaining -= canTake * nominal;
            }

            if (remaining == 0) break;
        }

        if (remaining != 0) {
            throw new IllegalArgumentException("Невозможно выдать сумму " + amount);
        }

        return result;
    }
}