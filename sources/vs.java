// default package

import android.os.Looper;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class vs extends h9f {
    public static volatile vs b;
    public final hf3 a = new hf3();

    public static vs a() {
        if (b != null) {
            return b;
        }
        synchronized (vs.class) {
            if (b == null) {
                b = new vs();
            }
        }
        return b;
    }

    public final void b(Runnable runnable) {
        hf3 hf3Var = this.a;
        if (hf3Var.c == null) {
            synchronized (hf3Var.a) {
                if (hf3Var.c == null) {
                    hf3Var.c = hf3.a(Looper.getMainLooper());
                }
            }
        }
        hf3Var.c.post(runnable);
    }
}
