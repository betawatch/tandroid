// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class yue {
    public static da3 a(tm9 tm9Var, String str, od9 od9Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = ygf.d(str, od9Var.c);
        long j = od9Var.a;
        long j2 = od9Var.b;
        String b = tm9Var.b();
        if (b == null) {
            b = ygf.d(((gi0) tm9Var.b.get(0)).a, od9Var.c).toString();
        }
        String str2 = b;
        vaf.l(d, "The uri must be set.");
        return new da3(d, 1, null, lk9.h, j, j2, str2, i);
    }
}
