package ru.itmo.pirsbd;

import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.longs.LongArrayList;
import java.util.ArrayList;

public final class PirsbdApp {
    private static final String MESSAGE = "Hello world";

    static class User {
        final String name;
        final int age;

        User(String name, int age) {
            this.name = name;
            this.age = age;
        }
    }

    // JIT - Just in Time
    public static void main(String... args) {
        // int i = 123;
        // /* metadata */ class Integer { int value; }

        // [123, 456, _, _]
        // [*first, *second, _, _]
        // *first = {header, 123}
        // *second = {header, 456}

        System.out.println(MESSAGE);
        var user = new User("Petya", 23);

        for (var i = 0; i < 1_000_000; i++) {
            System.out.println("-> " + foo(i, i & 0xFFFF, i * 157));
        }
    }

    private static int foo(int a, int b, int c) {
        return a + b * c;
    }
}
