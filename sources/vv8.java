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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vv8 implements z1d {
    public final int a;
    public x06 b;
    public gx4 c;
    public boolean d;
    public long e;
    public long f;
    public int g;
    public w1d h;
    public Executor i;
    public boolean j;
    public final /* synthetic */ yv8 k;

    public vv8(yv8 yv8Var, Context context) {
        this.k = yv8Var;
        this.a = swc.Q(context) ? 1 : 5;
        zv4 zv4Var = x06.b;
        this.b = zp9.e;
        this.f = -9223372036854775807L;
        this.h = w1d.F;
        this.i = yv8.B;
    }

    @Override // z1d
    public final Surface a() {
        tjf.q(this.j);
        c0d c0dVar = this.k.p;
        c0dVar.getClass();
        return c0dVar.j(0);
    }

    @Override // z1d
    public final void b() {
        long j = this.f;
        yv8 yv8Var = this.k;
        yv8Var.x = j;
        if (yv8Var.w >= j) {
            yv8Var.e.b();
            yv8Var.y = true;
        }
    }

    @Override // z1d
    public final boolean c() {
        if (!this.j) {
            return false;
        }
        yv8 yv8Var = this.k;
        return yv8Var.u == 0 && yv8Var.y && yv8Var.e.c();
    }

    @Override // z1d
    public final void d() {
        if (this.j) {
            yv8 yv8Var = this.k;
            long j = yv8Var.w;
            yv8Var.b(false);
            c0d c0dVar = yv8Var.p;
            c0dVar.getClass();
            c0dVar.d();
            yv8Var.w = j;
        }
    }

    @Override // z1d
    public final void e(float f) {
        yv8 yv8Var = this.k;
        yv8Var.j.c(f);
        yv8Var.e.e(f);
    }

    @Override // z1d
    public final void f(Surface surface, e5b e5bVar) {
        yv8 yv8Var = this.k;
        Pair pair = yv8Var.t;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((e5b) yv8Var.t.second).equals(e5bVar)) {
            return;
        }
        yv8Var.t = Pair.create(surface, e5bVar);
        yv8Var.d(surface, e5bVar.a, e5bVar.b);
    }

    @Override // z1d
    public final boolean g(long j, x1d x1dVar) {
        int i;
        tjf.q(this.j);
        long j2 = j + this.e;
        yv8 yv8Var = this.k;
        uzc uzcVar = yv8Var.j;
        long j3 = uzcVar.a == -9223372036854775807L ? -9223372036854775807L : (long) (((j2 - r2) * uzcVar.c) + uzcVar.b);
        if (j3 != -9223372036854775807L) {
            long j4 = yv8Var.i;
            if (j4 != -9223372036854775807L && j3 < j4 && (i = this.g) < 2) {
                this.g = i + 1;
                ((k07) x1dVar).b();
                return true;
            }
        }
        int i2 = yv8Var.z;
        if (i2 != -1 && i2 == yv8Var.A) {
            c0d c0dVar = yv8Var.p;
            c0dVar.getClass();
            if (c0dVar.g(0) < this.a) {
                c0d c0dVar2 = yv8Var.p;
                c0dVar2.getClass();
                if (c0dVar2.f(0)) {
                    this.f = j2;
                    ((k07) x1dVar).a(j2 * 1000);
                    this.g = 0;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // z1d
    public final void h() {
        yv8 yv8Var = this.k;
        if (yv8Var.d) {
            yv8Var.e.h();
        }
    }

    @Override // z1d
    public final void i() {
        yv8 yv8Var = this.k;
        if (yv8Var.d) {
            yv8Var.e.i();
        }
    }

    @Override // z1d
    public final void j(long j) {
        this.e = j;
    }

    @Override // z1d
    public final void k(int i) {
        this.k.e.k(i);
    }

    @Override // z1d
    public final void l() {
        e5b e5bVar = e5b.c;
        int i = e5bVar.a;
        int i2 = e5bVar.b;
        yv8 yv8Var = this.k;
        yv8Var.d(null, i, i2);
        yv8Var.t = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b9  */
    @Override // z1d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(gx4 gx4Var) {
        Pair pair;
        tjf.q(!this.j);
        yv8 yv8Var = this.k;
        ck3 ck3Var = yv8Var.e;
        tjf.q(yv8Var.v == 0);
        rq2 rq2Var = gx4Var.L;
        if (rq2Var == null || !rq2Var.f()) {
            rq2Var = rq2.h;
        }
        int i = rq2Var.c;
        try {
            try {
                if (i == 7) {
                    try {
                        if (Build.VERSION.SDK_INT < 34 && i1e.s()) {
                            qq2 a = rq2Var.a();
                            a.c = 6;
                            rq2Var = a.a();
                            rq2 rq2Var2 = rq2Var;
                            yzb yzbVar = yv8Var.g;
                            Looper myLooper = Looper.myLooper();
                            myLooper.getClass();
                            a0c a2 = yzbVar.a(myLooper, null);
                            yv8Var.o = a2;
                            c0d a3 = yv8Var.b.a(yv8Var.a, rq2Var2, yv8Var, new wd4(a2, (byte) 0), 0L, false);
                            yv8Var.p = a3;
                            a3.h(yv8Var.n);
                            yv8Var.p.m(yv8Var.m);
                            yv8Var.p.e();
                            pair = yv8Var.t;
                            if (pair != null) {
                                Surface surface = (Surface) pair.first;
                                e5b e5bVar = (e5b) pair.second;
                                yv8Var.d(surface, e5bVar.a, e5bVar.b);
                            }
                            ck3Var.getClass();
                            jo4 jo4Var = new jo4((Object) yv8Var, (byte) 28);
                            a0c a0cVar = yv8Var.o;
                            Objects.requireNonNull(a0cVar);
                            wd4 wd4Var = new wd4(a0cVar, (byte) 1);
                            ck3Var.i = jo4Var;
                            ck3Var.j = wd4Var;
                            yv8Var.v = (byte) 1;
                            c0d c0dVar = yv8Var.p;
                            c0dVar.getClass();
                            c0dVar.i(0);
                            yv8Var.A++;
                            this.j = true;
                            return true;
                        }
                    } catch (u95 e) {
                        throw new y1d(e, gx4Var);
                    }
                }
                c0d c0dVar2 = yv8Var.p;
                c0dVar2.getClass();
                c0dVar2.i(0);
                yv8Var.A++;
                this.j = true;
                return true;
            } catch (jzc e2) {
                throw new y1d(e2, gx4Var);
            }
            c0d a32 = yv8Var.b.a(yv8Var.a, rq2Var2, yv8Var, new wd4(a2, (byte) 0), 0L, false);
            yv8Var.p = a32;
            a32.h(yv8Var.n);
            yv8Var.p.m(yv8Var.m);
            yv8Var.p.e();
            pair = yv8Var.t;
            if (pair != null) {
            }
            ck3Var.getClass();
            jo4 jo4Var2 = new jo4((Object) yv8Var, (byte) 28);
            a0c a0cVar2 = yv8Var.o;
            Objects.requireNonNull(a0cVar2);
            wd4 wd4Var2 = new wd4(a0cVar2, (byte) 1);
            ck3Var.i = jo4Var2;
            ck3Var.j = wd4Var2;
            yv8Var.v = (byte) 1;
        } catch (jzc e3) {
            throw new y1d(e3, gx4Var);
        }
        if (!(i == 6 ? i1e.s() : i == 7 ? i1e.t("EGL_EXT_gl_colorspace_bt2020_hlg") : true) && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            b2e.g("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            rq2Var = rq2.h;
        } else if (i == 2 || i == 10) {
            rq2Var = rq2.h;
        }
        rq2 rq2Var22 = rq2Var;
        yzb yzbVar2 = yv8Var.g;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        a0c a22 = yzbVar2.a(myLooper2, null);
        yv8Var.o = a22;
    }

    @Override // z1d
    public final void n(boolean z) {
        boolean z2 = this.j;
        yv8 yv8Var = this.k;
        if (z2) {
            c0d c0dVar = yv8Var.p;
            c0dVar.getClass();
            c0dVar.flush();
        }
        this.f = -9223372036854775807L;
        yv8Var.b(z);
    }

    @Override // z1d
    public final void o(List list) {
        if (this.b.equals(list)) {
            return;
        }
        this.b = x06.q(list);
        gx4 gx4Var = this.c;
        if (gx4Var != null) {
            x(gx4Var);
        }
    }

    @Override // z1d
    public final void p(long j, long j2) {
        this.k.e.p(j + this.e, j2);
    }

    @Override // z1d
    public final void q(boolean z) {
        yv8 yv8Var = this.k;
        if (yv8Var.d) {
            yv8Var.e.q(z);
        }
    }

    @Override // z1d
    public final boolean r(boolean z) {
        boolean z2 = false;
        boolean z3 = z && this.j;
        yv8 yv8Var = this.k;
        ck3 ck3Var = yv8Var.e;
        if (z3 && yv8Var.u == 0) {
            z2 = true;
        }
        return ck3Var.a.b(z2);
    }

    @Override // z1d
    public final void release() {
        yv8 yv8Var = this.k;
        if (yv8Var.v == 2) {
            return;
        }
        a0c a0cVar = yv8Var.o;
        if (a0cVar != null) {
            a0cVar.h();
        }
        c0d c0dVar = yv8Var.p;
        if (c0dVar != null) {
            c0dVar.release();
        }
        yv8Var.t = null;
        yv8Var.v = (byte) 2;
    }

    @Override // z1d
    public final void s(izc izcVar) {
        yv8 yv8Var = this.k;
        yv8Var.q = izcVar;
        yv8Var.e.k = izcVar;
    }

    @Override // z1d
    public final void t(ci3 ci3Var) {
        this.h = ci3Var;
        this.i = gv3.a;
    }

    @Override // z1d
    public final boolean u() {
        return this.j;
    }

    @Override // z1d
    public final void v(int i, long j, gx4 gx4Var, List list) {
        tjf.q(this.j);
        this.b = x06.q(list);
        this.d = true;
        this.c = gx4Var;
        yv8 yv8Var = this.k;
        yv8Var.x = -9223372036854775807L;
        yv8Var.y = false;
        x(gx4Var);
        long j2 = this.f;
        boolean z = j2 == -9223372036854775807L;
        if (yv8Var.d || z) {
            long j3 = z ? -4611686018427387904L : 1 + j2;
            yv8Var.k.b(j3, new xv8(this.e + j, i, j3));
        }
    }

    @Override // z1d
    public final void w() {
        yv8 yv8Var = this.k;
        ck3 ck3Var = yv8Var.e;
        if (yv8Var.k.u() == 0) {
            ck3Var.w();
            return;
        }
        js jsVar = new js();
        boolean z = true;
        while (yv8Var.k.u() > 0) {
            xv8 xv8Var = (xv8) yv8Var.k.m();
            xv8Var.getClass();
            if (z) {
                int i = xv8Var.b;
                if (i == 0 || i == 1) {
                    xv8Var = new xv8(xv8Var.a, 0, xv8Var.c);
                } else {
                    ck3Var.w();
                }
                z = false;
            }
            jsVar.b(xv8Var.c, xv8Var);
        }
        yv8Var.k = jsVar;
    }

    public final void x(gx4 gx4Var) {
        fx4 a = gx4Var.a();
        rq2 rq2Var = gx4Var.L;
        if (rq2Var == null || !rq2Var.f()) {
            rq2Var = rq2.h;
        }
        a.K = rq2Var;
        gx4 gx4Var2 = new gx4(a);
        int i = !this.d ? 2 : 1;
        c0d c0dVar = this.k.p;
        c0dVar.getClass();
        c0dVar.l(0, i, gx4Var2, this.b, 0L);
    }
}
