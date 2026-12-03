// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class w94 {
    public static volatile w94 a;
    public static final w94 b;

    static {
        w94 w94Var = new w94();
        Map map = Collections.EMPTY_MAP;
        b = w94Var;
    }

    public static w94 a() {
        w94 w94Var;
        x19 x19Var = x19.c;
        w94 w94Var2 = a;
        if (w94Var2 != null) {
            return w94Var2;
        }
        synchronized (w94.class) {
            w94Var = a;
            if (w94Var == null) {
                Class cls = v94.a;
                w94 w94Var3 = null;
                if (cls != null) {
                    try {
                        w94Var3 = (w94) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                w94Var = w94Var3 != null ? w94Var3 : b;
                a = w94Var;
            }
        }
        return w94Var;
    }
}
