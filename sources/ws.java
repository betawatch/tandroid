// default package

import android.os.Looper;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ws extends gbf {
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
