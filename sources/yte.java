// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class yte {
    public static volatile yte a;
    public static volatile yte b;
    public static final yte c;

    static {
        yte yteVar = new yte();
        Map map = Collections.EMPTY_MAP;
        c = yteVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (yte.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
