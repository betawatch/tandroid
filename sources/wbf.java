// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class wbf {
    public static volatile wbf a;
    public static volatile wbf b;
    public static final wbf c;

    static {
        wbf wbfVar = new wbf();
        Map map = Collections.EMPTY_MAP;
        c = wbfVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (wbf.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
