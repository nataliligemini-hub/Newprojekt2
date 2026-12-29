package org.example;

public class Main {
    public static void main(String[] args) {

        // Входные данные
        int balance = 100;  // текущая сумма на счету клиента
        int topUp = 300;   // сумма пополнения

        // Параметр программы: 1 бонусный рубль за каждые 100 рублей пополнения
        int rublesPerBonus = 100;

        int bonus = 0; // по умолчанию бонусов нет

        // Проверяем, превысило ли пополнение порог
        if (topUp > 1000) {
            bonus = topUp / rublesPerBonus; // целочисленное деление отбрасывает «неполные» сотни
        }

        // Итоговый счёт
        int finalBalance = balance + topUp + bonus;

        // Выводим результат
        System.out.println("Бонусные рубли: " + bonus);
        System.out.println("Итоговый счёт: " + finalBalance);
    }
}