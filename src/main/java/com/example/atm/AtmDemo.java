package com.example.atm;

import com.example.atm.model.Denomination;
import com.example.atm.service.MinimalBanknotesStrategy;

import java.util.Arrays;
import java.util.Map;
import java.util.Scanner;

public class AtmDemo {

    public static void main(String[] args) {
        Atm atm = new Atm(new MinimalBanknotesStrategy());
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Банкомат запущен. Баланс: " + atm.getBalance() + " руб. ===\n");

        while (true) {
            System.out.println("1. Выдать деньги");
            System.out.println("2. Показать баланс");
            System.out.println("3. Загрузить банкноты");
            System.out.println("0. Выход");
            System.out.print("Выберите: ");

            int choice = scanner.nextInt();

            if (choice == 1) {
                System.out.print("Введите сумму: ");
                int amount = scanner.nextInt();
                try {
                    Map<Denomination, Integer> result = atm.withdraw(amount);
                    System.out.println("Выдано:");
                    result.forEach((den, count) ->
                            System.out.println(count + " × " + den.getValue() + " руб."));
                    System.out.println("Итого: " + amount + " руб.\n");
                } catch (Exception e) {
                    System.out.println("Ошибка: " + e.getMessage() + "\n");
                }
            }
            else if (choice == 2) {
                System.out.println("Баланс: " + atm.getBalance() + " руб.\n");
            }
            else if (choice == 3) {
                System.out.print("Введите номинал (100, 500 и т.д.): ");
                int nom = scanner.nextInt();
                System.out.print("Количество: ");
                int cnt = scanner.nextInt();
                Denomination den = Arrays.stream(Denomination.values())
                        .filter(d -> d.getValue() == nom)
                        .findFirst()
                        .orElseThrow();
                atm.loadBanknotes(den, cnt);
            }
            else if (choice == 0) {
                System.out.println("До свидания!");
                break;
            }
        }
    }
}