package techstore.util;

import java.text.NumberFormat;
import java.util.Locale;

public final class FormatadorUtil {
    private static final Locale PT_BR = new Locale("pt", "BR");

    private FormatadorUtil() {
    }

    public static String formatarMoeda(double valor) {
        return NumberFormat.getCurrencyInstance(PT_BR).format(valor);
    }
}
