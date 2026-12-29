// default package

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import j$.util.Objects;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yp8 implements zgf {
    public final int a;
    public fv5 b;
    public et4 c;
    public boolean d;
    public long e;
    public long f;
    public int g;
    public wgf h;
    public Executor i;
    public boolean j;
    public final /* synthetic */ bq8 k;

    public yp8(bq8 bq8Var, Context context) {
        this.k = bq8Var;
        this.a = lbf.Q(context) ? 1 : 5;
        yr4 yr4Var = fv5.b;
        this.b = gj9.e;
        this.f = -9223372036854775807L;
        this.h = wgf.F;
        this.i = bq8.B;
    }

    @Override // zgf
    public final Surface a() {
        wyh.q(this.j);
        aff affVar = this.k.p;
        affVar.getClass();
        return affVar.j(0);
    }

    @Override // zgf
    public final void b() {
        long j = this.f;
        bq8 bq8Var = this.k;
        bq8Var.x = j;
        if (bq8Var.w >= j) {
            bq8Var.e.b();
            bq8Var.y = true;
        }
    }

    @Override // zgf
    public final boolean c() {
        if (!this.j) {
            return false;
        }
        bq8 bq8Var = this.k;
        return bq8Var.u == 0 && bq8Var.y && bq8Var.e.c();
    }

    @Override // zgf
    public final void d() {
        if (this.j) {
            bq8 bq8Var = this.k;
            long j = bq8Var.w;
            bq8Var.b(false);
            aff affVar = bq8Var.p;
            affVar.getClass();
            affVar.d();
            bq8Var.w = j;
        }
    }

    @Override // zgf
    public final void e(float f) {
        bq8 bq8Var = this.k;
        bq8Var.j.c(f);
        bq8Var.e.e(f);
    }

    @Override // zgf
    public final void f(Surface surface, pwa pwaVar) {
        bq8 bq8Var = this.k;
        Pair pair = bq8Var.t;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((pwa) bq8Var.t.second).equals(pwaVar)) {
            return;
        }
        bq8Var.t = Pair.create(surface, pwaVar);
        bq8Var.c(surface, pwaVar.a, pwaVar.b);
    }

    @Override // zgf
    public final boolean g(long j, xgf xgfVar) {
        int i;
        wyh.q(this.j);
        long j2 = j + this.e;
        bq8 bq8Var = this.k;
        sef sefVar = bq8Var.j;
        long j3 = sefVar.a == -9223372036854775807L ? -9223372036854775807L : (long) (((j2 - r2) * sefVar.c) + sefVar.b);
        if (j3 != -9223372036854775807L) {
            long j4 = bq8Var.i;
            if (j4 != -9223372036854775807L && j3 < j4 && (i = this.g) < 2) {
                this.g = i + 1;
                ((av6) xgfVar).b();
                return true;
            }
        }
        int i2 = bq8Var.z;
        if (i2 != -1 && i2 == bq8Var.A) {
            aff affVar = bq8Var.p;
            affVar.getClass();
            if (affVar.g(0) < this.a) {
                aff affVar2 = bq8Var.p;
                affVar2.getClass();
                if (affVar2.f(0)) {
                    this.f = j2;
                    ((av6) xgfVar).a(j2 * 1000);
                    this.g = 0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // zgf
    public final void h() {
        bq8 bq8Var = this.k;
        if (bq8Var.d) {
            bq8Var.e.h();
        }
    }

    @Override // zgf
    public final void i(nk4 nk4Var) {
        this.h = nk4Var;
        this.i = cs3.a;
    }

    @Override // zgf
    public final void j() {
        bq8 bq8Var = this.k;
        if (bq8Var.d) {
            bq8Var.e.j();
        }
    }

    @Override // zgf
    public final void k(long j) {
        this.e = j;
    }

    @Override // zgf
    public final void l(int i) {
        this.k.e.l(i);
    }

    @Override // zgf
    public final void m() {
        pwa pwaVar = pwa.c;
        int i = pwaVar.a;
        int i2 = pwaVar.b;
        bq8 bq8Var = this.k;
        bq8Var.c(null, i, i2);
        bq8Var.t = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b9  */
    @Override // zgf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n(et4 et4Var) {
        Pair pair;
        wyh.q(!this.j);
        bq8 bq8Var = this.k;
        bh3 bh3Var = bq8Var.e;
        wyh.q(bq8Var.v == 0);
        xn2 xn2Var = et4Var.L;
        if (xn2Var == null || !xn2Var.f()) {
            xn2Var = xn2.h;
        }
        int i = xn2Var.c;
        byte b = 10;
        try {
            try {
                if (i == 7) {
                    try {
                        if (Build.VERSION.SDK_INT < 34 && agg.s()) {
                            wn2 a = xn2Var.a();
                            a.c = 6;
                            xn2Var = a.a();
                            xn2 xn2Var2 = xn2Var;
                            irb irbVar = bq8Var.g;
                            Looper myLooper = Looper.myLooper();
                            myLooper.getClass();
                            krb a2 = irbVar.a(myLooper, null);
                            bq8Var.o = a2;
                            aff a3 = bq8Var.b.a(bq8Var.a, xn2Var2, bq8Var, new da4(a2, (byte) 0), 0L, false);
                            bq8Var.p = a3;
                            a3.h(bq8Var.n);
                            bq8Var.p.m(bq8Var.m);
                            bq8Var.p.e();
                            pair = bq8Var.t;
                            if (pair != null) {
                                Surface surface = (Surface) pair.first;
                                pwa pwaVar = (pwa) pair.second;
                                bq8Var.c(surface, pwaVar.a, pwaVar.b);
                            }
                            bh3Var.getClass();
                            v87 v87Var = new v87(bq8Var, b);
                            krb krbVar = bq8Var.o;
                            Objects.requireNonNull(krbVar);
                            da4 da4Var = new da4(krbVar, (byte) 1);
                            bh3Var.i = v87Var;
                            bh3Var.j = da4Var;
                            bq8Var.v = (byte) 1;
                            aff affVar = bq8Var.p;
                            affVar.getClass();
                            affVar.i(0);
                            bq8Var.A++;
                            this.j = true;
                            return true;
                        }
                    } catch (p55 e) {
                        throw new ygf(e, et4Var);
                    }
                }
                aff affVar2 = bq8Var.p;
                affVar2.getClass();
                affVar2.i(0);
                bq8Var.A++;
                this.j = true;
                return true;
            } catch (hef e2) {
                throw new ygf(e2, et4Var);
            }
            aff a32 = bq8Var.b.a(bq8Var.a, xn2Var2, bq8Var, new da4(a2, (byte) 0), 0L, false);
            bq8Var.p = a32;
            a32.h(bq8Var.n);
            bq8Var.p.m(bq8Var.m);
            bq8Var.p.e();
            pair = bq8Var.t;
            if (pair != null) {
            }
            bh3Var.getClass();
            v87 v87Var2 = new v87(bq8Var, b);
            krb krbVar2 = bq8Var.o;
            Objects.requireNonNull(krbVar2);
            da4 da4Var2 = new da4(krbVar2, (byte) 1);
            bh3Var.i = v87Var2;
            bh3Var.j = da4Var2;
            bq8Var.v = (byte) 1;
        } catch (hef e3) {
            throw new ygf(e3, et4Var);
        }
        if (!(i == 6 ? agg.s() : i == 7 ? agg.t("EGL_EXT_gl_colorspace_bt2020_hlg") : true) && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            tgg.g("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            xn2Var = xn2.h;
        } else if (i == 2 || i == 10) {
            xn2Var = xn2.h;
        }
        xn2 xn2Var22 = xn2Var;
        irb irbVar2 = bq8Var.g;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        krb a22 = irbVar2.a(myLooper2, null);
        bq8Var.o = a22;
    }

    @Override // zgf
    public final void o(boolean z) {
        boolean z2 = this.j;
        bq8 bq8Var = this.k;
        if (z2) {
            aff affVar = bq8Var.p;
            affVar.getClass();
            affVar.flush();
        }
        this.f = -9223372036854775807L;
        bq8Var.b(z);
    }

    @Override // zgf
    public final void p(List list) {
        if (this.b.equals(list)) {
            return;
        }
        this.b = fv5.q(list);
        et4 et4Var = this.c;
        if (et4Var != null) {
            x(et4Var);
        }
    }

    @Override // zgf
    public final void q(long j, long j2) {
        this.k.e.q(j + this.e, j2);
    }

    @Override // zgf
    public final void r(boolean z) {
        bq8 bq8Var = this.k;
        if (bq8Var.d) {
            bq8Var.e.r(z);
        }
    }

    @Override // zgf
    public final void release() {
        bq8 bq8Var = this.k;
        if (bq8Var.v == 2) {
            return;
        }
        krb krbVar = bq8Var.o;
        if (krbVar != null) {
            krbVar.h();
        }
        aff affVar = bq8Var.p;
        if (affVar != null) {
            affVar.release();
        }
        bq8Var.t = null;
        bq8Var.v = (byte) 2;
    }

    @Override // zgf
    public final boolean s(boolean z) {
        boolean z2 = false;
        boolean z3 = z && this.j;
        bq8 bq8Var = this.k;
        bh3 bh3Var = bq8Var.e;
        if (z3 && bq8Var.u == 0) {
            z2 = true;
        }
        return bh3Var.a.b(z2);
    }

    @Override // zgf
    public final void t(gef gefVar) {
        bq8 bq8Var = this.k;
        bq8Var.q = gefVar;
        bq8Var.e.k = gefVar;
    }

    @Override // zgf
    public final boolean u() {
        return this.j;
    }

    @Override // zgf
    public final void v(int i, long j, et4 et4Var, List list) {
        wyh.q(this.j);
        this.b = fv5.q(list);
        this.d = true;
        this.c = et4Var;
        bq8 bq8Var = this.k;
        bq8Var.x = -9223372036854775807L;
        bq8Var.y = false;
        x(et4Var);
        long j2 = this.f;
        boolean z = j2 == -9223372036854775807L;
        if (bq8Var.d || z) {
            long j3 = z ? -4611686018427387904L : 1 + j2;
            bq8Var.k.b(j3, new aq8(this.e + j, i, j3));
        }
    }

    @Override // zgf
    public final void w() {
        bq8 bq8Var = this.k;
        bh3 bh3Var = bq8Var.e;
        if (bq8Var.k.u() == 0) {
            bh3Var.w();
            return;
        }
        ur urVar = new ur();
        boolean z = true;
        while (bq8Var.k.u() > 0) {
            aq8 aq8Var = (aq8) bq8Var.k.m();
            aq8Var.getClass();
            if (z) {
                int i = aq8Var.b;
                if (i == 0 || i == 1) {
                    aq8Var = new aq8(aq8Var.a, 0, aq8Var.c);
                } else {
                    bh3Var.w();
                }
                z = false;
            }
            urVar.b(aq8Var.c, aq8Var);
        }
        bq8Var.k = urVar;
    }

    public final void x(et4 et4Var) {
        dt4 a = et4Var.a();
        xn2 xn2Var = et4Var.L;
        if (xn2Var == null || !xn2Var.f()) {
            xn2Var = xn2.h;
        }
        a.K = xn2Var;
        et4 et4Var2 = new et4(a);
        int i = !this.d ? 2 : 1;
        aff affVar = this.k.p;
        affVar.getClass();
        affVar.l(0, i, et4Var2, this.b, 0L);
    }
}
