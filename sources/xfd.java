// default package

import android.os.Bundle;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class xfd {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ fh0 c;
    public final int d;
    public final Bundle e;
    public final /* synthetic */ fh0 f;

    public xfd(fh0 fh0Var, int i, Bundle bundle) {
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
