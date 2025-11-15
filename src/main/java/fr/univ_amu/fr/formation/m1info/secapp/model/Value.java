package fr.univ_amu.fr.formation.m1info.secapp.model;

/**
 * One value (unitary operator)
 */
public class Value implements Operator{

    private final double value;

    /**
     * Constructor
     * @param value the value of the operation
     */
    public Value(double value) {
        this.value = value;
    }

    @Override
    public double getValue() {
        return value;
    }
}
