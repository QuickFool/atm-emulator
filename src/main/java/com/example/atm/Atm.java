package com.example.atm;

import com.example.atm.model.Cell;
import com.example.atm.model.Denomination;
import com.example.atm.service.MinimalBanknotesStrategy;
import com.example.atm.service.WithdrawalStrategy;

import java.util.*;

public class Atm {

    private final Map<Denomination, Cell> cells = new EnumMap<>(Denomination.class);
    private final WithdrawalStrategy withdrawalStrategy;

    public Atm(WithdrawalStrategy withdrawalStrategy) {
        this.withdrawalStrategy = withdrawalStrategy;
        initializeCells();
    }

    private void initializeCells() {
        for (Denomination den : Denomination.values()) {
            cells.put(den, new Cell(den, 20)); // по 20 банкнот каждого номинала
        }
    }

    public void loadBanknotes(Denomination denomination, int count) {
        cells.get(denomination).add(count);
        System.out.println("Загружено " + count + " банкнот номиналом " + denomination.getValue());
    }

    public Map<Denomination, Integer> withdraw(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма должна быть положительной");
        }

        // Стратегия рассчитывает, сколько каких банкнот нужно
        Map<Denomination, Integer> toWithdraw = withdrawalStrategy.calculate(cells, amount);

        // Выполняем списание
        for (Map.Entry<Denomination, Integer> entry : toWithdraw.entrySet()) {
            cells.get(entry.getKey()).subtract(entry.getValue());
        }

        return toWithdraw;
    }

    public int getBalance() {
        return cells.values().stream()
                .mapToInt(Cell::getTotalAmount)
                .sum();
    }

    public Map<Denomination, Cell> getCells() {
        return Collections.unmodifiableMap(cells);
    }
}