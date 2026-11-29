// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class y84 {
    public static volatile y84 a;
    public static final y84 b;

    static {
        y84 y84Var = new y84();
        Map map = Collections.EMPTY_MAP;
        b = y84Var;
    }

    public static y84 a() {
        y84 y84Var;
        dz8 dz8Var = dz8.c;
        y84 y84Var2 = a;
        if (y84Var2 != null) {
            return y84Var2;
        }
        synchronized (y84.class) {
            y84Var = a;
            if (y84Var == null) {
                Class cls = x84.a;
                y84 y84Var3 = null;
                if (cls != null) {
                    try {
                        y84Var3 = (y84) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                    } catch (Exception unused) {
                    }
                }
                y84Var = y84Var3 != null ? y84Var3 : b;
                a = y84Var;
            }
        }
        return y84Var;
    }
}
