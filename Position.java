/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Admin
 */
public class Position {
    private String idPosition;
    private String namPosition;
    private Double allowance;

    public Position() {
    }

    public Position(String idPosition, String namPosition, Double allowance) {
        this.idPosition = idPosition;
        this.namPosition = namPosition;
        this.allowance = allowance;
    }

    public String getIdPosition() {
        return idPosition;
    }

    public void setIdPosition(String idPosition) {
        this.idPosition = idPosition;
    }

    public String getNamPosition() {
        return namPosition;
    }

    public void setNamPosition(String namPosition) {
        this.namPosition = namPosition;
    }

    public Double getAllowance() {
        return allowance;
    }

    public void setAllowance(Double allowance) {
        this.allowance = allowance;
    }

    @Override
    public String toString() {
        return "Position{" + "idPosition=" + idPosition + ", namPosition=" + namPosition + ", allowance=" + allowance + '}';
    }
    
}
