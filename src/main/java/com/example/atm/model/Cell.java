package com.example.atm.model;

public class Cell {
    private final Denomination denomination;
    private int count;

    public Cell(Denomination denomination, int initialCount) {
        this.denomination = denomination;
        this.count = initialCount;
    }

    public Denomination getDenomination() {
        return denomination;
    }

    public int getCount() {
        return count;
    }

    public void add(int amount) {
        this.count += amount;
    }

    public void subtract(int amount) {
        if (amount > count) {
            throw new IllegalStateException("Недостаточно банкнот в ячейке " + denomination);
        }
        this.count -= amount;
    }

    public int getTotalAmount() {
        return count * denomination.getValue();
    }
}