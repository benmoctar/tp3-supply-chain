package fr.univ_amu.fr.formation.m1info.secapp.model;

/**
 * Addition operation
 */
public class Addition implements Operator{

    private final Operator op1;
    private final Operator op2;

    /**
     * Constructor
     * @param op1 the left operation
     * @param op2 the right operation
     */
    public Addition(Operator op1,  Operator op2) {
        this.op1 = op1;
        this.op2 = op2;
    }

    @Override
    public double getValue() {
        return op1.getValue() + op2.getValue();
    }
}
