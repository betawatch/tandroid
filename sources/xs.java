// default package

import android.os.Looper;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xs extends zlf {
    public static volatile xs b;
    public final qh3 a = new qh3();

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
        qh3 qh3Var = this.a;
        if (qh3Var.c == null) {
            synchronized (qh3Var.a) {
                if (qh3Var.c == null) {
                    qh3Var.c = qh3.a(Looper.getMainLooper());
                }
            }
        }
        qh3Var.c.post(runnable);
    }
}
