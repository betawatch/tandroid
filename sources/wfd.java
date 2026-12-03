// default package

import android.os.Bundle;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class wfd {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ fh0 c;
    public final int d;
    public final Bundle e;
    public final /* synthetic */ fh0 f;

    public wfd(fh0 fh0Var, int i, Bundle bundle) {
        this.f = fh0Var;
        Boolean bool = Boolean.TRUE;
        this.c = fh0Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(ru2 ru2Var);

    public final void c() {
        d();
        fh0 fh0Var = this.c;
        synchronized (fh0Var.q) {
            fh0Var.q.remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }
}
