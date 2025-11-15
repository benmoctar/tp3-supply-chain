package fr.univ_amu.fr.formation.m1info.secapp.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DivisionTest {

    @Test
    void getValue() {
        Operator op = new Division(new Value(5),  new Value(15));
        assertEquals(4.0, op.getValue());
    }
}