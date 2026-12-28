// default package

import android.os.Looper;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class yo8 {
    public final xo8 a;
    public final oa4 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public yo8(oa4 oa4Var, xo8 xo8Var, cne cneVar, int i, Looper looper) {
        this.b = oa4Var;
        this.a = xo8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        evh.q(!this.f);
        this.f = true;
        oa4 oa4Var = this.b;
        if (!oa4Var.d0 && oa4Var.r.getThread().isAlive()) {
            oa4Var.h.c(14, this).b();
        } else {
            cdg.g("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            a(false);
        }
    }
}
