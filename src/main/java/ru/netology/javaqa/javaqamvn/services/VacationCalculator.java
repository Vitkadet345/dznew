package ru.netology.javaqa.javaqamvn.services;

public class VacationCalculator {
    // Метод для расчета количества месяцев отдыха
    public int calculateVacations(int income, int expenses, int threshold) {
        int count = 0;    // счетчик месяцев отдыха
        int money = 0;    // текущий баланс денег

        // Итерация по всем 12 месяцам
        for (int month = 0; month < 12; month++) {
            if (money >= threshold) {
                // Если денег достаточно для отдыха
                count++;                  // увеличиваем счетчик отдыха
                money -= expenses;        // вычитаем обязательные траты
                money /= 3;              // делим остаток на 3 (траты на отдых)
            } else {
                // Если денег недостаточно - работаем
                money += income;         // добавляем доход
                money -= expenses;       // вычитаем обязательные траты
            }
        }
        return count;
    }
}
