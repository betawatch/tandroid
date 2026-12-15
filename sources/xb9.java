// default package

import android.os.Bundle;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class xb9 {
    public static final String a;

    static {
        String str = smc.a;
        a = "0";
    }

    public static xb9 a(Bundle bundle) {
        String str = a;
        int i = bundle.getInt(str, -1);
        if (i == 0) {
            String str2 = hm5.d;
            o7f.f(bundle.getInt(str, -1) == 0);
            return bundle.getBoolean(hm5.d, false) ? new hm5(bundle.getBoolean(hm5.e, false)) : new hm5();
        }
        if (i == 1) {
            String str3 = nf8.c;
            o7f.f(bundle.getInt(str, -1) == 1);
            float f = bundle.getFloat(nf8.c, -1.0f);
            return f == -1.0f ? new nf8() : new nf8(f);
        }
        if (i == 2) {
            String str4 = d5b.d;
            o7f.f(bundle.getInt(str, -1) == 2);
            int i2 = bundle.getInt(d5b.d, 5);
            float f2 = bundle.getFloat(d5b.e, -1.0f);
            return f2 == -1.0f ? new d5b(i2) : new d5b(i2, f2);
        }
        if (i != 3) {
            ji6.j(ss9.j(i, "Unknown RatingType: "));
            return null;
        }
        String str5 = v1c.d;
        o7f.f(bundle.getInt(str, -1) == 3);
        return bundle.getBoolean(v1c.d, false) ? new v1c(bundle.getBoolean(v1c.e, false)) : new v1c();
    }

    public abstract boolean b();

    public abstract Bundle c();
}
