// default package

import android.os.Looper;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wr extends p5f {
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
