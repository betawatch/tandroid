// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wz7 {
    public int a;
    public int b;

    public wz7(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public static String a(int i) {
        int i2 = i % 60;
        Calendar calendar = Calendar.getInstance();
        calendar.set(0, 0, 0, ((i - i2) / 60) % 24, i2);
        rf6 D0 = rf6.D0();
        if (D0.c == null) {
            synchronized (D0) {
                if (D0.c == null) {
                    Locale locale = D0.y;
                    if (locale == null) {
                        locale = Locale.getDefault();
                    }
                    String language = locale.getLanguage();
                    if (language == null) {
                        language = "en";
                    }
                    String lowerCase = language.toLowerCase();
                    if (!lowerCase.toLowerCase().equals("ar") && !lowerCase.toLowerCase().equals("ko")) {
                        locale = Locale.US;
                    }
                    boolean z = rf6.c0;
                    D0.c = rf6.k(z ? "HH:mm" : "h:mm a", z ? "HH:mm" : "h:mm a", locale);
                }
            }
        }
        String format = D0.c.format(calendar.getTime());
        return i > 1440 ? rf6.a0(null, null, 2131752691, format) : format;
    }

    public final String toString() {
        return a(this.a) + " - " + a(this.b);
    }
}
