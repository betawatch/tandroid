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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class wg3 implements uaf {
    public static final /* synthetic */ int z = 0;
    public final Context b;
    public final f55 c;
    public final boolean d;
    public final EGLDisplay e;
    public final cx5 f;
    public final qaf g;
    public final taf h;
    public final Executor i;
    public final boolean j;
    public final pm4 k;
    public final qt2 m;
    public final qt2 n;
    public vg3 o;
    public vg3 p;
    public boolean q;
    public final wn2 t;
    public final gj9 v;
    public volatile jw4 w;
    public volatile boolean x;
    public volatile boolean y;
    public final ArrayList r = new ArrayList();
    public final Object s = new Object();
    public final ob3 u = ob3.b;
    public final ArrayList l = new ArrayList();

    static {
        oz6.a("media3.effect");
    }

    public wg3(Context context, f55 f55Var, boolean z2, EGLDisplay eGLDisplay, cx5 cx5Var, qaf qafVar, taf tafVar, Executor executor, pm4 pm4Var, boolean z3, wn2 wn2Var, gj9 gj9Var) {
        this.b = context;
        this.c = f55Var;
        this.d = z2;
        this.e = eGLDisplay;
        this.f = cx5Var;
        this.g = qafVar;
        this.h = tafVar;
        this.i = executor;
        this.j = z3;
        this.t = wn2Var;
        this.v = gj9Var;
        this.k = pm4Var;
        qt2 qt2Var = new qt2();
        this.m = qt2Var;
        qt2Var.e();
        qt2 qt2Var2 = new qt2();
        this.n = qt2Var2;
        qt2Var2.e();
        un2 un2Var = new un2((byte) 5, this, executor, tafVar, qafVar, gj9Var, false);
        pm4Var.h.h();
        pm4Var.w = un2Var;
    }

    public static void a(f55 f55Var, oh9 oh9Var, pm4 pm4Var, qaf qafVar, taf tafVar, Executor executor) {
        ArrayList arrayList = new ArrayList(oh9Var);
        arrayList.add(pm4Var);
        int i = 0;
        while (i < arrayList.size() - 1) {
            l55 l55Var = (l55) arrayList.get(i);
            i++;
            l55 l55Var2 = (l55) arrayList.get(i);
            w37 w37Var = new w37(f55Var, l55Var, l55Var2, qafVar);
            l55Var.f(w37Var);
            l55Var.e(executor, new og3(tafVar, (byte) 0));
            l55Var2.g(w37Var);
        }
    }

    public static oh9 d(Context context, oh9 oh9Var, wn2 wn2Var, pm4 pm4Var) {
        bv5 bv5Var = new bv5(4);
        bv5 bv5Var2 = new bv5(4);
        bv5 bv5Var3 = new bv5(4);
        for (int i = 0; i < oh9Var.d; i++) {
            py3 py3Var = (py3) oh9Var.get(i);
            evh.e("DefaultVideoFrameProcessor only supports GlEffects", py3Var instanceof e55);
            e55 e55Var = (e55) py3Var;
            if (e55Var instanceof ls6) {
                bv5Var2.c((ls6) e55Var);
            } else {
                boolean h = wn2.h(wn2Var);
                oh9 g = bv5Var2.g();
                oh9 g2 = bv5Var3.g();
                if (!g.isEmpty() || !g2.isEmpty()) {
                    oh9 oh9Var2 = mf3.w;
                    bv5Var.c(new mf3(mf3.k(context, R.raw.vertex_shader_transformation_es2, g2.isEmpty() ? R.raw.fragment_shader_copy_es2 : R.raw.fragment_shader_transformation_es2), dv5.q(g), dv5.q(g2), h));
                    bv5Var2 = new bv5(4);
                    bv5Var3 = new bv5(4);
                }
                bv5Var.c(e55Var.f(context, h));
            }
        }
        oh9 g3 = bv5Var2.g();
        oh9 g4 = bv5Var3.g();
        pm4Var.h.h();
        ArrayList arrayList = pm4Var.b;
        arrayList.clear();
        arrayList.addAll(g3);
        ArrayList arrayList2 = pm4Var.c;
        arrayList2.clear();
        arrayList2.addAll(g4);
        pm4Var.x = true;
        return bv5Var.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0096, code lost:
    
        if (r10.r.equals(r11.c) == false) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(vg3 vg3Var, boolean z2) {
        ArrayList arrayList;
        wn2 wn2Var = vg3Var.b.L;
        wn2Var.getClass();
        wn2 wn2Var2 = this.t;
        int i = 0;
        boolean z3 = true;
        if (wn2.h(wn2Var)) {
            evh.f(wn2Var.a == 6);
        }
        if (wn2.h(wn2Var) || wn2.h(wn2Var2)) {
            try {
                if (ncg.o() != 3) {
                    throw new laf("OpenGL ES 3.0 context support is required for HDR input or output.");
                }
            } catch (o55 e) {
                throw laf.a(e, -9223372036854775807L);
            }
        }
        evh.f(wn2Var.f());
        evh.f(wn2Var.c != 1);
        boolean f = wn2Var2.f();
        int i2 = wn2Var2.a;
        int i3 = wn2Var2.c;
        evh.f(f);
        evh.f(i3 != 1);
        if (wn2.h(wn2Var) != wn2.h(wn2Var2)) {
            if ((wn2Var.a != 6 || i2 == 6 || !wn2.h(wn2Var) || (i3 != 10 && i3 != 3)) && (!wn2Var.equals(wn2.i) || i2 != 6 || !wn2.h(wn2Var2))) {
                z3 = false;
            }
            evh.f(z3);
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
            ((l55) arrayList.get(i)).release();
            i++;
        }
        arrayList.clear();
        bv5 bv5Var = new bv5(4);
        bv5Var.d(vg3Var.c);
        ob3 ob3Var = this.u;
        if (ob3Var != ob3.b) {
            bv5Var.c(new nb3(ob3Var, this.t));
        }
        this.l.addAll(d(this.b, bv5Var.g(), this.t, this.k));
        bv5 bv5Var2 = new bv5(4);
        gj9 gj9Var = this.v;
        cx5 cx5Var = this.f;
        if (gj9Var != null) {
            cx5Var.i = gj9Var;
            bv5Var2.c(gj9Var);
        } else {
            cx5Var.i = (l55) pph.b(this.l, this.k);
        }
        bv5Var2.d(this.l);
        a(this.c, bv5Var2.g(), this.k, this.g, this.h, this.i);
        this.r.clear();
        this.r.addAll(vg3Var.c);
        gj9 gj9Var2 = this.v;
        if (gj9Var2 != null) {
            gj9Var2.k();
        }
        this.f.d(vg3Var.a, new jw4(vg3Var.b, vg3Var.d));
        this.m.e();
        synchronized (this.s) {
        }
        this.i.execute(new ed3(this, vg3Var));
        vg3 vg3Var2 = this.o;
        if (vg3Var2 == null || vg3Var.b.F != vg3Var2.b.F) {
            this.i.execute(new yw2(this, vg3Var, (byte) 29));
        }
        this.o = vg3Var;
    }

    public final void c() {
        vg3 vg3Var;
        this.g.h();
        synchronized (this.s) {
            vg3Var = this.p;
            if (vg3Var != null) {
                this.p = null;
            } else {
                vg3Var = null;
            }
        }
        if (vg3Var != null) {
            b(vg3Var, false);
        }
    }

    public final void e() {
        final byte b = 1;
        try {
            this.n.a();
            final byte b2 = 0;
            this.x = false;
            vs2 vs2Var = (vs2) this.f.j;
            if (vs2Var != null) {
                vs2Var.getClass();
                vs2Var.d();
                this.g.a();
                vs2Var.m();
                CountDownLatch countDownLatch = new CountDownLatch(1);
                rg3 rg3Var = new rg3(countDownLatch, (byte) 0);
                synchronized (vs2Var.b) {
                    vs2Var.c = rg3Var;
                }
                qaf qafVar = this.g;
                final pm4 pm4Var = this.k;
                Objects.requireNonNull(pm4Var);
                qafVar.f(new paf() { // from class: sg3
                    @Override // paf
                    public final void run() {
                        byte b3 = b2;
                        pm4 pm4Var2 = pm4Var;
                        switch (b3) {
                            case 0:
                                pm4Var2.flush();
                                break;
                            default:
                                oi oiVar = pm4Var2.o;
                                aie aieVar = pm4Var2.l;
                                if (oiVar != null) {
                                    ArrayDeque arrayDeque = aieVar.a;
                                    ArrayDeque arrayDeque2 = aieVar.b;
                                    arrayDeque.addAll(arrayDeque2);
                                    arrayDeque2.clear();
                                    my4 my4Var = pm4Var2.m;
                                    int i = 0;
                                    my4Var.a = 0;
                                    my4Var.b = -1;
                                    my4Var.c = 0;
                                    my4 my4Var2 = pm4Var2.n;
                                    my4Var2.a = 0;
                                    my4Var2.b = -1;
                                    my4Var2.c = 0;
                                    while (true) {
                                        if (i >= (pm4Var2.o == null ? 1 : aieVar.d())) {
                                            break;
                                        } else {
                                            pm4Var2.u.C();
                                            i++;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, true);
                countDownLatch.await();
                vs2Var.o(null);
                qaf qafVar2 = this.g;
                final pm4 pm4Var2 = this.k;
                Objects.requireNonNull(pm4Var2);
                qafVar2.c(new paf() { // from class: sg3
                    @Override // paf
                    public final void run() {
                        byte b3 = b;
                        pm4 pm4Var22 = pm4Var2;
                        switch (b3) {
                            case 0:
                                pm4Var22.flush();
                                break;
                            default:
                                oi oiVar = pm4Var22.o;
                                aie aieVar = pm4Var22.l;
                                if (oiVar != null) {
                                    ArrayDeque arrayDeque = aieVar.a;
                                    ArrayDeque arrayDeque2 = aieVar.b;
                                    arrayDeque.addAll(arrayDeque2);
                                    arrayDeque2.clear();
                                    my4 my4Var = pm4Var22.m;
                                    int i = 0;
                                    my4Var.a = 0;
                                    my4Var.b = -1;
                                    my4Var.c = 0;
                                    my4 my4Var2 = pm4Var22.n;
                                    my4Var2.a = 0;
                                    my4Var2.b = -1;
                                    my4Var2.c = 0;
                                    while (true) {
                                        if (i >= (pm4Var22.o == null ? 1 : aieVar.d())) {
                                            break;
                                        } else {
                                            pm4Var22.u.C();
                                            i++;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                this.g.c(new pg3(this, b));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.i.execute(new qg3(this, e, (byte) 1));
        }
    }

    public final boolean f(Bitmap bitmap, jv2 jv2Var) {
        boolean z2;
        evh.q(!this.x);
        qt2 qt2Var = this.m;
        synchronized (qt2Var) {
            z2 = qt2Var.b;
        }
        boolean z3 = false;
        if (!z2 || this.y) {
            return false;
        }
        if (wn2.h(this.t)) {
            if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                z3 = true;
            }
            evh.e("VideoFrameProcessor configured for HDR output, but either received SDR input, or is on an API level that doesn't support gainmaps. SDR to HDR tonemapping is not supported.", z3);
        }
        jw4 jw4Var = this.w;
        jw4Var.getClass();
        vs2 vs2Var = (vs2) this.f.j;
        vs2Var.getClass();
        vs2Var.i(bitmap, jw4Var, jv2Var);
        return true;
    }

    public final boolean g() {
        boolean z2;
        evh.q(!this.x);
        evh.l(this.w, "registerInputStream must be called before registering input frames");
        qt2 qt2Var = this.m;
        synchronized (qt2Var) {
            z2 = qt2Var.b;
        }
        if (!z2 || this.y) {
            return false;
        }
        vs2 vs2Var = (vs2) this.f.j;
        vs2Var.getClass();
        vs2Var.k(this.w);
        return true;
    }

    public final void h(int i, long j, dt4 dt4Var, List list) {
        dt4 dt4Var2;
        if (this.y) {
            return;
        }
        byte b = 1;
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            ji6.l(String.valueOf(i));
            return;
        }
        int i2 = dt4Var.A;
        mb3.b();
        float f = dt4Var.I;
        if (f > 1.0f) {
            ct4 a = dt4Var.a();
            a.z = (int) (dt4Var.A * f);
            a.H = 1.0f;
            dt4Var2 = new dt4(a);
        } else if (f < 1.0f) {
            ct4 a2 = dt4Var.a();
            a2.A = (int) (dt4Var.B / f);
            a2.H = 1.0f;
            dt4Var2 = new dt4(a2);
        } else {
            dt4Var2 = dt4Var;
        }
        this.w = new jw4(dt4Var2, j);
        try {
            this.m.a();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.i.execute(new qg3(this, e, (byte) 0));
        }
        synchronized (this.s) {
            vg3 vg3Var = new vg3(i, j, dt4Var, list);
            if (this.q) {
                this.p = vg3Var;
                this.m.d();
                vs2 vs2Var = (vs2) this.f.j;
                vs2Var.getClass();
                vs2Var.s();
            } else {
                this.q = true;
                this.m.d();
                this.g.f(new vf1(this, vg3Var, b), true);
            }
        }
    }

    public final void i() {
        this.y = true;
        try {
            this.g.e(new pg3(this, (byte) 2));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            t6a.q(e);
        }
    }

    public final void j(aob aobVar) {
        pm4 pm4Var = this.k;
        pm4Var.getClass();
        try {
            pm4Var.h.c(new vf1(pm4Var, aobVar, (byte) 3));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            pm4Var.i.execute(new mj4(pm4Var, e, (byte) 9));
        }
    }

    public final void k() {
        mb3.c();
        evh.q(!this.x);
        this.x = true;
        if (this.y) {
            return;
        }
        vs2 vs2Var = (vs2) this.f.j;
        vs2Var.getClass();
        vs2Var.s();
    }
}
