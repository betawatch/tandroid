// default package

import android.os.Bundle;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class vb9 {
    public static final String a;

    static {
        String str = pmc.a;
        a = "0";
    }

    public static vb9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = fm5.d;
            m7f.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(fm5.d, false) ? new fm5(bundle.getBoolean(fm5.e, false)) : new fm5();
        }
        if (i == 1) {
            String str3 = lf8.c;
            m7f.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(lf8.c, -1.0f);
            return f == -1.0f ? new lf8() : new lf8(f);
        }
        if (i == 2) {
            String str4 = b5b.d;
            m7f.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(b5b.d, 5);
            float f2 = bundle.getFloat(b5b.e, -1.0f);
            return f2 == -1.0f ? new b5b(i2) : new b5b(i2, f2);
        }
        if (i != 3) {
            hi6.j(qs9.j(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = t1c.d;
        m7f.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(t1c.d, false) ? new t1c(bundle.getBoolean(t1c.e, false)) : new t1c();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
