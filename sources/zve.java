// default package

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
