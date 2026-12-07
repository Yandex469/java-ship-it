package ru.yandex.practicum.delivery.interfaces;

/**
 * Интерфейс трекер доставки.
 */
public interface Trackable {

    /**
     * Метод выводящий новую локацию посылки.
     * @param newLocation Новая локация.
     */
    void reportStatus(String newLocation);
}
