package fr.univ_amu.fr.formation.m1info.secapp.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MultiplicationTest {

    @Test
    void getValue() {
        Operator op = new Multiplication(new Value(4.0), new Value(2.0));
        assertEquals(8.0, op.getValue());
    }
}