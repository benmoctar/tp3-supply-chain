package fr.univ_amu.fr.formation.m1info.secapp.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ValueTest {

    @Test
    void getValue() {
        Operator op = new Value(5.0);
        assertEquals(5.0, op.getValue());
    }
}