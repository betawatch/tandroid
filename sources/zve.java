// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class zve {
    public static volatile zve a;
    public static volatile zve b;
    public static final zve c;

    static {
        zve zveVar = new zve();
        Map map = Collections.EMPTY_MAP;
        c = zveVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (zve.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
