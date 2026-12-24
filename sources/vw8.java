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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vw8 implements k3d {
    public final int a;
    public b16 b;
    public ix4 c;
    public boolean d;
    public long e;
    public long f;
    public int g;
    public h3d h;
    public Executor i;
    public boolean j;
    public final /* synthetic */ yw8 k;

    public vw8(yw8 yw8Var, Context context) {
        this.k = yw8Var;
        this.a = ayc.Q(context) ? 1 : 5;
        bw4 bw4Var = b16.b;
        this.b = zq9.e;
        this.f = -9223372036854775807L;
        this.h = h3d.F;
        this.i = yw8.B;
    }

    @Override // k3d
    public final Surface a() {
        alf.q(this.j);
        o1d o1dVar = this.k.p;
        o1dVar.getClass();
        return o1dVar.j(0);
    }

    @Override // k3d
    public final void b() {
        long j = this.f;
        yw8 yw8Var = this.k;
        yw8Var.x = j;
        if (yw8Var.w >= j) {
            yw8Var.e.b();
            yw8Var.y = true;
        }
    }

    @Override // k3d
    public final boolean c() {
        if (!this.j) {
            return false;
        }
        yw8 yw8Var = this.k;
        return yw8Var.u == 0 && yw8Var.y && yw8Var.e.c();
    }

    @Override // k3d
    public final void d() {
        if (this.j) {
            yw8 yw8Var = this.k;
            long j = yw8Var.w;
            yw8Var.b(false);
            o1d o1dVar = yw8Var.p;
            o1dVar.getClass();
            o1dVar.d();
            yw8Var.w = j;
        }
    }

    @Override // k3d
    public final void e(float f) {
        yw8 yw8Var = this.k;
        yw8Var.j.c(f);
        yw8Var.e.e(f);
    }

    @Override // k3d
    public final void f(Surface surface, d6b d6bVar) {
        yw8 yw8Var = this.k;
        Pair pair = yw8Var.t;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((d6b) yw8Var.t.second).equals(d6bVar)) {
            return;
        }
        yw8Var.t = Pair.create(surface, d6bVar);
        yw8Var.d(surface, d6bVar.a, d6bVar.b);
    }

    @Override // k3d
    public final boolean g(long j, i3d i3dVar) {
        int i;
        alf.q(this.j);
        long j2 = j + this.e;
        yw8 yw8Var = this.k;
        g1d g1dVar = yw8Var.j;
        long j3 = g1dVar.a == -9223372036854775807L ? -9223372036854775807L : (long) (((j2 - r2) * g1dVar.c) + g1dVar.b);
        if (j3 != -9223372036854775807L) {
            long j4 = yw8Var.i;
            if (j4 != -9223372036854775807L && j3 < j4 && (i = this.g) < 2) {
                this.g = i + 1;
                ((z07) i3dVar).b();
                return true;
            }
        }
        int i2 = yw8Var.z;
        if (i2 != -1 && i2 == yw8Var.A) {
            o1d o1dVar = yw8Var.p;
            o1dVar.getClass();
            if (o1dVar.g(0) < this.a) {
                o1d o1dVar2 = yw8Var.p;
                o1dVar2.getClass();
                if (o1dVar2.f(0)) {
                    this.f = j2;
                    ((z07) i3dVar).a(j2 * 1000);
                    this.g = 0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // k3d
    public final void h() {
        yw8 yw8Var = this.k;
        if (yw8Var.d) {
            yw8Var.e.h();
        }
    }

    @Override // k3d
    public final void i() {
        yw8 yw8Var = this.k;
        if (yw8Var.d) {
            yw8Var.e.i();
        }
    }

    @Override // k3d
    public final void j(long j) {
        this.e = j;
    }

    @Override // k3d
    public final void k(int i) {
        this.k.e.k(i);
    }

    @Override // k3d
    public final void l() {
        d6b d6bVar = d6b.c;
        int i = d6bVar.a;
        int i2 = d6bVar.b;
        yw8 yw8Var = this.k;
        yw8Var.d(null, i, i2);
        yw8Var.t = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b9  */
    @Override // k3d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(ix4 ix4Var) {
        Pair pair;
        alf.q(!this.j);
        yw8 yw8Var = this.k;
        ek3 ek3Var = yw8Var.e;
        alf.q(yw8Var.v == 0);
        tq2 tq2Var = ix4Var.L;
        if (tq2Var == null || !tq2Var.f()) {
            tq2Var = tq2.h;
        }
        int i = tq2Var.c;
        try {
            try {
                if (i == 7) {
                    try {
                        if (Build.VERSION.SDK_INT < 34 && q2e.s()) {
                            sq2 a = tq2Var.a();
                            a.c = 6;
                            tq2Var = a.a();
                            tq2 tq2Var2 = tq2Var;
                            f1c f1cVar = yw8Var.g;
                            Looper myLooper = Looper.myLooper();
                            myLooper.getClass();
                            h1c a2 = f1cVar.a(myLooper, null);
                            yw8Var.o = a2;
                            o1d a3 = yw8Var.b.a(yw8Var.a, tq2Var2, yw8Var, new yd4(a2, (byte) 0), 0L, false);
                            yw8Var.p = a3;
                            a3.h(yw8Var.n);
                            yw8Var.p.m(yw8Var.m);
                            yw8Var.p.e();
                            pair = yw8Var.t;
                            if (pair != null) {
                                Surface surface = (Surface) pair.first;
                                d6b d6bVar = (d6b) pair.second;
                                yw8Var.d(surface, d6bVar.a, d6bVar.b);
                            }
                            ek3Var.getClass();
                            lo4 lo4Var = new lo4((Object) yw8Var, (byte) 28);
                            h1c h1cVar = yw8Var.o;
                            Objects.requireNonNull(h1cVar);
                            yd4 yd4Var = new yd4(h1cVar, (byte) 1);
                            ek3Var.i = lo4Var;
                            ek3Var.j = yd4Var;
                            yw8Var.v = (byte) 1;
                            o1d o1dVar = yw8Var.p;
                            o1dVar.getClass();
                            o1dVar.i(0);
                            yw8Var.A++;
                            this.j = true;
                            return true;
                        }
                    } catch (w95 e) {
                        throw new j3d(e, ix4Var);
                    }
                }
                o1d o1dVar2 = yw8Var.p;
                o1dVar2.getClass();
                o1dVar2.i(0);
                yw8Var.A++;
                this.j = true;
                return true;
            } catch (v0d e2) {
                throw new j3d(e2, ix4Var);
            }
            o1d a32 = yw8Var.b.a(yw8Var.a, tq2Var2, yw8Var, new yd4(a2, (byte) 0), 0L, false);
            yw8Var.p = a32;
            a32.h(yw8Var.n);
            yw8Var.p.m(yw8Var.m);
            yw8Var.p.e();
            pair = yw8Var.t;
            if (pair != null) {
            }
            ek3Var.getClass();
            lo4 lo4Var2 = new lo4((Object) yw8Var, (byte) 28);
            h1c h1cVar2 = yw8Var.o;
            Objects.requireNonNull(h1cVar2);
            yd4 yd4Var2 = new yd4(h1cVar2, (byte) 1);
            ek3Var.i = lo4Var2;
            ek3Var.j = yd4Var2;
            yw8Var.v = (byte) 1;
        } catch (v0d e3) {
            throw new j3d(e3, ix4Var);
        }
        if (!(i == 6 ? q2e.s() : i == 7 ? q2e.t("EGL_EXT_gl_colorspace_bt2020_hlg") : true) && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            j3e.g("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            tq2Var = tq2.h;
        } else if (i == 2 || i == 10) {
            tq2Var = tq2.h;
        }
        tq2 tq2Var22 = tq2Var;
        f1c f1cVar2 = yw8Var.g;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        h1c a22 = f1cVar2.a(myLooper2, null);
        yw8Var.o = a22;
    }

    @Override // k3d
    public final void n(boolean z) {
        boolean z2 = this.j;
        yw8 yw8Var = this.k;
        if (z2) {
            o1d o1dVar = yw8Var.p;
            o1dVar.getClass();
            o1dVar.flush();
        }
        this.f = -9223372036854775807L;
        yw8Var.b(z);
    }

    @Override // k3d
    public final void o(List list) {
        if (this.b.equals(list)) {
            return;
        }
        this.b = b16.q(list);
        ix4 ix4Var = this.c;
        if (ix4Var != null) {
            x(ix4Var);
        }
    }

    @Override // k3d
    public final void p(long j, long j2) {
        this.k.e.p(j + this.e, j2);
    }

    @Override // k3d
    public final void q(boolean z) {
        yw8 yw8Var = this.k;
        if (yw8Var.d) {
            yw8Var.e.q(z);
        }
    }

    @Override // k3d
    public final boolean r(boolean z) {
        boolean z2 = false;
        boolean z3 = z && this.j;
        yw8 yw8Var = this.k;
        ek3 ek3Var = yw8Var.e;
        if (z3 && yw8Var.u == 0) {
            z2 = true;
        }
        return ek3Var.a.b(z2);
    }

    @Override // k3d
    public final void release() {
        yw8 yw8Var = this.k;
        if (yw8Var.v == 2) {
            return;
        }
        h1c h1cVar = yw8Var.o;
        if (h1cVar != null) {
            h1cVar.h();
        }
        o1d o1dVar = yw8Var.p;
        if (o1dVar != null) {
            o1dVar.release();
        }
        yw8Var.t = null;
        yw8Var.v = (byte) 2;
    }

    @Override // k3d
    public final void s(u0d u0dVar) {
        yw8 yw8Var = this.k;
        yw8Var.q = u0dVar;
        yw8Var.e.k = u0dVar;
    }

    @Override // k3d
    public final void t(ei3 ei3Var) {
        this.h = ei3Var;
        this.i = iv3.a;
    }

    @Override // k3d
    public final boolean u() {
        return this.j;
    }

    @Override // k3d
    public final void v(int i, long j, ix4 ix4Var, List list) {
        alf.q(this.j);
        this.b = b16.q(list);
        this.d = true;
        this.c = ix4Var;
        yw8 yw8Var = this.k;
        yw8Var.x = -9223372036854775807L;
        yw8Var.y = false;
        x(ix4Var);
        long j2 = this.f;
        boolean z = j2 == -9223372036854775807L;
        if (yw8Var.d || z) {
            long j3 = z ? -4611686018427387904L : 1 + j2;
            yw8Var.k.b(j3, new xw8(this.e + j, i, j3));
        }
    }

    @Override // k3d
    public final void w() {
        yw8 yw8Var = this.k;
        ek3 ek3Var = yw8Var.e;
        if (yw8Var.k.u() == 0) {
            ek3Var.w();
            return;
        }
        js jsVar = new js();
        boolean z = true;
        while (yw8Var.k.u() > 0) {
            xw8 xw8Var = (xw8) yw8Var.k.m();
            xw8Var.getClass();
            if (z) {
                int i = xw8Var.b;
                if (i == 0 || i == 1) {
                    xw8Var = new xw8(xw8Var.a, 0, xw8Var.c);
                } else {
                    ek3Var.w();
                }
                z = false;
            }
            jsVar.b(xw8Var.c, xw8Var);
        }
        yw8Var.k = jsVar;
    }

    public final void x(ix4 ix4Var) {
        hx4 a = ix4Var.a();
        tq2 tq2Var = ix4Var.L;
        if (tq2Var == null || !tq2Var.f()) {
            tq2Var = tq2.h;
        }
        a.K = tq2Var;
        ix4 ix4Var2 = new ix4(a);
        int i = !this.d ? 2 : 1;
        o1d o1dVar = this.k.p;
        o1dVar.getClass();
        o1dVar.l(0, i, ix4Var2, this.b, 0L);
    }
}
