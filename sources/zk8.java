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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class zk8 implements hmc {
    public ks5 a;
    public er4 b;
    public long c;
    public int d;
    public Executor e;
    public final /* synthetic */ dl8 f;

    public zk8(dl8 dl8Var, Context context) {
        this.f = dl8Var;
        hic.O(context);
        is5 is5Var = ks5.b;
        this.a = te9.e;
        this.e = dl8.q;
    }

    @Override // hmc
    public final boolean a() {
        return false;
    }

    @Override // hmc
    public final Surface b() {
        v2f.p(false);
        throw null;
    }

    @Override // hmc
    public final void c(Surface surface, hsa hsaVar) {
        dl8 dl8Var = this.f;
        Pair pair = dl8Var.l;
        if (pair != null && ((Surface) pair.first).equals(surface) && ((hsa) dl8Var.l.second).equals(hsaVar)) {
            return;
        }
        dl8Var.l = Pair.create(surface, hsaVar);
        int i = hsaVar.a;
    }

    @Override // hmc
    public final void d() {
        dl8 dl8Var = this.f;
        if (dl8Var.d) {
            dl8Var.e.d();
        }
    }

    @Override // hmc
    public final void e(float f) {
        dl8 dl8Var = this.f;
        dl8Var.i.c(f);
        dl8Var.e.e(f);
    }

    @Override // hmc
    public final void f() {
        dl8 dl8Var = this.f;
        if (dl8Var.d) {
            dl8Var.e.f();
        }
    }

    @Override // hmc
    public final void g(er4 er4Var, long j, int i, List list) {
        v2f.p(false);
        this.a = ks5.q(list);
        this.b = er4Var;
        dr4 a = er4Var.a();
        tn2 tn2Var = er4Var.L;
        if (tn2Var == null || !tn2Var.d()) {
            tn2Var = tn2.h;
        }
        a.K = tn2Var;
        new er4(a);
        throw null;
    }

    @Override // hmc
    public final void h(long j) {
        this.c = j;
    }

    @Override // hmc
    public final void i() {
        dl8 dl8Var = this.f;
        if (dl8Var.o >= -9223372036854775807L) {
            dl8Var.e.i();
        }
    }

    @Override // hmc
    public final void j(int i) {
        this.f.e.j(i);
    }

    @Override // hmc
    public final void k() {
        int i = hsa.c.a;
        this.f.l = null;
    }

    @Override // hmc
    public final boolean l(long j, yq6 yq6Var) {
        int i;
        v2f.p(false);
        long j2 = j + this.c;
        dl8 dl8Var = this.f;
        xkc xkcVar = dl8Var.i;
        long j3 = xkcVar.a == -9223372036854775807L ? -9223372036854775807L : (long) (((j2 - r3) * xkcVar.c) + xkcVar.b);
        if (j3 != -9223372036854775807L) {
            long j4 = dl8Var.h;
            if (j4 != -9223372036854775807L && j3 < j4 && (i = this.d) < 2) {
                this.d = i + 1;
                br6 br6Var = yq6Var.c;
                jq6 jq6Var = yq6Var.a;
                int i2 = yq6Var.b;
                Trace.beginSection("dropVideoBuffer");
                jq6Var.c(i2);
                Trace.endSection();
                br6Var.Y0(0, 1);
                return true;
            }
        }
        int i3 = dl8Var.p;
        if (i3 == -1 || i3 != 0) {
            return false;
        }
        throw null;
    }

    @Override // hmc
    public final boolean m(er4 er4Var) {
        dl8 dl8Var = this.f;
        boolean z = true;
        v2f.p(dl8Var.n == 0);
        tn2 tn2Var = er4Var.L;
        if (tn2Var == null || !tn2Var.d()) {
            tn2Var = tn2.h;
        }
        int i = tn2Var.c;
        if (i == 7) {
            try {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 < 34) {
                    if (i2 >= 33 && jue.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                        rmb rmbVar = dl8Var.f;
                        Looper myLooper = Looper.myLooper();
                        myLooper.getClass();
                        dl8Var.k = rmbVar.a(myLooper, null);
                        dl8Var.b.a();
                        throw null;
                    }
                }
            } catch (q15 e) {
                throw new gmc(e, er4Var);
            }
        }
        if (i == 6) {
            if (Build.VERSION.SDK_INT < 33 || !jue.b("EGL_EXT_gl_colorspace_bt2020_pq")) {
                z = false;
            }
        } else if (i == 7) {
            z = jue.b("EGL_EXT_gl_colorspace_bt2020_hlg");
        }
        if (!z && Build.VERSION.SDK_INT >= 29) {
            Locale locale = Locale.US;
            amd.f("PlaybackVidGraphWrapper", "Color transfer " + i + " is not supported. Falling back to OpenGl tone mapping.");
            tn2 tn2Var2 = tn2.h;
        } else if (i == 2 || i == 10) {
            tn2 tn2Var3 = tn2.h;
        }
        rmb rmbVar2 = dl8Var.f;
        Looper myLooper2 = Looper.myLooper();
        myLooper2.getClass();
        dl8Var.k = rmbVar2.a(myLooper2, null);
        dl8Var.b.a();
        throw null;
    }

    @Override // hmc
    public final void n(boolean z) {
        vq vqVar;
        dl8 dl8Var = this.f;
        qf3 qf3Var = dl8Var.e;
        byte b = 1;
        if (dl8Var.n == 1) {
            dl8Var.m++;
            qf3Var.n(z);
            while (true) {
                int s = dl8Var.j.s();
                vqVar = dl8Var.j;
                if (s <= 1) {
                    break;
                } else {
                    vqVar.l();
                }
            }
            if (vqVar.s() == 1) {
                ((cl8) dl8Var.j.l()).getClass();
                throw null;
            }
            dl8Var.o = -9223372036854775807L;
            tmb tmbVar = dl8Var.k;
            tmbVar.getClass();
            tmbVar.e(new rj8(dl8Var, b));
        }
    }

    @Override // hmc
    public final void o(List list) {
        if (this.a.equals(list)) {
            return;
        }
        this.a = ks5.q(list);
        er4 er4Var = this.b;
        if (er4Var == null) {
            return;
        }
        dr4 a = er4Var.a();
        tn2 tn2Var = er4Var.L;
        if (tn2Var == null || !tn2Var.d()) {
            tn2Var = tn2.h;
        }
        a.K = tn2Var;
        new er4(a);
        throw null;
    }

    @Override // hmc
    public final void p(long j, long j2) {
        this.f.e.p(j + this.c, j2);
    }

    @Override // hmc
    public final void q(boolean z) {
        dl8 dl8Var = this.f;
        if (dl8Var.d) {
            dl8Var.e.q(z);
        }
    }

    @Override // hmc
    public final boolean r(boolean z) {
        return this.f.e.a.b(false);
    }

    @Override // hmc
    public final void release() {
        dl8 dl8Var = this.f;
        if (dl8Var.n == 2) {
            return;
        }
        tmb tmbVar = dl8Var.k;
        if (tmbVar != null) {
            tmbVar.f();
        }
        dl8Var.l = null;
        dl8Var.n = (byte) 2;
    }

    @Override // hmc
    public final void s(ukc ukcVar) {
        this.f.e.k = ukcVar;
    }

    @Override // hmc
    public final void u(oz3 oz3Var) {
        this.e = oq3.a;
    }

    @Override // hmc
    public final boolean v() {
        return false;
    }

    @Override // hmc
    public final void w() {
        dl8 dl8Var = this.f;
        if (dl8Var.j.s() == 0) {
            dl8Var.e.w();
            return;
        }
        vq vqVar = new vq();
        if (dl8Var.j.s() <= 0) {
            dl8Var.j = vqVar;
        } else {
            ((cl8) dl8Var.j.l()).getClass();
            throw null;
        }
    }

    @Override // hmc
    public final void t() {
    }
}
