// default package

import android.os.Looper;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class wj8 {
    public final vj8 a;
    public final n74 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public wj8(n74 n74Var, vj8 vj8Var, xvb xvbVar, int i, Looper looper) {
        this.b = n74Var;
        this.a = vj8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        u0f.p(!this.f);
        this.f = true;
        n74 n74Var = this.b;
        if (!n74Var.a0 && n74Var.r.getThread().isAlive()) {
            n74Var.h.c(14, this).b();
        } else {
            xjd.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            a(false);
        }
    }
}
