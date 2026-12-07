package ru.yandex.practicum.delivery.parcel;

/**
 * Класс "Стандартная посылка" наследник класса "Посылка".
 */
public class StandardParcel extends Parcel {

    /**
     * Конструктор класса.
     * @param description Описание.
     * @param weight Вес.
     * @param deliveryAddress Адрес доставки.
     * @param sendDay День отправления.
     */
    public StandardParcel(String description, int weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }

    /**
     * Метод упаковки стандартной посылки.
     */
    @Override
    public void packageItem() {
        System.out.printf("Посылка %s упакована!%n", getDescription());
    }

    /**
     * Вычисление стоимости Стандартной посылки.
     * @return Стоимость.
     */
    @Override
    public int calculateDeliveryCost() {
        return getWeight() * BASE_COST_FOR_STANDARD_PARCEL;
    }
}
