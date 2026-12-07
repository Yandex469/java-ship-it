package ru.yandex.practicum;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.parcel.*;

public class CalculatingTheCostOfParcelTest {
    private static StandardParcel standardParcel;
    private static FragileParcel fragileParcel;
    private static PerishableParcel perishableParcel;

    @BeforeAll
    public static void beforeAll() {
        standardParcel = new StandardParcel("A1", 1,
                "B1", 1);
        fragileParcel = new FragileParcel("A2", 1, "B2",
                2, 10);
        perishableParcel = new PerishableParcel("A3", 1,
                "B3", 3);
    }

    @Test
    public void CalculatingTheCostOfStandardParcel() {
        Assertions.assertEquals(2, standardParcel.calculateDeliveryCost());
    }

    @Test
    public void CalculatingTheCostOfFragileParcel() {
        Assertions.assertEquals(3, fragileParcel.calculateDeliveryCost());
    }

    @Test
    public void CalculatingTheCostOfPerishableParcel() {
        Assertions.assertEquals(4, perishableParcel.calculateDeliveryCost());
    }
}
