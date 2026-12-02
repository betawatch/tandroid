// default package

import android.os.Bundle;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class xed {
    public Boolean a;
    public boolean b;
    public final /* synthetic */ sg0 c;
    public final int d;
    public final Bundle e;
    public final /* synthetic */ sg0 f;

    public xed(sg0 sg0Var, int i, Bundle bundle) {
        this.f = sg0Var;
        Boolean bool = Boolean.TRUE;
        this.c = sg0Var;
        this.a = bool;
        this.b = false;
        this.d = i;
        this.e = bundle;
    }

    public abstract boolean a();

    public abstract void b(zt2 zt2Var);

    public final void c() {
        d();
        sg0 sg0Var = this.c;
        synchronized (sg0Var.q) {
            sg0Var.q.remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.a = null;
        }
    }
}
