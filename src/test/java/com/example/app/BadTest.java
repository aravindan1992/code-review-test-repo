
package com.example.app;

import org.junit.jupiter.api.*;
public class BadTest {

    @Test
    void brokenTest() {
        assert(1 == 2); // always fails
    }
}
