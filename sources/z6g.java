// default package

import android.os.Bundle;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class z6g {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ hi0 c;
    public final int d;
    public final Bundle e;
    public final /* synthetic */ hi0 f;

    public z6g(hi0 hi0Var, int i, Bundle bundle) {
        this.f = hi0Var;
        Boolean bool = Boolean.TRUE;
        this.c = hi0Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(vu2 vu2Var);

    public final void c() {
        d();
        hi0 hi0Var = this.c;
        synchronized (hi0Var.q) {
            hi0Var.q.remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }
}
