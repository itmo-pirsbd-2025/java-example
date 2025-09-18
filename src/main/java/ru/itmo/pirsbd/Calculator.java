package ru.itmo.pirsbd;

import java.util.concurrent.ThreadLocalRandom;

public final class Calculator {
    private final int value;

    public Calculator(int value) {
        this.value = value;
    }

    public int calculate(int other) {
        return value + other;
    }

    public int random() {
        return ThreadLocalRandom.current().nextInt(value);
    }
}
