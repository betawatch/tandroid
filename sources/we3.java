// default package

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class we3 implements mlc {
    public final bkc a;
    public final ckc b;
    public final hkc c;
    public final ArrayDeque d;
    public final xl4 e;
    public Surface f;
    public jq4 g;
    public long h;
    public klc i;
    public Executor j;
    public zjc k;

    public we3(bkc bkcVar, ckc ckcVar, ylb ylbVar) {
        this.a = bkcVar;
        this.b = ckcVar;
        bkcVar.k = ylbVar;
        xl4 xl4Var = new xl4(new ku2(bkcVar, (byte) 21));
        this.e = xl4Var;
        this.c = new hkc(new ni2(this), bkcVar, ckcVar, xl4Var);
        this.d = new ArrayDeque();
        this.g = new jq4(new iq4());
        this.h = -9223372036854775807L;
        this.i = klc.C;
        this.j = new hc((byte) 2);
        this.k = new ue3();
    }

    @Override // mlc
    public final boolean a() {
        hkc hkcVar = this.c;
        long j = hkcVar.k;
        return j != -9223372036854775807L && hkcVar.j == j;
    }

    @Override // mlc
    public final void b(sq3 sq3Var) {
        this.i = sq3Var;
        this.j = sp3.a;
    }

    @Override // mlc
    public final Surface c() {
        Surface surface = this.f;
        surface.getClass();
        return surface;
    }

    @Override // mlc
    public final void d(Surface surface, rra rraVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override // mlc
    public final void e(float f) {
        this.a.g(f);
    }

    @Override // mlc
    public final void f() {
        this.b.b();
        bkc bkcVar = this.a;
        bkcVar.d = false;
        bkcVar.h = -9223372036854775807L;
        gkc gkcVar = bkcVar.b;
        gkcVar.d = false;
        dkc dkcVar = gkcVar.c;
        if (dkcVar != null) {
            dkcVar.b();
        }
        gkcVar.a();
    }

    @Override // mlc
    public final void g() {
        this.b.b();
        this.a.d();
    }

    @Override // mlc
    public final void h(jq4 jq4Var, long j, int i, List list) {
        y1f.p(list.isEmpty());
        int i2 = jq4Var.A;
        int i3 = jq4Var.B;
        jq4 jq4Var2 = this.g;
        int i4 = jq4Var2.A;
        hkc hkcVar = this.c;
        if (i2 != i4 || i3 != jq4Var2.B) {
            hq hqVar = hkcVar.d;
            long j2 = hkcVar.i;
            hqVar.b(j2 == -9223372036854775807L ? 0L : j2 + 1, new nlc(i2, i3));
        }
        float f = jq4Var.F;
        if (f != this.g.F) {
            xl4 xl4Var = this.e;
            xl4Var.f = f;
            xl4Var.a.c();
            xl4Var.b.c();
            xl4Var.c = false;
            xl4Var.d = -9223372036854775807L;
            xl4Var.e = 0;
            xl4Var.c();
        }
        this.g = jq4Var;
        if (j != this.h) {
            if (hkcVar.f.c == 0) {
                hkcVar.b.e(i);
                hkcVar.m = j;
            } else {
                hq hqVar2 = hkcVar.e;
                long j3 = hkcVar.i;
                hqVar2.b(j3 == -9223372036854775807L ? -4611686018427387904L : j3 + 1, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override // mlc
    public final void i(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // mlc
    public final void j() {
        hkc hkcVar = this.c;
        long j = hkcVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            hkcVar.i = Long.MIN_VALUE;
            hkcVar.j = Long.MIN_VALUE;
        }
        hkcVar.k = j;
    }

    @Override // mlc
    public final void k(int i) {
        gkc gkcVar = this.a.b;
        if (gkcVar.i == i) {
            return;
        }
        gkcVar.i = i;
        gkcVar.c(true);
    }

    @Override // mlc
    public final void l() {
        this.f = null;
        this.a.f(null);
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Serializable, java.lang.Object, long[]] */
    @Override // mlc
    public final boolean m(long j, dq6 dq6Var) {
        this.d.add(dq6Var);
        hkc hkcVar = this.c;
        iv4 iv4Var = hkcVar.f;
        int i = iv4Var.c;
        long[] jArr = (long[]) iv4Var.e;
        byte b = 1;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length < 0) {
                rmb.c();
                return false;
            }
            ?? r5 = new long[length];
            int length2 = jArr.length;
            int i2 = iv4Var.a;
            int i3 = length2 - i2;
            System.arraycopy(jArr, i2, r5, 0, i3);
            System.arraycopy((long[]) iv4Var.e, 0, r5, i3, i2);
            iv4Var.a = 0;
            int i4 = iv4Var.c;
            iv4Var.b = i4 - 1;
            iv4Var.e = r5;
            iv4Var.d = length - 1;
            i = i4;
            jArr = r5;
        }
        int i5 = (iv4Var.b + 1) & iv4Var.d;
        iv4Var.b = i5;
        jArr[i5] = j;
        iv4Var.c = i + 1;
        hkcVar.i = j;
        hkcVar.k = -9223372036854775807L;
        this.j.execute(new ie3(this, b));
        return true;
    }

    @Override // mlc
    public final boolean n(jq4 jq4Var) {
        return true;
    }

    @Override // mlc
    public final void o(boolean z) {
        if (z) {
            bkc bkcVar = this.a;
            bkcVar.b.b();
            bkcVar.f = -9223372036854775807L;
            bkcVar.e = Math.min(bkcVar.e, 1);
            bkcVar.h = -9223372036854775807L;
            bkcVar.m = false;
        }
        this.b.b();
        hkc hkcVar = this.c;
        hq hqVar = hkcVar.d;
        iv4 iv4Var = hkcVar.f;
        iv4Var.a = 0;
        iv4Var.b = -1;
        iv4Var.c = 0;
        hkcVar.i = -9223372036854775807L;
        hkcVar.j = -9223372036854775807L;
        hkcVar.k = -9223372036854775807L;
        hq hqVar2 = hkcVar.e;
        if (hqVar2.s() > 0) {
            y1f.f(hqVar2.s() > 0);
            while (hqVar2.s() > 1) {
                hqVar2.l();
            }
            Object l = hqVar2.l();
            l.getClass();
            hkcVar.m = ((Long) l).longValue();
        }
        if (hqVar.s() > 0) {
            y1f.f(hqVar.s() > 0);
            while (hqVar.s() > 1) {
                hqVar.l();
            }
            Object l2 = hqVar.l();
            l2.getClass();
            hqVar.b(0L, (nlc) l2);
        }
        this.d.clear();
    }

    @Override // mlc
    public final void p(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // mlc
    public final void q(long j, long j2) {
        try {
            this.c.a(j, j2);
        } catch (k74 e) {
            throw new llc(e, this.g);
        }
    }

    @Override // mlc
    public final void r(boolean z) {
        this.a.c(z);
    }

    @Override // mlc
    public final boolean s(boolean z) {
        return this.a.b(z);
    }

    @Override // mlc
    public final void t(zjc zjcVar) {
        this.k = zjcVar;
    }

    @Override // mlc
    public final void u() {
        throw new UnsupportedOperationException();
    }

    @Override // mlc
    public final boolean v() {
        return true;
    }

    @Override // mlc
    public final void w() {
        bkc bkcVar = this.a;
        if (bkcVar.e == 0) {
            bkcVar.e = 1;
        }
    }

    @Override // mlc
    public final void release() {
    }
}
