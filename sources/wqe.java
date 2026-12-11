// default package

import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class wqe {
    public static int a(int i) {
        if (i >= 100 || i < 0) {
            return i;
        }
        if (wcf.G == null) {
            wcf.G = new wcf((byte) 15);
        }
        return Integer.parseInt(String.format(Locale.US, "%s%02d", ku2.m(2, 0, String.valueOf(Calendar.getInstance().get(1))), Integer.valueOf(i)));
    }
}
