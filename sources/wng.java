// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class wng {
    public static jc3 a(hs9 hs9Var, String str, dj9 dj9Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = b9h.d(str, dj9Var.c);
        long j = dj9Var.a;
        long j2 = dj9Var.b;
        String a = hs9Var.a();
        if (a == null) {
            a = b9h.d(((pj0) hs9Var.b.get(0)).a, dj9Var.c).toString();
        }
        String str2 = a;
        v2h.l(d, "The uri must be set.");
        return new jc3(d, 1, null, zp9.h, j, j2, str2, i);
    }
}
