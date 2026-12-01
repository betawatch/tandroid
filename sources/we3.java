// default package

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class we3 implements jlc {
    public final yjc a;
    public final zjc b;
    public final ekc c;
    public final ArrayDeque d;
    public final yl4 e;
    public Surface f;
    public kq4 g;
    public long h;
    public hlc i;
    public Executor j;
    public wjc k;

    public we3(yjc yjcVar, zjc zjcVar, xlb xlbVar) {
        this.a = yjcVar;
        this.b = zjcVar;
        yjcVar.k = xlbVar;
        yl4 yl4Var = new yl4(new ku2(yjcVar, (byte) 21));
        this.e = yl4Var;
        this.c = new ekc(new ni2(this), yjcVar, zjcVar, yl4Var);
        this.d = new ArrayDeque();
        this.g = new kq4(new jq4());
        this.h = -9223372036854775807L;
        this.i = hlc.C;
        this.j = new hc((byte) 2);
        this.k = new ue3();
    }

    @Override // jlc
    public final boolean a() {
        ekc ekcVar = this.c;
        long j = ekcVar.k;
        return j != -9223372036854775807L && ekcVar.j == j;
    }

    @Override // jlc
    public final void b(tq3 tq3Var) {
        this.i = tq3Var;
        this.j = tp3.a;
    }

    @Override // jlc
    public final Surface c() {
        Surface surface = this.f;
        surface.getClass();
        return surface;
    }

    @Override // jlc
    public final void d(Surface surface, qra qraVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override // jlc
    public final void e(float f) {
        this.a.g(f);
    }

    @Override // jlc
    public final void f() {
        this.b.b();
        yjc yjcVar = this.a;
        yjcVar.d = false;
        yjcVar.h = -9223372036854775807L;
        dkc dkcVar = yjcVar.b;
        dkcVar.d = false;
        akc akcVar = dkcVar.c;
        if (akcVar != null) {
            akcVar.b();
        }
        dkcVar.a();
    }

    @Override // jlc
    public final void g() {
        this.b.b();
        this.a.d();
    }

    @Override // jlc
    public final void h(kq4 kq4Var, long j, int i, List list) {
        x1f.p(list.isEmpty());
        int i2 = kq4Var.A;
        int i3 = kq4Var.B;
        kq4 kq4Var2 = this.g;
        int i4 = kq4Var2.A;
        ekc ekcVar = this.c;
        if (i2 != i4 || i3 != kq4Var2.B) {
            hq hqVar = ekcVar.d;
            long j2 = ekcVar.i;
            hqVar.b(j2 == -9223372036854775807L ? 0L : j2 + 1, new klc(i2, i3));
        }
        float f = kq4Var.F;
        if (f != this.g.F) {
            yl4 yl4Var = this.e;
            yl4Var.f = f;
            yl4Var.a.c();
            yl4Var.b.c();
            yl4Var.c = false;
            yl4Var.d = -9223372036854775807L;
            yl4Var.e = 0;
            yl4Var.c();
        }
        this.g = kq4Var;
        if (j != this.h) {
            if (ekcVar.f.c == 0) {
                ekcVar.b.e(i);
                ekcVar.m = j;
            } else {
                hq hqVar2 = ekcVar.e;
                long j3 = ekcVar.i;
                hqVar2.b(j3 == -9223372036854775807L ? -4611686018427387904L : j3 + 1, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override // jlc
    public final void i(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // jlc
    public final void j() {
        ekc ekcVar = this.c;
        long j = ekcVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            ekcVar.i = Long.MIN_VALUE;
            ekcVar.j = Long.MIN_VALUE;
        }
        ekcVar.k = j;
    }

    @Override // jlc
    public final void k(int i) {
        dkc dkcVar = this.a.b;
        if (dkcVar.i == i) {
            return;
        }
        dkcVar.i = i;
        dkcVar.c(true);
    }

    @Override // jlc
    public final void l() {
        this.f = null;
        this.a.f(null);
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Serializable, java.lang.Object, long[]] */
    @Override // jlc
    public final boolean m(long j, eq6 eq6Var) {
        this.d.add(eq6Var);
        ekc ekcVar = this.c;
        jv4 jv4Var = ekcVar.f;
        int i = jv4Var.c;
        long[] jArr = (long[]) jv4Var.e;
        byte b = 1;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length < 0) {
                qmb.c();
                return false;
            }
            ?? r5 = new long[length];
            int length2 = jArr.length;
            int i2 = jv4Var.a;
            int i3 = length2 - i2;
            System.arraycopy(jArr, i2, r5, 0, i3);
            System.arraycopy((long[]) jv4Var.e, 0, r5, i3, i2);
            jv4Var.a = 0;
            int i4 = jv4Var.c;
            jv4Var.b = i4 - 1;
            jv4Var.e = r5;
            jv4Var.d = length - 1;
            i = i4;
            jArr = r5;
        }
        int i5 = (jv4Var.b + 1) & jv4Var.d;
        jv4Var.b = i5;
        jArr[i5] = j;
        jv4Var.c = i + 1;
        ekcVar.i = j;
        ekcVar.k = -9223372036854775807L;
        this.j.execute(new ie3(this, b));
        return true;
    }

    @Override // jlc
    public final boolean n(kq4 kq4Var) {
        return true;
    }

    @Override // jlc
    public final void o(boolean z) {
        if (z) {
            yjc yjcVar = this.a;
            yjcVar.b.b();
            yjcVar.f = -9223372036854775807L;
            yjcVar.e = Math.min(yjcVar.e, 1);
            yjcVar.h = -9223372036854775807L;
            yjcVar.m = false;
        }
        this.b.b();
        ekc ekcVar = this.c;
        hq hqVar = ekcVar.d;
        jv4 jv4Var = ekcVar.f;
        jv4Var.a = 0;
        jv4Var.b = -1;
        jv4Var.c = 0;
        ekcVar.i = -9223372036854775807L;
        ekcVar.j = -9223372036854775807L;
        ekcVar.k = -9223372036854775807L;
        hq hqVar2 = ekcVar.e;
        if (hqVar2.s() > 0) {
            x1f.f(hqVar2.s() > 0);
            while (hqVar2.s() > 1) {
                hqVar2.l();
            }
            Object l = hqVar2.l();
            l.getClass();
            ekcVar.m = ((Long) l).longValue();
        }
        if (hqVar.s() > 0) {
            x1f.f(hqVar.s() > 0);
            while (hqVar.s() > 1) {
                hqVar.l();
            }
            Object l2 = hqVar.l();
            l2.getClass();
            hqVar.b(0L, (klc) l2);
        }
        this.d.clear();
    }

    @Override // jlc
    public final void p(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // jlc
    public final void q(long j, long j2) {
        try {
            this.c.a(j, j2);
        } catch (l74 e) {
            throw new ilc(e, this.g);
        }
    }

    @Override // jlc
    public final void r(boolean z) {
        this.a.c(z);
    }

    @Override // jlc
    public final boolean s(boolean z) {
        return this.a.b(z);
    }

    @Override // jlc
    public final void t(wjc wjcVar) {
        this.k = wjcVar;
    }

    @Override // jlc
    public final void u() {
        throw new UnsupportedOperationException();
    }

    @Override // jlc
    public final boolean v() {
        return true;
    }

    @Override // jlc
    public final void w() {
        yjc yjcVar = this.a;
        if (yjcVar.e == 0) {
            yjcVar.e = 1;
        }
    }

    @Override // jlc
    public final void release() {
    }
}
