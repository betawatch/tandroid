// default package

import android.os.Looper;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xi8 {
    public final wi8 a;
    public final f84 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public xi8(f84 f84Var, wi8 wi8Var, cvb cvbVar, int i, Looper looper) {
        this.b = f84Var;
        this.a = wi8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        kze.p(!this.f);
        this.f = true;
        f84 f84Var = this.b;
        if (!f84Var.a0 && f84Var.r.getThread().isAlive()) {
            f84Var.h.c(14, this).b();
        } else {
            rid.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            a(false);
        }
    }
}
