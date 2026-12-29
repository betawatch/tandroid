// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.opengl.EGLDisplay;
import android.os.Build;
import j$.util.Objects;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xg3 implements qef {
    public static final /* synthetic */ int z = 0;
    public final Context b;
    public final g55 c;
    public final boolean d;
    public final EGLDisplay e;
    public final xd1 f;
    public final mef g;
    public final pef h;
    public final Executor i;
    public final boolean j;
    public final qm4 k;
    public final rt2 m;
    public final rt2 n;
    public wg3 o;
    public wg3 p;
    public boolean q;
    public final xn2 t;
    public final yk9 v;
    public volatile kw4 w;
    public volatile boolean x;
    public volatile boolean y;
    public final ArrayList r = new ArrayList();
    public final Object s = new Object();
    public final pb3 u = pb3.b;
    public final ArrayList l = new ArrayList();

    static {
        v07.a("media3.effect");
    }

    public xg3(Context context, g55 g55Var, boolean z2, EGLDisplay eGLDisplay, xd1 xd1Var, mef mefVar, pef pefVar, Executor executor, qm4 qm4Var, boolean z3, xn2 xn2Var, yk9 yk9Var) {
        this.b = context;
        this.c = g55Var;
        this.d = z2;
        this.e = eGLDisplay;
        this.f = xd1Var;
        this.g = mefVar;
        this.h = pefVar;
        this.i = executor;
        this.j = z3;
        this.t = xn2Var;
        this.v = yk9Var;
        this.k = qm4Var;
        rt2 rt2Var = new rt2();
        this.m = rt2Var;
        rt2Var.e();
        rt2 rt2Var2 = new rt2();
        this.n = rt2Var2;
        rt2Var2.e();
        vn2 vn2Var = new vn2((byte) 5, this, executor, pefVar, mefVar, yk9Var, false);
        qm4Var.h.h();
        qm4Var.w = vn2Var;
    }

    public static void a(g55 g55Var, gj9 gj9Var, qm4 qm4Var, mef mefVar, pef pefVar, Executor executor) {
        ArrayList arrayList = new ArrayList(gj9Var);
        arrayList.add(qm4Var);
        int i = 0;
        while (i < arrayList.size() - 1) {
            m55 m55Var = (m55) arrayList.get(i);
            i++;
            m55 m55Var2 = (m55) arrayList.get(i);
            d57 d57Var = new d57(g55Var, m55Var, m55Var2, mefVar);
            m55Var.f(d57Var);
            m55Var.e(executor, new pg3(pefVar, (byte) 0));
            m55Var2.g(d57Var);
        }
    }

    public static gj9 d(Context context, gj9 gj9Var, xn2 xn2Var, qm4 qm4Var) {
        dv5 dv5Var = new dv5(4);
        dv5 dv5Var2 = new dv5(4);
        dv5 dv5Var3 = new dv5(4);
        for (int i = 0; i < gj9Var.d; i++) {
            qy3 qy3Var = (qy3) gj9Var.get(i);
            wyh.e("DefaultVideoFrameProcessor only supports GlEffects", qy3Var instanceof f55);
            f55 f55Var = (f55) qy3Var;
            if (f55Var instanceof st6) {
                dv5Var2.c((st6) f55Var);
            } else {
                boolean h = xn2.h(xn2Var);
                gj9 g = dv5Var2.g();
                gj9 g2 = dv5Var3.g();
                if (!g.isEmpty() || !g2.isEmpty()) {
                    gj9 gj9Var2 = nf3.w;
                    dv5Var.c(new nf3(nf3.k(context, R.raw.vertex_shader_transformation_es2, g2.isEmpty() ? R.raw.fragment_shader_copy_es2 : R.raw.fragment_shader_transformation_es2), fv5.q(g), fv5.q(g2), h));
                    dv5Var2 = new dv5(4);
                    dv5Var3 = new dv5(4);
                }
                dv5Var.c(f55Var.f(context, h));
            }
        }
        gj9 g3 = dv5Var2.g();
        gj9 g4 = dv5Var3.g();
        qm4Var.h.h();
        ArrayList arrayList = qm4Var.b;
        arrayList.clear();
        arrayList.addAll(g3);
        ArrayList arrayList2 = qm4Var.c;
        arrayList2.clear();
        arrayList2.addAll(g4);
        qm4Var.x = true;
        return dv5Var.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0096, code lost:
    
        if (r10.r.equals(r11.c) == false) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(wg3 wg3Var, boolean z2) {
        ArrayList arrayList;
        xn2 xn2Var = wg3Var.b.L;
        xn2Var.getClass();
        xn2 xn2Var2 = this.t;
        int i = 0;
        boolean z3 = true;
        if (xn2.h(xn2Var)) {
            wyh.f(xn2Var.a == 6);
        }
        if (xn2.h(xn2Var) || xn2.h(xn2Var2)) {
            try {
                if (agg.o() != 3) {
                    throw new hef("OpenGL ES 3.0 context support is required for HDR input or output.");
                }
            } catch (p55 e) {
                throw hef.a(e, -9223372036854775807L);
            }
        }
        wyh.f(xn2Var.f());
        wyh.f(xn2Var.c != 1);
        boolean f = xn2Var2.f();
        int i2 = xn2Var2.a;
        int i3 = xn2Var2.c;
        wyh.f(f);
        wyh.f(i3 != 1);
        if (xn2.h(xn2Var) != xn2.h(xn2Var2)) {
            if ((xn2Var.a != 6 || i2 == 6 || !xn2.h(xn2Var) || (i3 != 10 && i3 != 3)) && (!xn2Var.equals(xn2.i) || i2 != 6 || !xn2.h(xn2Var2))) {
                z3 = false;
            }
            wyh.f(z3);
        }
        this.n.d();
        if (!z2) {
            try {
            } finally {
                this.n.e();
            }
        }
        while (true) {
            int size = this.l.size();
            arrayList = this.l;
            if (i >= size) {
                break;
            }
            ((m55) arrayList.get(i)).release();
            i++;
        }
        arrayList.clear();
        dv5 dv5Var = new dv5(4);
        dv5Var.d(wg3Var.c);
        pb3 pb3Var = this.u;
        if (pb3Var != pb3.b) {
            dv5Var.c(new ob3(pb3Var, this.t));
        }
        this.l.addAll(d(this.b, dv5Var.g(), this.t, this.k));
        dv5 dv5Var2 = new dv5(4);
        yk9 yk9Var = this.v;
        xd1 xd1Var = this.f;
        if (yk9Var != null) {
            xd1Var.i = yk9Var;
            dv5Var2.c(yk9Var);
        } else {
            xd1Var.i = (m55) gth.b(this.l, this.k);
        }
        dv5Var2.d(this.l);
        a(this.c, dv5Var2.g(), this.k, this.g, this.h, this.i);
        this.r.clear();
        this.r.addAll(wg3Var.c);
        yk9 yk9Var2 = this.v;
        if (yk9Var2 != null) {
            yk9Var2.k();
        }
        this.f.e(wg3Var.a, new kw4(wg3Var.b, wg3Var.d));
        this.m.e();
        synchronized (this.s) {
        }
        this.i.execute(new fd3(this, wg3Var));
        wg3 wg3Var2 = this.o;
        if (wg3Var2 == null || wg3Var.b.F != wg3Var2.b.F) {
            this.i.execute(new zw2(this, wg3Var, (byte) 29));
        }
        this.o = wg3Var;
    }

    public final void c() {
        wg3 wg3Var;
        this.g.h();
        synchronized (this.s) {
            wg3Var = this.p;
            if (wg3Var != null) {
                this.p = null;
            } else {
                wg3Var = null;
            }
        }
        if (wg3Var != null) {
            b(wg3Var, false);
        }
    }

    public final void e() {
        final byte b = 1;
        try {
            this.n.a();
            final byte b2 = 0;
            this.x = false;
            ws2 ws2Var = (ws2) this.f.j;
            if (ws2Var != null) {
                ws2Var.getClass();
                ws2Var.d();
                this.g.a();
                ws2Var.m();
                CountDownLatch countDownLatch = new CountDownLatch(1);
                sg3 sg3Var = new sg3(countDownLatch, (byte) 0);
                synchronized (ws2Var.b) {
                    ws2Var.c = sg3Var;
                }
                mef mefVar = this.g;
                final qm4 qm4Var = this.k;
                Objects.requireNonNull(qm4Var);
                mefVar.f(new lef() { // from class: tg3
                    @Override // lef
                    public final void run() {
                        byte b3 = b2;
                        qm4 qm4Var2 = qm4Var;
                        switch (b3) {
                            case 0:
                                qm4Var2.flush();
                                break;
                            default:
                                oi oiVar = qm4Var2.o;
                                yke ykeVar = qm4Var2.l;
                                if (oiVar != null) {
                                    ArrayDeque arrayDeque = ykeVar.a;
                                    ArrayDeque arrayDeque2 = ykeVar.b;
                                    arrayDeque.addAll(arrayDeque2);
                                    arrayDeque2.clear();
                                    ny4 ny4Var = qm4Var2.m;
                                    int i = 0;
                                    ny4Var.a = 0;
                                    ny4Var.b = -1;
                                    ny4Var.c = 0;
                                    ny4 ny4Var2 = qm4Var2.n;
                                    ny4Var2.a = 0;
                                    ny4Var2.b = -1;
                                    ny4Var2.c = 0;
                                    while (true) {
                                        if (i >= (qm4Var2.o == null ? 1 : ykeVar.d())) {
                                            break;
                                        } else {
                                            qm4Var2.u.C();
                                            i++;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, true);
                countDownLatch.await();
                ws2Var.o(null);
                mef mefVar2 = this.g;
                final qm4 qm4Var2 = this.k;
                Objects.requireNonNull(qm4Var2);
                mefVar2.c(new lef() { // from class: tg3
                    @Override // lef
                    public final void run() {
                        byte b3 = b;
                        qm4 qm4Var22 = qm4Var2;
                        switch (b3) {
                            case 0:
                                qm4Var22.flush();
                                break;
                            default:
                                oi oiVar = qm4Var22.o;
                                yke ykeVar = qm4Var22.l;
                                if (oiVar != null) {
                                    ArrayDeque arrayDeque = ykeVar.a;
                                    ArrayDeque arrayDeque2 = ykeVar.b;
                                    arrayDeque.addAll(arrayDeque2);
                                    arrayDeque2.clear();
                                    ny4 ny4Var = qm4Var22.m;
                                    int i = 0;
                                    ny4Var.a = 0;
                                    ny4Var.b = -1;
                                    ny4Var.c = 0;
                                    ny4 ny4Var2 = qm4Var22.n;
                                    ny4Var2.a = 0;
                                    ny4Var2.b = -1;
                                    ny4Var2.c = 0;
                                    while (true) {
                                        if (i >= (qm4Var22.o == null ? 1 : ykeVar.d())) {
                                            break;
                                        } else {
                                            qm4Var22.u.C();
                                            i++;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                this.g.c(new qg3(this, b));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.i.execute(new rg3(this, e, (byte) 1));
        }
    }

    public final boolean f(Bitmap bitmap, kv2 kv2Var) {
        boolean z2;
        wyh.q(!this.x);
        rt2 rt2Var = this.m;
        synchronized (rt2Var) {
            z2 = rt2Var.b;
        }
        boolean z3 = false;
        if (!z2 || this.y) {
            return false;
        }
        if (xn2.h(this.t)) {
            if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                z3 = true;
            }
            wyh.e("VideoFrameProcessor configured for HDR output, but either received SDR input, or is on an API level that doesn't support gainmaps. SDR to HDR tonemapping is not supported.", z3);
        }
        kw4 kw4Var = this.w;
        kw4Var.getClass();
        ws2 ws2Var = (ws2) this.f.j;
        ws2Var.getClass();
        ws2Var.i(bitmap, kw4Var, kv2Var);
        return true;
    }

    public final boolean g() {
        boolean z2;
        wyh.q(!this.x);
        wyh.l(this.w, "registerInputStream must be called before registering input frames");
        rt2 rt2Var = this.m;
        synchronized (rt2Var) {
            z2 = rt2Var.b;
        }
        if (!z2 || this.y) {
            return false;
        }
        ws2 ws2Var = (ws2) this.f.j;
        ws2Var.getClass();
        ws2Var.k(this.w);
        return true;
    }

    public final void h(int i, long j, et4 et4Var, List list) {
        et4 et4Var2;
        if (this.y) {
            return;
        }
        byte b = 1;
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            ej6.j(String.valueOf(i));
            return;
        }
        int i2 = et4Var.A;
        nb3.b();
        float f = et4Var.I;
        if (f > 1.0f) {
            dt4 a = et4Var.a();
            a.z = (int) (et4Var.A * f);
            a.H = 1.0f;
            et4Var2 = new et4(a);
        } else if (f < 1.0f) {
            dt4 a2 = et4Var.a();
            a2.A = (int) (et4Var.B / f);
            a2.H = 1.0f;
            et4Var2 = new et4(a2);
        } else {
            et4Var2 = et4Var;
        }
        this.w = new kw4(et4Var2, j);
        try {
            this.m.a();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.i.execute(new rg3(this, e, (byte) 0));
        }
        synchronized (this.s) {
            wg3 wg3Var = new wg3(i, j, et4Var, list);
            if (this.q) {
                this.p = wg3Var;
                this.m.d();
                ws2 ws2Var = (ws2) this.f.j;
                ws2Var.getClass();
                ws2Var.s();
            } else {
                this.q = true;
                this.m.d();
                this.g.f(new wf1(this, wg3Var, b), true);
            }
        }
    }

    public final void i() {
        this.y = true;
        try {
            this.g.e(new qg3(this, (byte) 2));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            xha.p(e);
        }
    }

    public final void j(iqb iqbVar) {
        qm4 qm4Var = this.k;
        qm4Var.getClass();
        try {
            qm4Var.h.c(new wf1(qm4Var, iqbVar, (byte) 3));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            qm4Var.i.execute(new nj4(qm4Var, e, (byte) 9));
        }
    }

    public final void k() {
        nb3.c();
        wyh.q(!this.x);
        this.x = true;
        if (this.y) {
            return;
        }
        ws2 ws2Var = (ws2) this.f.j;
        ws2Var.getClass();
        ws2Var.s();
    }
}
