package ru.yandex.practicum.delivery.boxes;

import ru.yandex.practicum.delivery.parcel.Parcel;
import java.util.ArrayList;
import java.util.List;

/**
 * Обобщенный класс коробка с посылками с параметром типа верхнего ограничения.
 * @param <T> Параметр тира с верхним ограничением Parcel.
 */
public class ParcelBox<T extends Parcel> {
    private final int maxWeight;
    private int weight;
    private final List<T> parcelBox = new ArrayList<>();

    /**
     * Конструктор класса.
     * @param maxWeight Максимальный вес коробки.
     */
    public ParcelBox(int maxWeight) {
        this.maxWeight = maxWeight;
    }

    /**
     * Добавить посылку в коробку.
     * @param parcel Посылка.
     */
    public void addParcel(T parcel) {
        if (maxWeight >= weight + parcel.getWeight()) {
            parcelBox.add(parcel);
            weight += parcel.getWeight();
        } else {
            System.out.println("Коробка переполнена!");
        }
    }

    /**
     * Вернуть список посылок.
     * @return Список посылок.
     */
    public List<T> getAllParcels() {
        return parcelBox;
    }
}
