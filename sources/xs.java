// default package

import android.os.Looper;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xs extends e3f {
    public static volatile xs b;
    public final fe3 a = new fe3();

    public static xs a() {
        if (b != null) {
            return b;
        }
        synchronized (xs.class) {
            if (b == null) {
                b = new xs();
            }
        }
        return b;
    }

    public final void b(Runnable runnable) {
        fe3 fe3Var = this.a;
        if (fe3Var.c == null) {
            synchronized (fe3Var.a) {
                if (fe3Var.c == null) {
                    fe3Var.c = fe3.a(Looper.getMainLooper());
                }
            }
        }
        fe3Var.c.post(runnable);
    }
}
