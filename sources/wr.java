// default package

import android.os.Looper;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class wr extends q5f {
    public static volatile wr b;
    public final de3 a = new de3();

    public static wr a() {
        if (b != null) {
            return b;
        }
        synchronized (wr.class) {
            if (b == null) {
                b = new wr();
            }
        }
        return b;
    }

    public final void b(Runnable runnable) {
        de3 de3Var = this.a;
        if (de3Var.c == null) {
            synchronized (de3Var.a) {
                if (de3Var.c == null) {
                    de3Var.c = de3.a(Looper.getMainLooper());
                }
            }
        }
        de3Var.c.post(runnable);
    }
}
