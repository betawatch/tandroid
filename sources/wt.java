// default package

import android.os.Looper;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wt extends r8h {
    public static volatile wt b;
    public final mi3 a = new mi3();

    public static wt a() {
        if (b != null) {
            return b;
        }
        synchronized (wt.class) {
            if (b == null) {
                b = new wt();
            }
        }
        return b;
    }

    public final void b(Runnable runnable) {
        mi3 mi3Var = this.a;
        if (mi3Var.c == null) {
            synchronized (mi3Var.a) {
                if (mi3Var.c == null) {
                    mi3Var.c = mi3.a(Looper.getMainLooper());
                }
            }
        }
        mi3Var.c.post(runnable);
    }
}
