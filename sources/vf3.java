// default package

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class vf3 implements eoc {
    public final rmc a;
    public final smc b;
    public final xmc c;
    public final ArrayDeque d;
    public final dn4 e;
    public Surface f;
    public or4 g;
    public long h;
    public coc i;
    public Executor j;
    public pmc k;

    public vf3(rmc rmcVar, smc smcVar, mob mobVar) {
        this.a = rmcVar;
        this.b = smcVar;
        rmcVar.k = mobVar;
        dn4 dn4Var = new dn4(new yv2(rmcVar, (byte) 20));
        this.e = dn4Var;
        this.c = new xmc(new fj2(this), rmcVar, smcVar, dn4Var);
        this.d = new ArrayDeque();
        this.g = new or4(new nr4());
        this.h = -9223372036854775807L;
        this.i = coc.C;
        this.j = new sc((byte) 2);
        this.k = new tf3();
    }

    @Override // eoc
    public final boolean a() {
        xmc xmcVar = this.c;
        long j = xmcVar.k;
        return j != -9223372036854775807L && xmcVar.j == j;
    }

    @Override // eoc
    public final Surface b() {
        Surface surface = this.f;
        surface.getClass();
        return surface;
    }

    @Override // eoc
    public final void c(Surface surface, gua guaVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override // eoc
    public final void d(float f) {
        this.a.g(f);
    }

    @Override // eoc
    public final void e() {
        this.b.b();
        rmc rmcVar = this.a;
        rmcVar.d = false;
        rmcVar.h = -9223372036854775807L;
        wmc wmcVar = rmcVar.b;
        wmcVar.d = false;
        tmc tmcVar = wmcVar.c;
        if (tmcVar != null) {
            tmcVar.b();
        }
        wmcVar.a();
    }

    @Override // eoc
    public final void f() {
        this.b.b();
        this.a.d();
    }

    @Override // eoc
    public final void g(or4 or4Var, long j, int i, List list) {
        u4f.p(list.isEmpty());
        int i2 = or4Var.A;
        int i3 = or4Var.B;
        or4 or4Var2 = this.g;
        int i4 = or4Var2.A;
        xmc xmcVar = this.c;
        if (i2 != i4 || i3 != or4Var2.B) {
            ar arVar = xmcVar.d;
            long j2 = xmcVar.i;
            arVar.b(j2 == -9223372036854775807L ? 0L : j2 + 1, new foc(i2, i3));
        }
        float f = or4Var.F;
        if (f != this.g.F) {
            dn4 dn4Var = this.e;
            dn4Var.f = f;
            dn4Var.a.c();
            dn4Var.b.c();
            dn4Var.c = false;
            dn4Var.d = -9223372036854775807L;
            dn4Var.e = 0;
            dn4Var.c();
        }
        this.g = or4Var;
        if (j != this.h) {
            if (xmcVar.f.c == 0) {
                xmcVar.b.e(i);
                xmcVar.m = j;
            } else {
                ar arVar2 = xmcVar.e;
                long j3 = xmcVar.i;
                arVar2.b(j3 == -9223372036854775807L ? -4611686018427387904L : j3 + 1, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override // eoc
    public final void h(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // eoc
    public final void i() {
        xmc xmcVar = this.c;
        long j = xmcVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            xmcVar.i = Long.MIN_VALUE;
            xmcVar.j = Long.MIN_VALUE;
        }
        xmcVar.k = j;
    }

    @Override // eoc
    public final void j(int i) {
        wmc wmcVar = this.a.b;
        if (wmcVar.i == i) {
            return;
        }
        wmcVar.i = i;
        wmcVar.c(true);
    }

    @Override // eoc
    public final void k(ad3 ad3Var) {
        this.i = ad3Var;
        this.j = tq3.a;
    }

    @Override // eoc
    public final void l() {
        this.f = null;
        this.a.f(null);
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Serializable, java.lang.Object, long[]] */
    @Override // eoc
    public final boolean m(long j, pr6 pr6Var) {
        this.d.add(pr6Var);
        xmc xmcVar = this.c;
        qw4 qw4Var = xmcVar.f;
        int i = qw4Var.c;
        long[] jArr = (long[]) qw4Var.e;
        byte b = 1;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length < 0) {
                fpb.b();
                return false;
            }
            ?? r5 = new long[length];
            int length2 = jArr.length;
            int i2 = qw4Var.a;
            int i3 = length2 - i2;
            System.arraycopy(jArr, i2, r5, 0, i3);
            System.arraycopy((long[]) qw4Var.e, 0, r5, i3, i2);
            qw4Var.a = 0;
            int i4 = qw4Var.c;
            qw4Var.b = i4 - 1;
            qw4Var.e = r5;
            qw4Var.d = length - 1;
            i = i4;
            jArr = r5;
        }
        int i5 = (qw4Var.b + 1) & qw4Var.d;
        qw4Var.b = i5;
        jArr[i5] = j;
        qw4Var.c = i + 1;
        xmcVar.i = j;
        xmcVar.k = -9223372036854775807L;
        this.j.execute(new hf3(this, b));
        return true;
    }

    @Override // eoc
    public final boolean n(or4 or4Var) {
        return true;
    }

    @Override // eoc
    public final void o(boolean z) {
        if (z) {
            rmc rmcVar = this.a;
            rmcVar.b.b();
            rmcVar.f = -9223372036854775807L;
            rmcVar.e = Math.min(rmcVar.e, 1);
            rmcVar.h = -9223372036854775807L;
            rmcVar.m = false;
        }
        this.b.b();
        xmc xmcVar = this.c;
        ar arVar = xmcVar.d;
        qw4 qw4Var = xmcVar.f;
        qw4Var.a = 0;
        qw4Var.b = -1;
        qw4Var.c = 0;
        xmcVar.i = -9223372036854775807L;
        xmcVar.j = -9223372036854775807L;
        xmcVar.k = -9223372036854775807L;
        ar arVar2 = xmcVar.e;
        if (arVar2.s() > 0) {
            u4f.f(arVar2.s() > 0);
            while (arVar2.s() > 1) {
                arVar2.l();
            }
            Object l = arVar2.l();
            l.getClass();
            xmcVar.m = ((Long) l).longValue();
        }
        if (arVar.s() > 0) {
            u4f.f(arVar.s() > 0);
            while (arVar.s() > 1) {
                arVar.l();
            }
            Object l2 = arVar.l();
            l2.getClass();
            arVar.b(0L, (foc) l2);
        }
        this.d.clear();
    }

    @Override // eoc
    public final void p(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // eoc
    public final void q(long j, long j2) {
        try {
            this.c.a(j, j2);
        } catch (j84 e) {
            throw new doc(e, this.g);
        }
    }

    @Override // eoc
    public final void r(boolean z) {
        this.a.c(z);
    }

    @Override // eoc
    public final boolean s(boolean z) {
        return this.a.b(z);
    }

    @Override // eoc
    public final void t(pmc pmcVar) {
        this.k = pmcVar;
    }

    @Override // eoc
    public final void u() {
        throw new UnsupportedOperationException();
    }

    @Override // eoc
    public final boolean v() {
        return true;
    }

    @Override // eoc
    public final void w() {
        rmc rmcVar = this.a;
        if (rmcVar.e == 0) {
            rmcVar.e = 1;
        }
    }

    @Override // eoc
    public final void release() {
    }
}
