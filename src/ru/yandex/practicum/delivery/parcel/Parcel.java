package ru.yandex.practicum.delivery.parcel;

/**
 * Абстрактный класс "Посылка".
 */
public abstract class Parcel {
    protected static final int BASE_COST_FOR_FRAGILE_PARCEL = 3;
    protected static final int BASE_COST_FOR_PERISHABLE_PARCEL = 4;
    protected static final int BASE_COST_FOR_STANDARD_PARCEL = 2;

    private final String description;
    private int weight;
    private String deliveryAddress;
    private int sendDay;

    /**
     * Конструктор класса "Посылка" с параметрами.
     * @param description Описание.
     * @param weight Вес.
     * @param deliveryAddress Адрес доставки.
     * @param sendDay День отправления.
     */
    public Parcel(String description, int weight, String deliveryAddress, int sendDay) {
        this.description = description;
        this.weight = weight;
        this.deliveryAddress = deliveryAddress;
        this.sendDay = sendDay;
    }

    /**
     * Геттер возвращающий описание.
     * @return Описание.
     */
    public String getDescription() {
        return description;
    }

    /**
     * Геттер возвращающий вес.
     * @return Вес.
     */
    public int getWeight() {
        return weight;
    }

    /**
     * Сеттер с параметром Вес.
     * @param weight Вес.
     */
    public void setWeight(int weight) {
        this.weight = weight;
    }

    /**
     * Геттер возвращающий адрес.
     * @return Адрес.
     */
    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    /**
     * Сеттер с параметром Адрес.
     * @param deliveryAddress Адрес доставки.
     */
    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    /**
     * Геттер возвращающий день отправления.
     * @return День отправления.
     */
    public int getSendDay() {
        return sendDay;
    }

    /**
     * Сеттер с параметром День отправления.
     * @param sendDay День отправления.
     */
    public void setSendDay(int sendDay) {
        this.sendDay = sendDay;
    }

    /**
     * Абстрактный метод для упаковывания предмета перед отправкой.
     */
    public abstract void packageItem();

    /**
     * Доставляет посылку по указанному адресу.
     */
    public void deliver() {
        System.out.printf("Посылка %s была доставлена по адресу: %s.%n", description, deliveryAddress);
    }

    /**
     * Рассчитывает стоимость доставки.
     * @return Возвращает стоимость доставки.
     */
    public abstract int calculateDeliveryCost();
}
