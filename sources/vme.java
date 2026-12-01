// default package

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class vme {
    public static t83 a(pg9 pg9Var, String str, d79 d79Var, int i) {
        Map map = Collections.EMPTY_MAP;
        Uri d = z7f.d(str, d79Var.c);
        long j = d79Var.a;
        long j2 = d79Var.b;
        String a = pg9Var.a();
        if (a == null) {
            a = z7f.d(((hh0) pg9Var.b.get(0)).a, d79Var.c).toString();
        }
        String str2 = a;
        x1f.l(d, "The uri must be set.");
        return new t83(d, 1, null, he9.h, j, j2, str2, i);
    }
}
