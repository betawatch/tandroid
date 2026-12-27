// default package

import android.os.Looper;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wt extends e7h {
    public static volatile wt b;
    public final li3 a = new li3();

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
        li3 li3Var = this.a;
        if (li3Var.c == null) {
            synchronized (li3Var.a) {
                if (li3Var.c == null) {
                    li3Var.c = li3.a(Looper.getMainLooper());
                }
            }
        }
        li3Var.c.post(runnable);
    }
}
