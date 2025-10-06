package org.oop2assignment;

public class CookingTime implements Measurable {
    // Αποθήκευση χρόνου σε λεπτά για εσωτερική αναπαράσταση
    private double minutes;
    // Μονάδα μέτρησης (minutes ή hours)
    private String unit;

    public CookingTime(double minutes,String unit) {
        this.minutes = minutes;
        this.unit=unit;
    }

    @Override
    public void setQuantity(double minutes) {
        this.minutes = minutes;
    }

    @Override
    public double getQuantity() {
        return minutes;
    }

    // Επικύρωση ότι η μονάδα μέτρησης είναι έγκυρη (μόνο minutes ή hours)
    @Override
    public void setUnit(String unit) {
        if (!unit.equalsIgnoreCase("minutes") && !unit.equalsIgnoreCase("hours")) {
            throw new IllegalArgumentException("Invalid unit");
        }
        this.unit = unit.toLowerCase();
    }

    @Override
    public String getUnit() {
        return unit;
    }

    // Έλεγχος αν η μονάδα μέτρησης μπορεί να μετατραπεί στη ζητούμενη
    @Override
    public boolean canConvertTo(String targetUnit) {
        return targetUnit.equalsIgnoreCase("minutes") || targetUnit.equalsIgnoreCase("hours");
    }

    // Μετατροπή μεταξύ ωρών και λεπτών με διατήρηση της ακρίβειας
    @Override
    public void convertTo(String targetUnit) {
        if (unit.equals("minutes") && targetUnit.equals("hours")) {
            minutes = minutes / 60;
            unit = targetUnit;
        } else if (unit.equals("hours") && targetUnit.equals("minutes")) {
            minutes = minutes * 60;
            unit = targetUnit;
        } else {
            throw new IllegalArgumentException("Invalid conversion");
        }
    }
}