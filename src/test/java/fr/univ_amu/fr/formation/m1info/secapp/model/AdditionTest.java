package fr.univ_amu.fr.formation.m1info.secapp.model;

import static org.junit.jupiter.api.Assertions.*;

class AdditionTest {

    @org.junit.jupiter.api.Test
    void getValue() {
        Operator op = new Addition(new Value(2.0), new Value(3.0));
        assertEquals(5.0, op.getValue());
    }
}