// default package

import android.os.Bundle;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class yw6 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = pjf.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static yw6 a(Bundle bundle) {
        Bundle p = pjf.p(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (p == null) {
            p = Bundle.EMPTY;
        }
        yw6 yw6Var = new yw6();
        new Bundle(p);
        return yw6Var;
    }
}
