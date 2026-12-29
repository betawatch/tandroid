// default package

import android.os.Bundle;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class w07 {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;

    static {
        String str = lbf.a;
        a = "0";
        b = "1";
        c = "2";
        d = "3";
    }

    public static w07 a(Bundle bundle) {
        Bundle p = lbf.p(bundle.getBundle(a));
        bundle.getBoolean(b, false);
        bundle.getBoolean(c, false);
        bundle.getBoolean(d, false);
        if (p == null) {
            p = Bundle.EMPTY;
        }
        w07 w07Var = new w07();
        new Bundle(p);
        return w07Var;
    }
}
