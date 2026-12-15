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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class y94 implements Handler.Callback, yz6, uoc {
    public static final long x0 = gmc.i0(10000);
    public final ArrayList E;
    public final pqb F;
    public final f94 G;
    public final c07 H;
    public final j67 I;
    public final ye3 J;
    public final short K;
    public final zo8 L;
    public final boolean M;
    public final zc3 N;
    public final rqb O;
    public final boolean P;
    public final k10 Q;
    public boolean R;
    public v7a S;
    public z3a T;
    public boolean U;
    public boolean V;
    public x94 W;
    public int X;
    public eo8 Y;
    public v94 Z;
    public final nj9[] a;
    public boolean a0;
    public final ei0[] b;
    public boolean b0;
    public final boolean[] c;
    public boolean c0;
    public final hg3 d;
    public boolean d0;
    public final ccc e;
    public long e0;
    public final af3 f;
    public boolean f0;
    public int g0;
    public final rqb h;
    public boolean h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public int l0;
    public x94 m0;
    public final ovf n;
    public long n0;
    public long o0;
    public int p0;
    public boolean q0;
    public final Looper r;
    public a94 r0;
    public final z1c s;
    public long s0;
    public c94 t0;
    public long u0;
    public boolean v0;
    public final x1c w;
    public float w0;
    public final long x;
    public final bf3 y;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public y94(Context context, ei0[] ei0VarArr, ei0[] ei0VarArr2, hg3 hg3Var, ccc cccVar, af3 af3Var, gd3 gd3Var, int i, boolean z, zc3 zc3Var, v7a v7aVar, ye3 ye3Var, long j, boolean z2, Looper looper, pqb pqbVar, f94 f94Var, zo8 zo8Var, final uoc uocVar, boolean z3) {
        c94 c94Var = c94.a;
        this.u0 = -9223372036854775807L;
        this.G = f94Var;
        this.d = hg3Var;
        this.e = cccVar;
        this.f = af3Var;
        this.g0 = i;
        this.h0 = z;
        this.S = v7aVar;
        this.J = ye3Var;
        this.K = (int) j;
        this.b0 = false;
        this.M = z2;
        this.F = pqbVar;
        this.L = zo8Var;
        this.t0 = c94Var;
        this.N = zc3Var;
        this.w0 = 1.0f;
        this.T = z3a.b;
        this.R = z3;
        this.s0 = -9223372036854775807L;
        this.e0 = -9223372036854775807L;
        this.x = af3Var.m;
        w1c w1cVar = a2c.a;
        eo8 k = eo8.k(cccVar);
        this.Y = k;
        this.Z = new v94(k);
        this.b = new ei0[ei0VarArr.length];
        this.c = new boolean[ei0VarArr.length];
        hg3Var.getClass();
        this.a = new nj9[ei0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < ei0VarArr.length; i2++) {
            ei0 ei0Var = ei0VarArr[i2];
            ei0Var.e = i2;
            ei0Var.f = zo8Var;
            ei0Var.h = pqbVar;
            this.b[i2] = ei0Var;
            ei0 ei0Var2 = this.b[i2];
            synchronized (ei0Var2.a) {
                ei0Var2.J = hg3Var;
            }
            ei0 ei0Var3 = ei0VarArr2[i2];
            if (ei0Var3 != null) {
                ei0Var3.e = i2;
                ei0Var3.f = zo8Var;
                ei0Var3.h = pqbVar;
                z4 = true;
            }
            this.a[i2] = new nj9(ei0VarArr[i2], ei0Var3, i2);
        }
        this.P = z4;
        this.y = new bf3(this, pqbVar);
        this.E = new ArrayList();
        this.s = new z1c();
        this.w = new x1c();
        a7f.p(hg3Var.a == null);
        hg3Var.a = this;
        hg3Var.b = gd3Var;
        hg3Var.g = hg3Var.f;
        this.q0 = true;
        rqb a = pqbVar.a(looper, null);
        this.O = a;
        this.H = new c07(zc3Var, a, new ex3(this, (byte) 15), ei0VarArr.length);
        this.I = new j67(this, zc3Var, a, zo8Var, gd3Var);
        ovf ovfVar = new ovf((byte) 2);
        this.n = ovfVar;
        Looper p = ovfVar.p();
        this.r = p;
        rqb a2 = pqbVar.a(p, this);
        this.h = a2;
        this.Q = new k10(context, p, this);
        a2.c(35, new uoc() { // from class: q94
            @Override // uoc
            public final void b(long j2, long j3, fs4 fs4Var, MediaFormat mediaFormat) {
                uocVar.b(j2, j3, fs4Var, mediaFormat);
                y94.this.b(j2, j3, fs4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new r94(this)).b();
    }

    public static Pair S(a2c a2cVar, x94 x94Var, boolean z, int i, boolean z2, z1c z1cVar, x1c x1cVar) {
        int T;
        a2c a2cVar2 = x94Var.a;
        if (a2cVar.p()) {
            return null;
        }
        a2c a2cVar3 = a2cVar2.p() ? a2cVar : a2cVar2;
        try {
            Pair i2 = a2cVar3.i(z1cVar, x1cVar, x94Var.b, x94Var.c);
            if (!a2cVar.equals(a2cVar3)) {
                if (a2cVar.b(i2.first) == -1) {
                    if (!z || (T = T(z1cVar, x1cVar, i, z2, i2.first, a2cVar3, a2cVar)) == -1) {
                        return null;
                    }
                    return a2cVar.i(z1cVar, x1cVar, T, -9223372036854775807L);
                }
                if (a2cVar3.g(i2.first, x1cVar).f && a2cVar3.m(x1cVar.c, z1cVar, 0L).m == a2cVar3.b(i2.first)) {
                    return a2cVar.i(z1cVar, x1cVar, a2cVar.g(i2.first, x1cVar).c, x94Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(z1c z1cVar, x1c x1cVar, int i, boolean z, Object obj, a2c a2cVar, a2c a2cVar2) {
        z1c z1cVar2 = z1cVar;
        a2c a2cVar3 = a2cVar;
        Object obj2 = a2cVar3.m(a2cVar3.g(obj, x1cVar).c, z1cVar, 0L).a;
        for (int i2 = 0; i2 < a2cVar2.o(); i2++) {
            if (a2cVar2.m(i2, z1cVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = a2cVar3.b(obj);
        int h = a2cVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            a2c a2cVar4 = a2cVar3;
            int d = a2cVar4.d(b, x1cVar, z1cVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = a2cVar2.b(a2cVar4.l(d));
            i4++;
            a2cVar3 = a2cVar4;
            b = d;
            z1cVar2 = z1cVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return a2cVar2.f(i3, x1cVar, false).c;
    }

    public static boolean y(a07 a07Var) {
        if (a07Var != null) {
            try {
                zr6 zr6Var = a07Var.a;
                if (a07Var.e) {
                    for (u1a u1aVar : a07Var.c) {
                        if (u1aVar != null) {
                            u1aVar.b();
                        }
                    }
                } else {
                    zr6Var.k();
                }
                if ((!a07Var.e ? 0L : zr6Var.g()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, w57 w57Var) {
        c07 c07Var = this.H;
        a07 a07Var = c07Var.k[i];
        if (a07Var == null || !a07Var.g.a.equals(w57Var)) {
            return false;
        }
        return this.a[i].h(c07Var.k[i]);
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
        eo8 eo8Var = this.Y;
        if (eo8Var.l == z2 && eo8Var.n == i2 && eo8Var.m == i3) {
            return;
        }
        this.Y = eo8Var.e(i3, i2, z2);
        D0(false, false);
        c07 c07Var = this.H;
        for (a07 a07Var = c07Var.i; a07Var != null; a07Var = a07Var.m) {
            for (aa4 aa4Var : (aa4[]) a07Var.o.d) {
                if (aa4Var != null) {
                    aa4Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            eo8 eo8Var2 = this.Y;
            if (eo8Var2.p) {
                this.Y = eo8Var2.i(false);
            }
            c07Var.r(this.n0);
            return;
        }
        int i4 = this.Y.e;
        rqb rqbVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                rqbVar.h(2);
            }
        } else {
            bf3 bf3Var = this.y;
            bf3Var.b = true;
            ((gh2) bf3Var.c).c();
            u0();
            rqbVar.h(2);
        }
    }

    public final boolean B() {
        a07 a07Var = this.H.i;
        long j = a07Var.g.e;
        if (a07Var.e) {
            return j == -9223372036854775807L || this.Y.s < j || !s0();
        }
        return false;
    }

    public final void B0() {
        long j;
        float f;
        long j2;
        a07 a07Var = this.H.i;
        if (a07Var != null) {
            long p = a07Var.e ? a07Var.a.p() : -9223372036854775807L;
            if (p != -9223372036854775807L) {
                if (!a07Var.g()) {
                    this.H.s(a07Var);
                    g();
                    t(false);
                    C();
                }
                Q(p, true);
                if (p != this.Y.s) {
                    eo8 eo8Var = this.Y;
                    this.Y = x(eo8Var.b, p, eo8Var.c, p, true, 5);
                }
            } else {
                bf3 bf3Var = this.y;
                boolean z = z();
                gh2 gh2Var = (gh2) bf3Var.c;
                ei0 ei0Var = (ei0) bf3Var.e;
                if (ei0Var == null || ei0Var.n() || ((z && ((ei0) bf3Var.e).n != 2) || (!((ei0) bf3Var.e).o() && (z || ((ei0) bf3Var.e).m())))) {
                    bf3Var.a = true;
                    if (bf3Var.b) {
                        gh2Var.c();
                    }
                } else {
                    xs6 xs6Var = (xs6) bf3Var.f;
                    xs6Var.getClass();
                    long f2 = xs6Var.f();
                    if (bf3Var.a) {
                        if (f2 >= gh2Var.f()) {
                            bf3Var.a = false;
                            if (bf3Var.b) {
                                gh2Var.c();
                            }
                        } else if (gh2Var.c) {
                            gh2Var.a(gh2Var.f());
                            gh2Var.c = false;
                        }
                    }
                    gh2Var.a(f2);
                    fo8 e = xs6Var.e();
                    if (!e.equals((fo8) gh2Var.e)) {
                        gh2Var.b(e);
                        ((y94) bf3Var.d).h.c(16, e).b();
                    }
                }
                long f3 = bf3Var.f();
                this.n0 = f3;
                long j3 = f3 - a07Var.p;
                long j4 = this.Y.s;
                if (!this.E.isEmpty() && !this.Y.b.c()) {
                    if (this.q0) {
                        this.q0 = false;
                    }
                    eo8 eo8Var2 = this.Y;
                    eo8Var2.a.b(eo8Var2.b.a);
                    int min = Math.min(this.p0, this.E.size());
                    if (min > 0 && this.E.get(min - 1) != null) {
                        gfc.e();
                        return;
                    } else {
                        if (min < this.E.size() && this.E.get(min) != null) {
                            gfc.e();
                            return;
                        }
                        this.p0 = min;
                    }
                }
                if (this.y.g()) {
                    boolean z2 = !this.Z.d;
                    eo8 eo8Var3 = this.Y;
                    this.Y = x(eo8Var3.b, j3, eo8Var3.c, j3, z2, 6);
                } else {
                    eo8 eo8Var4 = this.Y;
                    eo8Var4.s = j3;
                    eo8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.Y.q = this.H.l.d();
            eo8 eo8Var5 = this.Y;
            eo8Var5.r = o(eo8Var5.q);
            eo8 eo8Var6 = this.Y;
            if (eo8Var6.l && eo8Var6.e == 3 && t0(eo8Var6.a, eo8Var6.b)) {
                eo8 eo8Var7 = this.Y;
                float f4 = 1.0f;
                if (eo8Var7.o.a == 1.0f) {
                    ye3 ye3Var = this.J;
                    long l = l(eo8Var7.a, eo8Var7.b.a, eo8Var7.s);
                    long j5 = this.Y.r;
                    if (ye3Var.c != -9223372036854775807L) {
                        long j6 = l - j5;
                        long j7 = ye3Var.m;
                        if (j7 == -9223372036854775807L) {
                            ye3Var.m = j6;
                            ye3Var.n = 0L;
                        } else {
                            ye3Var.m = Math.max(j6, (long) ((j6 * 9.999871E-4f) + (j7 * 0.999f)));
                            ye3Var.n = (long) ((9.999871E-4f * Math.abs(j6 - r9)) + (ye3Var.n * 0.999f));
                        }
                        if (ye3Var.l != -9223372036854775807L) {
                            j = 1000;
                            if (SystemClock.elapsedRealtime() - ye3Var.l < 1000) {
                                f4 = ye3Var.k;
                            }
                        } else {
                            j = 1000;
                        }
                        ye3Var.l = SystemClock.elapsedRealtime();
                        long j8 = (ye3Var.n * 3) + ye3Var.m;
                        if (ye3Var.h > j8) {
                            float T = gmc.T(j);
                            f = 1.0E-7f;
                            long[] jArr = {j8, ye3Var.e, ye3Var.h - (((long) ((ye3Var.k - 1.0f) * T)) + ((long) ((ye3Var.i - 1.0f) * T)))};
                            j2 = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j9 = jArr[i];
                                if (j9 > j2) {
                                    j2 = j9;
                                }
                            }
                            ye3Var.h = j2;
                        } else {
                            f = 1.0E-7f;
                            j2 = gmc.j(l - ((long) (Math.max(0.0f, ye3Var.k - 1.0f) / 1.0E-7f)), ye3Var.h, j8);
                            ye3Var.h = j2;
                            long j10 = ye3Var.g;
                            if (j10 != -9223372036854775807L && j2 > j10) {
                                ye3Var.h = j10;
                                j2 = j10;
                            }
                        }
                        long j11 = l - j2;
                        if (Math.abs(j11) < ye3Var.a) {
                            ye3Var.k = 1.0f;
                        } else {
                            f4 = gmc.h((f * j11) + 1.0f, ye3Var.j, ye3Var.i);
                            ye3Var.k = f4;
                        }
                    }
                    if (this.y.e().a != f4) {
                        fo8 fo8Var = new fo8(f4, this.Y.o.b);
                        this.h.g(16);
                        this.y.b(fo8Var);
                        w(this.Y.o, this.y.e().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        boolean c;
        if (y(this.H.l)) {
            a07 a07Var = this.H.l;
            long o = o(!a07Var.e ? 0L : a07Var.a.g());
            a07 a07Var2 = this.H.i;
            long j = t0(this.Y.a, a07Var.g.a) ? this.J.h : -9223372036854775807L;
            zo8 zo8Var = this.L;
            a2c a2cVar = this.Y.a;
            w57 w57Var = a07Var.g.a;
            float f = this.y.e().a;
            boolean z = this.Y.l;
            vg6 vg6Var = new vg6(zo8Var, a2cVar, w57Var, o, f, this.d0, j);
            c = this.f.c(vg6Var);
            a07 a07Var3 = this.H.i;
            if (!c && a07Var3.e && o < 500000 && this.x > 0) {
                a07Var3.a.n(this.Y.s);
                c = this.f.c(vg6Var);
            }
        } else {
            c = false;
        }
        this.f0 = c;
        if (c) {
            a07 a07Var4 = this.H.l;
            a07Var4.getClass();
            mh6 mh6Var = new mh6();
            mh6Var.a = this.n0 - a07Var4.p;
            float f2 = this.y.e().a;
            a7f.f(f2 > 0.0f || f2 == -3.4028235E38f);
            mh6Var.b = f2;
            long j2 = this.e0;
            a7f.f(j2 >= 0 || j2 == -9223372036854775807L);
            mh6Var.c = j2;
            nh6 nh6Var = new nh6(mh6Var);
            a7f.p(a07Var4.m == null);
            a07Var4.a.u(nh6Var);
        }
        x0();
    }

    public final void C0(a2c a2cVar, w57 w57Var, a2c a2cVar2, w57 w57Var2, long j, boolean z) {
        boolean t0 = t0(a2cVar, w57Var);
        Object obj = w57Var.a;
        if (!t0) {
            fo8 fo8Var = w57Var.c() ? fo8.d : this.Y.o;
            bf3 bf3Var = this.y;
            if (bf3Var.e().equals(fo8Var)) {
                return;
            }
            this.h.g(16);
            bf3Var.b(fo8Var);
            w(this.Y.o, fo8Var.a, false, false);
            return;
        }
        x1c x1cVar = this.w;
        int i = a2cVar.g(obj, x1cVar).c;
        z1c z1cVar = this.s;
        a2cVar.n(i, z1cVar);
        bz6 bz6Var = z1cVar.i;
        String str = gmc.a;
        ye3 ye3Var = this.J;
        ye3Var.getClass();
        ye3Var.c = gmc.T(bz6Var.a);
        ye3Var.f = gmc.T(bz6Var.b);
        ye3Var.g = gmc.T(bz6Var.c);
        float f = bz6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        ye3Var.j = f;
        float f2 = bz6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        ye3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            ye3Var.c = -9223372036854775807L;
        }
        ye3Var.a();
        if (j != -9223372036854775807L) {
            ye3Var.d = l(a2cVar, obj, j);
            ye3Var.a();
            return;
        }
        if (!Objects.equals(!a2cVar2.p() ? a2cVar2.m(a2cVar2.g(w57Var2.a, x1cVar).c, z1cVar, 0L).a : null, z1cVar.a) || z) {
            ye3Var.d = -9223372036854775807L;
            ye3Var.a();
        }
    }

    public final void D() {
        c07 c07Var = this.H;
        c07Var.p();
        a07 a07Var = c07Var.m;
        if (a07Var != null) {
            zr6 zr6Var = a07Var.a;
            if ((!a07Var.d || a07Var.e) && !zr6Var.d()) {
                a2c a2cVar = this.Y.a;
                if (a07Var.e) {
                    zr6Var.v();
                }
                Iterator it = this.f.o.values().iterator();
                while (it.hasNext()) {
                    if (((ze3) it.next()).b) {
                        return;
                    }
                }
                if (!a07Var.d) {
                    long j = a07Var.g.b;
                    a07Var.d = true;
                    zr6Var.q(this, j);
                    return;
                }
                mh6 mh6Var = new mh6();
                mh6Var.a = this.n0 - a07Var.p;
                float f = this.y.e().a;
                a7f.f(f > 0.0f || f == -3.4028235E38f);
                mh6Var.b = f;
                long j2 = this.e0;
                a7f.f(j2 >= 0 || j2 == -9223372036854775807L);
                mh6Var.c = j2;
                nh6 nh6Var = new nh6(mh6Var);
                a7f.p(a07Var.m == null);
                zr6Var.u(nh6Var);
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
        eo8 eo8Var = this.Y;
        boolean z = v94Var.a | (v94Var.b != eo8Var);
        v94Var.a = z;
        v94Var.b = eo8Var;
        if (z) {
            if (!eo8Var.a.p()) {
                eo8 eo8Var2 = this.Y;
                boolean z2 = eo8Var2.a.b(eo8Var2.b.a) != -1;
                Locale locale = Locale.US;
                eo8 eo8Var3 = this.Y;
                a7f.o(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", eo8Var3.b.a, eo8Var3.a.getClass().getName(), Integer.valueOf(this.Y.a.o()), Integer.valueOf(i)), z2);
            }
            v94 v94Var2 = this.Z;
            o94 o94Var = this.G.b;
            o94Var.j.e(new x24(o94Var, v94Var2, (byte) 7));
            this.Z = new v94(this.Y);
        }
    }

    public final void F(int i) {
        nj9 nj9Var = this.a[i];
        try {
            a07 a07Var = this.H.i;
            a07Var.getClass();
            ei0 d = nj9Var.d(a07Var);
            d.getClass();
            u1a u1aVar = d.r;
            u1aVar.getClass();
            u1aVar.b();
        } catch (IOException | RuntimeException e) {
            byte b = nj9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            ccc cccVar = this.H.i.o;
            zpd.d("ExoPlayerImplInternal", "Disabling track due to error: ".concat(fs4.c(((aa4[]) cccVar.d)[i].n())), e);
            ccc cccVar2 = new ccc((mj9[]) ((mj9[]) cccVar.c).clone(), (aa4[]) ((aa4[]) cccVar.d).clone(), (ecc) cccVar.e, (oy4) cccVar.f);
            ((mj9[]) cccVar2.c)[i] = null;
            ((aa4[]) cccVar2.d)[i] = null;
            h(i);
            a07 a07Var2 = this.H.i;
            a07Var2.a(cccVar2, this.Y.s, false, new boolean[a07Var2.j.length]);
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
        a2c b;
        this.Z.a(1);
        int i = u94Var.a;
        int i2 = u94Var.b;
        int i3 = u94Var.c;
        wta wtaVar = u94Var.d;
        j67 j67Var = this.I;
        ArrayList arrayList = j67Var.c;
        a7f.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        j67Var.k = wtaVar;
        if (i == i2 || i == i3) {
            b = j67Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((i67) arrayList.get(min)).d;
            gmc.S(i, i2, i3, arrayList);
            while (min <= max) {
                i67 i67Var = (i67) arrayList.get(min);
                i67Var.d = i4;
                i4 += i67Var.a.o.e.o();
                min++;
            }
            b = j67Var.b();
        }
        u(b, false);
    }

    public final void J() {
        this.Z.a(1);
        O(false, false, false, true);
        af3 af3Var = this.f;
        ConcurrentHashMap concurrentHashMap = af3Var.o;
        long id = Thread.currentThread().getId();
        long j = af3Var.p;
        a7f.o("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        af3Var.p = id;
        zo8 zo8Var = this.L;
        ze3 ze3Var = (ze3) concurrentHashMap.get(zo8Var);
        if (ze3Var == null) {
            ze3 ze3Var2 = new ze3();
            ze3Var2.a = 1;
            concurrentHashMap.put(zo8Var, ze3Var2);
        } else {
            ze3Var.a++;
        }
        ze3 ze3Var3 = (ze3) concurrentHashMap.get(zo8Var);
        ze3Var3.getClass();
        Integer num = (Integer) af3Var.n.get(zo8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        ze3Var3.c = intValue;
        ze3Var3.b = false;
        o0(this.Y.a.p() ? 4 : 2);
        eo8 eo8Var = this.Y;
        boolean z = eo8Var.l;
        A0(this.Q.c(eo8Var.e, z), eo8Var.n, eo8Var.m, z);
        j67 j67Var = this.I;
        ArrayList arrayList = j67Var.c;
        a7f.p(!j67Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            i67 i67Var = (i67) arrayList.get(i);
            j67Var.e(i67Var);
            j67Var.h.add(i67Var);
        }
        j67Var.l = true;
        this.h.h(2);
    }

    public final void K(eu2 eu2Var) {
        zxa zxaVar;
        try {
            O(true, false, true, false);
            L();
            af3 af3Var = this.f;
            zo8 zo8Var = this.L;
            ConcurrentHashMap concurrentHashMap = af3Var.o;
            ze3 ze3Var = (ze3) concurrentHashMap.get(zo8Var);
            if (ze3Var != null) {
                int i = ze3Var.a - 1;
                ze3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(zo8Var);
                    af3Var.d();
                }
            }
            if (af3Var.o.isEmpty()) {
                af3Var.p = -1L;
            }
            k10 k10Var = this.Q;
            k10Var.c = null;
            k10Var.a();
            k10Var.b(0);
            hg3 hg3Var = this.d;
            if (hg3Var.h != null) {
                a7f.o("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(hg3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (zxaVar = hg3Var.i) != null) {
                zxaVar.e();
                hg3Var.i = null;
            }
            hg3Var.a = null;
            hg3Var.b = null;
            o0(1);
        } finally {
            this.h.f();
            this.n.r();
            eu2Var.e();
        }
    }

    public final void L() {
        for (int i = 0; i < this.a.length; i++) {
            ei0 ei0Var = this.b[i];
            synchronized (ei0Var.a) {
                ei0Var.J = null;
            }
            nj9 nj9Var = this.a[i];
            ei0 ei0Var2 = nj9Var.a;
            a7f.p(ei0Var2.n == 0);
            ei0Var2.t();
            nj9Var.e = false;
            ei0 ei0Var3 = nj9Var.c;
            if (ei0Var3 != null) {
                a7f.p(ei0Var3.n == 0);
                ei0Var3.t();
                nj9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, wta wtaVar) {
        this.Z.a(1);
        j67 j67Var = this.I;
        j67Var.getClass();
        a7f.f(i >= 0 && i <= i2 && i2 <= j67Var.c.size());
        j67Var.k = wtaVar;
        j67Var.f(i, i2);
        u(j67Var.b(), false);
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
        float f = this.y.e().a;
        c07 c07Var = this.H;
        a07 a07Var = c07Var.i;
        a07 f2 = c07Var.f();
        ccc cccVar = null;
        a07 a07Var2 = a07Var;
        boolean z2 = true;
        while (a07Var2 != null && a07Var2.e) {
            eo8 eo8Var = this.Y;
            ccc j = a07Var2.j(f, eo8Var.a, eo8Var.l);
            ccc cccVar2 = a07Var2 == this.H.i ? j : cccVar;
            ccc cccVar3 = a07Var2.o;
            aa4[] aa4VarArr = (aa4[]) j.d;
            boolean z3 = false;
            if (((aa4[]) cccVar3.d).length == aa4VarArr.length) {
                int i3 = 0;
                while (i3 < aa4VarArr.length) {
                    if (j.p(cccVar3, i3)) {
                        i3++;
                        cccVar2 = cccVar2;
                        j = j;
                    }
                }
                ccc cccVar4 = cccVar2;
                if (a07Var2 == f2) {
                    z2 = false;
                }
                a07Var2 = a07Var2.m;
                cccVar = cccVar4;
            }
            c07 c07Var2 = this.H;
            if (z2) {
                a07 a07Var3 = c07Var2.i;
                boolean z4 = (c07Var2.s(a07Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                cccVar2.getClass();
                long a = a07Var3.a(cccVar2, this.Y.s, z4, zArr);
                eo8 eo8Var2 = this.Y;
                if (eo8Var2.e == 4 || a == eo8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                eo8 eo8Var3 = this.Y;
                boolean z5 = z;
                i = 4;
                this.Y = x(eo8Var3.b, a, eo8Var3.c, eo8Var3.d, z3, 5);
                if (z3) {
                    Q(a, true);
                }
                g();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    nj9[] nj9VarArr = this.a;
                    if (i4 >= nj9VarArr.length) {
                        break;
                    }
                    int c = nj9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    nj9 nj9Var = this.a[i4];
                    u1a u1aVar = a07Var3.c[i4];
                    bf3 bf3Var = this.y;
                    long j2 = this.n0;
                    boolean z6 = zArr[i4];
                    ei0 ei0Var = nj9Var.a;
                    if (nj9.k(ei0Var)) {
                        if (u1aVar != ei0Var.r) {
                            nj9Var.a(ei0Var, bf3Var);
                        } else if (z6) {
                            ei0Var.D(j2, z5, true);
                        }
                    }
                    ei0 ei0Var2 = nj9Var.c;
                    if (ei0Var2 != null && nj9.k(ei0Var2)) {
                        if (u1aVar != ei0Var2.r) {
                            nj9Var.a(ei0Var2, bf3Var);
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
                a0(a07Var3);
            } else {
                i = 4;
                c07Var2.s(a07Var2);
                if (a07Var2.e) {
                    long max = Math.max(a07Var2.g.b, this.n0 - a07Var2.p);
                    if (this.P) {
                        int i5 = 0;
                        while (true) {
                            nj9[] nj9VarArr2 = this.a;
                            if (i5 < nj9VarArr2.length) {
                                if (this.H.k[i5] == a07Var2 && nj9VarArr2[i5].h(a07Var2)) {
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
                    a07Var2.a(j, max, false, new boolean[a07Var2.j.length]);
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
        a2c a2cVar;
        a2c a2cVar2;
        w57 w57Var;
        tbc tbcVar;
        ccc cccVar;
        List list;
        this.h.g(2);
        this.V = false;
        if (this.W != null) {
            this.Z.a(1);
            this.W = null;
        }
        this.r0 = null;
        D0(false, true);
        bf3 bf3Var = this.y;
        bf3Var.b = false;
        gh2 gh2Var = (gh2) bf3Var.c;
        if (gh2Var.c) {
            gh2Var.a(gh2Var.f());
            gh2Var.c = false;
        }
        this.n0 = 1000000000000L;
        for (int i = 0; i < this.a.length; i++) {
            try {
                h(i);
            } catch (a94 | RuntimeException e) {
                zpd.d("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.u0 = -9223372036854775807L;
        if (z) {
            for (nj9 nj9Var : this.a) {
                try {
                    nj9Var.n();
                } catch (RuntimeException e2) {
                    zpd.d("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.l0 = 0;
        eo8 eo8Var = this.Y;
        w57 w57Var2 = eo8Var.b;
        long j4 = eo8Var.s;
        if (!this.Y.b.c()) {
            eo8 eo8Var2 = this.Y;
            x1c x1cVar = this.w;
            w57 w57Var3 = eo8Var2.b;
            a2c a2cVar3 = eo8Var2.a;
            if (!a2cVar3.p() && !a2cVar3.g(w57Var3.a, x1cVar).f) {
                j = this.Y.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.m0 = null;
                    Pair m = m(this.Y.a);
                    w57Var2 = (w57) m.first;
                    long longValue = ((Long) m.second).longValue();
                    z5 = w57Var2.equals(this.Y.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.H.b();
                this.f0 = false;
                a2cVar = this.Y.a;
                if (z3 || !(a2cVar instanceof ip8)) {
                    a2cVar2 = a2cVar;
                } else {
                    ip8 ip8Var = (ip8) a2cVar;
                    wta wtaVar = this.I.k;
                    a2c[] a2cVarArr = ip8Var.k;
                    a2c[] a2cVarArr2 = new a2c[a2cVarArr.length];
                    for (int i2 = 0; i2 < a2cVarArr.length; i2++) {
                        a2cVarArr2[i2] = new hp8(a2cVarArr[i2]);
                    }
                    a2cVar2 = new ip8(a2cVarArr2, ip8Var.l, wtaVar);
                    if (w57Var2.b != -1) {
                        a2cVar2.g(w57Var2.a, this.w);
                        int i3 = this.w.c;
                        z1c z1cVar = this.s;
                        a2cVar2.m(i3, z1cVar, 0L);
                        if (z1cVar.a()) {
                            w57Var = new w57(w57Var2.d, w57Var2.a);
                            eo8 eo8Var3 = this.Y;
                            int i4 = eo8Var3.e;
                            a94 a94Var = z4 ? null : eo8Var3.f;
                            if (z5) {
                                tbcVar = tbc.d;
                                cccVar = this.e;
                                uu5 uu5Var = wu5.b;
                                list = fi9.e;
                            } else {
                                tbcVar = eo8Var3.h;
                                cccVar = eo8Var3.i;
                                list = eo8Var3.j;
                            }
                            this.Y = new eo8(a2cVar2, w57Var, j3, j2, i4, a94Var, false, tbcVar, cccVar, list, w57Var, eo8Var3.l, eo8Var3.m, eo8Var3.n, eo8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                c07 c07Var = this.H;
                                if (!c07Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < c07Var.q.size(); i5++) {
                                        ((a07) c07Var.q.get(i5)).i();
                                    }
                                    c07Var.q = arrayList;
                                    c07Var.m = null;
                                    c07Var.p();
                                }
                                j67 j67Var = this.I;
                                HashMap hashMap = j67Var.g;
                                for (h67 h67Var : hashMap.values()) {
                                    try {
                                        h67Var.a.p(h67Var.b);
                                    } catch (RuntimeException e3) {
                                        zpd.d("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    bi0 bi0Var = h67Var.a;
                                    g67 g67Var = h67Var.c;
                                    bi0Var.s(g67Var);
                                    h67Var.a.r(g67Var);
                                }
                                hashMap.clear();
                                j67Var.h.clear();
                                j67Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                w57Var = w57Var2;
                eo8 eo8Var32 = this.Y;
                int i42 = eo8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.Y = new eo8(a2cVar2, w57Var, j3, j2, i42, a94Var, false, tbcVar, cccVar, list, w57Var, eo8Var32.l, eo8Var32.m, eo8Var32.n, eo8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.Y.c;
        if (z2) {
        }
        this.H.b();
        this.f0 = false;
        a2cVar = this.Y.a;
        if (z3) {
        }
        a2cVar2 = a2cVar;
        w57Var = w57Var2;
        eo8 eo8Var322 = this.Y;
        int i422 = eo8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.Y = new eo8(a2cVar2, w57Var, j3, j2, i422, a94Var, false, tbcVar, cccVar, list, w57Var, eo8Var322.l, eo8Var322.m, eo8Var322.n, eo8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void P() {
        a07 a07Var = this.H.i;
        this.c0 = a07Var != null && a07Var.g.h && this.b0;
    }

    public final void Q(long j, boolean z) {
        a07 a07Var = this.H.i;
        long j2 = j + (a07Var == null ? 1000000000000L : a07Var.p);
        this.n0 = j2;
        ((gh2) this.y.c).a(j2);
        for (nj9 nj9Var : this.a) {
            long j3 = this.n0;
            ei0 d = nj9Var.d(a07Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (a07 a07Var2 = r0.i; a07Var2 != null; a07Var2 = a07Var2.m) {
            for (aa4 aa4Var : (aa4[]) a07Var2.o.d) {
                if (aa4Var != null) {
                    aa4Var.s();
                }
            }
        }
    }

    public final void R(a2c a2cVar, a2c a2cVar2) {
        if (a2cVar.p() && a2cVar2.p()) {
            return;
        }
        ArrayList arrayList = this.E;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            zu2.t(arrayList.get(size));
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
        for (nj9 nj9Var : this.a) {
            long j3 = this.n0;
            long j4 = this.o0;
            ei0 ei0Var = nj9Var.c;
            ei0 ei0Var2 = nj9Var.a;
            long j5 = nj9.k(ei0Var2) ? ei0Var2.j(j3, j4) : Long.MAX_VALUE;
            if (ei0Var != null && ei0Var.n != 0) {
                j5 = Math.min(j5, ei0Var.j(j3, j4));
            }
            r2 = Math.min(r2, gmc.i0(j5));
        }
        if (this.Y.m()) {
            a07 a07Var = this.H.i;
            if ((a07Var != null ? a07Var.m : null) != null) {
                if ((gmc.T(r2) * this.Y.o.a) + this.n0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void V(boolean z) {
        w57 w57Var = this.H.i.g.a;
        long X = X(w57Var, this.Y.s, true, false);
        if (X != this.Y.s) {
            eo8 eo8Var = this.Y;
            this.Y = x(w57Var, X, eo8Var.c, eo8Var.d, z, 5);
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
        w57 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        w57 w57Var;
        long j3;
        long j4;
        long j5;
        long j6;
        eo8 eo8Var;
        int i;
        long j7;
        int i2;
        long j8;
        w57 w57Var2;
        long j9;
        long X;
        eo8 eo8Var2;
        w57 w57Var3;
        a2c a2cVar;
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
            u = (w57) m.first;
            j2 = ((Long) m.second).longValue();
            z = !y94Var.Y.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = S.first;
            long longValue = ((Long) S.second).longValue();
            long j11 = x94Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            c07 c07Var = y94Var.H;
            eo8 eo8Var3 = y94Var.Y;
            u = c07Var.u(eo8Var3, eo8Var3.a, obj, longValue, true, false);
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
                    eo8 eo8Var4 = y94Var.Y;
                    if (S == null) {
                        if (eo8Var4.e != 1) {
                            y94Var.o0(4);
                        }
                        y94Var.O(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(eo8Var4.b)) {
                                try {
                                    a07 a07Var = y94Var.H.i;
                                    if (a07Var == null || !a07Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        zr6 zr6Var = a07Var.a;
                                        long j12 = y94Var.s.l;
                                        if (y94Var.U && j12 != -9223372036854775807L) {
                                            y94Var.T.getClass();
                                        }
                                        j6 = zr6Var.h(j2, y94Var.S);
                                    }
                                    if (gmc.i0(j6) == gmc.i0(y94Var.Y.s) && ((i = (eo8Var = y94Var.Y).e) == 2 || i == 3)) {
                                        j7 = eo8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        w57Var2 = u;
                                        j9 = j;
                                        y94Var.Y = y94Var.x(w57Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    w57Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    w57Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    y94Var.Y = y94Var.x(w57Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                w57Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            y94Var.C0(a2cVar, w57Var3, a2cVar, eo8Var2.b, j10, true);
                            w57Var2 = w57Var3;
                            j9 = j10;
                            j7 = X;
                            i2 = 2;
                            j8 = j7;
                            y94Var = this;
                            y94Var.Y = y94Var.x(w57Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            w57Var = w57Var3;
                            j3 = j10;
                            j4 = X;
                            y94Var.Y = y94Var.x(w57Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        X = y94Var.X(w57Var, j6, y94Var.z(), y94Var.Y.e == 4);
                        z2 |= j2 != X;
                        eo8Var2 = y94Var.Y;
                        w57Var3 = w57Var;
                        a2cVar = eo8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                w57Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                y94Var = this;
                y94Var.Y = y94Var.x(w57Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                w57Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            w57Var = u;
            j3 = j;
        }
    }

    public final long X(w57 w57Var, long j, boolean z, boolean z2) {
        c07 c07Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.Y.e == 3) {
            o0(2);
        }
        a07 a07Var = this.H.i;
        a07 a07Var2 = a07Var;
        while (a07Var2 != null && !w57Var.equals(a07Var2.g.a)) {
            a07Var2 = a07Var2.m;
        }
        if (z || a07Var != a07Var2 || (a07Var2 != null && a07Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                h(i);
            }
            this.u0 = -9223372036854775807L;
            if (a07Var2 != null) {
                while (true) {
                    c07Var = this.H;
                    if (c07Var.i == a07Var2) {
                        break;
                    }
                    c07Var.a();
                }
                c07Var.s(a07Var2);
                a07Var2.p = 1000000000000L;
                a7f.p(!z());
                k(this.H.d().e(), new boolean[this.a.length]);
                a0(a07Var2);
            }
        }
        g();
        if (this.U) {
            for (nj9 nj9Var : this.a) {
                if (nj9Var.j() && ((b = nj9Var.a.b) == 2 || b == 4)) {
                    this.V = true;
                    break;
                }
            }
        }
        c07 c07Var2 = this.H;
        if (a07Var2 != null) {
            c07Var2.s(a07Var2);
            if (!a07Var2.e) {
                a07Var2.g = a07Var2.g.b(j, -9223372036854775807L);
            } else if (a07Var2.f) {
                if (this.U) {
                    this.T.getClass();
                    if (!this.Y.a.p() && a07Var2.g.a.equals(this.Y.b)) {
                        long j2 = a07Var2.p + j;
                        boolean z4 = true;
                        for (nj9 nj9Var2 : this.a) {
                            if (nj9Var2.j()) {
                                ei0 d = nj9Var2.d(a07Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            zr6 zr6Var = a07Var2.a;
                            long j3 = this.Y.s;
                            v7a v7aVar = v7a.e;
                            if (zr6Var.h(j3, v7aVar) == a07Var2.a.h(j, v7aVar)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = a07Var2.a.m(j);
                a07Var2.a.n(j - this.x);
            }
            Q(j, z3);
            C();
        } else {
            c07Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.h(2);
        return j;
    }

    public final void Y(dp8 dp8Var) {
        dp8Var.getClass();
        rqb rqbVar = this.h;
        if (dp8Var.e != this.r) {
            rqbVar.c(15, dp8Var).b();
            return;
        }
        synchronized (dp8Var) {
        }
        try {
            dp8Var.a.d(dp8Var.c, dp8Var.d);
            dp8Var.a(true);
            int i = this.Y.e;
            if (i == 3 || i == 2) {
                rqbVar.h(2);
            }
        } catch (Throwable th) {
            dp8Var.a(true);
            throw th;
        }
    }

    public final void Z(dp8 dp8Var) {
        Looper looper = dp8Var.e;
        if (looper.getThread().isAlive()) {
            this.F.a(looper, null).e(new ty3(this, dp8Var));
        } else {
            zpd.f("TAG", "Trying to send message on a dead thread.");
            dp8Var.a(false);
        }
    }

    @Override // yz6
    public final void a(zz6 zz6Var) {
        this.h.c(8, zz6Var).b();
    }

    public final void a0(a07 a07Var) {
        for (int i = 0; i < this.a.length; i++) {
            a07Var.h[i] = true;
        }
    }

    @Override // uoc
    public final void b(long j, long j2, fs4 fs4Var, MediaFormat mediaFormat) {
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
    public final void b0(y00 y00Var, boolean z) {
        byte b;
        zxa zxaVar;
        y94 y94Var;
        hg3 hg3Var = this.d;
        if (!hg3Var.j.equals(y00Var)) {
            hg3Var.j = y00Var;
            if (hg3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (zxaVar = hg3Var.i) != null && zxaVar.b && (y94Var = hg3Var.a) != null) {
                y94Var.h.c(10, null).b();
            }
        }
        if (!z) {
            y00Var = null;
        }
        k10 k10Var = this.Q;
        if (!Objects.equals(k10Var.d, y00Var)) {
            k10Var.d = y00Var;
            if (y00Var != null) {
                int i = y00Var.c;
                b = 3;
                switch (i) {
                    case 0:
                        zpd.f("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                        zs8.q(i, "Unidentified audio usage: ", "AudioFocusManager");
                        break;
                    case 16:
                        b = 4;
                        break;
                }
                k10Var.f = b;
                a7f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            k10Var.f = b;
            a7f.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        eo8 eo8Var = this.Y;
        boolean z2 = eo8Var.l;
        A0(k10Var.c(eo8Var.e, z2), eo8Var.n, eo8Var.m, z2);
    }

    @Override // eha
    public final void c(fha fhaVar) {
        this.h.c(9, (zz6) fhaVar).b();
    }

    public final void c0(int i) {
        for (nj9 nj9Var : this.a) {
            ei0 ei0Var = nj9Var.a;
            byte b = ei0Var.b;
            if (b == 1 || b == 2) {
                ei0Var.d(10, Integer.valueOf(i));
                ei0 ei0Var2 = nj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d(t94 t94Var, int i) {
        this.Z.a(1);
        j67 j67Var = this.I;
        if (i == -1) {
            i = j67Var.c.size();
        }
        u(j67Var.a(i, t94Var.a, t94Var.b), false);
    }

    public final void d0(boolean z, eu2 eu2Var) {
        if (this.i0 != z) {
            this.i0 = z;
            if (!z) {
                for (nj9 nj9Var : this.a) {
                    nj9Var.n();
                }
            }
        }
        if (eu2Var != null) {
            eu2Var.e();
        }
    }

    public final void e() {
        for (nj9 nj9Var : this.a) {
            z3a z3aVar = this.U ? this.T : null;
            nj9Var.a.d(18, z3aVar);
            ei0 ei0Var = nj9Var.c;
            if (ei0Var != null) {
                ei0Var.d(18, z3aVar);
            }
        }
    }

    public final void e0(r94 r94Var) {
        for (nj9 nj9Var : this.a) {
            ei0 ei0Var = nj9Var.a;
            if (ei0Var.b == 4) {
                ei0Var.d(23, r94Var);
                ei0 ei0Var2 = nj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(23, r94Var);
                }
            }
        }
    }

    public final boolean f() {
        if (this.P) {
            for (nj9 nj9Var : this.a) {
                if (nj9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void f0(t94 t94Var) {
        this.Z.a(1);
        int i = t94Var.c;
        wta wtaVar = t94Var.b;
        ArrayList arrayList = t94Var.a;
        if (i != -1) {
            this.m0 = new x94(new ip8(arrayList, wtaVar), t94Var.c, t94Var.d);
        }
        j67 j67Var = this.I;
        ArrayList arrayList2 = j67Var.c;
        j67Var.f(0, arrayList2.size());
        u(j67Var.a(arrayList2.size(), arrayList, wtaVar), false);
    }

    public final void g() {
        ei0 ei0Var;
        if (this.P && f()) {
            for (nj9 nj9Var : this.a) {
                int c = nj9Var.c();
                bf3 bf3Var = this.y;
                if (nj9Var.g()) {
                    byte b = nj9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            ei0Var = nj9Var.a;
                        } catch (RuntimeException e) {
                            zpd.d("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        ei0Var = nj9Var.c;
                        ei0Var.getClass();
                    }
                    nj9Var.a(ei0Var, bf3Var);
                    try {
                        nj9Var.l(z);
                    } catch (RuntimeException e2) {
                        zpd.d("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    nj9Var.d = b2;
                }
                this.l0 -= c - nj9Var.c();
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
        nj9[] nj9VarArr = this.a;
        int c = nj9VarArr[i].c();
        nj9 nj9Var = nj9VarArr[i];
        ei0 ei0Var = nj9Var.a;
        bf3 bf3Var = this.y;
        nj9Var.a(ei0Var, bf3Var);
        ei0 ei0Var2 = nj9Var.c;
        if (ei0Var2 != null) {
            byte b = nj9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            nj9Var.a(ei0Var2, bf3Var);
            nj9Var.l(false);
            if (z) {
                ei0 ei0Var3 = nj9Var.a;
                ei0Var2.getClass();
                ei0Var2.d(17, ei0Var3);
            }
        }
        nj9Var.d = (byte) 0;
        G(i, false);
        this.l0 -= c;
    }

    public final void h0(fo8 fo8Var) {
        this.h.g(16);
        bf3 bf3Var = this.y;
        bf3Var.b(fo8Var);
        fo8 e = bf3Var.e();
        w(e, e.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i;
        rqb rqbVar;
        int i2;
        a07 a07Var;
        w57 w57Var;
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
                    h0((fo8) message.obj);
                    break;
                case 5:
                    this.S = (v7a) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((eu2) message.obj);
                    return true;
                case 8:
                    v((zz6) message.obj);
                    break;
                case 9:
                    r((zz6) message.obj);
                    break;
                case 10:
                    this.d.i((bcc) message.obj);
                    N();
                    break;
                case 11:
                    j0(message.arg1);
                    break;
                case 12:
                    m0(message.arg1 != 0);
                    break;
                case 13:
                    d0(message.arg1 != 0, (eu2) message.obj);
                    break;
                case 14:
                    Y((dp8) message.obj);
                    break;
                case 15:
                    Z((dp8) message.obj);
                    break;
                case 16:
                    fo8 fo8Var = (fo8) message.obj;
                    w(fo8Var, fo8Var.a, true, false);
                    break;
                case 17:
                    f0((t94) message.obj);
                    break;
                case 18:
                    d((t94) message.obj, message.arg1);
                    break;
                case 19:
                    I((u94) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (wta) message.obj);
                    break;
                case 21:
                    n0((wta) message.obj);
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
                case ov7.S /* 30 */:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (eu2) pair.second);
                    break;
                case 31:
                    b0((y00) message.obj, message.arg1 != 0);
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
                    p0((uoc) message.obj);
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
                    l0((z3a) message.obj);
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
            c07 c07Var = this.H;
            if (b == 1 && e.r == null) {
                nj9 nj9Var = this.a[e.f];
                a07 a07Var2 = c07Var.i;
                while (true) {
                    if (a07Var2 == null) {
                        a07Var2 = c07Var.d();
                        break;
                    }
                    if (nj9Var.i(a07Var2)) {
                        break;
                    }
                    a07Var2 = a07Var2.m;
                }
                if (a07Var2 != null) {
                    e = e.a(a07Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b2 = e.d;
            rqb rqbVar2 = this.h;
            if (b2 == 1 && (w57Var = e.r) != null && A(i4, w57Var)) {
                this.v0 = true;
                g();
                a07 k = c07Var.k(i4);
                a07 a07Var3 = c07Var.i;
                if (a07Var3 != k) {
                    while (a07Var3 != null) {
                        a07 a07Var4 = a07Var3.m;
                        if (a07Var4 == k) {
                            break;
                        }
                        a07Var3 = a07Var4;
                    }
                }
                c07Var.s(a07Var3);
                if (this.Y.e != 4) {
                    C();
                    rqbVar2.h(2);
                }
            } else {
                a94 a94Var = this.r0;
                if (a94Var != null) {
                    a94Var.addSuppressed(e);
                    e = this.r0;
                }
                if (e.d != 1 || c07Var.i == c07Var.f()) {
                    rqbVar = rqbVar2;
                } else {
                    a07 a07Var5 = c07Var.i;
                    while (true) {
                        if (a07Var5 == null) {
                            a07Var5 = c07Var.d();
                            break;
                        }
                        if (a07Var5.g.a.equals(e.r)) {
                            break;
                        }
                        a07Var5 = a07Var5.m;
                    }
                    while (true) {
                        a07Var = c07Var.i;
                        if (a07Var == a07Var5) {
                            break;
                        }
                        c07Var.a();
                    }
                    a7f.k(a07Var);
                    E(message.what);
                    b07 b07Var = a07Var.g;
                    w57 w57Var2 = b07Var.a;
                    long j = b07Var.b;
                    rqbVar = rqbVar2;
                    this.Y = x(w57Var2, j, b07Var.d, j, true, 0);
                }
                if (e.s && (this.r0 == null || (i2 = e.a) == 5004 || i2 == 5003)) {
                    zpd.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.r0 == null) {
                        this.r0 = e;
                    }
                    qqb c = rqbVar.c(25, e);
                    Handler handler = rqbVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    zpd.d("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.Y = this.Y.f(e);
                }
            }
        } catch (fa3 e2) {
            s(e2, e2.a);
        } catch (fu3 e3) {
            s(e3, e3.a);
        } catch (RuntimeException e4) {
            a94 a94Var2 = new a94(2, e4, ((e4 instanceof IllegalStateException) || (e4 instanceof IllegalArgumentException)) ? 1004 : 1000);
            zpd.d("ExoPlayerImplInternal", "Playback error", a94Var2);
            v0(true, false);
            this.Y = this.Y.f(a94Var2);
        } catch (s68 e5) {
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
    
        if (((long) ((r4.e() - r30.n0) / r30.y.e().a)) <= r18) goto L151;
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
        eo8 eo8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        eo8 eo8Var2;
        int i2;
        byte b;
        long j5;
        b07 e;
        a07 a07Var;
        long j6;
        int i3;
        a07 d;
        a07 d2;
        byte b2;
        nj9[] nj9VarArr;
        c07 c07Var;
        boolean z8;
        a07 a07Var2;
        a07 a07Var3;
        int i4;
        a07 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        a07[] a07VarArr;
        byte b4;
        a07 a07Var4;
        byte b5;
        byte b6;
        a07 c;
        a07 a07Var5;
        boolean z11;
        ccc cccVar;
        long j7;
        boolean z12;
        this.F.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.g(2);
        eo8 eo8Var3 = this.Y;
        int i8 = eo8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (eo8Var3.a.p() || !this.I.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.H.r(this.n0);
            c07 c07Var2 = this.H;
            a07 a07Var6 = c07Var2.l;
            if (a07Var6 == null || (!a07Var6.g.i && a07Var6.g() && c07Var2.l.g.e != -9223372036854775807L && c07Var2.n < 100)) {
                c07 c07Var3 = this.H;
                long j8 = this.n0;
                eo8 eo8Var4 = this.Y;
                j5 = -9223372036854775807L;
                a07 a07Var7 = c07Var3.l;
                if (a07Var7 == null) {
                    j = uptimeMillis;
                    e = c07Var3.h(eo8Var4.a, eo8Var4.b, eo8Var4.c, eo8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = c07Var3.e(eo8Var4.a, a07Var7, j8);
                }
                if (e != null) {
                    c07 c07Var4 = this.H;
                    a07 a07Var8 = c07Var4.l;
                    long j9 = a07Var8 == null ? 1000000000000L : (a07Var8.p + a07Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= c07Var4.q.size()) {
                            a07Var = null;
                            break;
                        }
                        b07 b07Var = ((a07) c07Var4.q.get(i10)).g;
                        long j10 = b07Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && b07Var.b == e.b && b07Var.a.equals(e.a)) {
                            a07Var = (a07) c07Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (a07Var == null) {
                        y94 y94Var = (y94) c07Var4.e.b;
                        ei0[] ei0VarArr = y94Var.b;
                        hg3 hg3Var = y94Var.d;
                        af3 af3Var = y94Var.f;
                        zo8 zo8Var = y94Var.L;
                        af3Var.getClass();
                        s37 s37Var = new s37(af3Var, zo8Var);
                        j67 j67Var = y94Var.I;
                        ccc cccVar2 = y94Var.e;
                        y94Var.t0.getClass();
                        a07Var = new a07(ei0VarArr, j9, hg3Var, s37Var, j67Var, e, cccVar2);
                    } else {
                        a07Var.g = e;
                        a07Var.p = j9;
                    }
                    a07 a07Var9 = c07Var4.l;
                    if (a07Var9 == null) {
                        c07Var4.i = a07Var;
                        Arrays.fill(c07Var4.j, a07Var);
                        Arrays.fill(c07Var4.k, a07Var);
                    } else if (a07Var != a07Var9.m) {
                        a07Var9.b();
                        a07Var9.m = a07Var;
                        a07Var9.c();
                    }
                    c07Var4.o = null;
                    c07Var4.l = a07Var;
                    c07Var4.n++;
                    c07Var4.q();
                    if (!a07Var.d) {
                        long j12 = e.b;
                        a07Var.d = true;
                        a07Var.a.q(this, j12);
                    } else if (a07Var.e) {
                        this.h.c(8, a07Var.a).b();
                    }
                    if (this.H.i == a07Var) {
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
            c07 c07Var5 = this.H;
            long j13 = 10000000;
            if (!this.c0 && this.P && !this.v0 && !f() && (c = c07Var5.c()) != null && c == c07Var5.d() && (a07Var5 = c.m) != null && (z11 = a07Var5.e)) {
                a7f.p(z11);
                if (((long) ((a07Var5.e() - this.n0) / this.y.e().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        a07[] a07VarArr2 = c07Var5.k;
                        if (i11 >= a07VarArr2.length) {
                            break;
                        }
                        a07 a07Var10 = a07VarArr2[i11];
                        a07Var10.getClass();
                        a07VarArr2[i11] = a07Var10.m;
                        c07Var5.q();
                        i11++;
                    }
                    nj9[] nj9VarArr2 = this.a;
                    i9 = 0;
                    a07 c2 = c07Var5.c();
                    if (c2 != null) {
                        ccc cccVar3 = c2.o;
                        boolean z13 = false;
                        while (i9 < nj9VarArr2.length) {
                            if (cccVar3.q(i9)) {
                                nj9 nj9Var = nj9VarArr2[i9];
                                if (nj9Var.c == null || nj9Var.g()) {
                                    cccVar = cccVar3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    nj9 nj9Var2 = nj9VarArr2[i9];
                                    a7f.p(!nj9Var2.g());
                                    if (nj9.k(nj9Var2.a)) {
                                        nj9Var2.d = (byte) 4;
                                    } else {
                                        ei0 ei0Var = nj9Var2.c;
                                        if (ei0Var != null && ei0Var.n != 0) {
                                            nj9Var2.d = (byte) 5;
                                        } else if (nj9Var2.d == 0) {
                                            nj9Var2.d = (byte) 2;
                                        } else {
                                            nj9Var2.d = (byte) 3;
                                        }
                                    }
                                    cccVar = cccVar3;
                                    j7 = j13;
                                    z12 = false;
                                    j(c2, i9, false, c2.e());
                                }
                            } else {
                                cccVar = cccVar3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            cccVar3 = cccVar;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (f()) {
                            this.u0 = c2.a.p();
                            i3 = z14;
                            if (!c2.g()) {
                                c07Var5.s(c2);
                                t(z14);
                                C();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.P;
                nj9[] nj9VarArr3 = this.a;
                c07 c07Var6 = this.H;
                d = c07Var6.d();
                if (d != null) {
                    if (d.m != null && !this.c0) {
                        a07 d3 = c07Var6.d();
                        if (d3.e) {
                            nj9[] nj9VarArr4 = this.a;
                            int length = nj9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    nj9 nj9Var3 = nj9VarArr4[i12];
                                    if (!nj9Var3.e(d3, nj9Var3.a) || !nj9Var3.e(d3, nj9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!f() || c07Var6.c() != c07Var6.d()) {
                                    a07 a07Var11 = d.m;
                                    if (a07Var11.e || this.n0 >= a07Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            a7f.p(z16);
                                        }
                                        ccc cccVar4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            a07VarArr = c07Var6.j;
                                            if (i13 >= a07VarArr.length) {
                                                break;
                                            }
                                            a07[] a07VarArr3 = c07Var6.k;
                                            a07 a07Var12 = a07VarArr3[i13];
                                            a07 a07Var13 = a07VarArr[i13];
                                            if (a07Var12 == a07Var13) {
                                                a07Var13.getClass();
                                                a07VarArr3[i13] = a07Var13.m;
                                            }
                                            a07 a07Var14 = a07VarArr[i13];
                                            a07Var14.getClass();
                                            a07VarArr[i13] = a07Var14.m;
                                            c07Var6.q();
                                            a07VarArr[i13].getClass();
                                            i13++;
                                        }
                                        a07 a07Var15 = a07VarArr[i3];
                                        a07Var15.getClass();
                                        ccc cccVar5 = a07Var15.o;
                                        a2c a2cVar = this.Y.a;
                                        long j14 = j5;
                                        C0(a2cVar, a07Var15.g.a, a2cVar, d.g.a, -9223372036854775807L, false);
                                        if (a07Var15.e && ((z15 && this.u0 != j14) || a07Var15.a.p() != j14)) {
                                            this.u0 = j14;
                                            boolean z17 = z15 && !this.v0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= nj9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean q = cccVar5.q(i14);
                                                    aa4[] aa4VarArr = (aa4[]) cccVar5.d;
                                                    if (q && nj9VarArr3[i14].a.b != -2 && !qm7.a(aa4VarArr[i14].n().t, aa4VarArr[i14].n().l) && !nj9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = a07Var15.e();
                                                int length2 = nj9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    nj9 nj9Var4 = nj9VarArr3[i15];
                                                    ei0 ei0Var2 = nj9Var4.c;
                                                    ei0 ei0Var3 = nj9Var4.a;
                                                    if (nj9.k(ei0Var3) && (b6 = nj9Var4.d) != 5 && b6 != 2) {
                                                        nj9.o(ei0Var3, e2);
                                                    }
                                                    if (ei0Var2 == null || ei0Var2.n == 0 || (b5 = nj9Var4.d) == 4 || b5 == 3) {
                                                        a07Var4 = a07Var15;
                                                    } else {
                                                        a07Var4 = a07Var15;
                                                        nj9.o(ei0Var2, e2);
                                                    }
                                                    i15++;
                                                    a07Var15 = a07Var4;
                                                }
                                                a07 a07Var16 = a07Var15;
                                                if (!a07Var16.g()) {
                                                    c07Var6.s(a07Var16);
                                                    t(false);
                                                    C();
                                                }
                                            }
                                        }
                                        for (nj9 nj9Var5 : nj9VarArr3) {
                                            long e3 = a07Var15.e();
                                            ei0 ei0Var4 = nj9Var5.a;
                                            int i16 = nj9Var5.b;
                                            boolean q2 = cccVar4.q(i16);
                                            boolean q3 = cccVar5.q(i16);
                                            ei0 ei0Var5 = nj9Var5.c;
                                            if (ei0Var5 == null || (b4 = nj9Var5.d) == 4 || b4 == 3 || (b4 == 0 && nj9.k(ei0Var4))) {
                                                ei0Var5 = ei0Var4;
                                            }
                                            if (q2 && !ei0Var5.E) {
                                                boolean z18 = ei0Var4.b == -2;
                                                mj9 mj9Var = ((mj9[]) cccVar4.c)[i16];
                                                mj9 mj9Var2 = ((mj9[]) cccVar5.c)[i16];
                                                if (!q3 || !Objects.equals(mj9Var2, mj9Var) || z18 || nj9Var5.g()) {
                                                    nj9.o(ei0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.c0) {
                        for (nj9 nj9Var6 : nj9VarArr3) {
                            if (nj9Var6.i(d)) {
                                ei0 d4 = nj9Var6.d(d);
                                d4.getClass();
                                if (d4.m()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    ei0 d5 = nj9Var6.d(d);
                                    d5.getClass();
                                    nj9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                c07 c07Var7 = this.H;
                d2 = c07Var7.d();
                if (d2 != null && c07Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            a07 d6 = c07Var7.d();
                            ccc cccVar6 = d6.o;
                            nj9[] nj9VarArr5 = this.a;
                            boolean z19 = true;
                            for (nj9 nj9Var7 : nj9VarArr5) {
                                int c3 = nj9Var7.c();
                                bf3 bf3Var = this.y;
                                int m = nj9Var7.m(nj9Var7.a, d6, cccVar6, bf3Var);
                                int m2 = nj9Var7.m(nj9Var7.c, d6, cccVar6, bf3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.k0) && z10) {
                                    this.k0 = false;
                                    if (this.Y.p) {
                                        this.h.h(2);
                                    }
                                }
                                this.l0 -= c3 - nj9Var7.c();
                                z19 &= (m & 1) != 0;
                            }
                            if (z19) {
                                for (int i17 = 0; i17 < nj9VarArr5.length; i17++) {
                                    if (cccVar6.q(i17) && !nj9VarArr5[i17].i(d6)) {
                                        j(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z19) {
                                a0(c07Var7.d());
                            }
                            nj9VarArr = this.a;
                            c07Var = this.H;
                            z8 = false;
                            loop9: while (s0() && !this.c0 && (a07Var2 = c07Var.i) != null && (a07Var3 = a07Var2.m) != null && this.n0 >= a07Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!a07Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    E(-1);
                                }
                                this.v0 = false;
                                a = c07Var.a();
                                a.getClass();
                                if (this.Y.b.a.equals(a.g.a.a)) {
                                    w57 w57Var = this.Y.b;
                                    if (w57Var.b == -1) {
                                        w57 w57Var2 = a.g.a;
                                        if (w57Var2.b == -1 && w57Var.e != w57Var2.e) {
                                            z9 = true;
                                            b07 b07Var2 = a.g;
                                            w57 w57Var3 = b07Var2.a;
                                            boolean z20 = z9;
                                            long j17 = b07Var2.b;
                                            b3 = b2;
                                            this.Y = x(w57Var3, j17, b07Var2.d, j17, !z20, 0);
                                            P();
                                            B0();
                                            for (i5 = 0; i5 < nj9VarArr.length; i5++) {
                                                if ((!this.P ? false : this.a[i5].g()) && a == c07Var.k[i5]) {
                                                    nj9 nj9Var8 = nj9VarArr[i5];
                                                    byte b7 = nj9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z21 = b7 == 5;
                                                        ei0 ei0Var6 = nj9Var8.a;
                                                        ei0 ei0Var7 = nj9Var8.c;
                                                        if (z21) {
                                                            ei0Var7.getClass();
                                                            ei0Var7.d(17, ei0Var6);
                                                        } else {
                                                            ei0Var7.getClass();
                                                            ei0Var6.d(17, ei0Var7);
                                                        }
                                                        nj9Var8.d = nj9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        nj9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        nj9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.Y.e == b3) {
                                                u0();
                                            }
                                            ccc cccVar7 = c07Var.i.o;
                                            for (i6 = 0; i6 < nj9VarArr.length; i6++) {
                                                if (cccVar7.q(i6)) {
                                                    nj9 nj9Var9 = nj9VarArr[i6];
                                                    ei0 ei0Var8 = nj9Var9.c;
                                                    ei0 ei0Var9 = nj9Var9.a;
                                                    if (nj9.k(ei0Var9)) {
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
                                b07 b07Var22 = a.g;
                                w57 w57Var32 = b07Var22.a;
                                boolean z202 = z9;
                                long j172 = b07Var22.b;
                                b3 = b2;
                                this.Y = x(w57Var32, j172, b07Var22.d, j172, !z202, 0);
                                P();
                                B0();
                                while (i5 < nj9VarArr.length) {
                                }
                                if (this.Y.e == b3) {
                                }
                                ccc cccVar72 = c07Var.i.o;
                                while (i6 < nj9VarArr.length) {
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
                nj9VarArr = this.a;
                c07Var = this.H;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.v0 = false;
                    a = c07Var.a();
                    a.getClass();
                    if (this.Y.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    b07 b07Var222 = a.g;
                    w57 w57Var322 = b07Var222.a;
                    boolean z2022 = z9;
                    long j1722 = b07Var222.b;
                    b3 = b2;
                    this.Y = x(w57Var322, j1722, b07Var222.d, j1722, !z2022, 0);
                    P();
                    B0();
                    while (i5 < nj9VarArr.length) {
                    }
                    if (this.Y.e == b3) {
                    }
                    ccc cccVar722 = c07Var.i.o;
                    while (i6 < nj9VarArr.length) {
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
            nj9[] nj9VarArr32 = this.a;
            c07 c07Var62 = this.H;
            d = c07Var62.d();
            if (d != null) {
            }
            c07 c07Var72 = this.H;
            d2 = c07Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            nj9VarArr = this.a;
            c07Var = this.H;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.t0.getClass();
        }
        a07 a07Var17 = this.H.i;
        long j18 = j;
        if (a07Var17 == null) {
            U(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (a07Var17.e) {
            this.F.getClass();
            this.o0 = gmc.T(SystemClock.elapsedRealtime());
            a07Var17.a.n(this.Y.s - this.x);
            int i18 = 0;
            boolean z22 = false;
            z = true;
            z2 = true;
            while (true) {
                nj9[] nj9VarArr6 = this.a;
                if (i18 >= nj9VarArr6.length) {
                    break;
                }
                nj9 nj9Var10 = nj9VarArr6[i18];
                if (nj9Var10.c() == 0) {
                    G(i18, false);
                } else {
                    long j19 = this.n0;
                    long j20 = this.o0;
                    ei0 ei0Var10 = nj9Var10.c;
                    ei0 ei0Var11 = nj9Var10.a;
                    if (nj9.k(ei0Var11)) {
                        ei0Var11.B(j19, j20);
                    }
                    if (ei0Var10 != null && ei0Var10.n != 0) {
                        ei0Var10.B(j19, j20);
                    }
                    boolean z23 = z2 && nj9Var10.f();
                    boolean z24 = (this.V && nj9Var10.j() && ((b = nj9Var10.a.b) == 2 || b == 4) && !nj9Var10.f()) ? true : z22;
                    ei0 d7 = nj9Var10.d(a07Var17);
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
            a07Var17.a.k();
            z = true;
            z2 = true;
        }
        long j21 = a07Var17.g.e;
        if (z2 && a07Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.Y.s) {
                z3 = true;
                if (z3 && this.c0) {
                    this.c0 = false;
                    int i19 = this.Y.n;
                    this.Z.a(0);
                    A0(this.Q.c(this.Y.e, false), i19, i, false);
                }
                if (z3 || !a07Var17.g.i) {
                    eo8Var = this.Y;
                    if (eo8Var.e != 2) {
                        c07 c07Var8 = this.H;
                        if (this.l0 == 0) {
                            z6 = B();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (eo8Var.g) {
                                    a07 a07Var18 = c07Var8.i;
                                    long j22 = t0(eo8Var.a, a07Var18.g.a) ? this.J.h : j2;
                                    a07 a07Var19 = c07Var8.l;
                                    boolean z26 = a07Var19.g() && a07Var19.g.i;
                                    boolean z27 = a07Var19.g.a.c() && !a07Var19.e;
                                    if (!z26 && !z27) {
                                        long o = o(a07Var19.d());
                                        af3 af3Var2 = this.f;
                                        zo8 zo8Var2 = this.L;
                                        a2c a2cVar2 = this.Y.a;
                                        w57 w57Var4 = a07Var18.g.a;
                                        float f = this.y.e().a;
                                        j3 = j2;
                                        boolean z28 = this.Y.l;
                                        boolean z29 = this.d0;
                                        af3Var2.getClass();
                                        long j23 = j22;
                                        cz6 cz6Var = a2cVar2.m(a2cVar2.g(w57Var4.a, af3Var2.b).c, af3Var2.a, 0L).b.b;
                                        if (cz6Var != null) {
                                            String scheme = cz6Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || af3.q.contains(scheme)) {
                                                z5 = true;
                                                long H = gmc.H(o, f);
                                                j4 = !z29 ? z5 ? af3Var2.k : af3Var2.j : z5 ? af3Var2.i : af3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && H < j4) {
                                                    if (!(!z5 ? af3Var2.l : false)) {
                                                        int b8 = af3Var2.b(zo8Var2);
                                                        ze3 ze3Var = (ze3) af3Var2.o.get(zo8Var2);
                                                        ze3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long H2 = gmc.H(o, f);
                                        if (!z29) {
                                        }
                                        if (j23 != j3) {
                                        }
                                        if (j4 > 0) {
                                            if (!(!z5 ? af3Var2.l : false)) {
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
                                bf3 bf3Var2 = this.y;
                                z4 = true;
                                bf3Var2.b = true;
                                ((gh2) bf3Var2.c).c();
                                u0();
                                if (this.Y.e == 2) {
                                    int i20 = 0;
                                    while (true) {
                                        nj9[] nj9VarArr7 = this.a;
                                        if (i20 >= nj9VarArr7.length) {
                                            break;
                                        }
                                        if (nj9VarArr7[i20].i(a07Var17)) {
                                            F(i20);
                                        }
                                        i20++;
                                    }
                                    eo8 eo8Var5 = this.Y;
                                    if (!eo8Var5.g && eo8Var5.r < 500000 && y(this.H.l) && s0()) {
                                        long j24 = this.s0;
                                        pqb pqbVar = this.F;
                                        if (j24 == -9223372036854775807L) {
                                            pqbVar.getClass();
                                            this.s0 = SystemClock.elapsedRealtime();
                                        } else {
                                            pqbVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.s0 >= 4000) {
                                                throw new tnb(0, 4000);
                                            }
                                        }
                                        boolean z30 = (s0() || this.Y.e != 3) ? false : z4;
                                        z7 = (!this.k0 && this.j0 && z30) ? z4 : false;
                                        eo8Var2 = this.Y;
                                        if (eo8Var2.p != z7) {
                                            eo8Var2 = eo8Var2.i(z7);
                                            this.Y = eo8Var2;
                                        }
                                        this.j0 = false;
                                        if (!z7 && (i2 = eo8Var2.e) != 4 && (z30 || i2 == 2 || (i2 == 3 && this.l0 != 0))) {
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
                                eo8Var2 = this.Y;
                                if (eo8Var2.p != z7) {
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
                            for (a07 a07Var20 = this.H.i; a07Var20 != null; a07Var20 = a07Var20.m) {
                                for (aa4 aa4Var : (aa4[]) a07Var20.o.d) {
                                    if (aa4Var != null) {
                                        aa4Var.t();
                                    }
                                }
                            }
                            ye3 ye3Var = this.J;
                            long j25 = ye3Var.h;
                            if (j25 != j3) {
                                long j26 = j25 + ye3Var.b;
                                ye3Var.h = j26;
                                long j27 = ye3Var.g;
                                if (j27 != j3 && j26 > j27) {
                                    ye3Var.h = j27;
                                }
                                ye3Var.l = j3;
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
                    eo8Var2 = this.Y;
                    if (eo8Var2.p != z7) {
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
                eo8Var2 = this.Y;
                if (eo8Var2.p != z7) {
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
        eo8Var = this.Y;
        if (eo8Var.e != 2) {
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
        eo8Var2 = this.Y;
        if (eo8Var2.p != z7) {
        }
        this.j0 = false;
        if (!z7) {
        }
        Trace.endSection();
    }

    public final void i0(c94 c94Var) {
        this.t0 = c94Var;
        a2c a2cVar = this.Y.a;
        c07 c07Var = this.H;
        c07Var.getClass();
        c94Var.getClass();
        if (c07Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < c07Var.q.size(); i++) {
            ((a07) c07Var.q.get(i)).i();
        }
        c07Var.q = arrayList;
        c07Var.m = null;
        c07Var.p();
    }

    public final void j(a07 a07Var, int i, boolean z, long j) {
        nj9 nj9Var = this.a[i];
        boolean j2 = nj9Var.j();
        ei0 ei0Var = nj9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = a07Var == this.H.i;
        ccc cccVar = a07Var.o;
        mj9 mj9Var = ((mj9[]) cccVar.c)[i];
        aa4 aa4Var = ((aa4[]) cccVar.d)[i];
        boolean z3 = s0() && this.Y.e == 3;
        boolean z4 = !z && z3;
        this.l0++;
        u1a u1aVar = a07Var.c[i];
        long j3 = a07Var.p;
        w57 w57Var = a07Var.g.a;
        ei0 ei0Var2 = nj9Var.c;
        int length = aa4Var != null ? aa4Var.length() : 0;
        fs4[] fs4VarArr = new fs4[length];
        for (int i2 = 0; i2 < length; i2++) {
            aa4Var.getClass();
            fs4VarArr[i2] = aa4Var.i(i2);
        }
        byte b = nj9Var.d;
        bf3 bf3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            nj9Var.e = true;
            a7f.p(ei0Var.n == 0);
            ei0Var.d = mj9Var;
            ei0Var.H = w57Var;
            ei0Var.n = (byte) 1;
            ei0Var.r(z4, z2);
            ei0Var.C(fs4VarArr, u1aVar, j, j3, w57Var);
            ei0Var.D(j, z4, true);
            bf3Var.i(ei0Var);
        } else {
            nj9Var.f = true;
            ei0Var2.getClass();
            a7f.p(ei0Var2.n == 0);
            ei0Var2.d = mj9Var;
            ei0Var2.H = w57Var;
            ei0Var2.n = (byte) 1;
            ei0Var2.r(z4, z2);
            ei0Var2.C(fs4VarArr, u1aVar, j, j3, w57Var);
            ei0Var2.D(j, z4, true);
            bf3Var.i(ei0Var2);
        }
        s94 s94Var = new s94(this);
        ei0 d = nj9Var.d(a07Var);
        d.getClass();
        d.d(11, s94Var);
        if (z3 && z2) {
            nj9Var.p();
        }
    }

    public final void j0(int i) {
        this.g0 = i;
        a2c a2cVar = this.Y.a;
        c07 c07Var = this.H;
        c07Var.g = i;
        int w = c07Var.w(a2cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final void k(long j, boolean[] zArr) {
        nj9[] nj9VarArr;
        y94 y94Var;
        long j2;
        a7f.p(!z());
        a07 d = this.H.d();
        ccc cccVar = d.o;
        int i = 0;
        while (true) {
            nj9VarArr = this.a;
            if (i >= nj9VarArr.length) {
                break;
            }
            if (!cccVar.q(i)) {
                nj9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < nj9VarArr.length) {
            if (!cccVar.q(i2) || nj9VarArr[i2].i(d)) {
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
            rqb rqbVar = this.h;
            if (x94Var != null && this.V && !rqbVar.a.hasMessages(37)) {
                this.X++;
            }
            int i = this.X;
            if (i > 0) {
                this.O.e(new f33((Object) this, i, (byte) 8));
            }
            this.X = 0;
            this.V = false;
            rqbVar.g(37);
            x94 x94Var2 = this.W;
            if (x94Var2 != null) {
                W(x94Var2);
                this.W = null;
                this.V = false;
            }
        }
        this.U = z;
        e();
    }

    public final long l(a2c a2cVar, Object obj, long j) {
        x1c x1cVar = this.w;
        int i = a2cVar.g(obj, x1cVar).c;
        z1c z1cVar = this.s;
        a2cVar.n(i, z1cVar);
        if (z1cVar.e != -9223372036854775807L && z1cVar.a() && z1cVar.h) {
            return gmc.T(gmc.E(z1cVar.f) - z1cVar.e) - (j + x1cVar.e);
        }
        return -9223372036854775807L;
    }

    public final void l0(z3a z3aVar) {
        this.T = z3aVar;
        e();
    }

    public final Pair m(a2c a2cVar) {
        long j = 0;
        if (a2cVar.p()) {
            return Pair.create(eo8.u, 0L);
        }
        int a = a2cVar.a(this.h0);
        Pair i = a2cVar.i(this.s, this.w, a, -9223372036854775807L);
        w57 u = this.H.u(this.Y, a2cVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            x1c x1cVar = this.w;
            a2cVar.g(obj, x1cVar);
            if (u.c == x1cVar.e(u.b)) {
                ha haVar = ha.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void m0(boolean z) {
        this.h0 = z;
        a2c a2cVar = this.Y.a;
        c07 c07Var = this.H;
        c07Var.h = z;
        int w = c07Var.w(a2cVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            g();
        }
        t(false);
    }

    public final long n(a07 a07Var, int i) {
        if (a07Var == null) {
            return 0L;
        }
        if (a07Var.e) {
            nj9[] nj9VarArr = this.a;
            if (nj9VarArr[i].i(a07Var)) {
                ei0 d = nj9VarArr[i].d(a07Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return a07Var.p;
    }

    public final void n0(wta wtaVar) {
        this.Z.a(1);
        j67 j67Var = this.I;
        int size = j67Var.c.size();
        if (wtaVar.c() != size) {
            wtaVar = wtaVar.a().b(0, size);
        }
        j67Var.k = wtaVar;
        u(j67Var.b(), false);
    }

    public final long o(long j) {
        a07 a07Var = this.H.l;
        if (a07Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.n0 - a07Var.p));
    }

    public final void o0(int i) {
        eo8 eo8Var = this.Y;
        if (eo8Var.e != i) {
            if (i != 2) {
                this.s0 = -9223372036854775807L;
            }
            if (i != 3 && eo8Var.p) {
                eo8Var = eo8Var.i(false);
                this.Y = eo8Var;
            }
            this.Y = eo8Var.h(i);
        }
    }

    public final void p(int i) {
        eo8 eo8Var = this.Y;
        A0(i, eo8Var.n, eo8Var.m, eo8Var.l);
    }

    public final void p0(uoc uocVar) {
        for (nj9 nj9Var : this.a) {
            ei0 ei0Var = nj9Var.a;
            byte b = ei0Var.b;
            if (b == 2 || b == 4) {
                ei0Var.d(7, uocVar);
                ei0 ei0Var2 = nj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(7, uocVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.w0);
    }

    public final void q0(Object obj, eu2 eu2Var) {
        for (nj9 nj9Var : this.a) {
            ei0 ei0Var = nj9Var.a;
            if (ei0Var.b == 2) {
                byte b = nj9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    ei0 ei0Var2 = nj9Var.c;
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
        if (eu2Var != null) {
            eu2Var.e();
        }
    }

    public final void r(zz6 zz6Var) {
        c07 c07Var = this.H;
        a07 a07Var = c07Var.l;
        if (a07Var != null && a07Var.a == zz6Var) {
            c07Var.r(this.n0);
            C();
            return;
        }
        a07 a07Var2 = c07Var.m;
        if (a07Var2 == null || a07Var2.a != zz6Var) {
            return;
        }
        D();
    }

    public final void r0(float f) {
        this.w0 = f;
        float f2 = f * this.Q.g;
        for (nj9 nj9Var : this.a) {
            ei0 ei0Var = nj9Var.a;
            if (ei0Var.b == 1) {
                ei0Var.d(2, Float.valueOf(f2));
                ei0 ei0Var2 = nj9Var.c;
                if (ei0Var2 != null) {
                    ei0Var2.d(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        a94 a94Var = new a94(0, iOException, i);
        a07 a07Var = this.H.i;
        if (a07Var != null) {
            a94Var = a94Var.a(a07Var.g.a);
        }
        zpd.d("ExoPlayerImplInternal", "Playback error", a94Var);
        v0(false, false);
        this.Y = this.Y.f(a94Var);
    }

    public final boolean s0() {
        eo8 eo8Var = this.Y;
        return eo8Var.l && eo8Var.n == 0;
    }

    public final void t(boolean z) {
        a07 a07Var = this.H.l;
        w57 w57Var = a07Var == null ? this.Y.b : a07Var.g.a;
        boolean equals = this.Y.k.equals(w57Var);
        if (!equals) {
            this.Y = this.Y.c(w57Var);
        }
        eo8 eo8Var = this.Y;
        eo8Var.q = a07Var == null ? eo8Var.s : a07Var.d();
        eo8 eo8Var2 = this.Y;
        eo8Var2.r = o(eo8Var2.q);
        if ((!equals || z) && a07Var != null && a07Var.e) {
            y0(a07Var.g.a, a07Var.o);
        }
    }

    public final boolean t0(a2c a2cVar, w57 w57Var) {
        if (w57Var.c() || a2cVar.p()) {
            return false;
        }
        int i = a2cVar.g(w57Var.a, this.w).c;
        z1c z1cVar = this.s;
        a2cVar.n(i, z1cVar);
        return z1cVar.a() && z1cVar.h && z1cVar.e != -9223372036854775807L;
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
    public final void u(a2c a2cVar, boolean z) {
        c07 c07Var;
        boolean z2;
        w57 w57Var;
        long j;
        a2c a2cVar2;
        z1c z1cVar;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        eo8 eo8Var;
        x1c x1cVar;
        boolean z7;
        c07 c07Var2;
        long j4;
        a2c a2cVar3;
        long j5;
        long j6;
        int i4;
        a2c a2cVar4;
        w94 w94Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        a2c a2cVar5;
        w57 w57Var2;
        nj9[] nj9VarArr;
        c07 c07Var3;
        boolean z12;
        long j7;
        long j8;
        eo8 eo8Var2 = this.Y;
        x94 x94Var = this.m0;
        c07 c07Var4 = this.H;
        int i6 = this.g0;
        boolean z13 = this.h0;
        z1c z1cVar2 = this.s;
        x1c x1cVar2 = this.w;
        boolean z14 = this.R;
        if (a2cVar.p()) {
            w57 w57Var3 = eo8.u;
            boolean z15 = (w57Var3.equals(eo8Var2.b) && eo8Var2.s == 0) ? false : true;
            a2cVar3 = a2cVar;
            w94Var = new w94(w57Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !eo8Var2.a.p() && !eo8Var2.a.g(eo8Var2.b.a, x1cVar2).f, 4);
        } else {
            w57 w57Var4 = eo8Var2.b;
            Object obj = w57Var4.a;
            a2c a2cVar6 = eo8Var2.a;
            if (a2cVar6.p() || a2cVar6.g(w57Var4.a, x1cVar2).f) {
                c07Var = c07Var4;
                z2 = true;
            } else {
                c07Var = c07Var4;
                z2 = false;
            }
            long j9 = (eo8Var2.b.c() || z2) ? eo8Var2.c : eo8Var2.s;
            if (x94Var != null) {
                w57Var = w57Var4;
                j = 1;
                a2cVar2 = a2cVar;
                Pair S = S(a2cVar2, x94Var, true, i6, z13, z1cVar2, x1cVar2);
                if (S == null) {
                    i = a2cVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = x94Var.c;
                    Object obj2 = S.first;
                    if (j10 == -9223372036854775807L) {
                        i = a2cVar2.g(obj2, x1cVar2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) S.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = eo8Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                z1cVar = z1cVar2;
                j2 = j11;
            } else {
                w57Var = w57Var4;
                j = 1;
                a2cVar2 = a2cVar;
                if (eo8Var2.a.p()) {
                    i = a2cVar2.a(z13);
                    z1cVar = z1cVar2;
                } else if (a2cVar2.b(obj) == -1) {
                    int T = T(z1cVar2, x1cVar2, i6, z13, obj, eo8Var2.a, a2cVar2);
                    z1cVar = z1cVar2;
                    a2cVar2 = a2cVar2;
                    x1cVar2 = x1cVar2;
                    if (T == -1) {
                        i3 = a2cVar2.a(z13);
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
                    z1cVar = z1cVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = a2cVar2.g(obj, x1cVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        eo8Var2.a.g(w57Var.a, x1cVar2);
                        if (eo8Var2.a.m(x1cVar2.c, z1cVar, 0L).m == eo8Var2.a.b(w57Var.a)) {
                            Pair i8 = a2cVar2.i(z1cVar, x1cVar2, a2cVar2.g(obj, x1cVar2).c, j9 + x1cVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (a2cVar2.g(obj, x1cVar2).d != -9223372036854775807L) {
                            j3 = gmc.j(j9, 0L, x1cVar2.d - 1);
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
                Pair i9 = a2cVar2.i(z1cVar, x1cVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                eo8Var = eo8Var2;
                x1cVar = x1cVar2;
                z7 = z14;
                c07Var2 = c07Var;
                j4 = -9223372036854775807L;
            } else {
                eo8Var = eo8Var2;
                x1cVar = x1cVar2;
                z7 = z14;
                c07Var2 = c07Var;
                j4 = j2;
            }
            Object obj3 = obj;
            w57 u = c07Var2.u(eo8Var, a2cVar, obj3, j2, z7, z2);
            eo8 eo8Var3 = eo8Var;
            a2cVar3 = a2cVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = w57Var.e) != i2 && i10 >= i5);
            boolean equals = w57Var.a.equals(obj3);
            boolean z17 = equals && !w57Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = w57Var.a;
                int i11 = w57Var.b;
                if (obj4.equals(u.a)) {
                    a2cVar3.g(u.a, x1cVar);
                    if (w57Var.c()) {
                        x1cVar.g(i11);
                    }
                    if (u.c()) {
                        x1cVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = w57Var;
            }
            if (!u.c()) {
                if (equals && w57Var.c()) {
                    a2cVar3.g(obj3, x1cVar).getClass();
                    fa a = ha.c.a(w57Var.b);
                    a.getClass();
                    long j12 = eo8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = w57Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = a2cVar3.g(obj3, x1cVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(w57Var)) {
                j6 = j4;
                j5 = eo8Var3.s;
            } else {
                a2cVar3.g(u.a, x1cVar);
                if (u.c == x1cVar.e(u.b)) {
                    ha haVar = ha.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(eo8Var3.b) && j5 == eo8Var3.s) ? false : true;
            int i14 = a2cVar3.b(eo8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = eo8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            a2c a2cVar7 = obj6;
            if (equals2) {
                a2cVar7 = obj6;
                if (u.b != -1) {
                    a2cVar3.g(u.a, x1cVar).getClass();
                    fa a2 = ha.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        a2cVar7 = i15;
                    }
                    i4 = 0;
                    a2cVar4 = i15;
                    w94Var = new w94(u, j5, j6, z3, z4, z5, z18, (z18 || !z || eo8Var3.a.p() || eo8Var3.a.g(eo8Var3.b.a, x1cVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            a2cVar4 = a2cVar7;
            w94Var = new w94(u, j5, j6, z3, z4, z5, z18, (z18 || !z || eo8Var3.a.p() || eo8Var3.a.g(eo8Var3.b.a, x1cVar).f) ? false : true, i4);
        }
        w57 w57Var5 = w94Var.a;
        long j14 = w94Var.b;
        try {
            if (w94Var.e) {
                if (this.Y.e != 1) {
                    o0(4);
                }
                O(false, false, false, true);
            }
            nj9[] nj9VarArr2 = this.a;
            int length = nj9VarArr2.length;
            int i17 = 0;
            a2c a2cVar8 = a2cVar4;
            while (i17 < length) {
                nj9 nj9Var = nj9VarArr2[i17];
                ei0 ei0Var = nj9Var.a;
                boolean equals3 = ei0Var.G.equals(a2cVar3);
                if (equals3 == 0) {
                    ei0Var.G = a2cVar3;
                    ei0Var.J();
                    ei0Var.z();
                }
                ei0 ei0Var2 = nj9Var.c;
                if (ei0Var2 != null && !ei0Var2.G.equals(a2cVar3)) {
                    ei0Var2.G = a2cVar3;
                    ei0Var2.J();
                    ei0Var2.z();
                }
                i17++;
                a2cVar8 = equals3;
            }
            try {
                if (w94Var.g) {
                    a2c a2cVar9 = a2cVar3;
                    if (!a2cVar9.p()) {
                        try {
                            for (a07 a07Var = this.H.i; a07Var != null; a07Var = a07Var.m) {
                                if (a07Var.g.a.equals(w57Var5)) {
                                    a07Var.g = this.H.l(a2cVar9, a07Var.g);
                                }
                            }
                            w57Var2 = w57Var5;
                            try {
                                j14 = X(w57Var2, j14, z(), w94Var.d);
                                eo8 eo8Var4 = this.Y;
                                w57 w57Var6 = w57Var2;
                                C0(a2cVar, w57Var6, eo8Var4.a, eo8Var4.b, !w94Var.f ? j14 : -9223372036854775807L, false);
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
                                    this.Y = x(w57Var6, j8, j15, j7, z12, w94Var.i);
                                }
                                P();
                                R(a2cVar, this.Y.a);
                                this.Y = this.Y.j(a2cVar);
                                if (!a2cVar.p()) {
                                    this.m0 = null;
                                }
                                t(false);
                                this.h.h(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                a2cVar5 = a2cVar9;
                                eo8 eo8Var5 = this.Y;
                                a2c a2cVar10 = eo8Var5.a;
                                w57 w57Var7 = eo8Var5.b;
                                w57 w57Var8 = w57Var2;
                                C0(a2cVar5, w57Var8, a2cVar10, w57Var7, !w94Var.f ? j14 : -9223372036854775807L, false);
                                if (!w94Var.g) {
                                }
                                long j16 = w94Var.c;
                                boolean z19 = w94Var.h;
                                this.Y = x(w57Var8, j14, j16, !z19 ? j14 : this.Y.d, z19, w94Var.i);
                                P();
                                R(a2cVar5, this.Y.a);
                                this.Y = this.Y.j(a2cVar5);
                                if (!a2cVar5.p()) {
                                }
                                t(false);
                                this.h.h(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            w57Var2 = w57Var5;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i18 = 0;
                        while (true) {
                            nj9VarArr = this.a;
                            if (i18 >= nj9VarArr.length) {
                                break;
                            }
                            jArr[i18] = n(this.H.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[nj9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            c07Var3 = this.H;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = n(c07Var3.k[i19], i19);
                            i19++;
                        }
                        int x = c07Var3.x(a2cVar3, this.n0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            V(false);
                        } else if ((x & 2) != 0) {
                            g();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        a2cVar8 = a2cVar3;
                        a2cVar5 = a2cVar8;
                        w57Var2 = w57Var5;
                        eo8 eo8Var52 = this.Y;
                        a2c a2cVar102 = eo8Var52.a;
                        w57 w57Var72 = eo8Var52.b;
                        w57 w57Var82 = w57Var2;
                        C0(a2cVar5, w57Var82, a2cVar102, w57Var72, !w94Var.f ? j14 : -9223372036854775807L, false);
                        if (!w94Var.g || w94Var.c != this.Y.c) {
                            long j162 = w94Var.c;
                            boolean z192 = w94Var.h;
                            this.Y = x(w57Var82, j14, j162, !z192 ? j14 : this.Y.d, z192, w94Var.i);
                        }
                        P();
                        R(a2cVar5, this.Y.a);
                        this.Y = this.Y.j(a2cVar5);
                        if (!a2cVar5.p()) {
                            this.m0 = null;
                        }
                        t(false);
                        this.h.h(2);
                        throw th;
                    }
                }
                w57Var2 = w57Var5;
                eo8 eo8Var42 = this.Y;
                w57 w57Var62 = w57Var2;
                C0(a2cVar, w57Var62, eo8Var42.a, eo8Var42.b, !w94Var.f ? j14 : -9223372036854775807L, false);
                if (!w94Var.g) {
                }
                long j152 = w94Var.c;
                z12 = w94Var.h;
                if (z12) {
                }
                this.Y = x(w57Var62, j8, j152, j7, z12, w94Var.i);
                P();
                R(a2cVar, this.Y.a);
                this.Y = this.Y.j(a2cVar);
                if (!a2cVar.p()) {
                }
                t(false);
                this.h.h(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            a2cVar5 = a2cVar3;
        }
    }

    public final void u0() {
        a07 a07Var = this.H.i;
        if (a07Var == null) {
            return;
        }
        ccc cccVar = a07Var.o;
        int i = 0;
        while (true) {
            nj9[] nj9VarArr = this.a;
            if (i >= nj9VarArr.length) {
                return;
            }
            if (cccVar.q(i)) {
                nj9VarArr[i].p();
            }
            i++;
        }
    }

    public final void v(zz6 zz6Var) {
        a07 a07Var;
        y94 y94Var;
        c07 c07Var = this.H;
        a07 a07Var2 = c07Var.l;
        bf3 bf3Var = this.y;
        if (a07Var2 == null || a07Var2.a != zz6Var) {
            int i = 0;
            while (true) {
                if (i >= c07Var.q.size()) {
                    a07Var = null;
                    break;
                }
                a07Var = (a07) c07Var.q.get(i);
                if (a07Var.a == zz6Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (a07Var != null) {
                a7f.p(!a07Var.e);
                float f = bf3Var.e().a;
                eo8 eo8Var = this.Y;
                a07Var.f(f, eo8Var.a, eo8Var.l);
                a07 a07Var3 = c07Var.m;
                if (a07Var3 == null || a07Var3.a != zz6Var) {
                    return;
                }
                D();
                return;
            }
            return;
        }
        a07Var2.getClass();
        if (!a07Var2.e) {
            float f2 = bf3Var.e().a;
            eo8 eo8Var2 = this.Y;
            a07Var2.f(f2, eo8Var2.a, eo8Var2.l);
        }
        y0(a07Var2.g.a, a07Var2.o);
        if (a07Var2 == c07Var.i) {
            Q(a07Var2.g.b, true);
            a7f.p(!z());
            k(c07Var.d().e(), new boolean[this.a.length]);
            a0(a07Var2);
            eo8 eo8Var3 = this.Y;
            w57 w57Var = eo8Var3.b;
            long j = a07Var2.g.b;
            y94Var = this;
            y94Var.Y = x(w57Var, j, eo8Var3.c, j, false, 5);
        } else {
            y94Var = this;
        }
        y94Var.C();
    }

    public final void v0(boolean z, boolean z2) {
        O(z || !this.i0, false, true, false);
        this.Z.a(z2 ? 1 : 0);
        af3 af3Var = this.f;
        ConcurrentHashMap concurrentHashMap = af3Var.o;
        zo8 zo8Var = this.L;
        ze3 ze3Var = (ze3) concurrentHashMap.get(zo8Var);
        if (ze3Var != null) {
            int i = ze3Var.a - 1;
            ze3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(zo8Var);
                af3Var.d();
            }
        }
        this.Q.c(1, this.Y.l);
        o0(1);
    }

    public final void w(fo8 fo8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.Z.a(1);
            }
            this.Y = this.Y.g(fo8Var);
        }
        float f2 = fo8Var.a;
        a07 a07Var = this.H.i;
        while (true) {
            i = 0;
            if (a07Var == null) {
                break;
            }
            aa4[] aa4VarArr = (aa4[]) a07Var.o.d;
            int length = aa4VarArr.length;
            while (i < length) {
                aa4 aa4Var = aa4VarArr[i];
                if (aa4Var != null) {
                    aa4Var.q(f2);
                }
                i++;
            }
            a07Var = a07Var.m;
        }
        nj9[] nj9VarArr = this.a;
        int length2 = nj9VarArr.length;
        while (i < length2) {
            nj9 nj9Var = nj9VarArr[i];
            float f3 = fo8Var.a;
            nj9Var.a.E(f, f3);
            ei0 ei0Var = nj9Var.c;
            if (ei0Var != null) {
                ei0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        bf3 bf3Var = this.y;
        bf3Var.b = false;
        gh2 gh2Var = (gh2) bf3Var.c;
        if (gh2Var.c) {
            gh2Var.a(gh2Var.f());
            gh2Var.c = false;
        }
        for (nj9 nj9Var : this.a) {
            ei0 ei0Var = nj9Var.c;
            ei0 ei0Var2 = nj9Var.a;
            if (nj9.k(ei0Var2)) {
                nj9.b(ei0Var2);
            }
            if (ei0Var != null && ei0Var.n != 0) {
                nj9.b(ei0Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final eo8 x(w57 w57Var, long j, long j2, long j3, boolean z, int i) {
        fi9 fi9Var;
        a07 a07Var;
        boolean z2;
        this.q0 = (!this.q0 && j == this.Y.s && w57Var.equals(this.Y.b)) ? false : true;
        P();
        eo8 eo8Var = this.Y;
        tbc tbcVar = eo8Var.h;
        ccc cccVar = eo8Var.i;
        List list = eo8Var.j;
        if (this.I.l) {
            a07 a07Var2 = this.H.i;
            if (a07Var2 == null) {
                tbcVar = tbc.d;
                cccVar = this.e;
            } else {
                tbcVar = a07Var2.n;
                cccVar = a07Var2.o;
            }
            aa4[] aa4VarArr = (aa4[]) cccVar.d;
            tu5 tu5Var = new tu5(4);
            boolean z3 = false;
            for (aa4 aa4Var : aa4VarArr) {
                if (aa4Var != null) {
                    hm7 hm7Var = aa4Var.i(0).m;
                    if (hm7Var == null) {
                        tu5Var.c(new hm7(new fm7[0]));
                    } else {
                        tu5Var.c(hm7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                fi9Var = tu5Var.f();
            } else {
                uu5 uu5Var = wu5.b;
                fi9Var = fi9.e;
            }
            list = fi9Var;
            if (a07Var2 != null) {
                b07 b07Var = a07Var2.g;
                if (b07Var.d != j2) {
                    a07Var2.g = b07Var.a(j2);
                }
            }
            nj9[] nj9VarArr = this.a;
            if (!z() && (a07Var = this.H.i) != null) {
                ccc cccVar2 = a07Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= nj9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (cccVar2.q(i2)) {
                        if (nj9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((mj9[]) cccVar2.c)[i2].a != 0) {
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
        } else if (!w57Var.equals(eo8Var.b)) {
            tbcVar = tbc.d;
            cccVar = this.e;
            uu5 uu5Var2 = wu5.b;
            list = fi9.e;
        }
        ccc cccVar3 = cccVar;
        List list2 = list;
        tbc tbcVar2 = tbcVar;
        if (z) {
            v94 v94Var = this.Z;
            if (!v94Var.d || v94Var.e == 5) {
                v94Var.a = true;
                v94Var.d = true;
                v94Var.e = i;
            } else {
                a7f.f(i == 5);
            }
        }
        eo8 eo8Var2 = this.Y;
        return eo8Var2.d(w57Var, j, j2, j3, o(eo8Var2.q), tbcVar2, cccVar3, list2);
    }

    public final void x0() {
        a07 a07Var = this.H.l;
        boolean z = this.f0 || (a07Var != null && a07Var.a.d());
        eo8 eo8Var = this.Y;
        if (z != eo8Var.g) {
            this.Y = eo8Var.b(z);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(w57 w57Var, ccc cccVar) {
        boolean z;
        int length;
        int i;
        a07 a07Var = this.H.l;
        a07Var.getClass();
        o(a07Var.d());
        if (t0(this.Y.a, a07Var.g.a)) {
            long j = this.J.h;
        }
        a2c a2cVar = this.Y.a;
        float f = this.y.e().a;
        boolean z2 = this.Y.l;
        aa4[] aa4VarArr = (aa4[]) cccVar.d;
        af3 af3Var = this.f;
        af3Var.getClass();
        av5 av5Var = af3Var.n;
        zo8 zo8Var = this.L;
        Integer num = (Integer) av5Var.get(zo8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? -1 : num.intValue();
        ze3 ze3Var = (ze3) af3Var.o.get(zo8Var);
        ze3Var.getClass();
        if (intValue == -1) {
            cz6 cz6Var = a2cVar.m(a2cVar.g(w57Var.a, af3Var.b).c, af3Var.a, 0L).b.b;
            if (cz6Var != null) {
                String scheme = cz6Var.a.getScheme();
                if (TextUtils.isEmpty(scheme) || af3.q.contains(scheme)) {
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
                                        fd8.h();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = gmc.i(i2, 13107200, 210239488);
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
        ze3Var.c = intValue;
        af3Var.d();
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            c07 c07Var = this.H;
            if (c07Var.i != c07Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        this.Z.a(1);
        j67 j67Var = this.I;
        j67Var.getClass();
        ArrayList arrayList = j67Var.c;
        a7f.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        a7f.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((i67) arrayList.get(i3)).a.t((hz6) list.get(i3 - i));
        }
        u(j67Var.b(), false);
    }
}
