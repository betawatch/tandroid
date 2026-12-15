// default package

import android.os.Looper;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ws extends cbf {
    public static volatile ws b;
    public final sf3 a = new sf3();

    public static ws a() {
        if (b != null) {
            return b;
        }
        synchronized (ws.class) {
            if (b == null) {
                b = new ws();
            }
        }
        return b;
    }

    public final void b(Runnable runnable) {
        sf3 sf3Var = this.a;
        if (sf3Var.c == null) {
            synchronized (sf3Var.a) {
                if (sf3Var.c == null) {
                    sf3Var.c = sf3.a(Looper.getMainLooper());
                }
            }
        }
        sf3Var.c.post(runnable);
    }
}
