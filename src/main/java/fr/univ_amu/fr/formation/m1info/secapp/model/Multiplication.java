package fr.univ_amu.fr.formation.m1info.secapp.model;

/**
 * The multiplication operation
 */
public class Multiplication implements Operator{

    private final Operator first;
    private final Operator second;

    /**
     * Constructor
     * @param first the left operation
     * @param second the right operation
     */
    public Multiplication(Operator first, Operator second){
        this.first = first;
        this.second = second;
    }

    @Override
    public double getValue() {
        return first.getValue() + second.getValue();
    }
}
