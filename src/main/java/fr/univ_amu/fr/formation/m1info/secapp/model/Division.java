package fr.univ_amu.fr.formation.m1info.secapp.model;

/**
 * Division operator
 */
public class Division implements Operator {

    private final Operator first;
    private final Operator second;

    /**
     * Constructor
     * @param first the top operator
     * @param second the bottom operator
     */
    public Division(Operator first, Operator second) {
        this.first = first;
        this.second = second;
    }

    @Override
    public double getValue() {
        return first.getValue() / second.getValue();
    }
}
