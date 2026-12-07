package ru.yandex.practicum.delivery.parcel;

/**
 * Класс "Скоропортящиеся посылка" наследник "Посылка"
 */
public class FragileParcel extends Parcel {
    private final int timeToLive;

    /**
     * Конструктор класса.
     * @param description Описание.
     * @param weight Вес.
     * @param deliveryAddress Адрес доставки.
     * @param sendDay День отправления.
     * @param timeToLive Срок годности в днях.
     */
    public FragileParcel(String description, int weight,
                         String deliveryAddress, int sendDay, int timeToLive) {
        super(description, weight, deliveryAddress, sendDay);
        this.timeToLive = timeToLive;
    }

    /**
     * Метод упаковки скоропортящиеся посылки.
     */
    @Override
    public void packageItem() {
        System.out.printf("Посылка %s упакована!%n", getDescription());
    }

    /**
     * Вычисление стоимости Скоропортящиеся посылки.
     * @return Стоимость.
     */
    @Override
    public int calculateDeliveryCost() {
        return getWeight() * BASE_COST_FOR_FRAGILE_PARCEL;
    }

    /**
     * Метод, говорящий - испортилось содержимое посылки или нет.
     * @param currentDay Текущий день.
     * @return Логическое выражение - годен или нет.
     */
    public boolean isExpired(int currentDay) {
        if (timeToLive + getSendDay() >= currentDay) {
            return false;
        } else {
            return true;
        }
    }
}
