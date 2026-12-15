// default package

import android.os.Looper;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ws extends ebf {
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
