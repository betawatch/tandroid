// default package

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.Trace;
import android.util.Pair;
import android.view.Surface;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vh8 implements wic {
    public op5 a;
    public ip4 b;
    public long c;
    public int d;
    public Executor e;
    public final /* synthetic */ zh8 f;

    public vh8(zh8 zh8Var, Context context) {
        this.f = zh8Var;
        xec.O(context);
        mp5 mp5Var = op5.b;
        this.a = rb9.e;
        this.e = zh8.q;
    }

    @Override // wic
    public final boolean a() {
        return false;
    }

    @Override // wic
    public final Surface b() {
        yye.p(false);
        throw null;
    }

    @Override // wic
    public final void c(Surface surface, dpa dpaVar) {
        zh8 zh8Var = this.f;
        Pair pair = zh8Var.l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((dpa) zh8Var.l.second).equals(dpaVar)) {
            return;
        }
        zh8Var.l = Pair.create(surface, dpaVar);
        int i = dpaVar.a;
    }

    @Override // wic
    public final void d(float f) {
        zh8 zh8Var = this.f;
        zh8Var.i.c(f);
        zh8Var.e.d(f);
    }

    @Override // wic
    public final void e() {
        zh8 zh8Var = this.f;
        if (zh8Var.d) {
            zh8Var.e.e();
        }
    }

    @Override // wic
    public final void f() {
        zh8 zh8Var = this.f;
        if (zh8Var.d) {
            zh8Var.e.f();
        }
    }

    @Override // wic
    public final void g(ip4 ip4Var, long j, int i, List list) {
        yye.p(false);
        this.a = op5.q(list);
        this.b = ip4Var;
        hp4 a = ip4Var.a();
        km2 km2Var = ip4Var.L;
        if (km2Var == null || !km2Var.d()) {
            km2Var = km2.h;
        }
        a.K = km2Var;
        new ip4(a);
        throw null;
    }

    @Override // wic
    public final void h(long j) {
        this.c = j;
    }

    @Override // wic
    public final void i(e44 e44Var) {
        this.e = wo3.a;
    }

    @Override // wic
    public final void j() {
        zh8 zh8Var = this.f;
        if (zh8Var.o >= -9223372036854775807L) {
            zh8Var.e.j();
        }
    }

    @Override // wic
    public final void k(int i) {
        this.f.e.k(i);
    }

    @Override // wic
    public final void l() {
        int i = dpa.c.a;
        this.f.l = null;
    }

    @Override // wic
    public final boolean m(long j, do6 do6Var) {
        int i;
        yye.p(false);
        long j2 = j + this.c;
        zh8 zh8Var = this.f;
        mhc mhcVar = zh8Var.i;
        long j3 = mhcVar.a == -9223372036854775807L ? -9223372036854775807L : (long) (((j2 - r3) * mhcVar.c) + mhcVar.b);
        if (j3 != -9223372036854775807L) {
            long j4 = zh8Var.h;
            if (j4 != -9223372036854775807L && j3 < j4 && (i = this.d) < 2) {
                this.d = i + 1;
                go6 go6Var = do6Var.c;
                on6 on6Var = do6Var.a;
                int i2 = do6Var.b;
                Trace.beginSection("dropVideoBuffer");
                on6Var.c(i2);
                Trace.endSection();
                go6Var.Y0(0, 1);
                return true;
            }
        }
        int i3 = zh8Var.p;
        if (i3 == -1 || i3 != 0) {
            return false;
        }
        throw null;
    }

    @Override // wic
    public final boolean n(ip4 ip4Var) {
        zh8 zh8Var = this.f;
        boolean z = true;
        yye.p(zh8Var.n == 0);
        km2 km2Var = ip4Var.L;
        if (km2Var == null || !km2Var.d()) {
            km2Var = km2.h;
        }
        int i = km2Var.c;
        if (i == 7) {
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 34) {
                    if (i2 >= 33 && lqe.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                        ljb ljbVar = zh8Var.f;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        zh8Var.k = ljbVar.a(myLooper, null);
                        zh8Var.b.a();
                        throw null;
                    }
                }
            } catch (dz4 e) {
                throw new vic(e, ip4Var);
            }
        }
        if (i == 6) {
            if (Build.VERSION.SDK_INT < 33 || !lqe.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                z = false;
            }
        } else if (i == 7) {
            z = lqe.b("EGL_EXT_gl_colorspace_bt2020_hlg");
        }
        if (!z && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            bid.f("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            km2 km2Var2 = km2.h;
        } else if (i == 2 || i == 10) {
            km2 km2Var3 = km2.h;
        }
        ljb ljbVar2 = zh8Var.f;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        zh8Var.k = ljbVar2.a(myLooper2, null);
        zh8Var.b.a();
        throw null;
    }

    @Override // wic
    public final void o(boolean z) {
        iq iqVar;
        zh8 zh8Var = this.f;
        yd3 yd3Var = zh8Var.e;
        if (zh8Var.n == 1) {
            zh8Var.m++;
            yd3Var.o(z);
            while (true) {
                int p = zh8Var.j.p();
                iqVar = zh8Var.j;
                if (p <= 1) {
                    break;
                } else {
                    iqVar.i();
                }
            }
            if (iqVar.p() == 1) {
                ((yh8) zh8Var.j.i()).getClass();
                throw null;
            }
            zh8Var.o = -9223372036854775807L;
            njb njbVar = zh8Var.k;
            njbVar.getClass();
            njbVar.e(new h58(zh8Var, (byte) 27));
        }
    }

    @Override // wic
    public final void p(List list) {
        if (this.a.equals(list)) {
            return;
        }
        this.a = op5.q(list);
        ip4 ip4Var = this.b;
        if (ip4Var == null) {
            return;
        }
        hp4 a = ip4Var.a();
        km2 km2Var = ip4Var.L;
        if (km2Var == null || !km2Var.d()) {
            km2Var = km2.h;
        }
        a.K = km2Var;
        new ip4(a);
        throw null;
    }

    @Override // wic
    public final void q(long j, long j2) {
        this.f.e.q(j + this.c, j2);
    }

    @Override // wic
    public final void r(boolean z) {
        zh8 zh8Var = this.f;
        if (zh8Var.d) {
            zh8Var.e.r(z);
        }
    }

    @Override // wic
    public final void release() {
        zh8 zh8Var = this.f;
        if (zh8Var.n == 2) {
            return;
        }
        njb njbVar = zh8Var.k;
        if (njbVar != null) {
            njbVar.f();
        }
        zh8Var.l = null;
        zh8Var.n = (byte) 2;
    }

    @Override // wic
    public final boolean s(boolean z) {
        return this.f.e.a.b(false);
    }

    @Override // wic
    public final void t(jhc jhcVar) {
        this.f.e.k = jhcVar;
    }

    @Override // wic
    public final boolean v() {
        return false;
    }

    @Override // wic
    public final void w() {
        zh8 zh8Var = this.f;
        if (zh8Var.j.p() == 0) {
            zh8Var.e.w();
            return;
        }
        iq iqVar = new iq();
        if (zh8Var.j.p() <= 0) {
            zh8Var.j = iqVar;
        } else {
            ((yh8) zh8Var.j.i()).getClass();
            throw null;
        }
    }

    @Override // wic
    public final void u() {
    }
}
