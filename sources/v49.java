// default package

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class v49 extends ri0 {
    public final f93 i;
    public final e58 j;
    public final ev3 k;
    public final k4i l;
    public final int m;
    public final dt4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public yxe t;
    public nz6 u;

    public v49(nz6 nz6Var, f93 f93Var, e58 e58Var, ev3 ev3Var, k4i k4iVar, int i, dt4 dt4Var) {
        this.u = nz6Var;
        this.i = f93Var;
        this.j = e58Var;
        this.k = ev3Var;
        this.l = k4iVar;
        this.m = i;
        this.n = dt4Var;
    }

    @Override // ri0
    public final boolean a(nz6 nz6Var) {
        iz6 iz6Var = i().b;
        iz6Var.getClass();
        iz6 iz6Var2 = nz6Var.b;
        return iz6Var2 != null && iz6Var2.a.equals(iz6Var.a) && iz6Var2.h == iz6Var.h && Objects.equals(iz6Var2.f, iz6Var.f);
    }

    @Override // ri0
    public final f07 c(a67 a67Var, bl2 bl2Var, long j) {
        h93 createDataSource = this.i.createDataSource();
        yxe yxeVar = this.t;
        if (yxeVar != null) {
            createDataSource.addTransferListener(yxeVar);
        }
        iz6 iz6Var = i().b;
        iz6Var.getClass();
        Uri uri = iz6Var.a;
        this.g.getClass();
        return new t49(uri, createDataSource, new w37(this.j.b, (byte) 12), this.k, new bv3(this.d.c, 0, a67Var), this.l, b(a67Var), this, bl2Var, iz6Var.f, this.m, this.n, t7f.X(iz6Var.h), null);
    }

    @Override // ri0
    public final synchronized nz6 i() {
        return this.u;
    }

    @Override // ri0
    public final void m(yxe yxeVar) {
        this.t = yxeVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        uo8 uo8Var = this.g;
        uo8Var.getClass();
        ev3 ev3Var = this.k;
        ev3Var.o(myLooper, uo8Var);
        ev3Var.a();
        u();
    }

    @Override // ri0
    public final void o(f07 f07Var) {
        t49 t49Var = (t49) f07Var;
        if (t49Var.S) {
            for (d1a d1aVar : t49Var.P) {
                d1aVar.l();
                yu3 yu3Var = d1aVar.h;
                if (yu3Var != null) {
                    yu3Var.c(d1aVar.e);
                    d1aVar.h = null;
                    d1aVar.g = null;
                }
            }
        }
        t49Var.y.Y(t49Var);
        t49Var.L.removeCallbacksAndMessages(null);
        t49Var.M = null;
        t49Var.n0 = true;
    }

    @Override // ri0
    public final void q() {
        this.k.release();
    }

    @Override // ri0
    public final synchronized void t(nz6 nz6Var) {
        this.u = nz6Var;
    }

    public final void u() {
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        nz6 i = i();
        cne kuaVar = new kua(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, z2 ? i.c : null);
        if (this.o) {
            kuaVar = new ap6(kuaVar, (byte) 1);
        }
        n(kuaVar);
    }

    public final void v(long j, f7a f7aVar, boolean z) {
        if (this.s && f7aVar.e()) {
            return;
        }
        this.s = !f7aVar.e();
        if (j == -9223372036854775807L) {
            j = this.p;
        }
        boolean d = f7aVar.d();
        if (!this.o && this.p == j && this.q == d && this.r == z) {
            return;
        }
        this.p = j;
        this.q = d;
        this.r = z;
        this.o = false;
        u();
    }
}
