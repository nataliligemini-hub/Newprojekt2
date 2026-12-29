package org.example;

public class Main {
    public static void main(String[] args) {

        // Объявляем переменные для входных данных и параметров программы
        int ticketPrice = 13_676; // стоимость билета в рублях
        int rublesForMile = 20;   // рублей на одну бонусную милю

        // Рассчитываем количество бонусных миль
        int miles = ticketPrice / rublesForMile;

        // Выводим результат на экран
        System.out.println("Начислено бонусных миль: " + miles);
    }
}