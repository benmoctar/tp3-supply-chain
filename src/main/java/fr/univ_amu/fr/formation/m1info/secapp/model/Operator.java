package fr.univ_amu.fr.formation.m1info.secapp.model;

/**
 * Interface for the different operators
 */
public interface Operator {

    /**
     * Get the value from a given operation
     * @return the computed value
     */
    default double getValue() {
        return 0.0;
    }

}
