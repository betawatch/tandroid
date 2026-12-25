// default package

import android.os.Looper;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class yt extends enf {
    public static volatile yt b;
    public final ti3 a = new ti3();

    public static yt a() {
        if (b != null) {
            return b;
        }
        synchronized (yt.class) {
            if (b == null) {
                b = new yt();
            }
        }
        return b;
    }

    public final void b(Runnable runnable) {
        ti3 ti3Var = this.a;
        if (ti3Var.c == null) {
            synchronized (ti3Var.a) {
                if (ti3Var.c == null) {
                    ti3Var.c = ti3.a(Looper.getMainLooper());
                }
            }
        }
        ti3Var.c.post(runnable);
    }
}
