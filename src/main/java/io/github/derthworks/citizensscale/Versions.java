package io.github.derthworks.citizensscale;

public final class Versions {
    private Versions() {}

    // "1.10.0" > "1.9.2". Anything after a dash or plus is ignored.
    public static int compare(String a, String b) {
        String[] x = clean(a).split("\\."), y = clean(b).split("\\.");
        for (int i = 0; i < Math.max(x.length, y.length); i++) {
            int d = Integer.compare(part(x, i), part(y, i));
            if (d != 0) return d;
        }
        return 0;
    }

    public static boolean newer(String candidate, String current) {
        return compare(candidate, current) > 0;
    }

    private static String clean(String v) {
        return v.trim().replaceFirst("^[vV]", "").split("[-+ ]")[0];
    }

    private static int part(String[] parts, int i) {
        if (i >= parts.length) return 0;
        try {
            return Integer.parseInt(parts[i].replaceAll("\\D.*$", ""));
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
