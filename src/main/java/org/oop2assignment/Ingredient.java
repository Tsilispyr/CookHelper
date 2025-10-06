package org.oop2assignment;

import java.util.Objects;

public class Ingredient implements Measurable {

    private String name;
    private double quantity;
    private String unit;

    public Ingredient(String name, double quantity, String unit) {
        this.name = name;
        this.quantity = quantity;
        standardizeBasedUnit(unit);
    }

    @Override
    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    @Override
    public double getQuantity() {
        return quantity;
    }

    @Override
    public void setUnit(String unit) {
        this.unit = unit;
    }

    @Override
    public String getUnit() {
        return unit;
    }

    @Override
    public boolean canConvertTo(String targetUnit) {
        return targetUnit.equals("gr") || targetUnit.equals("kg");
    }

    // Μέθοδος για τη μετατροπή μονάδων μέτρησης
    // Υποστηρίζει μετατροπές μεταξύ gr<->kg και ml<->lt
    @Override
    public void convertTo(String targetUnit) {
        String standardTargetUnit = UnitConvertor.standardizeUnit(targetUnit);
        String standardThisUnit = UnitConvertor.standardizeUnit(this.unit);

        if (standardThisUnit.equals("gr") && standardTargetUnit.equals("kg")) {
            quantity = quantity / 1000;
            unit = targetUnit;
        } else if (standardThisUnit.equals("kg") && standardTargetUnit.equals("gr")) {
            quantity = quantity * 1000;
            unit = targetUnit;
        } else if (standardThisUnit.equals("ml") && standardTargetUnit.equals("lt")) {
            quantity = quantity / 1000;
            unit = targetUnit;
        } else if (standardThisUnit.equals("lt") && standardTargetUnit.equals("ml")) {
            quantity = quantity * 1000;
            unit = targetUnit;
        } else {
            throw new IllegalArgumentException("Invalid conversion");
        }
    }

    public Ingredient clone(){
        return new Ingredient(name, quantity, unit);
    }

    String getName() {
        return name;
    }

    // Υλοποίηση equals για σωστή σύγκριση υλικών βάσει ονόματος και τυποποιημένης μονάδας μέτρησης
    @Override
    public boolean equals(Object obj){
        if (this==obj) return true;
        if (!(obj instanceof Ingredient)) return false;

        Ingredient other = (Ingredient) obj;
        return name.equals(other.name) && UnitConvertor.standardizeUnit(unit).equals(UnitConvertor.standardizeUnit(other.unit));
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, UnitConvertor.standardizeUnit(unit));
    }

    // Τυποποιεί τη μονάδα μέτρησης κατά την αρχικοποίηση
    private void standardizeBasedUnit(String inputUnit){
        String standardUnit = UnitConvertor.standardizeUnit(inputUnit);
        if (standardUnit.equals("kg")){
            this.quantity *= UnitConvertor.getConversionMulty("kg", "gr");
            this.unit = "gr";
        }
        else if (standardUnit.equals("lt")){
            this.quantity *= UnitConvertor.getConversionMulty("lt", "ml");
            this.unit = "ml";
        }
        else {this.unit=standardUnit;}
    }

    // Επιστρέφει κατάλληλη αναπαράσταση της ποσότητας (αυτόματη μετατροπή σε kg/lt για μεγάλες τιμές)
    public String getDisplayString(){
        if (unit.equals("gr") && quantity >= 1100){
            return String.format("%.2f kg", quantity/1000);
        }
        if (unit.equals("ml") && quantity >= 1100){
            return String.format("%.2f lt", quantity/1000);
        }
        return quantity + " " + unit;
    }
}