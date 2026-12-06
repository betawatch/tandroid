// default package

import android.os.Bundle;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vx6 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = dkc.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static vx6 a(Bundle bundle) {
        Bundle o = dkc.o(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (o == null) {
            o = Bundle.EMPTY;
        }
        vx6 vx6Var = new vx6();
        new Bundle(o);
        return vx6Var;
    }
}
