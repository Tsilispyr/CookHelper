package org.oop2assignment;

public interface Measurable {
    // Ορισμός της ποσότητας για το μετρήσιμο αντικείμενο
    void setQuantity(double quantity);

    // Επιστροφή της τρέχουσας ποσότητας
    double getQuantity();

    // Ορισμός της μονάδας μέτρησης με έλεγχο εγκυρότητας
    void setUnit(String unit);

    // Επιστροφή της τρέχουσας μονάδας μέτρησης
    String getUnit();

    // Έλεγχος αν η τρέχουσα μονάδα μπορεί να μετατραπεί στη ζητούμενη
    boolean canConvertTo(String targetUnit);

    // Μετατροπή της τρέχουσας μονάδας και ποσότητας στη νέα μονάδα
    void convertTo(String targetUnit);
}