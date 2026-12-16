package io.github.derthworks.citizensscale;

// Minecraft clamps the scale attribute to this range.
public final class Size {
    public static final double MIN = 0.0625;
    public static final double MAX = 16.0;

    private Size() {}

    public static Double parse(String text) {
        try {
            double value = Double.parseDouble(text.trim().replace(',', '.').replaceAll("[xX]$", ""));
            return Double.isFinite(value) ? value : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static boolean allowed(double value) {
        return value >= MIN && value <= MAX;
    }

    public static String format(double value) {
        String text = String.format(java.util.Locale.ROOT, "%.4f", value).replaceAll("0+$", "");
        return text.endsWith(".") ? text.substring(0, text.length() - 1) : text;
    }
}
