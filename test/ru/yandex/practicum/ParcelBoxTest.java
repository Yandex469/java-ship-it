package ru.yandex.practicum;

import ru.yandex.practicum.delivery.boxes.ParcelBox;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.parcel.FragileParcel;

public class ParcelBoxTest {
    private static FragileParcel fragileParcel;
    private static ParcelBox<FragileParcel> fragileParcelParcelBoxTest;

    @BeforeEach
    public void beforeEach() {
        fragileParcelParcelBoxTest = new ParcelBox<>(5);
    }

    @Test
    public void ParcelBoxTrue() {
        fragileParcel = new FragileParcel("A1", 5, "B1",
                2, 2);
        fragileParcelParcelBoxTest.addParcel(fragileParcel);
        Assertions.assertFalse(fragileParcelParcelBoxTest.getAllParcels().isEmpty());
    }

    @Test
    public void ParcelBoxFalse() {
        fragileParcel = new FragileParcel("A1", 6, "B1",
                2, 2);
        fragileParcelParcelBoxTest.addParcel(fragileParcel);
        Assertions.assertTrue(fragileParcelParcelBoxTest.getAllParcels().isEmpty());
    }


}
