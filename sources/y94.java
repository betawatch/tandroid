// default package

import android.content.Context;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Pair;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class y94 implements Handler.Callback, g17, ksc {
    public static final long x0 = spc.i0(10000);
    public final ArrayList E;
    public final itb F;
    public final f94 G;
    public final k17 H;
    public final s77 I;
    public final te3 J;
    public final short K;
    public final vq8 L;
    public final boolean M;
    public final uc3 N;
    public final ktb O;
    public final boolean P;
    public final k10 Q;
    public boolean R;
    public w9a S;
    public z5a T;
    public boolean U;
    public boolean V;
    public x94 W;
    public int X;
    public aq8 Y;
    public v94 Z;
    public final ol9[] a;
    public boolean a0;
    public final ei0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final eg3 d;
    public boolean d0;
    public final bs6 e;
    public long e0;
    public final we3 f;
    public boolean f0;
    public int g0;
    public final ktb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public x94 m0;
    public final kzf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public a94 r0;
    public final x4c s;
    public long s0;
    public c94 t0;
    public long u0;
    public boolean v0;
    public final v4c w;
    public float w0;
    public final long x;
    public final xe3 y;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public y94(Context context, ei0[] ei0VarArr, ei0[] ei0VarArr2, eg3 eg3Var, bs6 bs6Var, we3 we3Var, bd3 bd3Var, int i, boolean z, uc3 uc3Var, w9a w9aVar, te3 te3Var, long j, boolean z2, Looper looper, itb itbVar, f94 f94Var, vq8 vq8Var, final ksc kscVar, boolean z3) {
        c94 c94Var = c94.a;
        this.u0 = -9223372036854775807L;
        this.G = f94Var;
        this.d = eg3Var;
        this.e = bs6Var;
        this.f = we3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = w9aVar;
        this.J = te3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = itbVar;
        this.L = vq8Var;
        this.t0 = c94Var;
        this.N = uc3Var;
        this.w0 = 1.0f;
        this.T = z5a.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = we3Var.m;
        u4c u4cVar = y4c.a;
        aq8 k = aq8.k(bs6Var);
        this.Y = k;
        this.Z = new v94(k);
        this.b = new ei0[ei0VarArr.length];
        this.c = new boolean[ei0VarArr.length];
        eg3Var.getClass();
        this.a = new ol9[ei0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < ei0VarArr.length; i2++) {
            ei0 ei0Var = ei0VarArr[i2];
            ei0Var.e = i2;
            ei0Var.f = vq8Var;
            ei0Var.h = itbVar;
            this.b[i2] = ei0Var;
            ei0 ei0Var2 = this.b[i2];
            synchronized (ei0Var2.a) {
                ei0Var2.J = eg3Var;
            }
            ei0 ei0Var3 = ei0VarArr2[i2];
            if (ei0Var3 != null) {
                ei0Var3.e = i2;
                ei0Var3.f = vq8Var;
                ei0Var3.h = itbVar;
                z4 = true;
            }
            this.a[i2] = new ol9(ei0VarArr[i2], ei0Var3, i2);
        }
        this.P = z4;
        this.y = new xe3(this, itbVar);
        this.E = new ArrayList();
        this.s = new x4c();
        this.w = new v4c();
        vaf.p(eg3Var.a == null);
        eg3Var.a = this;
        eg3Var.b = bd3Var;
        eg3Var.g = eg3Var.f;
        this.q0 = true;
        ktb a = itbVar.a(looper, null);
        this.O = a;
        this.H = new k17(uc3Var, a, new dx3(this, (byte) 16), ei0VarArr.length);
        this.I = new s77(this, uc3Var, a, vq8Var, bd3Var);
        kzf kzfVar = new kzf((byte) 2);
        this.n = kzfVar;
        Looper p = kzfVar.p();
        this.r = p;
        ktb a2 = itbVar.a(p, this);
        this.h = a2;
        this.Q = new k10(context, p, this);
        a2.c(35, new ksc() { // from class: q94
            @Override // ksc
            public final void b(long j2, long j3, is4 is4Var, MediaFormat mediaFormat) {
                kscVar.b(j2, j3, is4Var, mediaFormat);
                y94.this.b(j2, j3, is4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new r94(this)).b();
    }

    public static Pair S(y4c y4cVar, x94 x94Var, boolean z, int i, boolean z2, x4c x4cVar, v4c v4cVar) {
        int T;
        y4c y4cVar2 = x94Var.a;
        if (y4cVar.p()) {
            return null;
        }
        y4c y4cVar3 = y4cVar2.p() ? y4cVar : y4cVar2;
        try {
            Pair i2 = y4cVar3.i(x4cVar, v4cVar, x94Var.b, x94Var.c);
            if (!y4cVar.equals(y4cVar3)) {
                if (y4cVar.b(i2.first) == -1) {
                    if (!z || (T = T(x4cVar, v4cVar, i, z2, i2.first, y4cVar3, y4cVar)) == -1) {
                        return null;
                    }
                    return y4cVar.i(x4cVar, v4cVar, T, -9223372036854775807L);
                }
                if (y4cVar3.g(i2.first, v4cVar).f && y4cVar3.m(v4cVar.c, x4cVar, 0L).m == y4cVar3.b(i2.first)) {
                    return y4cVar.i(x4cVar, v4cVar, y4cVar.g(i2.first, v4cVar).c, x94Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(x4c x4cVar, v4c v4cVar, int i, boolean z, Object obj, y4c y4cVar, y4c y4cVar2) {
        x4c x4cVar2 = x4cVar;
        y4c y4cVar3 = y4cVar;
        Object obj2 = y4cVar3.m(y4cVar3.g(obj, v4cVar).c, x4cVar, 0L).a;
        for (int i2 = 0; i2 < y4cVar2.o(); i2++) {
            if (y4cVar2.m(i2, x4cVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = y4cVar3.b(obj);
        int h = y4cVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            y4c y4cVar4 = y4cVar3;
            int d = y4cVar4.d(b, v4cVar, x4cVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = y4cVar2.b(y4cVar4.l(d));
            i4++;
            y4cVar3 = y4cVar4;
            b = d;
            x4cVar2 = x4cVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return y4cVar2.f(i3, v4cVar, false).c;
    }

    public static boolean y(i17 i17Var) {
        if (i17Var != null) {
            try {
                ht6 ht6Var = i17Var.a;
                if (i17Var.e) {
                    for (t3a t3aVar : i17Var.c) {
                        if (t3aVar != null) {
                            t3aVar.f();
                        }
                    }
                } else {
                    ht6Var.k();
                }
                if ((!i17Var.e ? 0L : ht6Var.h()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, f77 f77Var) {
        k17 k17Var = this.H;
        i17 i17Var = k17Var.k[i];
        if (i17Var == null || !i17Var.g.a.equals(f77Var)) {
            return false;
        }
        return this.a[i].h(k17Var.k[i]);
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2 = z && i != -1;
        if (i == -1) {
            i3 = 2;
        } else if (i3 == 2) {
            i3 = 1;
        }
        boolean z3 = this.U;
        if (i == 0) {
            i2 = 1;
        } else if (i2 == 1) {
            i2 = z3 ? 4 : 0;
        }
        aq8 aq8Var = this.Y;
        if (aq8Var.l == z2 && aq8Var.n == i2 && aq8Var.m == i3) {
            return;
        }
        this.Y = aq8Var.e(i3, i2, z2);
        D0(false, false);
        k17 k17Var = this.H;
        for (i17 i17Var = k17Var.i; i17Var != null; i17Var = i17Var.m) {
            for (aa4 aa4Var : (aa4[]) i17Var.o.d) {
                if (aa4Var != null) {
                    aa4Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            aq8 aq8Var2 = this.Y;
            if (aq8Var2.p) {
                this.Y = aq8Var2.i(false);
            }
            k17Var.r(this.n0);
            return;
        }
        int i4 = this.Y.e;
        ktb ktbVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                ktbVar.h(2);
            }
        } else {
            xe3 xe3Var = this.y;
            xe3Var.b = true;
            ((gh2) xe3Var.c).c();
            u0();
            ktbVar.h(2);
        }
    }

    public final boolean B() {
        i17 i17Var = this.H.i;
        long j = i17Var.g.e;
        if (i17Var.e) {
            return j == -9223372036854775807L || this.Y.s < j || !s0();
        }
        return false;
    }

    public final void B0() {
        long j;
        float f;
        long j2;
        i17 i17Var = this.H.i;
        if (i17Var != null) {
            long p = i17Var.e ? i17Var.a.p() : -9223372036854775807L;
            if (p != -9223372036854775807L) {
                if (!i17Var.g()) {
                    this.H.s(i17Var);
                    g();
                    t(false);
                    C();
                }
                Q(p, true);
                if (p != this.Y.s) {
                    aq8 aq8Var = this.Y;
                    this.Y = x(aq8Var.b, p, aq8Var.c, p, true, 5);
                }
            } else {
                xe3 xe3Var = this.y;
                boolean z = z();
                gh2 gh2Var = (gh2) xe3Var.c;
                ei0 ei0Var = (ei0) xe3Var.e;
                if (ei0Var == null || ei0Var.n() || ((z && ((ei0) xe3Var.e).n != 2) || (!((ei0) xe3Var.e).o() && (z || ((ei0) xe3Var.e).m())))) {
                    xe3Var.a = true;
                    if (xe3Var.b) {
                        gh2Var.c();
                    }
                } else {
                    eu6 eu6Var = (eu6) xe3Var.f;
                    eu6Var.getClass();
                    long g = eu6Var.g();
                    if (xe3Var.a) {
                        if (g >= gh2Var.g()) {
                            xe3Var.a = false;
                            if (xe3Var.b) {
                                gh2Var.c();
                            }
                        } else if (gh2Var.c) {
                            gh2Var.a(gh2Var.g());
                            gh2Var.c = false;
                        }
                    }
                    gh2Var.a(g);
                    bq8 f2 = eu6Var.f();
                    if (!f2.equals((bq8) gh2Var.e)) {
                        gh2Var.b(f2);
                        ((y94) xe3Var.d).h.c(16, f2).b();
                    }
                }
                long g2 = xe3Var.g();
                this.n0 = g2;
                long j3 = g2 - i17Var.p;
                long j4 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    aq8 aq8Var2 = this.Y;
                    aq8Var2.a.b(aq8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        xhc.e();
                        return;
                    } else {
                        if (min < this.E.size() && this.E.get(min) != null) {
                            xhc.e();
                            return;
                        }
                        this.p0 = min;
                    }
                }
                if (this.y.h()) {
                    boolean z2 = !this.Z.d;
                    aq8 aq8Var3 = this.Y;
                    this.Y = x(aq8Var3.b, j3, aq8Var3.c, j3, z2, 6);
                } else {
                    aq8 aq8Var4 = this.Y;
                    aq8Var4.s = j3;
                    aq8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            aq8 aq8Var5 = this.Y;
            aq8Var5.r = o(aq8Var5.q);
            aq8 aq8Var6 = this.Y;
            if (aq8Var6.l && aq8Var6.e == 3 && t0(aq8Var6.a, aq8Var6.b)) {
                aq8 aq8Var7 = this.Y;
                float f3 = 1.0f;
                if (aq8Var7.o.a == 1.0f) {
                    te3 te3Var = this.J;
                    long l = l(aq8Var7.a, aq8Var7.b.a, aq8Var7.s);
                    long j5 = this.Y.r;
                    if (te3Var.c != -9223372036854775807L) {
                        long j6 = l - j5;
                        long j7 = te3Var.m;
                        if (j7 == -9223372036854775807L) {
                            te3Var.m = j6;
                            te3Var.n = 0L;
                        } else {
                            te3Var.m = Math.max(j6, (long) ((j6 * 9.999871E-4f) + (j7 * 0.999f)));
                            te3Var.n = (long) ((9.999871E-4f * Math.abs(j6 - r9)) + (te3Var.n * 0.999f));
                        }
                        if (te3Var.l != -9223372036854775807L) {
                            j = 1000;
                            if (SystemClock.elapsedRealtime() - te3Var.l < 1000) {
                                f3 = te3Var.k;
                            }
                        } else {
                            j = 1000;
                        }
                        te3Var.l = SystemClock.elapsedRealtime();
                        long j8 = (te3Var.n * 3) + te3Var.m;
                        if (te3Var.h > j8) {
                            float T = spc.T(j);
                            f = 1.0E-7f;
                            long[] jArr = {j8, te3Var.e, te3Var.h - (((long) ((te3Var.k - 1.0f) * T)) + ((long) ((te3Var.i - 1.0f) * T)))};
                            j2 = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j9 = jArr[i];
                                if (j9 > j2) {
                                    j2 = j9;
                                }
                            }
                            te3Var.h = j2;
                        } else {
                            f = 1.0E-7f;
                            j2 = spc.j(l - ((long) (Math.max(0.0f, te3Var.k - 1.0f) / 1.0E-7f)), te3Var.h, j8);
                            te3Var.h = j2;
                            long j10 = te3Var.g;
                            if (j10 != -9223372036854775807L && j2 > j10) {
                                te3Var.h = j10;
                                j2 = j10;
                            }
                        }
                        long j11 = l - j2;
                        if (Math.abs(j11) < te3Var.a) {
                            te3Var.k = 1.0f;
                        } else {
                            f3 = spc.h((f * j11) + 1.0f, te3Var.j, te3Var.i);
                            te3Var.k = f3;
                        }
                    }
                    if (this.y.f().a != f3) {
                        bq8 bq8Var = new bq8(f3, this.Y.o.b);
                        this.h.g(16);
                        this.y.b(bq8Var);
                        w(this.Y.o, this.y.f().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        boolean c;
        if (y(this.H.l)) {
            i17 i17Var = this.H.l;
            long o = o(!i17Var.e ? 0L : i17Var.a.h());
            i17 i17Var2 = this.H.i;
            long j = t0(this.Y.a, i17Var.g.a) ? this.J.h : -9223372036854775807L;
            vq8 vq8Var = this.L;
            y4c y4cVar = this.Y.a;
            f77 f77Var = i17Var.g.a;
            float f = this.y.f().a;
            boolean z = this.Y.l;
            mh6 mh6Var = new mh6(vq8Var, y4cVar, f77Var, o, f, this.d0, j);
            c = this.f.c(mh6Var);
            i17 i17Var3 = this.H.i;
            if (!c && i17Var3.e && o < 500000 && this.x > 0) {
                i17Var3.a.n(this.Y.s);
                c = this.f.c(mh6Var);
            }
        } else {
            c = false;
        }
        this.f0 = c;
        if (c) {
            i17 i17Var4 = this.H.l;
            i17Var4.getClass();
            di6 di6Var = new di6();
            di6Var.a = this.n0 - i17Var4.p;
            float f2 = this.y.f().a;
            vaf.f(f2 > 0.0f || f2 == -3.4028235E38f);
            di6Var.b = f2;
            long j2 = this.e0;
            vaf.f(j2 >= 0 || j2 == -9223372036854775807L);
            di6Var.c = j2;
            ei6 ei6Var = new ei6(di6Var);
            vaf.p(i17Var4.m == null);
            i17Var4.a.t(ei6Var);
        }
        x0();
    }

    public final void C0(y4c y4cVar, f77 f77Var, y4c y4cVar2, f77 f77Var2, long j, boolean z) {
        boolean t0 = t0(y4cVar, f77Var);
        Object obj = f77Var.a;
        if (!t0) {
            bq8 bq8Var = f77Var.c() ? bq8.d : this.Y.o;
            xe3 xe3Var = this.y;
            if (xe3Var.f().equals(bq8Var)) {
                return;
            }
            this.h.g(16);
            xe3Var.b(bq8Var);
            w(this.Y.o, bq8Var.a, false, false);
            return;
        }
        v4c v4cVar = this.w;
        int i = y4cVar.g(obj, v4cVar).c;
        x4c x4cVar = this.s;
        y4cVar.n(i, x4cVar);
        j07 j07Var = x4cVar.i;
        String str = spc.a;
        te3 te3Var = this.J;
        te3Var.getClass();
        te3Var.c = spc.T(j07Var.a);
        te3Var.f = spc.T(j07Var.b);
        te3Var.g = spc.T(j07Var.c);
        float f = j07Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        te3Var.j = f;
        float f2 = j07Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        te3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            te3Var.c = -9223372036854775807L;
        }
        te3Var.a();
        if (j != -9223372036854775807L) {
            te3Var.d = l(y4cVar, obj, j);
            te3Var.a();
            return;
        }
        if (!Objects.equals(!y4cVar2.p() ? y4cVar2.m(y4cVar2.g(f77Var2.a, v4cVar).c, x4cVar, 0L).a : null, x4cVar.a) || z) {
            te3Var.d = -9223372036854775807L;
            te3Var.a();
        }
    }

    public final void D() {
        k17 k17Var = this.H;
        k17Var.p();
        i17 i17Var = k17Var.m;
        if (i17Var != null) {
            ht6 ht6Var = i17Var.a;
            if ((!i17Var.d || i17Var.e) && !ht6Var.g()) {
                y4c y4cVar = this.Y.a;
                if (i17Var.e) {
                    ht6Var.v();
                }
                Iterator it = this.f.o.values().iterator();
                while (it.hasNext()) {
                    if (((ve3) it.next()).b) {
                        return;
                    }
                }
                if (!i17Var.d) {
                    long j = i17Var.g.b;
                    i17Var.d = true;
                    ht6Var.q(this, j);
                    return;
                }
                di6 di6Var = new di6();
                di6Var.a = this.n0 - i17Var.p;
                float f = this.y.f().a;
                vaf.f(f > 0.0f || f == -3.4028235E38f);
                di6Var.b = f;
                long j2 = this.e0;
                vaf.f(j2 >= 0 || j2 == -9223372036854775807L);
                di6Var.c = j2;
                ei6 ei6Var = new ei6(di6Var);
                vaf.p(i17Var.m == null);
                ht6Var.t(ei6Var);
            }
        }
    }

    public final void D0(boolean z, boolean z2) {
        long j;
        this.d0 = z;
        if (!z || z2) {
            j = -9223372036854775807L;
        } else {
            this.F.getClass();
            j = SystemClock.elapsedRealtime();
        }
        this.e0 = j;
    }

    public final void E(int i) {
        v94 v94Var = this.Z;
        aq8 aq8Var = this.Y;
        boolean z = v94Var.a | (v94Var.b != aq8Var);
        v94Var.a = z;
        v94Var.b = aq8Var;
        if (z) {
            if (!aq8Var.a.p()) {
                aq8 aq8Var2 = this.Y;
                boolean z2 = aq8Var2.a.b(aq8Var2.b.a) != -1;
                Locale locale = Locale.US;
                aq8 aq8Var3 = this.Y;
                vaf.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", aq8Var3.b.a, aq8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            v94 v94Var2 = this.Z;
            o94 o94Var = this.G.b;
            o94Var.j.e(new z24(o94Var, v94Var2, (byte) 7));
            this.Z = new v94(this.Y);
        }
    }

    public final void F(int i) {
        ol9 ol9Var = this.a[i];
        try {
            i17 i17Var = this.H.i;
            i17Var.getClass();
            ei0 d = ol9Var.d(i17Var);
            d.getClass();
            t3a t3aVar = d.r;
            t3aVar.getClass();
            t3aVar.f();
        } catch (IOException | RuntimeException e) {
            byte b = ol9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            bs6 bs6Var = this.H.i.o;
            rtd.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(is4.c(((aa4[]) bs6Var.d)[i].n())), e);
            bs6 bs6Var2 = new bs6((nl9[]) ((nl9[]) bs6Var.c).clone(), (aa4[]) ((aa4[]) bs6Var.d).clone(), (dfc) bs6Var.e, (xy4) bs6Var.f);
            ((nl9[]) bs6Var2.c)[i] = null;
            ((aa4[]) bs6Var2.d)[i] = null;
            h(i);
            i17 i17Var2 = this.H.i;
            i17Var2.a(bs6Var2, this.Y.s, false, new boolean[i17Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.O.e(new p94((Object) this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.I.b(), true);
    }

    public final void I(u94 u94Var) {
        y4c b;
        this.Z.a(1);
        int i = u94Var.a;
        int i2 = u94Var.b;
        int i3 = u94Var.c;
        tva tvaVar = u94Var.d;
        s77 s77Var = this.I;
        ArrayList arrayList = s77Var.c;
        vaf.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        s77Var.k = tvaVar;
        if (i == i2 || i == i3) {
            b = s77Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((r77) arrayList.get(min)).d;
            spc.S(i, i2, i3, arrayList);
            while (min <= max) {
                r77 r77Var = (r77) arrayList.get(min);
                r77Var.d = i4;
                i4 += r77Var.a.o.e.o();
                min++;
            }
            b = s77Var.b();
        }
        u(b, false);
    }

    public final void J() {
        this.Z.a(1);
        O(false, false, false, true);
        we3 we3Var = this.f;
        ConcurrentHashMap concurrentHashMap = we3Var.o;
        long id = Thread.currentThread().getId();
        long j = we3Var.p;
        vaf.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        we3Var.p = id;
        vq8 vq8Var = this.L;
        ve3 ve3Var = (ve3) concurrentHashMap.get(vq8Var);
        if (ve3Var == null) {
            ve3 ve3Var2 = new ve3();
            ve3Var2.a = 1;
            concurrentHashMap.put(vq8Var, ve3Var2);
        } else {
            ve3Var.a++;
        }
        ve3 ve3Var3 = (ve3) concurrentHashMap.get(vq8Var);
        ve3Var3.getClass();
        Integer num = (Integer) we3Var.n.get(vq8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        ve3Var3.c = intValue;
        ve3Var3.b = false;
        o0(this.Y.a.p() ? 4 : 2);
        aq8 aq8Var = this.Y;
        boolean z = aq8Var.l;
        A0(this.Q.c(aq8Var.e, z), aq8Var.n, aq8Var.m, z);
        s77 s77Var = this.I;
        ArrayList arrayList = s77Var.c;
        vaf.p(!s77Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            r77 r77Var = (r77) arrayList.get(i);
            s77Var.e(r77Var);
            s77Var.h.add(r77Var);
        }
        s77Var.l = true;
        this.h.h(2);
    }

    public final void K(cu2 cu2Var) {
        d0b d0bVar;
        try {
            O(true, false, true, false);
            L();
            we3 we3Var = this.f;
            vq8 vq8Var = this.L;
            ConcurrentHashMap concurrentHashMap = we3Var.o;
            ve3 ve3Var = (ve3) concurrentHashMap.get(vq8Var);
            if (ve3Var != null) {
                int i = ve3Var.a - 1;
                ve3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(vq8Var);
                    we3Var.d();
                }
            }
            if (we3Var.o.isEmpty()) {
                we3Var.p = -1L;
            }
            k10 k10Var = this.Q;
            k10Var.c = null;
            k10Var.a();
            k10Var.b(0);
            eg3 eg3Var = this.d;
            if (eg3Var.h != null) {
                vaf.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(eg3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (d0bVar = eg3Var.i) != null) {
                d0bVar.e();
                eg3Var.i = null;
            }
            eg3Var.a = null;
            eg3Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.n.r();
            cu2Var.e();
        }
    }

    public final void L() {
        for (int i = 0; i < this.a.length; i++) {
            ei0 ei0Var = this.b[i];
            synchronized (ei0Var.a) {
                ei0Var.J = null;
            }
            ol9 ol9Var = this.a[i];
            ei0 ei0Var2 = ol9Var.a;
            vaf.p(ei0Var2.n == 0);
            ei0Var2.t();
            ol9Var.e = false;
            ei0 ei0Var3 = ol9Var.c;
            if (ei0Var3 != null) {
                vaf.p(ei0Var3.n == 0);
                ei0Var3.t();
                ol9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, tva tvaVar) {
        this.Z.a(1);
        s77 s77Var = this.I;
        s77Var.getClass();
        vaf.f(i >= 0 && i <= i2 && i2 <= s77Var.c.size());
        s77Var.k = tvaVar;
        s77Var.f(i, i2);
        u(s77Var.b(), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0189 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N() {
        int i;
        int i2;
        boolean z;
        float f = this.y.f().a;
        k17 k17Var = this.H;
        i17 i17Var = k17Var.i;
        i17 f2 = k17Var.f();
        bs6 bs6Var = null;
        i17 i17Var2 = i17Var;
        boolean z2 = true;
        while (i17Var2 != null && i17Var2.e) {
            aq8 aq8Var = this.Y;
            bs6 j = i17Var2.j(f, aq8Var.a, aq8Var.l);
            bs6 bs6Var2 = i17Var2 == this.H.i ? j : bs6Var;
            bs6 bs6Var3 = i17Var2.o;
            aa4[] aa4VarArr = (aa4[]) j.d;
            boolean z3 = false;
            if (((aa4[]) bs6Var3.d).length == aa4VarArr.length) {
                int i3 = 0;
                while (i3 < aa4VarArr.length) {
                    if (j.q(bs6Var3, i3)) {
                        i3++;
                        bs6Var2 = bs6Var2;
                        j = j;
                    }
                }
                bs6 bs6Var4 = bs6Var2;
                if (i17Var2 == f2) {
                    z2 = false;
                }
                i17Var2 = i17Var2.m;
                bs6Var = bs6Var4;
            }
            k17 k17Var2 = this.H;
            if (z2) {
                i17 i17Var3 = k17Var2.i;
                boolean z4 = (k17Var2.s(i17Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                bs6Var2.getClass();
                long a = i17Var3.a(bs6Var2, this.Y.s, z4, zArr);
                aq8 aq8Var2 = this.Y;
                if (aq8Var2.e == 4 || a == aq8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                aq8 aq8Var3 = this.Y;
                boolean z5 = z;
                i = 4;
                this.Y = x(aq8Var3.b, a, aq8Var3.c, aq8Var3.d, z3, 5);
                if (z3) {
                    Q(a, true);
                }
                g();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    ol9[] ol9VarArr = this.a;
                    if (i4 >= ol9VarArr.length) {
                        break;
                    }
                    int c = ol9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    ol9 ol9Var = this.a[i4];
                    t3a t3aVar = i17Var3.c[i4];
                    xe3 xe3Var = this.y;
                    long j2 = this.n0;
                    boolean z6 = zArr[i4];
                    ei0 ei0Var = ol9Var.a;
                    if (ol9.k(ei0Var)) {
                        if (t3aVar != ei0Var.r) {
                            ol9Var.a(ei0Var, xe3Var);
                        } else if (z6) {
                            ei0Var.D(j2, z5, true);
                        }
                    }
                    ei0 ei0Var2 = ol9Var.c;
                    if (ei0Var2 != null && ol9.k(ei0Var2)) {
                        if (t3aVar != ei0Var2.r) {
                            ol9Var.a(ei0Var2, xe3Var);
                        } else if (z6) {
                            ei0Var2.D(j2, z5, true);
                        }
                    }
                    if (c - this.a[i4].c() > 0) {
                        G(i4, z5);
                    }
                    this.l0 -= c - this.a[i4].c();
                    i4++;
                }
                k(this.n0, zArr2);
                a0(i17Var3);
            } else {
                i = 4;
                k17Var2.s(i17Var2);
                if (i17Var2.e) {
                    long max = Math.max(i17Var2.g.b, this.n0 - i17Var2.p);
                    if (this.P) {
                        int i5 = 0;
                        while (true) {
                            ol9[] ol9VarArr2 = this.a;
                            if (i5 < ol9VarArr2.length) {
                                if (this.H.k[i5] == i17Var2 && ol9VarArr2[i5].h(i17Var2)) {
                                    g();
                                    break;
                                }
                                i5++;
                            } else {
                                break;
                            }
                        }
                    }
                    i2 = 4;
                    i17Var2.a(j, max, false, new boolean[i17Var2.j.length]);
                    t(true);
                    if (this.Y.e == i2) {
                        C();
                        B0();
                        this.h.h(2);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            t(true);
            if (this.Y.e == i2) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O(boolean z, boolean z2, boolean z3, boolean z4) {
        long j;
        long j2;
        long j3;
        boolean z5;
        y4c y4cVar;
        y4c y4cVar2;
        f77 f77Var;
        tec tecVar;
        bs6 bs6Var;
        List list;
        this.h.g(2);
        this.V = false;
        if (this.W != null) {
            this.Z.a(1);
            this.W = null;
        }
        this.r0 = null;
        D0(false, true);
        xe3 xe3Var = this.y;
        xe3Var.b = false;
        gh2 gh2Var = (gh2) xe3Var.c;
        if (gh2Var.c) {
            gh2Var.a(gh2Var.g());
            gh2Var.c = false;
        }
        this.n0 = 1000000000000L;
        for (int i = 0; i < this.a.length; i++) {
            try {
                h(i);
            } catch (a94 | RuntimeException e) {
                rtd.d("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.u0 = -9223372036854775807L;
        if (z) {
            for (ol9 ol9Var : this.a) {
                try {
                    ol9Var.n();
                } catch (RuntimeException e2) {
                    rtd.d("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.l0 = 0;
        aq8 aq8Var = this.Y;
        f77 f77Var2 = aq8Var.b;
        long j4 = aq8Var.s;
        if (!this.Y.b.c()) {
            aq8 aq8Var2 = this.Y;
            v4c v4cVar = this.w;
            f77 f77Var3 = aq8Var2.b;
            y4c y4cVar3 = aq8Var2.a;
            if (!y4cVar3.p() && !y4cVar3.g(f77Var3.a, v4cVar).f) {
                j = this.Y.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.m0 = null;
                    Pair m = m(this.Y.a);
                    f77Var2 = (f77) m.first;
                    long longValue = ((Long) m.second).longValue();
                    z5 = f77Var2.equals(this.Y.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.H.b();
                this.f0 = false;
                y4cVar = this.Y.a;
                if (z3 || !(y4cVar instanceof er8)) {
                    y4cVar2 = y4cVar;
                } else {
                    er8 er8Var = (er8) y4cVar;
                    tva tvaVar = this.I.k;
                    y4c[] y4cVarArr = er8Var.k;
                    y4c[] y4cVarArr2 = new y4c[y4cVarArr.length];
                    for (int i2 = 0; i2 < y4cVarArr.length; i2++) {
                        y4cVarArr2[i2] = new dr8(y4cVarArr[i2]);
                    }
                    y4cVar2 = new er8(y4cVarArr2, er8Var.l, tvaVar);
                    if (f77Var2.b != -1) {
                        y4cVar2.g(f77Var2.a, this.w);
                        int i3 = this.w.c;
                        x4c x4cVar = this.s;
                        y4cVar2.m(i3, x4cVar, 0L);
                        if (x4cVar.a()) {
                            f77Var = new f77(f77Var2.d, f77Var2.a);
                            aq8 aq8Var3 = this.Y;
                            int i4 = aq8Var3.e;
                            a94 a94Var = z4 ? null : aq8Var3.f;
                            if (z5) {
                                tecVar = tec.d;
                                bs6Var = this.e;
                                jv5 jv5Var = lv5.b;
                                list = gk9.e;
                            } else {
                                tecVar = aq8Var3.h;
                                bs6Var = aq8Var3.i;
                                list = aq8Var3.j;
                            }
                            this.Y = new aq8(y4cVar2, f77Var, j3, j2, i4, a94Var, false, tecVar, bs6Var, list, f77Var, aq8Var3.l, aq8Var3.m, aq8Var3.n, aq8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                k17 k17Var = this.H;
                                if (!k17Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < k17Var.q.size(); i5++) {
                                        ((i17) k17Var.q.get(i5)).i();
                                    }
                                    k17Var.q = arrayList;
                                    k17Var.m = null;
                                    k17Var.p();
                                }
                                s77 s77Var = this.I;
                                HashMap hashMap = s77Var.g;
                                for (q77 q77Var : hashMap.values()) {
                                    try {
                                        q77Var.a.p(q77Var.b);
                                    } catch (RuntimeException e3) {
                                        rtd.d("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    bi0 bi0Var = q77Var.a;
                                    p77 p77Var = q77Var.c;
                                    bi0Var.s(p77Var);
                                    q77Var.a.r(p77Var);
                                }
                                hashMap.clear();
                                s77Var.h.clear();
                                s77Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                f77Var = f77Var2;
                aq8 aq8Var32 = this.Y;
                int i42 = aq8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.Y = new aq8(y4cVar2, f77Var, j3, j2, i42, a94Var, false, tecVar, bs6Var, list, f77Var, aq8Var32.l, aq8Var32.m, aq8Var32.n, aq8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.Y.c;
        if (z2) {
        }
        this.H.b();
        this.f0 = false;
        y4cVar = this.Y.a;
        if (z3) {
        }
        y4cVar2 = y4cVar;
        f77Var = f77Var2;
        aq8 aq8Var322 = this.Y;
        int i422 = aq8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.Y = new aq8(y4cVar2, f77Var, j3, j2, i422, a94Var, false, tecVar, bs6Var, list, f77Var, aq8Var322.l, aq8Var322.m, aq8Var322.n, aq8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void P() {
        i17 i17Var = this.H.i;
        this.c0 = i17Var != null && i17Var.g.h && this.b0;
    }

    public final void Q(long j, boolean z) {
        i17 i17Var = this.H.i;
        long j2 = j + (i17Var == null ? 1000000000000L : i17Var.p);
        this.n0 = j2;
        ((gh2) this.y.c).a(j2);
        for (ol9 ol9Var : this.a) {
            long j3 = this.n0;
            ei0 d = ol9Var.d(i17Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (i17 i17Var2 = r0.i; i17Var2 != null; i17Var2 = i17Var2.m) {
            for (aa4 aa4Var : (aa4[]) i17Var2.o.d) {
                if (aa4Var != null) {
                    aa4Var.s();
                }
            }
        }
    }

    public final void R(y4c y4cVar, y4c y4cVar2) {
        if (y4cVar.p() && y4cVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            xu2.t(arrayList.get(size));
            throw null;
        }
    }

    public final void U(long j) {
        boolean z = this.M;
        long j2 = x0;
        if (!z) {
            if (!this.U) {
                if (this.Y.e != 3 || s0()) {
                    r2 = j2;
                }
                this.h.a.sendEmptyMessageAtTime(2, j + r2);
            }
            this.T.getClass();
        }
        r2 = this.Y.e != 3 ? j2 : 1000L;
        for (ol9 ol9Var : this.a) {
            long j3 = this.n0;
            long j4 = this.o0;
            ei0 ei0Var = ol9Var.c;
            ei0 ei0Var2 = ol9Var.a;
            long j5 = ol9.k(ei0Var2) ? ei0Var2.j(j3, j4) : Long.MAX_VALUE;
            if (ei0Var != null && ei0Var.n != 0) {
                j5 = Math.min(j5, ei0Var.j(j3, j4));
            }
            r2 = Math.min(r2, spc.i0(j5));
        }
        if (this.Y.m()) {
            i17 i17Var = this.H.i;
            if ((i17Var != null ? i17Var.m : null) != null) {
                if ((spc.T(r2) * this.Y.o.a) + this.n0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void V(boolean z) {
        f77 f77Var = this.H.i.g.a;
        long X = X(f77Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            aq8 aq8Var = this.Y;
            this.Y = x(f77Var, X, aq8Var.c, aq8Var.d, z, 5);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:28|(7:(5:67|68|(1:90)(3:74|(1:78)|79)|80|(1:89)(4:86|87|19|20))(1:30)|46|47|48|18|19|20)|31|32|(1:34)(1:63)|35|36|(1:38)(1:61)|39|40|41|42|43|44|45) */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0193, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0194, code lost:
    
        r2 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0195, code lost:
    
        r5 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0197, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0199, code lost:
    
        r0 = th;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void W(x94 x94Var) {
        f77 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        f77 f77Var;
        long j3;
        long j4;
        long j5;
        long j6;
        aq8 aq8Var;
        int i;
        long j7;
        int i2;
        long j8;
        f77 f77Var2;
        long j9;
        long X;
        aq8 aq8Var2;
        f77 f77Var3;
        y4c y4cVar;
        long j10;
        y94 y94Var = this;
        if (y94Var.V) {
            if (y94Var.W != null) {
                y94Var.X++;
                y94Var.Z.a(1);
            }
            y94Var.W = x94Var;
            return;
        }
        y94Var.Z.a(1);
        Pair S = S(y94Var.Y.a, x94Var, true, y94Var.g0, y94Var.h0, y94Var.s, y94Var.w);
        if (S == null) {
            Pair m = y94Var.m(y94Var.Y.a);
            u = (f77) m.first;
            j2 = ((Long) m.second).longValue();
            z = !y94Var.Y.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = S.first;
            long longValue = ((Long) S.second).longValue();
            long j11 = x94Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            k17 k17Var = y94Var.H;
            aq8 aq8Var3 = y94Var.Y;
            u = k17Var.u(aq8Var3, aq8Var3.a, obj, longValue, true, false);
            if (u.c()) {
                y94Var.Y.a.g(u.a, y94Var.w);
                if (y94Var.w.e(u.b) == u.c) {
                    y94Var.w.getClass();
                    ha haVar = ha.c;
                }
                y94Var.w.getClass();
                ha.c.a(u.b).getClass();
                z = true;
                j = Math.max(j11, 0L);
                j2 = 0;
            } else {
                z = x94Var.c == -9223372036854775807L;
                j = j11;
                j2 = longValue;
            }
        }
        try {
            try {
                if (y94Var.Y.a.p()) {
                    y94Var.m0 = x94Var;
                } else {
                    aq8 aq8Var4 = y94Var.Y;
                    if (S == null) {
                        if (aq8Var4.e != 1) {
                            y94Var.o0(4);
                        }
                        y94Var.O(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(aq8Var4.b)) {
                                try {
                                    i17 i17Var = y94Var.H.i;
                                    if (i17Var == null || !i17Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        ht6 ht6Var = i17Var.a;
                                        long j12 = y94Var.s.l;
                                        if (y94Var.U && j12 != -9223372036854775807L) {
                                            y94Var.T.getClass();
                                        }
                                        j6 = ht6Var.i(j2, y94Var.S);
                                    }
                                    if (spc.i0(j6) == spc.i0(y94Var.Y.s) && ((i = (aq8Var = y94Var.Y).e) == 2 || i == 3)) {
                                        j7 = aq8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        f77Var2 = u;
                                        j9 = j;
                                        y94Var.Y = y94Var.x(f77Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    f77Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    f77Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    y94Var.Y = y94Var.x(f77Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                f77Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            y94Var.C0(y4cVar, f77Var3, y4cVar, aq8Var2.b, j10, true);
                            f77Var2 = f77Var3;
                            j9 = j10;
                            j7 = X;
                            i2 = 2;
                            j8 = j7;
                            y94Var = this;
                            y94Var.Y = y94Var.x(f77Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            f77Var = f77Var3;
                            j3 = j10;
                            j4 = X;
                            y94Var.Y = y94Var.x(f77Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        X = y94Var.X(f77Var, j6, y94Var.z(), y94Var.Y.e == 4);
                        z2 |= j2 != X;
                        aq8Var2 = y94Var.Y;
                        f77Var3 = f77Var;
                        y4cVar = aq8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                f77Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                y94Var = this;
                y94Var.Y = y94Var.x(f77Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                f77Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            f77Var = u;
            j3 = j;
        }
    }

    public final long X(f77 f77Var, long j, boolean z, boolean z2) {
        k17 k17Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        i17 i17Var = this.H.i;
        i17 i17Var2 = i17Var;
        while (i17Var2 != null && !f77Var.equals(i17Var2.g.a)) {
            i17Var2 = i17Var2.m;
        }
        if (z || i17Var != i17Var2 || (i17Var2 != null && i17Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                h(i);
            }
            this.u0 = -9223372036854775807L;
            if (i17Var2 != null) {
                while (true) {
                    k17Var = this.H;
                    if (k17Var.i == i17Var2) {
                        break;
                    }
                    k17Var.a();
                }
                k17Var.s(i17Var2);
                i17Var2.p = 1000000000000L;
                vaf.p(!z());
                k(this.H.d().e(), new boolean[this.a.length]);
                a0(i17Var2);
            }
        }
        g();
        if (this.U) {
            for (ol9 ol9Var : this.a) {
                if (ol9Var.j() && ((b = ol9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        k17 k17Var2 = this.H;
        if (i17Var2 != null) {
            k17Var2.s(i17Var2);
            if (!i17Var2.e) {
                i17Var2.g = i17Var2.g.b(j, -9223372036854775807L);
            } else if (i17Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && i17Var2.g.a.equals(this.Y.b)) {
                        long j2 = i17Var2.p + j;
                        boolean z4 = true;
                        for (ol9 ol9Var2 : this.a) {
                            if (ol9Var2.j()) {
                                ei0 d = ol9Var2.d(i17Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            ht6 ht6Var = i17Var2.a;
                            long j3 = this.Y.s;
                            w9a w9aVar = w9a.e;
                            if (ht6Var.i(j3, w9aVar) == i17Var2.a.i(j, w9aVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = i17Var2.a.l(j);
                i17Var2.a.n(j - this.x);
            }
            Q(j, z3);
            C();
        } else {
            k17Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.h(2);
        return j;
    }

    public final void Y(zq8 zq8Var) {
        zq8Var.getClass();
        ktb ktbVar = this.h;
        if (zq8Var.e != this.r) {
            ktbVar.c(15, zq8Var).b();
            return;
        }
        synchronized (zq8Var) {
        }
        try {
            zq8Var.a.d(zq8Var.c, zq8Var.d);
            zq8Var.a(true);
            int i = this.Y.e;
            if (i == 3 || i == 2) {
                ktbVar.h(2);
            }
        } catch (Throwable th) {
            zq8Var.a(true);
            throw th;
        }
    }

    public final void Z(zq8 zq8Var) {
        Looper looper = zq8Var.e;
        if (looper.getThread().isAlive()) {
            this.F.a(looper, null).e(new nz3(this, zq8Var));
        } else {
            rtd.f("TAG", "Trying to send message on a dead thread.");
            zq8Var.a(false);
        }
    }

    @Override // g17
    public final void a(h17 h17Var) {
        this.h.c(8, h17Var).b();
    }

    public final void a0(i17 i17Var) {
        for (int i = 0; i < this.a.length; i++) {
            i17Var.h[i] = true;
        }
    }

    @Override // ksc
    public final void b(long j, long j2, is4 is4Var, MediaFormat mediaFormat) {
        if (this.V) {
            this.h.a(37).b();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        if (r7.a == 1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b0(z00 z00Var, boolean z) {
        byte b;
        d0b d0bVar;
        y94 y94Var;
        eg3 eg3Var = this.d;
        if (!eg3Var.j.equals(z00Var)) {
            eg3Var.j = z00Var;
            if (eg3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (d0bVar = eg3Var.i) != null && d0bVar.b && (y94Var = eg3Var.a) != null) {
                y94Var.h.c(10, null).b();
            }
        }
        if (!z) {
            z00Var = null;
        }
        k10 k10Var = this.Q;
        if (!Objects.equals(k10Var.d, z00Var)) {
            k10Var.d = z00Var;
            if (z00Var != null) {
                int i = z00Var.c;
                b = 3;
                switch (i) {
                    case 0:
                        rtd.f("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                        b = 1;
                        break;
                    case 1:
                    case 14:
                        b = 1;
                        break;
                    case 2:
                    case 4:
                        b = 2;
                        break;
                    case 3:
                        break;
                    case 5:
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 13:
                        break;
                    case 11:
                        break;
                    case 15:
                    default:
                        vu8.q(i, "Unidentified audio usage: ", "AudioFocusManager");
                        break;
                    case 16:
                        b = 4;
                        break;
                }
                k10Var.f = b;
                vaf.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            k10Var.f = b;
            vaf.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        aq8 aq8Var = this.Y;
        boolean z2 = aq8Var.l;
        A0(k10Var.c(aq8Var.e, z2), aq8Var.n, aq8Var.m, z2);
    }

    public final void c(t94 t94Var, int i) {
        this.Z.a(1);
        s77 s77Var = this.I;
        if (i == -1) {
            i = s77Var.c.size();
        }
        u(s77Var.a(i, t94Var.a, t94Var.b), false);
    }

    public final void c0(int i) {
        for (ol9 ol9Var : this.a) {
            ei0 ei0Var = ol9Var.a;
            byte b = ei0Var.b;
            if (b == 1 || b == 2) {
                ei0Var.d(10, Integer.valueOf(i));
                ei0 ei0Var2 = ol9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        for (ol9 ol9Var : this.a) {
            z5a z5aVar = this.U ? this.T : null;
            ol9Var.a.d(18, z5aVar);
            ei0 ei0Var = ol9Var.c;
            if (ei0Var != null) {
                ei0Var.d(18, z5aVar);
            }
        }
    }

    public final void d0(boolean z, cu2 cu2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (ol9 ol9Var : this.a) {
                    ol9Var.n();
                }
            }
        }
        if (cu2Var != null) {
            cu2Var.e();
        }
    }

    public final boolean e() {
        if (this.P) {
            for (ol9 ol9Var : this.a) {
                if (ol9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(r94 r94Var) {
        for (ol9 ol9Var : this.a) {
            ei0 ei0Var = ol9Var.a;
            if (ei0Var.b == 4) {
                ei0Var.d(23, r94Var);
                ei0 ei0Var2 = ol9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(23, r94Var);
                }
            }
        }
    }

    @Override // gja
    public final void f(hja hjaVar) {
        this.h.c(9, (h17) hjaVar).b();
    }

    public final void f0(t94 t94Var) {
        this.Z.a(1);
        int i = t94Var.c;
        tva tvaVar = t94Var.b;
        ArrayList arrayList = t94Var.a;
        if (i != -1) {
            this.m0 = new x94(new er8(arrayList, tvaVar), t94Var.c, t94Var.d);
        }
        s77 s77Var = this.I;
        ArrayList arrayList2 = s77Var.c;
        s77Var.f(0, arrayList2.size());
        u(s77Var.a(arrayList2.size(), arrayList, tvaVar), false);
    }

    public final void g() {
        ei0 ei0Var;
        if (this.P && e()) {
            for (ol9 ol9Var : this.a) {
                int c = ol9Var.c();
                xe3 xe3Var = this.y;
                if (ol9Var.g()) {
                    byte b = ol9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            ei0Var = ol9Var.a;
                        } catch (RuntimeException e) {
                            rtd.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        ei0Var = ol9Var.c;
                        ei0Var.getClass();
                    }
                    ol9Var.a(ei0Var, xe3Var);
                    try {
                        ol9Var.l(z);
                    } catch (RuntimeException e2) {
                        rtd.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    ol9Var.d = b2;
                }
                this.l0 -= c - ol9Var.c();
            }
            this.u0 = -9223372036854775807L;
        }
    }

    public final void g0(boolean z) {
        this.b0 = z;
        P();
        if (this.c0 && z()) {
            V(true);
            t(false);
        }
    }

    public final void h(int i) {
        ol9[] ol9VarArr = this.a;
        int c = ol9VarArr[i].c();
        ol9 ol9Var = ol9VarArr[i];
        ei0 ei0Var = ol9Var.a;
        xe3 xe3Var = this.y;
        ol9Var.a(ei0Var, xe3Var);
        ei0 ei0Var2 = ol9Var.c;
        if (ei0Var2 != null) {
            byte b = ol9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            ol9Var.a(ei0Var2, xe3Var);
            ol9Var.l(false);
            if (z) {
                ei0 ei0Var3 = ol9Var.a;
                ei0Var2.getClass();
                ei0Var2.d(17, ei0Var3);
            }
        }
        ol9Var.d = (byte) 0;
        G(i, false);
        this.l0 -= c;
    }

    public final void h0(bq8 bq8Var) {
        this.h.g(16);
        xe3 xe3Var = this.y;
        xe3Var.b(bq8Var);
        bq8 f = xe3Var.f();
        w(f, f.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i;
        ktb ktbVar;
        int i2;
        i17 i17Var;
        f77 f77Var;
        try {
            switch (message.what) {
                case 1:
                    boolean z = message.arg1 != 0;
                    int i3 = message.arg2;
                    this.Z.a(1);
                    A0(this.Q.c(this.Y.e, z), i3 >> 4, i3 & 15, z);
                    break;
                case 2:
                    i();
                    break;
                case 3:
                    W((x94) message.obj);
                    break;
                case 4:
                    h0((bq8) message.obj);
                    break;
                case 5:
                    this.S = (w9a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((cu2) message.obj);
                    return true;
                case 8:
                    v((h17) message.obj);
                    break;
                case 9:
                    r((h17) message.obj);
                    break;
                case 10:
                    this.d.i((bfc) message.obj);
                    N();
                    break;
                case 11:
                    j0(message.arg1);
                    break;
                case 12:
                    m0(message.arg1 != 0);
                    break;
                case 13:
                    d0(message.arg1 != 0, (cu2) message.obj);
                    break;
                case 14:
                    Y((zq8) message.obj);
                    break;
                case 15:
                    Z((zq8) message.obj);
                    break;
                case 16:
                    bq8 bq8Var = (bq8) message.obj;
                    w(bq8Var, bq8Var.a, true, false);
                    break;
                case 17:
                    f0((t94) message.obj);
                    break;
                case 18:
                    c((t94) message.obj, message.arg1);
                    break;
                case 19:
                    I((u94) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (tva) message.obj);
                    break;
                case 21:
                    n0((tva) message.obj);
                    break;
                case 22:
                    H();
                    break;
                case 23:
                    g0(message.arg1 != 0);
                    break;
                case 24:
                    this.R = message.arg1 != 0;
                    break;
                case 25:
                    N();
                    V(true);
                    break;
                case 26:
                    N();
                    V(true);
                    break;
                case 27:
                    z0((List) message.obj, message.arg1, message.arg2);
                    break;
                case 28:
                    i0((c94) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case xw7.S /* 30 */:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (cu2) pair.second);
                    break;
                case 31:
                    b0((z00) message.obj, message.arg1 != 0);
                    break;
                case 32:
                    r0(((Float) message.obj).floatValue());
                    break;
                case 33:
                    p(message.arg1);
                    break;
                case 34:
                    q();
                    break;
                case 35:
                    p0((ksc) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.V = false;
                    x94 x94Var = this.W;
                    if (x94Var != null) {
                        W(x94Var);
                        this.W = null;
                        break;
                    }
                    break;
                case 38:
                    l0((z5a) message.obj);
                    break;
                case 39:
                    e0((r94) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (a94 e) {
            e = e;
            byte b = e.d;
            k17 k17Var = this.H;
            if (b == 1 && e.r == null) {
                ol9 ol9Var = this.a[e.f];
                i17 i17Var2 = k17Var.i;
                while (true) {
                    if (i17Var2 == null) {
                        i17Var2 = k17Var.d();
                        break;
                    }
                    if (ol9Var.i(i17Var2)) {
                        break;
                    }
                    i17Var2 = i17Var2.m;
                }
                if (i17Var2 != null) {
                    e = e.a(i17Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b2 = e.d;
            ktb ktbVar2 = this.h;
            if (b2 == 1 && (f77Var = e.r) != null && A(i4, f77Var)) {
                this.v0 = true;
                g();
                i17 k = k17Var.k(i4);
                i17 i17Var3 = k17Var.i;
                if (i17Var3 != k) {
                    while (i17Var3 != null) {
                        i17 i17Var4 = i17Var3.m;
                        if (i17Var4 == k) {
                            break;
                        }
                        i17Var3 = i17Var4;
                    }
                }
                k17Var.s(i17Var3);
                if (this.Y.e != 4) {
                    C();
                    ktbVar2.h(2);
                }
            } else {
                a94 a94Var = this.r0;
                if (a94Var != null) {
                    a94Var.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d != 1 || k17Var.i == k17Var.f()) {
                    ktbVar = ktbVar2;
                } else {
                    i17 i17Var5 = k17Var.i;
                    while (true) {
                        if (i17Var5 == null) {
                            i17Var5 = k17Var.d();
                            break;
                        }
                        if (i17Var5.g.a.equals(e.r)) {
                            break;
                        }
                        i17Var5 = i17Var5.m;
                    }
                    while (true) {
                        i17Var = k17Var.i;
                        if (i17Var == i17Var5) {
                            break;
                        }
                        k17Var.a();
                    }
                    vaf.k(i17Var);
                    E(message.what);
                    j17 j17Var = i17Var.g;
                    f77 f77Var2 = j17Var.a;
                    long j = j17Var.b;
                    ktbVar = ktbVar2;
                    this.Y = x(f77Var2, j, j17Var.d, j, true, 0);
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    rtd.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    jtb c = ktbVar.c(25, e);
                    Handler handler = ktbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    rtd.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (aa3 e2) {
            s(e2, e2.a);
        } catch (RuntimeException e3) {
            a94 a94Var2 = new a94(2, e3, ((e3 instanceof IllegalStateException) || (e3 instanceof IllegalArgumentException)) ? 1004 : 1000);
            rtd.d("ExoPlayerImplInternal", "Playback error", a94Var2);
            v0(true, false);
            this.Y = this.Y.f(a94Var2);
        } catch (ju3 e4) {
            s(e4, e4.a);
        } catch (p88 e5) {
            boolean z2 = e5.a;
            byte b3 = e5.b;
            if (b3 == 1) {
                i = z2 ? 3001 : 3003;
            } else {
                if (b3 == 4) {
                    i = z2 ? 3002 : 3004;
                }
                s(e5, r3);
            }
            r3 = i;
            s(e5, r3);
        } catch (ti0 e6) {
            s(e6, 1002);
        } catch (IOException e7) {
            s(e7, 2000);
        }
        E(message.what);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:489:0x088a, code lost:
    
        if (r4 >= r5.c) goto L468;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x02f9, code lost:
    
        if (((long) ((r4.e() - r30.n0) / r30.y.f().a)) <= r18) goto L151;
     */
    /* JADX WARN: Removed duplicated region for block: B:202:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x091f  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x098f  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x099d  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x09ac  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x09b7  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0798  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x08db  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:476:0x084e  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0861  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x0873  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x0879  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x0876  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x0856  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x08b4  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x058e  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x0623  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x062e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i() {
        long j;
        int i;
        boolean z;
        boolean z2;
        long j2;
        boolean z3;
        aq8 aq8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        aq8 aq8Var2;
        int i2;
        byte b;
        long j5;
        j17 e;
        i17 i17Var;
        long j6;
        int i3;
        i17 d;
        i17 d2;
        byte b2;
        ol9[] ol9VarArr;
        k17 k17Var;
        boolean z8;
        i17 i17Var2;
        i17 i17Var3;
        int i4;
        i17 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        i17[] i17VarArr;
        byte b4;
        i17 i17Var4;
        byte b5;
        byte b6;
        i17 c;
        i17 i17Var5;
        boolean z11;
        bs6 bs6Var;
        long j7;
        boolean z12;
        this.F.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.g(2);
        aq8 aq8Var3 = this.Y;
        int i8 = aq8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (aq8Var3.a.p() || !this.I.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.H.r(this.n0);
            k17 k17Var2 = this.H;
            i17 i17Var6 = k17Var2.l;
            if (i17Var6 == null || (!i17Var6.g.i && i17Var6.g() && k17Var2.l.g.e != -9223372036854775807L && k17Var2.n < 100)) {
                k17 k17Var3 = this.H;
                long j8 = this.n0;
                aq8 aq8Var4 = this.Y;
                j5 = -9223372036854775807L;
                i17 i17Var7 = k17Var3.l;
                if (i17Var7 == null) {
                    j = uptimeMillis;
                    e = k17Var3.h(aq8Var4.a, aq8Var4.b, aq8Var4.c, aq8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = k17Var3.e(aq8Var4.a, i17Var7, j8);
                }
                if (e != null) {
                    k17 k17Var4 = this.H;
                    i17 i17Var8 = k17Var4.l;
                    long j9 = i17Var8 == null ? 1000000000000L : (i17Var8.p + i17Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= k17Var4.q.size()) {
                            i17Var = null;
                            break;
                        }
                        j17 j17Var = ((i17) k17Var4.q.get(i10)).g;
                        long j10 = j17Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && j17Var.b == e.b && j17Var.a.equals(e.a)) {
                            i17Var = (i17) k17Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (i17Var == null) {
                        y94 y94Var = (y94) k17Var4.e.b;
                        ei0[] ei0VarArr = y94Var.b;
                        eg3 eg3Var = y94Var.d;
                        we3 we3Var = y94Var.f;
                        vq8 vq8Var = y94Var.L;
                        we3Var.getClass();
                        ue3 ue3Var = new ue3(we3Var, vq8Var);
                        s77 s77Var = y94Var.I;
                        bs6 bs6Var2 = y94Var.e;
                        y94Var.t0.getClass();
                        i17Var = new i17(ei0VarArr, j9, eg3Var, ue3Var, s77Var, e, bs6Var2);
                    } else {
                        i17Var.g = e;
                        i17Var.p = j9;
                    }
                    i17 i17Var9 = k17Var4.l;
                    if (i17Var9 == null) {
                        k17Var4.i = i17Var;
                        Arrays.fill(k17Var4.j, i17Var);
                        Arrays.fill(k17Var4.k, i17Var);
                    } else if (i17Var != i17Var9.m) {
                        i17Var9.b();
                        i17Var9.m = i17Var;
                        i17Var9.c();
                    }
                    k17Var4.o = null;
                    k17Var4.l = i17Var;
                    k17Var4.n++;
                    k17Var4.q();
                    if (!i17Var.d) {
                        long j12 = e.b;
                        i17Var.d = true;
                        i17Var.a.q(this, j12);
                    } else if (i17Var.e) {
                        this.h.c(8, i17Var.a).b();
                    }
                    if (this.H.i == i17Var) {
                        Q(e.b, true);
                    }
                    t(false);
                }
            } else {
                j5 = -9223372036854775807L;
                j = uptimeMillis;
            }
            if (this.f0) {
                this.f0 = y(this.H.l);
                x0();
            } else {
                C();
            }
            k17 k17Var5 = this.H;
            long j13 = 10000000;
            if (!this.c0 && this.P && !this.v0 && !e() && (c = k17Var5.c()) != null && c == k17Var5.d() && (i17Var5 = c.m) != null && (z11 = i17Var5.e)) {
                vaf.p(z11);
                if (((long) ((i17Var5.e() - this.n0) / this.y.f().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        i17[] i17VarArr2 = k17Var5.k;
                        if (i11 >= i17VarArr2.length) {
                            break;
                        }
                        i17 i17Var10 = i17VarArr2[i11];
                        i17Var10.getClass();
                        i17VarArr2[i11] = i17Var10.m;
                        k17Var5.q();
                        i11++;
                    }
                    ol9[] ol9VarArr2 = this.a;
                    i9 = 0;
                    i17 c2 = k17Var5.c();
                    if (c2 != null) {
                        bs6 bs6Var3 = c2.o;
                        boolean z13 = false;
                        while (i9 < ol9VarArr2.length) {
                            if (bs6Var3.r(i9)) {
                                ol9 ol9Var = ol9VarArr2[i9];
                                if (ol9Var.c == null || ol9Var.g()) {
                                    bs6Var = bs6Var3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    ol9 ol9Var2 = ol9VarArr2[i9];
                                    vaf.p(!ol9Var2.g());
                                    if (ol9.k(ol9Var2.a)) {
                                        ol9Var2.d = (byte) 4;
                                    } else {
                                        ei0 ei0Var = ol9Var2.c;
                                        if (ei0Var != null && ei0Var.n != 0) {
                                            ol9Var2.d = (byte) 5;
                                        } else if (ol9Var2.d == 0) {
                                            ol9Var2.d = (byte) 2;
                                        } else {
                                            ol9Var2.d = (byte) 3;
                                        }
                                    }
                                    bs6Var = bs6Var3;
                                    j7 = j13;
                                    z12 = false;
                                    j(c2, i9, false, c2.e());
                                }
                            } else {
                                bs6Var = bs6Var3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            bs6Var3 = bs6Var;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (e()) {
                            this.u0 = c2.a.p();
                            i3 = z14;
                            if (!c2.g()) {
                                k17Var5.s(c2);
                                t(z14);
                                C();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.P;
                ol9[] ol9VarArr3 = this.a;
                k17 k17Var6 = this.H;
                d = k17Var6.d();
                if (d != null) {
                    if (d.m != null && !this.c0) {
                        i17 d3 = k17Var6.d();
                        if (d3.e) {
                            ol9[] ol9VarArr4 = this.a;
                            int length = ol9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    ol9 ol9Var3 = ol9VarArr4[i12];
                                    if (!ol9Var3.e(d3, ol9Var3.a) || !ol9Var3.e(d3, ol9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!e() || k17Var6.c() != k17Var6.d()) {
                                    i17 i17Var11 = d.m;
                                    if (i17Var11.e || this.n0 >= i17Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            vaf.p(z16);
                                        }
                                        bs6 bs6Var4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            i17VarArr = k17Var6.j;
                                            if (i13 >= i17VarArr.length) {
                                                break;
                                            }
                                            i17[] i17VarArr3 = k17Var6.k;
                                            i17 i17Var12 = i17VarArr3[i13];
                                            i17 i17Var13 = i17VarArr[i13];
                                            if (i17Var12 == i17Var13) {
                                                i17Var13.getClass();
                                                i17VarArr3[i13] = i17Var13.m;
                                            }
                                            i17 i17Var14 = i17VarArr[i13];
                                            i17Var14.getClass();
                                            i17VarArr[i13] = i17Var14.m;
                                            k17Var6.q();
                                            i17VarArr[i13].getClass();
                                            i13++;
                                        }
                                        i17 i17Var15 = i17VarArr[i3];
                                        i17Var15.getClass();
                                        bs6 bs6Var5 = i17Var15.o;
                                        y4c y4cVar = this.Y.a;
                                        long j14 = j5;
                                        C0(y4cVar, i17Var15.g.a, y4cVar, d.g.a, -9223372036854775807L, false);
                                        if (i17Var15.e && ((z15 && this.u0 != j14) || i17Var15.a.p() != j14)) {
                                            this.u0 = j14;
                                            boolean z17 = z15 && !this.v0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= ol9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean r = bs6Var5.r(i14);
                                                    aa4[] aa4VarArr = (aa4[]) bs6Var5.d;
                                                    if (r && ol9VarArr3[i14].a.b != -2 && !yn7.a(aa4VarArr[i14].n().t, aa4VarArr[i14].n().l) && !ol9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = i17Var15.e();
                                                int length2 = ol9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    ol9 ol9Var4 = ol9VarArr3[i15];
                                                    ei0 ei0Var2 = ol9Var4.c;
                                                    ei0 ei0Var3 = ol9Var4.a;
                                                    if (ol9.k(ei0Var3) && (b6 = ol9Var4.d) != 5 && b6 != 2) {
                                                        ol9.o(ei0Var3, e2);
                                                    }
                                                    if (ei0Var2 == null || ei0Var2.n == 0 || (b5 = ol9Var4.d) == 4 || b5 == 3) {
                                                        i17Var4 = i17Var15;
                                                    } else {
                                                        i17Var4 = i17Var15;
                                                        ol9.o(ei0Var2, e2);
                                                    }
                                                    i15++;
                                                    i17Var15 = i17Var4;
                                                }
                                                i17 i17Var16 = i17Var15;
                                                if (!i17Var16.g()) {
                                                    k17Var6.s(i17Var16);
                                                    t(false);
                                                    C();
                                                }
                                            }
                                        }
                                        for (ol9 ol9Var5 : ol9VarArr3) {
                                            long e3 = i17Var15.e();
                                            ei0 ei0Var4 = ol9Var5.a;
                                            int i16 = ol9Var5.b;
                                            boolean r2 = bs6Var4.r(i16);
                                            boolean r3 = bs6Var5.r(i16);
                                            ei0 ei0Var5 = ol9Var5.c;
                                            if (ei0Var5 == null || (b4 = ol9Var5.d) == 4 || b4 == 3 || (b4 == 0 && ol9.k(ei0Var4))) {
                                                ei0Var5 = ei0Var4;
                                            }
                                            if (r2 && !ei0Var5.E) {
                                                boolean z18 = ei0Var4.b == -2;
                                                nl9 nl9Var = ((nl9[]) bs6Var4.c)[i16];
                                                nl9 nl9Var2 = ((nl9[]) bs6Var5.c)[i16];
                                                if (!r3 || !Objects.equals(nl9Var2, nl9Var) || z18 || ol9Var5.g()) {
                                                    ol9.o(ei0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.c0) {
                        for (ol9 ol9Var6 : ol9VarArr3) {
                            if (ol9Var6.i(d)) {
                                ei0 d4 = ol9Var6.d(d);
                                d4.getClass();
                                if (d4.m()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    ei0 d5 = ol9Var6.d(d);
                                    d5.getClass();
                                    ol9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                k17 k17Var7 = this.H;
                d2 = k17Var7.d();
                if (d2 != null && k17Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            i17 d6 = k17Var7.d();
                            bs6 bs6Var6 = d6.o;
                            ol9[] ol9VarArr5 = this.a;
                            boolean z19 = true;
                            for (ol9 ol9Var7 : ol9VarArr5) {
                                int c3 = ol9Var7.c();
                                xe3 xe3Var = this.y;
                                int m = ol9Var7.m(ol9Var7.a, d6, bs6Var6, xe3Var);
                                int m2 = ol9Var7.m(ol9Var7.c, d6, bs6Var6, xe3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.k0) && z10) {
                                    this.k0 = false;
                                    if (this.Y.p) {
                                        this.h.h(2);
                                    }
                                }
                                this.l0 -= c3 - ol9Var7.c();
                                z19 &= (m & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < ol9VarArr5.length; i17++) {
                                    if (bs6Var6.r(i17) && !ol9VarArr5[i17].i(d6)) {
                                        j(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z19) {
                                a0(k17Var7.d());
                            }
                            ol9VarArr = this.a;
                            k17Var = this.H;
                            z8 = false;
                            loop9: while (s0() && !this.c0 && (i17Var2 = k17Var.i) != null && (i17Var3 = i17Var2.m) != null && this.n0 >= i17Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!i17Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    E(-1);
                                }
                                this.v0 = false;
                                a = k17Var.a();
                                a.getClass();
                                if (this.Y.b.a.equals(a.g.a.a)) {
                                    f77 f77Var = this.Y.b;
                                    if (f77Var.b == -1) {
                                        f77 f77Var2 = a.g.a;
                                        if (f77Var2.b == -1 && f77Var.e != f77Var2.e) {
                                            z9 = true;
                                            j17 j17Var2 = a.g;
                                            f77 f77Var3 = j17Var2.a;
                                            boolean z20 = z9;
                                            long j17 = j17Var2.b;
                                            b3 = b2;
                                            this.Y = x(f77Var3, j17, j17Var2.d, j17, !z20, 0);
                                            P();
                                            B0();
                                            for (i5 = 0; i5 < ol9VarArr.length; i5++) {
                                                if ((!this.P ? false : this.a[i5].g()) && a == k17Var.k[i5]) {
                                                    ol9 ol9Var8 = ol9VarArr[i5];
                                                    byte b7 = ol9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        ei0 ei0Var6 = ol9Var8.a;
                                                        ei0 ei0Var7 = ol9Var8.c;
                                                        if (z21) {
                                                            ei0Var7.getClass();
                                                            ei0Var7.d(17, ei0Var6);
                                                        } else {
                                                            ei0Var7.getClass();
                                                            ei0Var6.d(17, ei0Var7);
                                                        }
                                                        ol9Var8.d = ol9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        ol9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        ol9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.Y.e == b3) {
                                                u0();
                                            }
                                            bs6 bs6Var7 = k17Var.i.o;
                                            for (i6 = 0; i6 < ol9VarArr.length; i6++) {
                                                if (bs6Var7.r(i6)) {
                                                    ol9 ol9Var9 = ol9VarArr[i6];
                                                    ei0 ei0Var8 = ol9Var9.c;
                                                    ei0 ei0Var9 = ol9Var9.a;
                                                    if (ol9.k(ei0Var9)) {
                                                        ei0Var9.i();
                                                    } else if (ei0Var8 != null && ei0Var8.n != 0) {
                                                        ei0Var8.i();
                                                    }
                                                }
                                            }
                                            b2 = b3;
                                            z8 = true;
                                        }
                                    }
                                }
                                z9 = false;
                                j17 j17Var22 = a.g;
                                f77 f77Var32 = j17Var22.a;
                                boolean z202 = z9;
                                long j172 = j17Var22.b;
                                b3 = b2;
                                this.Y = x(f77Var32, j172, j17Var22.d, j172, !z202, 0);
                                P();
                                B0();
                                while (i5 < ol9VarArr.length) {
                                }
                                if (this.Y.e == b3) {
                                }
                                bs6 bs6Var72 = k17Var.i.o;
                                while (i6 < ol9VarArr.length) {
                                }
                                b2 = b3;
                                z8 = true;
                            }
                            i = 5;
                            this.t0.getClass();
                        }
                    }
                }
                b2 = 3;
                ol9VarArr = this.a;
                k17Var = this.H;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.v0 = false;
                    a = k17Var.a();
                    a.getClass();
                    if (this.Y.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    j17 j17Var222 = a.g;
                    f77 f77Var322 = j17Var222.a;
                    boolean z2022 = z9;
                    long j1722 = j17Var222.b;
                    b3 = b2;
                    this.Y = x(f77Var322, j1722, j17Var222.d, j1722, !z2022, 0);
                    P();
                    B0();
                    while (i5 < ol9VarArr.length) {
                    }
                    if (this.Y.e == b3) {
                    }
                    bs6 bs6Var722 = k17Var.i.o;
                    while (i6 < ol9VarArr.length) {
                    }
                    b2 = b3;
                    z8 = true;
                }
                i = 5;
                this.t0.getClass();
            }
            j6 = 10000000;
            i3 = i9;
            boolean z152 = this.P;
            ol9[] ol9VarArr32 = this.a;
            k17 k17Var62 = this.H;
            d = k17Var62.d();
            if (d != null) {
            }
            k17 k17Var72 = this.H;
            d2 = k17Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            ol9VarArr = this.a;
            k17Var = this.H;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.t0.getClass();
        }
        i17 i17Var17 = this.H.i;
        long j18 = j;
        if (i17Var17 == null) {
            U(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (i17Var17.e) {
            this.F.getClass();
            this.o0 = spc.T(SystemClock.elapsedRealtime());
            i17Var17.a.n(this.Y.s - this.x);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                ol9[] ol9VarArr6 = this.a;
                if (i18 >= ol9VarArr6.length) {
                    break;
                }
                ol9 ol9Var10 = ol9VarArr6[i18];
                if (ol9Var10.c() == 0) {
                    G(i18, false);
                } else {
                    long j19 = this.n0;
                    long j20 = this.o0;
                    ei0 ei0Var10 = ol9Var10.c;
                    ei0 ei0Var11 = ol9Var10.a;
                    if (ol9.k(ei0Var11)) {
                        ei0Var11.B(j19, j20);
                    }
                    if (ei0Var10 != null && ei0Var10.n != 0) {
                        ei0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && ol9Var10.f();
                    boolean z24 = (this.V && ol9Var10.j() && ((b = ol9Var10.a.b) == 2 || b == 4) && !ol9Var10.f()) ? true : z22;
                    ei0 d7 = ol9Var10.d(i17Var17);
                    boolean z25 = d7 == null || d7.m() || d7.o() || d7.n();
                    G(i18, z25);
                    z = z && z25;
                    if (!z25) {
                        F(i18);
                    }
                    z22 = z24;
                    z2 = z23;
                }
                i18++;
            }
            if (this.V && !z22 && !this.h.a.hasMessages(37)) {
                this.h.a(37).b();
            }
        } else {
            i17Var17.a.k();
            z = true;
            z2 = true;
        }
        long j21 = i17Var17.g.e;
        if (z2 && i17Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.Y.s) {
                z3 = true;
                if (z3 && this.c0) {
                    this.c0 = false;
                    int i19 = this.Y.n;
                    this.Z.a(0);
                    A0(this.Q.c(this.Y.e, false), i19, i, false);
                }
                if (z3 || !i17Var17.g.i) {
                    aq8Var = this.Y;
                    if (aq8Var.e != 2) {
                        k17 k17Var8 = this.H;
                        if (this.l0 == 0) {
                            z6 = B();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (aq8Var.g) {
                                    i17 i17Var18 = k17Var8.i;
                                    long j22 = t0(aq8Var.a, i17Var18.g.a) ? this.J.h : j2;
                                    i17 i17Var19 = k17Var8.l;
                                    boolean z26 = i17Var19.g() && i17Var19.g.i;
                                    boolean z27 = i17Var19.g.a.c() && !i17Var19.e;
                                    if (!z26 && !z27) {
                                        long o = o(i17Var19.d());
                                        we3 we3Var2 = this.f;
                                        vq8 vq8Var2 = this.L;
                                        y4c y4cVar2 = this.Y.a;
                                        f77 f77Var4 = i17Var18.g.a;
                                        float f = this.y.f().a;
                                        j3 = j2;
                                        boolean z28 = this.Y.l;
                                        boolean z29 = this.d0;
                                        we3Var2.getClass();
                                        long j23 = j22;
                                        k07 k07Var = y4cVar2.m(y4cVar2.g(f77Var4.a, we3Var2.b).c, we3Var2.a, 0L).b.b;
                                        if (k07Var != null) {
                                            String scheme = k07Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || we3.q.contains(scheme)) {
                                                z5 = true;
                                                long H = spc.H(o, f);
                                                j4 = !z29 ? z5 ? we3Var2.k : we3Var2.j : z5 ? we3Var2.i : we3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && H < j4) {
                                                    if (!(!z5 ? we3Var2.l : false)) {
                                                        int b8 = we3Var2.b(vq8Var2);
                                                        ve3 ve3Var = (ve3) we3Var2.o.get(vq8Var2);
                                                        ve3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long H2 = spc.H(o, f);
                                        if (!z29) {
                                        }
                                        if (j23 != j3) {
                                        }
                                        if (j4 > 0) {
                                            if (!(!z5 ? we3Var2.l : false)) {
                                            }
                                        }
                                        z6 = true;
                                    }
                                }
                                j3 = j2;
                                z6 = true;
                            } else {
                                j3 = j2;
                            }
                            z6 = false;
                        }
                        if (z6) {
                            o0(3);
                            this.r0 = null;
                            if (s0()) {
                                D0(false, false);
                                xe3 xe3Var2 = this.y;
                                z4 = true;
                                xe3Var2.b = true;
                                ((gh2) xe3Var2.c).c();
                                u0();
                                if (this.Y.e == 2) {
                                    int i20 = 0;
                                    while (true) {
                                        ol9[] ol9VarArr7 = this.a;
                                        if (i20 >= ol9VarArr7.length) {
                                            break;
                                        }
                                        if (ol9VarArr7[i20].i(i17Var17)) {
                                            F(i20);
                                        }
                                        i20++;
                                    }
                                    aq8 aq8Var5 = this.Y;
                                    if (!aq8Var5.g && aq8Var5.r < 500000 && y(this.H.l) && s0()) {
                                        long j24 = this.s0;
                                        itb itbVar = this.F;
                                        if (j24 == -9223372036854775807L) {
                                            itbVar.getClass();
                                            this.s0 = SystemClock.elapsedRealtime();
                                        } else {
                                            itbVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.s0 >= 4000) {
                                                throw new eqb(0, 4000);
                                            }
                                        }
                                        boolean z30 = (s0() || this.Y.e != 3) ? false : z4;
                                        z7 = (!this.k0 && this.j0 && z30) ? z4 : false;
                                        aq8Var2 = this.Y;
                                        if (aq8Var2.p != z7) {
                                            aq8Var2 = aq8Var2.i(z7);
                                            this.Y = aq8Var2;
                                        }
                                        this.j0 = false;
                                        if (!z7 && (i2 = aq8Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.l0 != 0))) {
                                            U(j18);
                                        }
                                        Trace.endSection();
                                    }
                                }
                                this.s0 = -9223372036854775807L;
                                if (s0()) {
                                }
                                if (!this.k0) {
                                }
                                aq8Var2 = this.Y;
                                if (aq8Var2.p != z7) {
                                }
                                this.j0 = false;
                                if (!z7) {
                                    U(j18);
                                }
                                Trace.endSection();
                            }
                        }
                    } else {
                        j3 = j2;
                    }
                    z4 = true;
                    if (this.Y.e == 3 && (this.l0 != 0 ? !z : !B())) {
                        D0(s0(), false);
                        o0(2);
                        if (this.d0) {
                            for (i17 i17Var20 = this.H.i; i17Var20 != null; i17Var20 = i17Var20.m) {
                                for (aa4 aa4Var : (aa4[]) i17Var20.o.d) {
                                    if (aa4Var != null) {
                                        aa4Var.t();
                                    }
                                }
                            }
                            te3 te3Var = this.J;
                            long j25 = te3Var.h;
                            if (j25 != j3) {
                                long j26 = j25 + te3Var.b;
                                te3Var.h = j26;
                                long j27 = te3Var.g;
                                if (j27 != j3 && j26 > j27) {
                                    te3Var.h = j27;
                                }
                                te3Var.l = j3;
                            }
                        }
                        w0();
                    }
                    if (this.Y.e == 2) {
                    }
                    this.s0 = -9223372036854775807L;
                    if (s0()) {
                    }
                    if (!this.k0) {
                    }
                    aq8Var2 = this.Y;
                    if (aq8Var2.p != z7) {
                    }
                    this.j0 = false;
                    if (!z7) {
                    }
                    Trace.endSection();
                }
                o0(4);
                w0();
                z4 = true;
                if (this.Y.e == 2) {
                }
                this.s0 = -9223372036854775807L;
                if (s0()) {
                }
                if (!this.k0) {
                }
                aq8Var2 = this.Y;
                if (aq8Var2.p != z7) {
                }
                this.j0 = false;
                if (!z7) {
                }
                Trace.endSection();
            }
        } else {
            j2 = -9223372036854775807L;
        }
        z3 = false;
        if (z3) {
            this.c0 = false;
            int i192 = this.Y.n;
            this.Z.a(0);
            A0(this.Q.c(this.Y.e, false), i192, i, false);
        }
        if (z3) {
        }
        aq8Var = this.Y;
        if (aq8Var.e != 2) {
        }
        z4 = true;
        if (this.Y.e == 3) {
            D0(s0(), false);
            o0(2);
            if (this.d0) {
            }
            w0();
        }
        if (this.Y.e == 2) {
        }
        this.s0 = -9223372036854775807L;
        if (s0()) {
        }
        if (!this.k0) {
        }
        aq8Var2 = this.Y;
        if (aq8Var2.p != z7) {
        }
        this.j0 = false;
        if (!z7) {
        }
        Trace.endSection();
    }

    public final void i0(c94 c94Var) {
        this.t0 = c94Var;
        y4c y4cVar = this.Y.a;
        k17 k17Var = this.H;
        k17Var.getClass();
        c94Var.getClass();
        if (k17Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < k17Var.q.size(); i++) {
            ((i17) k17Var.q.get(i)).i();
        }
        k17Var.q = arrayList;
        k17Var.m = null;
        k17Var.p();
    }

    public final void j(i17 i17Var, int i, boolean z, long j) {
        ol9 ol9Var = this.a[i];
        boolean j2 = ol9Var.j();
        ei0 ei0Var = ol9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = i17Var == this.H.i;
        bs6 bs6Var = i17Var.o;
        nl9 nl9Var = ((nl9[]) bs6Var.c)[i];
        aa4 aa4Var = ((aa4[]) bs6Var.d)[i];
        boolean z3 = s0() && this.Y.e == 3;
        boolean z4 = !z && z3;
        this.l0++;
        t3a t3aVar = i17Var.c[i];
        long j3 = i17Var.p;
        f77 f77Var = i17Var.g.a;
        ei0 ei0Var2 = ol9Var.c;
        int length = aa4Var != null ? aa4Var.length() : 0;
        is4[] is4VarArr = new is4[length];
        for (int i2 = 0; i2 < length; i2++) {
            aa4Var.getClass();
            is4VarArr[i2] = aa4Var.i(i2);
        }
        byte b = ol9Var.d;
        xe3 xe3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            ol9Var.e = true;
            vaf.p(ei0Var.n == 0);
            ei0Var.d = nl9Var;
            ei0Var.H = f77Var;
            ei0Var.n = (byte) 1;
            ei0Var.r(z4, z2);
            ei0Var.C(is4VarArr, t3aVar, j, j3, f77Var);
            ei0Var.D(j, z4, true);
            xe3Var.i(ei0Var);
        } else {
            ol9Var.f = true;
            ei0Var2.getClass();
            vaf.p(ei0Var2.n == 0);
            ei0Var2.d = nl9Var;
            ei0Var2.H = f77Var;
            ei0Var2.n = (byte) 1;
            ei0Var2.r(z4, z2);
            ei0Var2.C(is4VarArr, t3aVar, j, j3, f77Var);
            ei0Var2.D(j, z4, true);
            xe3Var.i(ei0Var2);
        }
        s94 s94Var = new s94(this);
        ei0 d = ol9Var.d(i17Var);
        d.getClass();
        d.d(11, s94Var);
        if (z3 && z2) {
            ol9Var.p();
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        y4c y4cVar = this.Y.a;
        k17 k17Var = this.H;
        k17Var.g = i;
        int w = k17Var.w(y4cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final void k(long j, boolean[] zArr) {
        ol9[] ol9VarArr;
        y94 y94Var;
        long j2;
        vaf.p(!z());
        i17 d = this.H.d();
        bs6 bs6Var = d.o;
        int i = 0;
        while (true) {
            ol9VarArr = this.a;
            if (i >= ol9VarArr.length) {
                break;
            }
            if (!bs6Var.r(i)) {
                ol9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < ol9VarArr.length) {
            if (!bs6Var.r(i2) || ol9VarArr[i2].i(d)) {
                y94Var = this;
                j2 = j;
            } else {
                y94Var = this;
                j2 = j;
                y94Var.j(d, i2, zArr[i2], j2);
            }
            i2++;
            this = y94Var;
            j = j2;
        }
    }

    public final void k0(boolean z) {
        if (!z) {
            x94 x94Var = this.W;
            ktb ktbVar = this.h;
            if (x94Var != null && this.V && !ktbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new d33((Object) this, i, (byte) 8));
            }
            this.X = 0;
            this.V = false;
            ktbVar.g(37);
            x94 x94Var2 = this.W;
            if (x94Var2 != null) {
                W(x94Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        d();
    }

    public final long l(y4c y4cVar, Object obj, long j) {
        v4c v4cVar = this.w;
        int i = y4cVar.g(obj, v4cVar).c;
        x4c x4cVar = this.s;
        y4cVar.n(i, x4cVar);
        if (x4cVar.e != -9223372036854775807L && x4cVar.a() && x4cVar.h) {
            return spc.T(spc.E(x4cVar.f) - x4cVar.e) - (j + v4cVar.e);
        }
        return -9223372036854775807L;
    }

    public final void l0(z5a z5aVar) {
        this.T = z5aVar;
        d();
    }

    public final Pair m(y4c y4cVar) {
        long j = 0;
        if (y4cVar.p()) {
            return Pair.create(aq8.u, 0L);
        }
        int a = y4cVar.a(this.h0);
        Pair i = y4cVar.i(this.s, this.w, a, -9223372036854775807L);
        f77 u = this.H.u(this.Y, y4cVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            v4c v4cVar = this.w;
            y4cVar.g(obj, v4cVar);
            if (u.c == v4cVar.e(u.b)) {
                ha haVar = ha.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void m0(boolean z) {
        this.h0 = z;
        y4c y4cVar = this.Y.a;
        k17 k17Var = this.H;
        k17Var.h = z;
        int w = k17Var.w(y4cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final long n(i17 i17Var, int i) {
        if (i17Var == null) {
            return 0L;
        }
        if (i17Var.e) {
            ol9[] ol9VarArr = this.a;
            if (ol9VarArr[i].i(i17Var)) {
                ei0 d = ol9VarArr[i].d(i17Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return i17Var.p;
    }

    public final void n0(tva tvaVar) {
        this.Z.a(1);
        s77 s77Var = this.I;
        int size = s77Var.c.size();
        if (tvaVar.c() != size) {
            tvaVar = tvaVar.a().b(0, size);
        }
        s77Var.k = tvaVar;
        u(s77Var.b(), false);
    }

    public final long o(long j) {
        i17 i17Var = this.H.l;
        if (i17Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - i17Var.p));
    }

    public final void o0(int i) {
        aq8 aq8Var = this.Y;
        if (aq8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && aq8Var.p) {
                aq8Var = aq8Var.i(false);
                this.Y = aq8Var;
            }
            this.Y = aq8Var.h(i);
        }
    }

    public final void p(int i) {
        aq8 aq8Var = this.Y;
        A0(i, aq8Var.n, aq8Var.m, aq8Var.l);
    }

    public final void p0(ksc kscVar) {
        for (ol9 ol9Var : this.a) {
            ei0 ei0Var = ol9Var.a;
            byte b = ei0Var.b;
            if (b == 2 || b == 4) {
                ei0Var.d(7, kscVar);
                ei0 ei0Var2 = ol9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(7, kscVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.w0);
    }

    public final void q0(Object obj, cu2 cu2Var) {
        for (ol9 ol9Var : this.a) {
            ei0 ei0Var = ol9Var.a;
            if (ei0Var.b == 2) {
                byte b = ol9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    ei0 ei0Var2 = ol9Var.c;
                    ei0Var2.getClass();
                    ei0Var2.d(1, obj);
                } else {
                    ei0Var.d(1, obj);
                }
            }
        }
        int i = this.Y.e;
        if (i == 3 || i == 2) {
            this.h.h(2);
        }
        if (cu2Var != null) {
            cu2Var.e();
        }
    }

    public final void r(h17 h17Var) {
        k17 k17Var = this.H;
        i17 i17Var = k17Var.l;
        if (i17Var != null && i17Var.a == h17Var) {
            k17Var.r(this.n0);
            C();
            return;
        }
        i17 i17Var2 = k17Var.m;
        if (i17Var2 == null || i17Var2.a != h17Var) {
            return;
        }
        D();
    }

    public final void r0(float f) {
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (ol9 ol9Var : this.a) {
            ei0 ei0Var = ol9Var.a;
            if (ei0Var.b == 1) {
                ei0Var.d(2, Float.valueOf(f2));
                ei0 ei0Var2 = ol9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        a94 a94Var = new a94(0, iOException, i);
        i17 i17Var = this.H.i;
        if (i17Var != null) {
            a94Var = a94Var.a(i17Var.g.a);
        }
        rtd.d("ExoPlayerImplInternal", "Playback error", a94Var);
        v0(false, false);
        this.Y = this.Y.f(a94Var);
    }

    public final boolean s0() {
        aq8 aq8Var = this.Y;
        return aq8Var.l && aq8Var.n == 0;
    }

    public final void t(boolean z) {
        i17 i17Var = this.H.l;
        f77 f77Var = i17Var == null ? this.Y.b : i17Var.g.a;
        boolean equals = this.Y.k.equals(f77Var);
        if (!equals) {
            this.Y = this.Y.c(f77Var);
        }
        aq8 aq8Var = this.Y;
        aq8Var.q = i17Var == null ? aq8Var.s : i17Var.d();
        aq8 aq8Var2 = this.Y;
        aq8Var2.r = o(aq8Var2.q);
        if ((!equals || z) && i17Var != null && i17Var.e) {
            y0(i17Var.g.a, i17Var.o);
        }
    }

    public final boolean t0(y4c y4cVar, f77 f77Var) {
        if (f77Var.c() || y4cVar.p()) {
            return false;
        }
        int i = y4cVar.g(f77Var.a, this.w).c;
        x4c x4cVar = this.s;
        y4cVar.n(i, x4cVar);
        return x4cVar.a() && x4cVar.h && x4cVar.e != -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:202:0x0303, code lost:
    
        if (r6 != 2) goto L149;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x04cb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0482  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u(y4c y4cVar, boolean z) {
        k17 k17Var;
        boolean z2;
        f77 f77Var;
        long j;
        y4c y4cVar2;
        x4c x4cVar;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        aq8 aq8Var;
        v4c v4cVar;
        boolean z7;
        k17 k17Var2;
        long j4;
        y4c y4cVar3;
        long j5;
        long j6;
        int i4;
        y4c y4cVar4;
        w94 w94Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        y4c y4cVar5;
        f77 f77Var2;
        ol9[] ol9VarArr;
        k17 k17Var3;
        boolean z12;
        long j7;
        long j8;
        aq8 aq8Var2 = this.Y;
        x94 x94Var = this.m0;
        k17 k17Var4 = this.H;
        int i6 = this.g0;
        boolean z13 = this.h0;
        x4c x4cVar2 = this.s;
        v4c v4cVar2 = this.w;
        boolean z14 = this.R;
        if (y4cVar.p()) {
            f77 f77Var3 = aq8.u;
            boolean z15 = (f77Var3.equals(aq8Var2.b) && aq8Var2.s == 0) ? false : true;
            y4cVar3 = y4cVar;
            w94Var = new w94(f77Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !aq8Var2.a.p() && !aq8Var2.a.g(aq8Var2.b.a, v4cVar2).f, 4);
        } else {
            f77 f77Var4 = aq8Var2.b;
            Object obj = f77Var4.a;
            y4c y4cVar6 = aq8Var2.a;
            if (y4cVar6.p() || y4cVar6.g(f77Var4.a, v4cVar2).f) {
                k17Var = k17Var4;
                z2 = true;
            } else {
                k17Var = k17Var4;
                z2 = false;
            }
            long j9 = (aq8Var2.b.c() || z2) ? aq8Var2.c : aq8Var2.s;
            if (x94Var != null) {
                f77Var = f77Var4;
                j = 1;
                y4cVar2 = y4cVar;
                Pair S = S(y4cVar2, x94Var, true, i6, z13, x4cVar2, v4cVar2);
                if (S == null) {
                    i = y4cVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = x94Var.c;
                    Object obj2 = S.first;
                    if (j10 == -9223372036854775807L) {
                        i = y4cVar2.g(obj2, v4cVar2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) S.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = aq8Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                x4cVar = x4cVar2;
                j2 = j11;
            } else {
                f77Var = f77Var4;
                j = 1;
                y4cVar2 = y4cVar;
                if (aq8Var2.a.p()) {
                    i = y4cVar2.a(z13);
                    x4cVar = x4cVar2;
                } else if (y4cVar2.b(obj) == -1) {
                    int T = T(x4cVar2, v4cVar2, i6, z13, obj, aq8Var2.a, y4cVar2);
                    x4cVar = x4cVar2;
                    y4cVar2 = y4cVar2;
                    v4cVar2 = v4cVar2;
                    if (T == -1) {
                        i3 = y4cVar2.a(z13);
                        z6 = true;
                    } else {
                        i3 = T;
                        z6 = false;
                    }
                    z4 = z6;
                    obj = obj;
                    i = i3;
                    j2 = j9;
                    i2 = -1;
                    z3 = false;
                    z5 = false;
                } else {
                    x4cVar = x4cVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = y4cVar2.g(obj, v4cVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        aq8Var2.a.g(f77Var.a, v4cVar2);
                        if (aq8Var2.a.m(v4cVar2.c, x4cVar, 0L).m == aq8Var2.a.b(f77Var.a)) {
                            Pair i8 = y4cVar2.i(x4cVar, v4cVar2, y4cVar2.g(obj, v4cVar2).c, j9 + v4cVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (y4cVar2.g(obj, v4cVar2).d != -9223372036854775807L) {
                            j3 = spc.j(j9, 0L, v4cVar2.d - 1);
                            obj = obj;
                        } else {
                            obj = obj;
                            j3 = j9;
                        }
                        j2 = j3;
                        i = -1;
                        i2 = -1;
                        z3 = false;
                        z4 = false;
                        z5 = true;
                    } else {
                        obj = obj;
                        j2 = j9;
                        i = -1;
                        i2 = -1;
                        z3 = false;
                        z4 = false;
                        z5 = false;
                    }
                }
                j2 = j9;
                i2 = -1;
                z3 = false;
                z4 = false;
                z5 = false;
            }
            if (i != i2) {
                Pair i9 = y4cVar2.i(x4cVar, v4cVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                aq8Var = aq8Var2;
                v4cVar = v4cVar2;
                z7 = z14;
                k17Var2 = k17Var;
                j4 = -9223372036854775807L;
            } else {
                aq8Var = aq8Var2;
                v4cVar = v4cVar2;
                z7 = z14;
                k17Var2 = k17Var;
                j4 = j2;
            }
            Object obj3 = obj;
            f77 u = k17Var2.u(aq8Var, y4cVar, obj3, j2, z7, z2);
            aq8 aq8Var3 = aq8Var;
            y4cVar3 = y4cVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = f77Var.e) != i2 && i10 >= i5);
            boolean equals = f77Var.a.equals(obj3);
            boolean z17 = equals && !f77Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = f77Var.a;
                int i11 = f77Var.b;
                if (obj4.equals(u.a)) {
                    y4cVar3.g(u.a, v4cVar);
                    if (f77Var.c()) {
                        v4cVar.g(i11);
                    }
                    if (u.c()) {
                        v4cVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = f77Var;
            }
            if (!u.c()) {
                if (equals && f77Var.c()) {
                    y4cVar3.g(obj3, v4cVar).getClass();
                    fa a = ha.c.a(f77Var.b);
                    a.getClass();
                    long j12 = aq8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = f77Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = y4cVar3.g(obj3, v4cVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(f77Var)) {
                j6 = j4;
                j5 = aq8Var3.s;
            } else {
                y4cVar3.g(u.a, v4cVar);
                if (u.c == v4cVar.e(u.b)) {
                    ha haVar = ha.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(aq8Var3.b) && j5 == aq8Var3.s) ? false : true;
            int i14 = y4cVar3.b(aq8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = aq8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            y4c y4cVar7 = obj6;
            if (equals2) {
                y4cVar7 = obj6;
                if (u.b != -1) {
                    y4cVar3.g(u.a, v4cVar).getClass();
                    fa a2 = ha.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        y4cVar7 = i15;
                    }
                    i4 = 0;
                    y4cVar4 = i15;
                    w94Var = new w94(u, j5, j6, z3, z4, z5, z18, (z18 || !z || aq8Var3.a.p() || aq8Var3.a.g(aq8Var3.b.a, v4cVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            y4cVar4 = y4cVar7;
            w94Var = new w94(u, j5, j6, z3, z4, z5, z18, (z18 || !z || aq8Var3.a.p() || aq8Var3.a.g(aq8Var3.b.a, v4cVar).f) ? false : true, i4);
        }
        f77 f77Var5 = w94Var.a;
        long j14 = w94Var.b;
        try {
            if (w94Var.e) {
                if (this.Y.e != 1) {
                    o0(4);
                }
                O(false, false, false, true);
            }
            ol9[] ol9VarArr2 = this.a;
            int length = ol9VarArr2.length;
            int i17 = 0;
            y4c y4cVar8 = y4cVar4;
            while (i17 < length) {
                ol9 ol9Var = ol9VarArr2[i17];
                ei0 ei0Var = ol9Var.a;
                boolean equals3 = ei0Var.G.equals(y4cVar3);
                if (equals3 == 0) {
                    ei0Var.G = y4cVar3;
                    ei0Var.J();
                    ei0Var.z();
                }
                ei0 ei0Var2 = ol9Var.c;
                if (ei0Var2 != null && !ei0Var2.G.equals(y4cVar3)) {
                    ei0Var2.G = y4cVar3;
                    ei0Var2.J();
                    ei0Var2.z();
                }
                i17++;
                y4cVar8 = equals3;
            }
            try {
                if (w94Var.g) {
                    y4c y4cVar9 = y4cVar3;
                    if (!y4cVar9.p()) {
                        try {
                            for (i17 i17Var = this.H.i; i17Var != null; i17Var = i17Var.m) {
                                if (i17Var.g.a.equals(f77Var5)) {
                                    i17Var.g = this.H.l(y4cVar9, i17Var.g);
                                }
                            }
                            f77Var2 = f77Var5;
                            try {
                                j14 = X(f77Var2, j14, z(), w94Var.d);
                                aq8 aq8Var4 = this.Y;
                                f77 f77Var6 = f77Var2;
                                C0(y4cVar, f77Var6, aq8Var4.a, aq8Var4.b, !w94Var.f ? j14 : -9223372036854775807L, false);
                                if (!w94Var.g || w94Var.c != this.Y.c) {
                                    long j15 = w94Var.c;
                                    z12 = w94Var.h;
                                    if (z12) {
                                        j7 = this.Y.d;
                                        j8 = j14;
                                    } else {
                                        j8 = j14;
                                        j7 = j8;
                                    }
                                    this.Y = x(f77Var6, j8, j15, j7, z12, w94Var.i);
                                }
                                P();
                                R(y4cVar, this.Y.a);
                                this.Y = this.Y.j(y4cVar);
                                if (!y4cVar.p()) {
                                    this.m0 = null;
                                }
                                t(false);
                                this.h.h(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                y4cVar5 = y4cVar9;
                                aq8 aq8Var5 = this.Y;
                                y4c y4cVar10 = aq8Var5.a;
                                f77 f77Var7 = aq8Var5.b;
                                f77 f77Var8 = f77Var2;
                                C0(y4cVar5, f77Var8, y4cVar10, f77Var7, !w94Var.f ? j14 : -9223372036854775807L, false);
                                if (!w94Var.g) {
                                }
                                long j16 = w94Var.c;
                                boolean z19 = w94Var.h;
                                this.Y = x(f77Var8, j14, j16, !z19 ? j14 : this.Y.d, z19, w94Var.i);
                                P();
                                R(y4cVar5, this.Y.a);
                                this.Y = this.Y.j(y4cVar5);
                                if (!y4cVar5.p()) {
                                }
                                t(false);
                                this.h.h(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            f77Var2 = f77Var5;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i18 = 0;
                        while (true) {
                            ol9VarArr = this.a;
                            if (i18 >= ol9VarArr.length) {
                                break;
                            }
                            jArr[i18] = n(this.H.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[ol9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            k17Var3 = this.H;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = n(k17Var3.k[i19], i19);
                            i19++;
                        }
                        int x = k17Var3.x(y4cVar3, this.n0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            V(false);
                        } else if ((x & 2) != 0) {
                            g();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        y4cVar8 = y4cVar3;
                        y4cVar5 = y4cVar8;
                        f77Var2 = f77Var5;
                        aq8 aq8Var52 = this.Y;
                        y4c y4cVar102 = aq8Var52.a;
                        f77 f77Var72 = aq8Var52.b;
                        f77 f77Var82 = f77Var2;
                        C0(y4cVar5, f77Var82, y4cVar102, f77Var72, !w94Var.f ? j14 : -9223372036854775807L, false);
                        if (!w94Var.g || w94Var.c != this.Y.c) {
                            long j162 = w94Var.c;
                            boolean z192 = w94Var.h;
                            this.Y = x(f77Var82, j14, j162, !z192 ? j14 : this.Y.d, z192, w94Var.i);
                        }
                        P();
                        R(y4cVar5, this.Y.a);
                        this.Y = this.Y.j(y4cVar5);
                        if (!y4cVar5.p()) {
                            this.m0 = null;
                        }
                        t(false);
                        this.h.h(2);
                        throw th;
                    }
                }
                f77Var2 = f77Var5;
                aq8 aq8Var42 = this.Y;
                f77 f77Var62 = f77Var2;
                C0(y4cVar, f77Var62, aq8Var42.a, aq8Var42.b, !w94Var.f ? j14 : -9223372036854775807L, false);
                if (!w94Var.g) {
                }
                long j152 = w94Var.c;
                z12 = w94Var.h;
                if (z12) {
                }
                this.Y = x(f77Var62, j8, j152, j7, z12, w94Var.i);
                P();
                R(y4cVar, this.Y.a);
                this.Y = this.Y.j(y4cVar);
                if (!y4cVar.p()) {
                }
                t(false);
                this.h.h(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            y4cVar5 = y4cVar3;
        }
    }

    public final void u0() {
        i17 i17Var = this.H.i;
        if (i17Var == null) {
            return;
        }
        bs6 bs6Var = i17Var.o;
        int i = 0;
        while (true) {
            ol9[] ol9VarArr = this.a;
            if (i >= ol9VarArr.length) {
                return;
            }
            if (bs6Var.r(i)) {
                ol9VarArr[i].p();
            }
            i++;
        }
    }

    public final void v(h17 h17Var) {
        i17 i17Var;
        y94 y94Var;
        k17 k17Var = this.H;
        i17 i17Var2 = k17Var.l;
        xe3 xe3Var = this.y;
        if (i17Var2 == null || i17Var2.a != h17Var) {
            int i = 0;
            while (true) {
                if (i >= k17Var.q.size()) {
                    i17Var = null;
                    break;
                }
                i17Var = (i17) k17Var.q.get(i);
                if (i17Var.a == h17Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (i17Var != null) {
                vaf.p(!i17Var.e);
                float f = xe3Var.f().a;
                aq8 aq8Var = this.Y;
                i17Var.f(f, aq8Var.a, aq8Var.l);
                i17 i17Var3 = k17Var.m;
                if (i17Var3 == null || i17Var3.a != h17Var) {
                    return;
                }
                D();
                return;
            }
            return;
        }
        i17Var2.getClass();
        if (!i17Var2.e) {
            float f2 = xe3Var.f().a;
            aq8 aq8Var2 = this.Y;
            i17Var2.f(f2, aq8Var2.a, aq8Var2.l);
        }
        y0(i17Var2.g.a, i17Var2.o);
        if (i17Var2 == k17Var.i) {
            Q(i17Var2.g.b, true);
            vaf.p(!z());
            k(k17Var.d().e(), new boolean[this.a.length]);
            a0(i17Var2);
            aq8 aq8Var3 = this.Y;
            f77 f77Var = aq8Var3.b;
            long j = i17Var2.g.b;
            y94Var = this;
            y94Var.Y = x(f77Var, j, aq8Var3.c, j, false, 5);
        } else {
            y94Var = this;
        }
        y94Var.C();
    }

    public final void v0(boolean z, boolean z2) {
        O(z || !this.i0, false, true, false);
        this.Z.a(z2 ? 1 : 0);
        we3 we3Var = this.f;
        ConcurrentHashMap concurrentHashMap = we3Var.o;
        vq8 vq8Var = this.L;
        ve3 ve3Var = (ve3) concurrentHashMap.get(vq8Var);
        if (ve3Var != null) {
            int i = ve3Var.a - 1;
            ve3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(vq8Var);
                we3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(bq8 bq8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(bq8Var);
        }
        float f2 = bq8Var.a;
        i17 i17Var = this.H.i;
        while (true) {
            i = 0;
            if (i17Var == null) {
                break;
            }
            aa4[] aa4VarArr = (aa4[]) i17Var.o.d;
            int length = aa4VarArr.length;
            while (i < length) {
                aa4 aa4Var = aa4VarArr[i];
                if (aa4Var != null) {
                    aa4Var.q(f2);
                }
                i++;
            }
            i17Var = i17Var.m;
        }
        ol9[] ol9VarArr = this.a;
        int length2 = ol9VarArr.length;
        while (i < length2) {
            ol9 ol9Var = ol9VarArr[i];
            float f3 = bq8Var.a;
            ol9Var.a.E(f, f3);
            ei0 ei0Var = ol9Var.c;
            if (ei0Var != null) {
                ei0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        xe3 xe3Var = this.y;
        xe3Var.b = false;
        gh2 gh2Var = (gh2) xe3Var.c;
        if (gh2Var.c) {
            gh2Var.a(gh2Var.g());
            gh2Var.c = false;
        }
        for (ol9 ol9Var : this.a) {
            ei0 ei0Var = ol9Var.c;
            ei0 ei0Var2 = ol9Var.a;
            if (ol9.k(ei0Var2)) {
                ol9.b(ei0Var2);
            }
            if (ei0Var != null && ei0Var.n != 0) {
                ol9.b(ei0Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final aq8 x(f77 f77Var, long j, long j2, long j3, boolean z, int i) {
        gk9 gk9Var;
        i17 i17Var;
        boolean z2;
        this.q0 = (!this.q0 && j == this.Y.s && f77Var.equals(this.Y.b)) ? false : true;
        P();
        aq8 aq8Var = this.Y;
        tec tecVar = aq8Var.h;
        bs6 bs6Var = aq8Var.i;
        List list = aq8Var.j;
        if (this.I.l) {
            i17 i17Var2 = this.H.i;
            if (i17Var2 == null) {
                tecVar = tec.d;
                bs6Var = this.e;
            } else {
                tecVar = i17Var2.n;
                bs6Var = i17Var2.o;
            }
            aa4[] aa4VarArr = (aa4[]) bs6Var.d;
            iv5 iv5Var = new iv5(4);
            boolean z3 = false;
            for (aa4 aa4Var : aa4VarArr) {
                if (aa4Var != null) {
                    pn7 pn7Var = aa4Var.i(0).m;
                    if (pn7Var == null) {
                        iv5Var.c(new pn7(new nn7[0]));
                    } else {
                        iv5Var.c(pn7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                gk9Var = iv5Var.f();
            } else {
                jv5 jv5Var = lv5.b;
                gk9Var = gk9.e;
            }
            list = gk9Var;
            if (i17Var2 != null) {
                j17 j17Var = i17Var2.g;
                if (j17Var.d != j2) {
                    i17Var2.g = j17Var.a(j2);
                }
            }
            ol9[] ol9VarArr = this.a;
            if (!z() && (i17Var = this.H.i) != null) {
                bs6 bs6Var2 = i17Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= ol9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (bs6Var2.r(i2)) {
                        if (ol9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((nl9[]) bs6Var2.c)[i2].a != 0) {
                            z4 = true;
                        }
                    }
                    i2++;
                }
                boolean z5 = z4 && z2;
                if (z5 != this.k0) {
                    this.k0 = z5;
                    if (!z5 && this.Y.p) {
                        this.h.h(2);
                    }
                }
            }
        } else if (!f77Var.equals(aq8Var.b)) {
            tecVar = tec.d;
            bs6Var = this.e;
            jv5 jv5Var2 = lv5.b;
            list = gk9.e;
        }
        bs6 bs6Var3 = bs6Var;
        List list2 = list;
        tec tecVar2 = tecVar;
        if (z) {
            v94 v94Var = this.Z;
            if (!v94Var.d || v94Var.e == 5) {
                v94Var.a = true;
                v94Var.d = true;
                v94Var.e = i;
            } else {
                vaf.f(i == 5);
            }
        }
        aq8 aq8Var2 = this.Y;
        return aq8Var2.d(f77Var, j, j2, j3, o(aq8Var2.q), tecVar2, bs6Var3, list2);
    }

    public final void x0() {
        i17 i17Var = this.H.l;
        boolean z = this.f0 || (i17Var != null && i17Var.a.g());
        aq8 aq8Var = this.Y;
        if (z != aq8Var.g) {
            this.Y = aq8Var.b(z);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(f77 f77Var, bs6 bs6Var) {
        boolean z;
        int length;
        int i;
        i17 i17Var = this.H.l;
        i17Var.getClass();
        o(i17Var.d());
        if (t0(this.Y.a, i17Var.g.a)) {
            long j = this.J.h;
        }
        y4c y4cVar = this.Y.a;
        float f = this.y.f().a;
        boolean z2 = this.Y.l;
        aa4[] aa4VarArr = (aa4[]) bs6Var.d;
        we3 we3Var = this.f;
        we3Var.getClass();
        pv5 pv5Var = we3Var.n;
        vq8 vq8Var = this.L;
        Integer num = (Integer) pv5Var.get(vq8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        ve3 ve3Var = (ve3) we3Var.o.get(vq8Var);
        ve3Var.getClass();
        if (intValue == -1) {
            k07 k07Var = y4cVar.m(y4cVar.g(f77Var.a, we3Var.b).c, we3Var.a, 0L).b.b;
            if (k07Var != null) {
                String scheme = k07Var.a.getScheme();
                if (TextUtils.isEmpty(scheme) || we3.q.contains(scheme)) {
                    z = true;
                    length = aa4VarArr.length;
                    i = 0;
                    int i2 = 0;
                    while (true) {
                        int i3 = 13107200;
                        if (i >= length) {
                            aa4 aa4Var = aa4VarArr[i];
                            if (aa4Var != null) {
                                switch (aa4Var.c().c) {
                                    case -2:
                                        i3 = 0;
                                        i2 += i3;
                                        break;
                                    case -1:
                                    case 1:
                                        i2 += i3;
                                        break;
                                    case 0:
                                        i3 = 144310272;
                                        i2 += i3;
                                        break;
                                    case 2:
                                        i3 = z ? 19660800 : 131072000;
                                        i2 += i3;
                                        break;
                                    case 3:
                                    case 5:
                                    case 6:
                                        i3 = 131072;
                                        i2 += i3;
                                        break;
                                    case 4:
                                        i3 = 26214400;
                                        i2 += i3;
                                        break;
                                    default:
                                        ze8.h();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = spc.i(i2, 13107200, 210239488);
                        }
                    }
                }
            }
            z = false;
            length = aa4VarArr.length;
            i = 0;
            int i22 = 0;
            while (true) {
                int i32 = 13107200;
                if (i >= length) {
                }
                i++;
            }
        }
        ve3Var.c = intValue;
        we3Var.d();
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            k17 k17Var = this.H;
            if (k17Var.i != k17Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        this.Z.a(1);
        s77 s77Var = this.I;
        s77Var.getClass();
        ArrayList arrayList = s77Var.c;
        vaf.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        vaf.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((r77) arrayList.get(i3)).a.t((p07) list.get(i3 - i));
        }
        u(s77Var.b(), false);
    }
}
