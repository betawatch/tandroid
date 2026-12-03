// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class yve {
    public static volatile yve a;
    public static volatile yve b;
    public static final yve c;

    static {
        yve yveVar = new yve();
        Map map = Collections.EMPTY_MAP;
        c = yveVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (yve.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
