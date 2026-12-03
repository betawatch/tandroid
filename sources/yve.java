// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
