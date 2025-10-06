package org.oop2assignment;

import java.util.HashMap;
import java.util.Map;

public class UnitConvertor {
    // Πίνακες αντιστοίχισης μονάδων μέτρησης
    private static final Map<String, String> WEIGHT_UNITS = new HashMap<>();
    private static final Map<String, String> VOLUME_UNITS = new HashMap<>();
    private static final Map<String, Double> CONVERSION_RATES = new HashMap<>();

    static {
        // Μονάδες βάρους
        WEIGHT_UNITS.put("gr", "gr");
        WEIGHT_UNITS.put("g", "gr");
        WEIGHT_UNITS.put("grams", "gr");
        WEIGHT_UNITS.put("γραμμαρια", "gr");
        WEIGHT_UNITS.put("γραμμάρια", "gr");
        WEIGHT_UNITS.put("γρ", "gr");
        WEIGHT_UNITS.put("kg", "kg");
        WEIGHT_UNITS.put("kilograms", "kg");
        WEIGHT_UNITS.put("κιλά", "kg");
        WEIGHT_UNITS.put("κιλα", "kg");

        // Μονάδες όγκου
        VOLUME_UNITS.put("ml", "ml");
        VOLUME_UNITS.put("milliliters", "ml");
        VOLUME_UNITS.put("lt", "lt");
        VOLUME_UNITS.put("l", "lt");
        VOLUME_UNITS.put("liters", "lt");
        VOLUME_UNITS.put("λίτρα", "lt");
        VOLUME_UNITS.put("λιτρα", "lt");

        // Συντελεστές μετατροπής
        CONVERSION_RATES.put("gr->kg", 1000.0);
        CONVERSION_RATES.put("kg->gr", 1000.0);
        CONVERSION_RATES.put("ml->lt", 1000.0);
        CONVERSION_RATES.put("lt->ml", 1000.0);
    }

    public static String standardizeUnit(String unit){
        String standardWeight= WEIGHT_UNITS.get(unit.toLowerCase());
        if (standardWeight!=null){
            return standardWeight;
        }

        String standardVolume= VOLUME_UNITS.get(unit.toLowerCase());
        if (standardVolume != null){
            return standardVolume;
        }

        return unit.toLowerCase();
    }

    public boolean isConvertable(String unit){
        String standardUnit = standardizeUnit(unit);
        return WEIGHT_UNITS.containsKey(standardUnit) || VOLUME_UNITS.containsKey(standardUnit);
    }

    public static double getConversionMulty(String fromUnit, String toUnit){
        String key = fromUnit + "->" + toUnit;
        return CONVERSION_RATES.getOrDefault(key, 1.0);
    }
}