package ru.yandex.practicum;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.parcel.*;

public class FragileParcelTest {
    private static FragileParcel fragileParcel;

    @BeforeAll
    public static void beforeAll() {
        fragileParcel = new FragileParcel("A1", 1, "B1",
                2, 10);
    }

    @Test
    public void testIsExpiredFalseInFragileParcel() {
        Assertions.assertFalse(fragileParcel.isExpired(12));
    }

    @Test
    public void testIsExpiredTrueInFragileParcel() {
        Assertions.assertFalse(fragileParcel.isExpired(11));
    }
}
