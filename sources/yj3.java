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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class yj3 implements szc {
    public static final /* synthetic */ int z = 0;
    public final Context b;
    public final l95 c;
    public final boolean d;
    public final EGLDisplay e;
    public final w26 f;
    public final ozc g;
    public final rzc h;
    public final Executor i;
    public final boolean j;
    public final qq4 k;
    public final lw2 m;
    public final lw2 n;
    public xj3 o;
    public xj3 p;
    public boolean q;
    public final rq2 t;
    public final qr9 v;
    public volatile n05 w;
    public volatile boolean x;
    public volatile boolean y;
    public final ArrayList r = new ArrayList();
    public final Object s = new Object();
    public final re3 u = re3.b;
    public final ArrayList l = new ArrayList();

    static {
        e67.a("media3.effect");
    }

    public yj3(Context context, l95 l95Var, boolean z2, EGLDisplay eGLDisplay, w26 w26Var, ozc ozcVar, rzc rzcVar, Executor executor, qq4 qq4Var, boolean z3, rq2 rq2Var, qr9 qr9Var) {
        this.b = context;
        this.c = l95Var;
        this.d = z2;
        this.e = eGLDisplay;
        this.f = w26Var;
        this.g = ozcVar;
        this.h = rzcVar;
        this.i = executor;
        this.j = z3;
        this.t = rq2Var;
        this.v = qr9Var;
        this.k = qq4Var;
        lw2 lw2Var = new lw2();
        this.m = lw2Var;
        lw2Var.e();
        lw2 lw2Var2 = new lw2();
        this.n = lw2Var2;
        lw2Var2.e();
        pq2 pq2Var = new pq2((byte) 5, this, executor, rzcVar, ozcVar, qr9Var, false);
        qq4Var.h.h();
        qq4Var.w = pq2Var;
    }

    public static void a(l95 l95Var, zp9 zp9Var, qq4 qq4Var, ozc ozcVar, rzc rzcVar, Executor executor) {
        ArrayList arrayList = new ArrayList(zp9Var);
        arrayList.add(qq4Var);
        int i = 0;
        while (i < arrayList.size() - 1) {
            r95 r95Var = (r95) arrayList.get(i);
            i++;
            r95 r95Var2 = (r95) arrayList.get(i);
            ma7 ma7Var = new ma7(l95Var, r95Var, r95Var2, ozcVar);
            r95Var.f(ma7Var);
            r95Var.e(executor, new qj3(rzcVar, (byte) 0));
            r95Var2.g(ma7Var);
        }
    }

    public static zp9 d(Context context, zp9 zp9Var, rq2 rq2Var, qq4 qq4Var) {
        v06 v06Var = new v06(4);
        v06 v06Var2 = new v06(4);
        v06 v06Var3 = new v06(4);
        for (int i = 0; i < zp9Var.d; i++) {
            u14 u14Var = (u14) zp9Var.get(i);
            tjf.e("DefaultVideoFrameProcessor only supports GlEffects", u14Var instanceof k95);
            k95 k95Var = (k95) u14Var;
            if (k95Var instanceof cz6) {
                v06Var2.c((cz6) k95Var);
            } else {
                boolean h = rq2.h(rq2Var);
                zp9 g = v06Var2.g();
                zp9 g2 = v06Var3.g();
                if (!g.isEmpty() || !g2.isEmpty()) {
                    zp9 zp9Var2 = oi3.w;
                    v06Var.c(new oi3(oi3.k(context, R.raw.vertex_shader_transformation_es2, g2.isEmpty() ? R.raw.fragment_shader_copy_es2 : R.raw.fragment_shader_transformation_es2), x06.q(g), x06.q(g2), h));
                    v06Var2 = new v06(4);
                    v06Var3 = new v06(4);
                }
                v06Var.c(k95Var.f(context, h));
            }
        }
        zp9 g3 = v06Var2.g();
        zp9 g4 = v06Var3.g();
        qq4Var.h.h();
        ArrayList arrayList = qq4Var.b;
        arrayList.clear();
        arrayList.addAll(g3);
        ArrayList arrayList2 = qq4Var.c;
        arrayList2.clear();
        arrayList2.addAll(g4);
        qq4Var.x = true;
        return v06Var.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x0096, code lost:
    
        if (r10.r.equals(r11.c) == false) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(xj3 xj3Var, boolean z2) {
        ArrayList arrayList;
        rq2 rq2Var = xj3Var.b.L;
        rq2Var.getClass();
        rq2 rq2Var2 = this.t;
        int i = 0;
        boolean z3 = true;
        if (rq2.h(rq2Var)) {
            tjf.f(rq2Var.a == 6);
        }
        if (rq2.h(rq2Var) || rq2.h(rq2Var2)) {
            try {
                if (i1e.o() != 3) {
                    throw new jzc("OpenGL ES 3.0 context support is required for HDR input or output.");
                }
            } catch (u95 e) {
                throw jzc.a(e, -9223372036854775807L);
            }
        }
        tjf.f(rq2Var.f());
        tjf.f(rq2Var.c != 1);
        boolean f = rq2Var2.f();
        int i2 = rq2Var2.a;
        int i3 = rq2Var2.c;
        tjf.f(f);
        tjf.f(i3 != 1);
        if (rq2.h(rq2Var) != rq2.h(rq2Var2)) {
            if ((rq2Var.a != 6 || i2 == 6 || !rq2.h(rq2Var) || (i3 != 10 && i3 != 3)) && (!rq2Var.equals(rq2.i) || i2 != 6 || !rq2.h(rq2Var2))) {
                z3 = false;
            }
            tjf.f(z3);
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
            ((r95) arrayList.get(i)).release();
            i++;
        }
        arrayList.clear();
        v06 v06Var = new v06(4);
        v06Var.d(xj3Var.c);
        re3 re3Var = this.u;
        if (re3Var != re3.b) {
            v06Var.c(new qe3(re3Var, this.t));
        }
        this.l.addAll(d(this.b, v06Var.g(), this.t, this.k));
        v06 v06Var2 = new v06(4);
        qr9 qr9Var = this.v;
        w26 w26Var = this.f;
        if (qr9Var != null) {
            w26Var.i = qr9Var;
            v06Var2.c(qr9Var);
        } else {
            w26Var.i = (r95) sdf.b(this.l, this.k);
        }
        v06Var2.d(this.l);
        a(this.c, v06Var2.g(), this.k, this.g, this.h, this.i);
        this.r.clear();
        this.r.addAll(xj3Var.c);
        qr9 qr9Var2 = this.v;
        if (qr9Var2 != null) {
            qr9Var2.k();
        }
        this.f.d(xj3Var.a, new n05(xj3Var.b, xj3Var.d));
        this.m.e();
        synchronized (this.s) {
        }
        this.i.execute(new hg3(this, xj3Var));
        xj3 xj3Var2 = this.o;
        if (xj3Var2 == null || xj3Var.b.F != xj3Var2.b.F) {
            this.i.execute(new yz2(this, xj3Var, (byte) 29));
        }
        this.o = xj3Var;
    }

    public final void c() {
        xj3 xj3Var;
        this.g.h();
        synchronized (this.s) {
            xj3Var = this.p;
            if (xj3Var != null) {
                this.p = null;
            } else {
                xj3Var = null;
            }
        }
        if (xj3Var != null) {
            b(xj3Var, false);
        }
    }

    public final void e() {
        final byte b = 1;
        try {
            this.n.a();
            final byte b2 = 0;
            this.x = false;
            qv2 qv2Var = (qv2) this.f.j;
            if (qv2Var != null) {
                qv2Var.getClass();
                qv2Var.d();
                this.g.a();
                qv2Var.m();
                CountDownLatch countDownLatch = new CountDownLatch(1);
                tj3 tj3Var = new tj3(countDownLatch, (byte) 0);
                synchronized (qv2Var.b) {
                    qv2Var.c = tj3Var;
                }
                ozc ozcVar = this.g;
                final qq4 qq4Var = this.k;
                Objects.requireNonNull(qq4Var);
                ozcVar.f(new nzc() { // from class: uj3
                    @Override // nzc
                    public final void run() {
                        byte b3 = b2;
                        qq4 qq4Var2 = qq4Var;
                        switch (b3) {
                            case 0:
                                qq4Var2.flush();
                                break;
                            default:
                                ri riVar = qq4Var2.o;
                                d6c d6cVar = qq4Var2.l;
                                if (riVar != null) {
                                    ArrayDeque arrayDeque = d6cVar.a;
                                    ArrayDeque arrayDeque2 = d6cVar.b;
                                    arrayDeque.addAll(arrayDeque2);
                                    arrayDeque2.clear();
                                    q25 q25Var = qq4Var2.m;
                                    int i = 0;
                                    q25Var.a = 0;
                                    q25Var.b = -1;
                                    q25Var.c = 0;
                                    q25 q25Var2 = qq4Var2.n;
                                    q25Var2.a = 0;
                                    q25Var2.b = -1;
                                    q25Var2.c = 0;
                                    while (true) {
                                        if (i >= (qq4Var2.o == null ? 1 : d6cVar.d())) {
                                            break;
                                        } else {
                                            qq4Var2.u.J();
                                            i++;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                }, true);
                countDownLatch.await();
                qv2Var.o(null);
                ozc ozcVar2 = this.g;
                final qq4 qq4Var2 = this.k;
                Objects.requireNonNull(qq4Var2);
                ozcVar2.c(new nzc() { // from class: uj3
                    @Override // nzc
                    public final void run() {
                        byte b3 = b;
                        qq4 qq4Var22 = qq4Var2;
                        switch (b3) {
                            case 0:
                                qq4Var22.flush();
                                break;
                            default:
                                ri riVar = qq4Var22.o;
                                d6c d6cVar = qq4Var22.l;
                                if (riVar != null) {
                                    ArrayDeque arrayDeque = d6cVar.a;
                                    ArrayDeque arrayDeque2 = d6cVar.b;
                                    arrayDeque.addAll(arrayDeque2);
                                    arrayDeque2.clear();
                                    q25 q25Var = qq4Var22.m;
                                    int i = 0;
                                    q25Var.a = 0;
                                    q25Var.b = -1;
                                    q25Var.c = 0;
                                    q25 q25Var2 = qq4Var22.n;
                                    q25Var2.a = 0;
                                    q25Var2.b = -1;
                                    q25Var2.c = 0;
                                    while (true) {
                                        if (i >= (qq4Var22.o == null ? 1 : d6cVar.d())) {
                                            break;
                                        } else {
                                            qq4Var22.u.J();
                                            i++;
                                        }
                                    }
                                }
                                break;
                        }
                    }
                });
                this.g.c(new rj3(this, b));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.i.execute(new sj3(this, e, (byte) 1));
        }
    }

    public final boolean f(Bitmap bitmap, hy2 hy2Var) {
        boolean z2;
        tjf.q(!this.x);
        lw2 lw2Var = this.m;
        synchronized (lw2Var) {
            z2 = lw2Var.b;
        }
        boolean z3 = false;
        if (!z2 || this.y) {
            return false;
        }
        if (rq2.h(this.t)) {
            if (Build.VERSION.SDK_INT >= 34 && bitmap.hasGainmap()) {
                z3 = true;
            }
            tjf.e("VideoFrameProcessor configured for HDR output, but either received SDR input, or is on an API level that doesn't support gainmaps. SDR to HDR tonemapping is not supported.", z3);
        }
        n05 n05Var = this.w;
        n05Var.getClass();
        qv2 qv2Var = (qv2) this.f.j;
        qv2Var.getClass();
        qv2Var.i(bitmap, n05Var, hy2Var);
        return true;
    }

    public final boolean g() {
        boolean z2;
        tjf.q(!this.x);
        tjf.l(this.w, "registerInputStream must be called before registering input frames");
        lw2 lw2Var = this.m;
        synchronized (lw2Var) {
            z2 = lw2Var.b;
        }
        if (!z2 || this.y) {
            return false;
        }
        qv2 qv2Var = (qv2) this.f.j;
        qv2Var.getClass();
        qv2Var.k(this.w);
        return true;
    }

    public final void h(int i, long j, gx4 gx4Var, List list) {
        gx4 gx4Var2;
        if (this.y) {
            return;
        }
        byte b = 1;
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            to6.k(String.valueOf(i));
            return;
        }
        int i2 = gx4Var.A;
        pe3.b();
        float f = gx4Var.I;
        if (f > 1.0f) {
            fx4 a = gx4Var.a();
            a.z = (int) (gx4Var.A * f);
            a.H = 1.0f;
            gx4Var2 = new gx4(a);
        } else if (f < 1.0f) {
            fx4 a2 = gx4Var.a();
            a2.A = (int) (gx4Var.B / f);
            a2.H = 1.0f;
            gx4Var2 = new gx4(a2);
        } else {
            gx4Var2 = gx4Var;
        }
        this.w = new n05(gx4Var2, j);
        try {
            this.m.a();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            this.i.execute(new sj3(this, e, (byte) 0));
        }
        synchronized (this.s) {
            xj3 xj3Var = new xj3(i, j, gx4Var, list);
            if (this.q) {
                this.p = xj3Var;
                this.m.d();
                qv2 qv2Var = (qv2) this.f.j;
                qv2Var.getClass();
                qv2Var.s();
            } else {
                this.q = true;
                this.m.d();
                this.g.f(new ih1(this, xj3Var, b), true);
            }
        }
    }

    public final void i() {
        this.y = true;
        try {
            this.g.e(new rj3(this, (byte) 2));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            wfa.q(e);
        }
    }

    public final void j(yyb yybVar) {
        qq4 qq4Var = this.k;
        qq4Var.getClass();
        try {
            qq4Var.h.c(new ih1(qq4Var, yybVar, (byte) 3));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            qq4Var.i.execute(new jn4(qq4Var, e, (byte) 9));
        }
    }

    public final void k() {
        pe3.c();
        tjf.q(!this.x);
        this.x = true;
        if (this.y) {
            return;
        }
        qv2 qv2Var = (qv2) this.f.j;
        qv2Var.getClass();
        qv2Var.s();
    }
}
