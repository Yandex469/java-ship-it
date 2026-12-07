package ru.yandex.practicum.delivery.parcel;

import ru.yandex.practicum.delivery.interfaces.Trackable;

/**
 * Класс "Хрупкая посылка" наследник класса "Посылка".
 */
public class PerishableParcel extends Parcel implements Trackable {

    /**
     * Конструктор класса.
     * @param description Описание.
     * @param weight Вес.
     * @param deliveryAddress Адрес доставки.
     * @param sendDay День отправления.
     */
    public PerishableParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    /**
     * Метод упаковки хрупкой посылки.
     */
    @Override
    public void packageItem() {
        System.out.printf("Посылка %s обёрнута в защитную плёнку%n", getDescription());
        System.out.printf("Посылка %s упакована!%n", getDescription());
    }

    /**
     * Вычисление стоимости Хрупкой посылки.
     * @return Стоимость.
     */
    @Override
    public int calculateDeliveryCost() {
        return getWeight() * BASE_COST_FOR_PERISHABLE_PARCEL;
    }

    @Override
    public void reportStatus(String newLocation) {
        System.out.printf("Хрупкая посылка %s изменила местоположение на %s%n",
                getDescription(), newLocation);
    }
}
