// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class z3f {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (c5g.I == null) {
            c5g.I = new c5g((byte) 15);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", xv2.n(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
