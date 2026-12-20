package edu.vsu.uis;

/**
 * Административный сотрудник университета.
 */
public class AdministrativeEmployee extends Employee {

    public AdministrativeEmployee(int ssNo, String name, String email) {
        super(ssNo, name, email);
    }

    @Override
    public String getRole() {
        return "Административный сотрудник";
    }
}
