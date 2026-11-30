// default package

import android.os.Looper;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xr extends m4f {
    public static volatile xr b;
    public final jd3 a = new jd3();

    public static xr a() {
        if (b != null) {
            return b;
        }
        synchronized (xr.class) {
            if (b == null) {
                b = new xr();
            }
        }
        return b;
    }

    public final void b(Runnable runnable) {
        jd3 jd3Var = this.a;
        if (jd3Var.c == null) {
            synchronized (jd3Var.a) {
                if (jd3Var.c == null) {
                    jd3Var.c = jd3.a(Looper.getMainLooper());
                }
            }
        }
        jd3Var.c.post(runnable);
    }
}
