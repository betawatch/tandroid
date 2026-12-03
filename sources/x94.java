// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class x94 {
    public static volatile x94 a;
    public static final x94 b;

    static {
        x94 x94Var = new x94();
        Map map = Collections.EMPTY_MAP;
        b = x94Var;
    }

    public static x94 a() {
        x94 x94Var;
        y19 y19Var = y19.c;
        x94 x94Var2 = a;
        if (x94Var2 != null) {
            return x94Var2;
        }
        synchronized (x94.class) {
            x94Var = a;
            if (x94Var == null) {
                Class cls = w94.a;
                x94 x94Var3 = null;
                if (cls != null) {
                    try {
                        x94Var3 = (x94) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                x94Var = x94Var3 != null ? x94Var3 : b;
                a = x94Var;
            }
        }
        return x94Var;
    }
}
