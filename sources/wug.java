// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wug {
    public static volatile wug a;
    public static volatile wug b;
    public static final wug c;

    static {
        wug wugVar = new wug();
        Map map = Collections.EMPTY_MAP;
        c = wugVar;
    }

    public static void a() {
        if (a == null) {
            synchronized (wug.class) {
                if (a == null) {
                    a = c;
                }
            }
        }
    }
}
