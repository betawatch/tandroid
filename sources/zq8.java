// default package

import android.os.Looper;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class zq8 {
    public final yq8 a;
    public final y94 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public zq8(y94 y94Var, yq8 yq8Var, y4c y4cVar, int i, Looper looper) {
        this.b = y94Var;
        this.a = yq8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        uaf.p(!this.f);
        this.f = true;
        y94 y94Var = this.b;
        if (!y94Var.a0 && y94Var.r.getThread().isAlive()) {
            y94Var.h.c(14, this).b();
        } else {
            rtd.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            a(false);
        }
    }
}
