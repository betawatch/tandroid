// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class xze {
    public static volatile xze a;
    public static volatile xze b;
    public static final xze c;

    static {
        xze xzeVar = new xze();
        Map map = Collections.EMPTY_MAP;
        c = xzeVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (xze.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
