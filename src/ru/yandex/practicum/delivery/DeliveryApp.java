package ru.yandex.practicum.delivery;

import ru.yandex.practicum.delivery.boxes.ParcelBox;
import ru.yandex.practicum.delivery.interfaces.Trackable;
import ru.yandex.practicum.delivery.parcel.FragileParcel;
import ru.yandex.practicum.delivery.parcel.Parcel;
import ru.yandex.practicum.delivery.parcel.PerishableParcel;
import ru.yandex.practicum.delivery.parcel.StandardParcel;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

/**
 * Класс "Приложение для доставки".
 */
public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Parcel> allParcels = new ArrayList<>();
    private static final List<Trackable> allTrackables = new ArrayList<>();

    static ParcelBox<StandardParcel> standardParcelBox = new ParcelBox<>(10);
    static ParcelBox<FragileParcel> fragileParcelBox = new ParcelBox<>(10);
    static ParcelBox<PerishableParcel> perishableParcelBox = new ParcelBox<>(10);

    /**
     * Главный метод.
     * @param args Аргумент.
     */
    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 4:
                    System.out.println("Введите новое местоположение:");
                    String newLocation = scanner.nextLine();
                    for(Trackable trackable : allTrackables) {
                        trackable.reportStatus(newLocation);
                    }
                    break;
                case 5:
                    showParcelsBox();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    /**
     * Главное меню.
     */
    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 - Указать новое местоположение (для посылок с Трекером)");
        System.out.println("5 - Показать содержимое коробки");
        System.out.println("0 — Завершить");
    }

    /**
     * Меню для выбора типа посылки.
     */
    private static void showParcelsTypes() {
        System.out.println("Выберите тип:");
        System.out.println("1 - Стандартная");
        System.out.println("2 - Скоропортящиеся");
        System.out.println("3 - Хрупкая");
    }

    /**
     * Добавление посылки.
     */
    private static void addParcel() {
        showParcelsTypes();
        int choice = Integer.parseInt(scanner.nextLine());

        switch (choice) {
            case 1:
                System.out.println("Введите краткое описание:");
                String descriptionForStandard = scanner.nextLine();

                System.out.println("Введите вес (целым числом в кг):");
                int weightForStandard = Integer.parseInt(scanner.nextLine());

                System.out.println("Введите адрес доставки:");
                String addressForStandard = scanner.nextLine();

                System.out.println("Введите день отправления:");
                int sendDayForStandard =  Integer.parseInt(scanner.nextLine());

                StandardParcel standardParcel = new StandardParcel(
                        descriptionForStandard, weightForStandard,
                        addressForStandard, sendDayForStandard);
                allParcels.add(standardParcel);
                standardParcelBox.addParcel(standardParcel);
                break;
            case 2:
                System.out.println("Введите краткое описание:");
                String descriptionForFragile = scanner.nextLine();

                System.out.println("Введите вес (целым числом в кг):");
                int weightForFragile = Integer.parseInt(scanner.nextLine());

                System.out.println("Введите адрес доставки:");
                String addressForFragile = scanner.nextLine();

                System.out.println("Введите день отправления:");
                int sendDayForFragile =  Integer.parseInt(scanner.nextLine());

                System.out.println("Введите срок годности в днях (целое число):");
                int timeToLiveForFragile =  Integer.parseInt(scanner.nextLine());

                FragileParcel fragileParcel = new FragileParcel(
                        descriptionForFragile, weightForFragile,
                        addressForFragile, sendDayForFragile,  timeToLiveForFragile);
                allParcels.add(fragileParcel);
                fragileParcelBox.addParcel(fragileParcel);
                break;
            case 3:
                System.out.println("Введите краткое описание:");
                String descriptionForPerishable = scanner.nextLine();

                System.out.println("Введите вес (целым числом в кг):");
                int weightForPerishable= Integer.parseInt(scanner.nextLine());

                System.out.println("Введите адрес доставки:");
                String addressForPerishable = scanner.nextLine();

                System.out.println("Введите день отправления:");
                int sendDayForPerishable =  Integer.parseInt(scanner.nextLine());

                PerishableParcel perishableParcel = new PerishableParcel(
                        descriptionForPerishable, weightForPerishable,
                        addressForPerishable, sendDayForPerishable);
                allParcels.add(perishableParcel);
                allTrackables.add(perishableParcel);
                perishableParcelBox.addParcel(perishableParcel);
                break;
            default:
                System.out.println("Некорректный ввод для числа!");
        }

    }

    /**
     * Упаковывает и отправляет все посылки.
     */
    private static void sendParcels() {
        for (Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.deliver();
        }
    }

    /**
     * Выводит конечную стоимость доставки.
     */
    private static void calculateCosts() {
        int totalCost = 0;
        for (Parcel parcel : allParcels) {
            totalCost += parcel.calculateDeliveryCost();
        }
        System.out.printf("Конечная стоимость: %d%n", totalCost);
    }

    /**
     * Вывод всех посылок из коробки определенного типа.
     */
    private static void showParcelsBox() {
        showParcelsTypes();

        int choice = Integer.parseInt(scanner.nextLine());
        switch (choice) {
            case 1:
                System.out.println(standardParcelBox.getAllParcels());
                break;
            case 2:
                System.out.println(fragileParcelBox.getAllParcels());
                break;
            case 3:
                System.out.println(perishableParcelBox.getAllParcels());
                break;
            default:
                System.out.println("Некорректный ввод для числа!");
        }
    }

}
