// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
