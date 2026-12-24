// default package

import java.util.ArrayList;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xu9 implements f38 {
    public final int a;
    public final long b;
    public final pgb c;
    public final pu9 d;
    public te5 e;
    public final tu9 f = new tu9(this, (byte) 6);
    public uu9 h;
    public boolean n;

    public xu9(int i, long j) {
        this.a = i;
        this.b = j;
        pgb pgbVar = new pgb(i, 0L, false);
        this.c = pgbVar;
        pgbVar.p = j;
        pu9 pu9Var = new pu9(i, j, new sj7(this, (byte) 28));
        pu9Var.y = true;
        this.d = pu9Var;
    }

    public final void a() {
        if (this.n) {
            return;
        }
        j38.f(this.a).b(this, j38.M3);
        this.c.a();
        this.d.q(false);
        if (pq7.v1(this.a).r4.B0.f) {
            te5 D = c.F(this.a).D();
            this.e = D;
            tu9 tu9Var = this.f;
            ArrayList arrayList = D.d;
            if (!arrayList.contains(tu9Var)) {
                arrayList.add(tu9Var);
            }
            this.e.f();
        }
        this.n = true;
    }

    public final void b() {
        if (this.n) {
            j38.f(this.a).n(this, j38.M3);
            this.c.f();
            this.d.i();
            te5 te5Var = this.e;
            if (te5Var != null) {
                te5Var.d.remove(this.f);
                this.e = null;
            }
            this.n = false;
        }
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        uu9 uu9Var;
        if (i == j38.M3 && objArr[1] == this.c && (uu9Var = this.h) != null) {
            uu9Var.run();
        }
    }
}
