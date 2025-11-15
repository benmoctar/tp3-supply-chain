package fr.univ_amu.fr.formation.m1info.secapp;


import fr.univ_amu.fr.formation.m1info.secapp.model.Addition;
import fr.univ_amu.fr.formation.m1info.secapp.model.Multiplication;
import fr.univ_amu.fr.formation.m1info.secapp.model.Operator;
import fr.univ_amu.fr.formation.m1info.secapp.model.Value;

public class Main {
    public static void main(String[] args) {
        Operator op1 = new Addition(new Value(3),  new Value(4));
        System.out.println("3 + 4 = " + op1.getValue());

        Operator op2 = new Multiplication(new Value(3),  new Value(4));
        System.out.println("3 * 4 = " + op2.getValue());
    }
}