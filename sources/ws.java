// default package

import android.os.Looper;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ws extends mef {
    public static volatile ws b;
    public final pf3 a = new pf3();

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
        pf3 pf3Var = this.a;
        if (pf3Var.c == null) {
            synchronized (pf3Var.a) {
                if (pf3Var.c == null) {
                    pf3Var.c = pf3.a(Looper.getMainLooper());
                }
            }
        }
        pf3Var.c.post(runnable);
    }
}
