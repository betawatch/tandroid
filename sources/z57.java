// default package

import android.os.Bundle;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class z57 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = ufe.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static z57 a(Bundle bundle) {
        Bundle p = ufe.p(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (p == null) {
            p = Bundle.EMPTY;
        }
        z57 z57Var = new z57();
        new Bundle(p);
        return z57Var;
    }
}
