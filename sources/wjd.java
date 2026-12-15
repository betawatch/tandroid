// default package

import android.os.Bundle;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class wjd {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ rh0 c;
    public final int d;
    public final Bundle e;
    public final /* synthetic */ rh0 f;

    public wjd(rh0 rh0Var, int i, Bundle bundle) {
        this.f = rh0Var;
        Boolean bool = Boolean.TRUE;
        this.c = rh0Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(mv2 mv2Var);

    public final void c() {
        d();
        rh0 rh0Var = this.c;
        synchronized (rh0Var.q) {
            rh0Var.q.remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }
}
