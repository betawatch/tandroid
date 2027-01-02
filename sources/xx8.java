// default package

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xx8 extends ki0 {
    public final n63 i;
    public final jx8 j;
    public final fs3 k;
    public final kfi l;
    public final int m;
    public final wo4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public m9f t;
    public pu6 u;

    public xx8(pu6 pu6Var, n63 n63Var, jx8 jx8Var, fs3 fs3Var, kfi kfiVar, int i, wo4 wo4Var) {
        this.u = pu6Var;
        this.i = n63Var;
        this.j = jx8Var;
        this.k = fs3Var;
        this.l = kfiVar;
        this.m = i;
        this.n = wo4Var;
    }

    @Override // ki0
    public final boolean a(pu6 pu6Var) {
        ku6 ku6Var = i().b;
        ku6Var.getClass();
        ku6 ku6Var2 = pu6Var.b;
        return ku6Var2 != null && ku6Var2.a.equals(ku6Var.a) && ku6Var2.h == ku6Var.h && Objects.equals(ku6Var2.f, ku6Var.f);
    }

    @Override // ki0
    public final hv6 c(c17 c17Var, qg2 qg2Var, long j) {
        p63 createDataSource = this.i.createDataSource();
        m9f m9fVar = this.t;
        if (m9fVar != null) {
            createDataSource.addTransferListener(m9fVar);
        }
        ku6 ku6Var = i().b;
        ku6Var.getClass();
        Uri uri = ku6Var.a;
        this.g.getClass();
        return new vx8(uri, createDataSource, new yy6(this.j.b, (byte) 13), this.k, new cs3(this.d.c, 0, c17Var), this.l, b(c17Var), this, qg2Var, ku6Var.f, this.m, this.n, ojf.X(ku6Var.h), null);
    }

    @Override // ki0
    public final synchronized pu6 i() {
        return this.u;
    }

    @Override // ki0
    public final void m(m9f m9fVar) {
        this.t = m9fVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        yi8 yi8Var = this.g;
        yi8Var.getClass();
        fs3 fs3Var = this.k;
        fs3Var.h(myLooper, yi8Var);
        fs3Var.a();
        u();
    }

    @Override // ki0
    public final void o(hv6 hv6Var) {
        vx8 vx8Var = (vx8) hv6Var;
        if (vx8Var.S) {
            for (qs9 qs9Var : vx8Var.P) {
                qs9Var.l();
                zr3 zr3Var = qs9Var.h;
                if (zr3Var != null) {
                    zr3Var.c(qs9Var.e);
                    qs9Var.h = null;
                    qs9Var.g = null;
                }
            }
        }
        vx8Var.y.h0(vx8Var);
        vx8Var.L.removeCallbacksAndMessages(null);
        vx8Var.M = null;
        vx8Var.n0 = true;
    }

    @Override // ki0
    public final void q() {
        this.k.release();
    }

    @Override // ki0
    public final synchronized void t(pu6 pu6Var) {
        this.u = pu6Var;
    }

    public final void u() {
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        pu6 i = i();
        dze qkaVar = new qka(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, z2 ? i.c : null);
        if (this.o) {
            qkaVar = new ak6(qkaVar, (byte) 1);
        }
        n(qkaVar);
    }

    public final void v(long j, qy9 qy9Var, boolean z) {
        if (this.s && qy9Var.e()) {
            return;
        }
        this.s = !qy9Var.e();
        if (j == -9223372036854775807L) {
            j = this.p;
        }
        boolean d = qy9Var.d();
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
