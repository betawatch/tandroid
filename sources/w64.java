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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class w64 implements Handler.Callback, gv6, jmf {
    public static final long A0 = ojf.n0(10000);
    public final ArrayList H;
    public final peb I;
    public final c64 J;
    public final kv6 K;
    public final p17 L;
    public final zb3 M;
    public final short N;
    public final yi8 O;
    public final boolean P;
    public final p93 Q;
    public final reb R;
    public final boolean S;
    public final s10 T;
    public boolean U;
    public ry9 V;
    public yu9 W;
    public boolean X;
    public boolean Y;
    public v64 Z;
    public final lb9[] a;
    public int a0;
    public final ni0[] b;
    public ci8 b0;
    public final boolean[] c;
    public t64 c0;
    public final md3 d;
    public boolean d0;
    public final hm6 e;
    public boolean e0;
    public final bc3 f;
    public boolean f0;
    public boolean g0;
    public final reb h;
    public long h0;
    public boolean i0;
    public int j0;
    public boolean k0;
    public boolean l0;
    public boolean m0;
    public final gti n;
    public boolean n0;
    public int o0;
    public v64 p0;
    public long q0;
    public final Looper r;
    public long r0;
    public final cze s;
    public int s0;
    public boolean t0;
    public v54 u0;
    public long v0;
    public final aze w;
    public x54 w0;
    public final long x;
    public long x0;
    public final cc3 y;
    public boolean y0;
    public float z0;

    /* JADX WARN: Type inference failed for: r9v5, types: [int, short] */
    public w64(Context context, ni0[] ni0VarArr, ni0[] ni0VarArr2, md3 md3Var, hm6 hm6Var, bc3 bc3Var, aa3 aa3Var, int i, boolean z, p93 p93Var, ry9 ry9Var, zb3 zb3Var, long j, boolean z2, Looper looper, peb pebVar, c64 c64Var, yi8 yi8Var, final jmf jmfVar, boolean z3) {
        x54 x54Var = x54.a;
        this.x0 = -9223372036854775807L;
        this.J = c64Var;
        this.d = md3Var;
        this.e = hm6Var;
        this.f = bc3Var;
        this.j0 = i;
        this.k0 = z;
        this.V = ry9Var;
        this.M = zb3Var;
        this.N = (int) j;
        this.e0 = false;
        this.P = z2;
        this.I = pebVar;
        this.O = yi8Var;
        this.w0 = x54Var;
        this.Q = p93Var;
        this.z0 = 1.0f;
        this.W = yu9.b;
        this.U = z3;
        this.v0 = -9223372036854775807L;
        this.h0 = -9223372036854775807L;
        this.x = bc3Var.n;
        zye zyeVar = dze.a;
        ci8 k = ci8.k(hm6Var);
        this.b0 = k;
        this.c0 = new t64(k);
        this.b = new ni0[ni0VarArr.length];
        this.c = new boolean[ni0VarArr.length];
        md3Var.getClass();
        this.a = new lb9[ni0VarArr.length];
        boolean z4 = false;
        for (int i2 = 0; i2 < ni0VarArr.length; i2++) {
            ni0 ni0Var = ni0VarArr[i2];
            ni0Var.e = i2;
            ni0Var.f = yi8Var;
            ni0Var.h = pebVar;
            this.b[i2] = ni0Var;
            ni0 ni0Var2 = this.b[i2];
            synchronized (ni0Var2.a) {
                ni0Var2.M = md3Var;
            }
            ni0 ni0Var3 = ni0VarArr2[i2];
            if (ni0Var3 != null) {
                ni0Var3.e = i2;
                ni0Var3.f = yi8Var;
                ni0Var3.h = pebVar;
                z4 = true;
            }
            this.a[i2] = new lb9(ni0VarArr[i2], ni0Var3, i2);
        }
        this.S = z4;
        this.y = new cc3(this, pebVar);
        this.H = new ArrayList();
        this.s = new cze();
        this.w = new aze();
        d7i.q(md3Var.a == null);
        md3Var.a = this;
        md3Var.b = aa3Var;
        md3Var.g = md3Var.f;
        this.t0 = true;
        reb a = pebVar.a(looper, null);
        this.R = a;
        this.K = new kv6(p93Var, a, new ur3((Object) this, (byte) 17), ni0VarArr.length);
        this.L = new p17(this, p93Var, a, yi8Var, aa3Var);
        gti gtiVar = new gti((byte) 3);
        this.n = gtiVar;
        Looper p = gtiVar.p();
        this.r = p;
        reb a2 = pebVar.a(p, this);
        this.h = a2;
        this.T = new s10(context, p, this);
        a2.c(35, new jmf() { // from class: o64
            @Override // jmf
            public final void b(long j2, long j3, wo4 wo4Var, MediaFormat mediaFormat) {
                jmfVar.b(j2, j3, wo4Var, mediaFormat);
                w64.this.b(j2, j3, wo4Var, mediaFormat);
            }
        }).b();
        a2.c(39, new p64(this)).b();
    }

    public static Pair S(dze dzeVar, v64 v64Var, boolean z, int i, boolean z2, cze czeVar, aze azeVar) {
        int T;
        dze dzeVar2 = v64Var.a;
        if (dzeVar.p()) {
            return null;
        }
        dze dzeVar3 = dzeVar2.p() ? dzeVar : dzeVar2;
        try {
            Pair i2 = dzeVar3.i(czeVar, azeVar, v64Var.b, v64Var.c);
            if (!dzeVar.equals(dzeVar3)) {
                if (dzeVar.b(i2.first) == -1) {
                    if (!z || (T = T(czeVar, azeVar, i, z2, i2.first, dzeVar3, dzeVar)) == -1) {
                        return null;
                    }
                    return dzeVar.i(czeVar, azeVar, T, -9223372036854775807L);
                }
                if (dzeVar3.g(i2.first, azeVar).f && dzeVar3.m(azeVar.c, czeVar, 0L).m == dzeVar3.b(i2.first)) {
                    return dzeVar.i(czeVar, azeVar, dzeVar.g(i2.first, azeVar).c, v64Var.c);
                }
            }
            return i2;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static int T(cze czeVar, aze azeVar, int i, boolean z, Object obj, dze dzeVar, dze dzeVar2) {
        cze czeVar2 = czeVar;
        dze dzeVar3 = dzeVar;
        Object obj2 = dzeVar3.m(dzeVar3.g(obj, azeVar).c, czeVar, 0L).a;
        for (int i2 = 0; i2 < dzeVar2.o(); i2++) {
            if (dzeVar2.m(i2, czeVar, 0L).a.equals(obj2)) {
                return i2;
            }
        }
        int b = dzeVar3.b(obj);
        int h = dzeVar3.h();
        int i3 = -1;
        int i4 = 0;
        while (i4 < h && i3 == -1) {
            dze dzeVar4 = dzeVar3;
            int d = dzeVar4.d(b, azeVar, czeVar2, i, z);
            if (d == -1) {
                break;
            }
            i3 = dzeVar2.b(dzeVar4.l(d));
            i4++;
            dzeVar3 = dzeVar4;
            b = d;
            czeVar2 = czeVar;
        }
        if (i3 == -1) {
            return -1;
        }
        return dzeVar2.f(i3, azeVar, false).c;
    }

    public static boolean y(iv6 iv6Var) {
        if (iv6Var != null) {
            try {
                jn6 jn6Var = iv6Var.a;
                if (iv6Var.e) {
                    for (ss9 ss9Var : iv6Var.c) {
                        if (ss9Var != null) {
                            ss9Var.e();
                        }
                    }
                } else {
                    jn6Var.k();
                }
                if ((!iv6Var.e ? 0L : jn6Var.h()) != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    public final boolean A(int i, c17 c17Var) {
        kv6 kv6Var = this.K;
        iv6 iv6Var = kv6Var.k[i];
        if (iv6Var == null || !iv6Var.g.a.equals(c17Var)) {
            return false;
        }
        return this.a[i].h(kv6Var.k[i]);
    }

    public final void A0(int i, int i2, int i3, boolean z) {
        boolean z2 = z && i != -1;
        if (i == -1) {
            i3 = 2;
        } else if (i3 == 2) {
            i3 = 1;
        }
        boolean z3 = this.X;
        if (i == 0) {
            i2 = 1;
        } else if (i2 == 1) {
            i2 = z3 ? 4 : 0;
        }
        ci8 ci8Var = this.b0;
        if (ci8Var.l == z2 && ci8Var.n == i2 && ci8Var.m == i3) {
            return;
        }
        this.b0 = ci8Var.e(i3, i2, z2);
        D0(false, false);
        kv6 kv6Var = this.K;
        for (iv6 iv6Var = kv6Var.i; iv6Var != null; iv6Var = iv6Var.m) {
            for (z64 z64Var : (z64[]) iv6Var.o.d) {
                if (z64Var != null) {
                    z64Var.h(z2);
                }
            }
        }
        if (!s0()) {
            w0();
            B0();
            ci8 ci8Var2 = this.b0;
            if (ci8Var2.p) {
                this.b0 = ci8Var2.i(false);
            }
            kv6Var.r(this.q0);
            return;
        }
        int i4 = this.b0.e;
        reb rebVar = this.h;
        if (i4 != 3) {
            if (i4 == 2) {
                rebVar.j(2);
            }
        } else {
            cc3 cc3Var = this.y;
            cc3Var.b = true;
            ((ke2) cc3Var.c).b();
            u0();
            rebVar.j(2);
        }
    }

    public final boolean B() {
        iv6 iv6Var = this.K.i;
        long j = iv6Var.g.e;
        if (iv6Var.e) {
            return j == -9223372036854775807L || this.b0.s < j || !s0();
        }
        return false;
    }

    public final void B0() {
        long j;
        float f;
        long k;
        iv6 iv6Var = this.K.i;
        if (iv6Var != null) {
            long p = iv6Var.e ? iv6Var.a.p() : -9223372036854775807L;
            if (p != -9223372036854775807L) {
                if (!iv6Var.g()) {
                    this.K.s(iv6Var);
                    f();
                    t(false);
                    C();
                }
                Q(p, true);
                if (p != this.b0.s) {
                    ci8 ci8Var = this.b0;
                    this.b0 = x(ci8Var.b, p, ci8Var.c, p, true, 5);
                }
            } else {
                cc3 cc3Var = this.y;
                boolean z = z();
                ke2 ke2Var = (ke2) cc3Var.c;
                ni0 ni0Var = (ni0) cc3Var.e;
                if (ni0Var == null || ni0Var.l() || ((z && ((ni0) cc3Var.e).n != 2) || (!((ni0) cc3Var.e).m() && (z || ((ni0) cc3Var.e).k())))) {
                    cc3Var.a = true;
                    if (cc3Var.b) {
                        ke2Var.b();
                    }
                } else {
                    go6 go6Var = (go6) cc3Var.f;
                    go6Var.getClass();
                    long r = go6Var.r();
                    if (cc3Var.a) {
                        if (r >= ke2Var.r()) {
                            cc3Var.a = false;
                            if (cc3Var.b) {
                                ke2Var.b();
                            }
                        } else if (ke2Var.c) {
                            ke2Var.a(ke2Var.r());
                            ke2Var.c = false;
                        }
                    }
                    ke2Var.a(r);
                    di8 g = go6Var.g();
                    if (!g.equals((di8) ke2Var.e)) {
                        ke2Var.e(g);
                        ((w64) cc3Var.d).h.c(16, g).b();
                    }
                }
                long r2 = cc3Var.r();
                this.q0 = r2;
                long j2 = r2 - iv6Var.p;
                long j3 = this.b0.s;
                if (!this.H.isEmpty() && !this.b0.b.c()) {
                    if (this.t0) {
                        this.t0 = false;
                    }
                    ci8 ci8Var2 = this.b0;
                    ci8Var2.a.b(ci8Var2.b.a);
                    int min = Math.min(this.s0, this.H.size());
                    if (min > 0 && this.H.get(min - 1) != null) {
                        o7f.e();
                        return;
                    } else {
                        if (min < this.H.size() && this.H.get(min) != null) {
                            o7f.e();
                            return;
                        }
                        this.s0 = min;
                    }
                }
                if (this.y.t()) {
                    boolean z2 = !this.c0.d;
                    ci8 ci8Var3 = this.b0;
                    this.b0 = x(ci8Var3.b, j2, ci8Var3.c, j2, z2, 6);
                } else {
                    ci8 ci8Var4 = this.b0;
                    ci8Var4.s = j2;
                    ci8Var4.t = SystemClock.elapsedRealtime();
                }
            }
            this.b0.q = this.K.l.d();
            ci8 ci8Var5 = this.b0;
            ci8Var5.r = o(ci8Var5.q);
            ci8 ci8Var6 = this.b0;
            if (ci8Var6.l && ci8Var6.e == 3 && t0(ci8Var6.a, ci8Var6.b)) {
                ci8 ci8Var7 = this.b0;
                float f2 = 1.0f;
                if (ci8Var7.o.a == 1.0f) {
                    zb3 zb3Var = this.M;
                    long k2 = k(ci8Var7.a, ci8Var7.b.a, ci8Var7.s);
                    long j4 = this.b0.r;
                    if (zb3Var.c != -9223372036854775807L) {
                        long j5 = k2 - j4;
                        long j6 = zb3Var.m;
                        if (j6 == -9223372036854775807L) {
                            zb3Var.m = j5;
                            zb3Var.n = 0L;
                        } else {
                            zb3Var.m = Math.max(j5, (long) ((j5 * 9.999871E-4f) + (j6 * 0.999f)));
                            zb3Var.n = (long) ((9.999871E-4f * Math.abs(j5 - r9)) + (zb3Var.n * 0.999f));
                        }
                        if (zb3Var.l != -9223372036854775807L) {
                            j = 1000;
                            if (SystemClock.elapsedRealtime() - zb3Var.l < 1000) {
                                f2 = zb3Var.k;
                            }
                        } else {
                            j = 1000;
                        }
                        zb3Var.l = SystemClock.elapsedRealtime();
                        long j7 = (zb3Var.n * 3) + zb3Var.m;
                        if (zb3Var.h > j7) {
                            float X = ojf.X(j);
                            f = 1.0E-7f;
                            long[] jArr = {j7, zb3Var.e, zb3Var.h - (((long) ((zb3Var.k - 1.0f) * X)) + ((long) ((zb3Var.i - 1.0f) * X)))};
                            k = jArr[0];
                            for (int i = 1; i < 3; i++) {
                                long j8 = jArr[i];
                                if (j8 > k) {
                                    k = j8;
                                }
                            }
                            zb3Var.h = k;
                        } else {
                            f = 1.0E-7f;
                            k = ojf.k(k2 - ((long) (Math.max(0.0f, zb3Var.k - 1.0f) / 1.0E-7f)), zb3Var.h, j7);
                            zb3Var.h = k;
                            long j9 = zb3Var.g;
                            if (j9 != -9223372036854775807L && k > j9) {
                                zb3Var.h = j9;
                                k = j9;
                            }
                        }
                        long j10 = k2 - k;
                        if (Math.abs(j10) < zb3Var.a) {
                            zb3Var.k = 1.0f;
                        } else {
                            f2 = ojf.i((f * j10) + 1.0f, zb3Var.j, zb3Var.i);
                            zb3Var.k = f2;
                        }
                    }
                    if (this.y.g().a != f2) {
                        di8 di8Var = new di8(f2, this.b0.o.b);
                        this.h.i(16);
                        this.y.e(di8Var);
                        w(this.b0.o, this.y.g().a, false, false);
                    }
                }
            }
        }
    }

    public final void C() {
        boolean c;
        if (y(this.K.l)) {
            iv6 iv6Var = this.K.l;
            long o = o(!iv6Var.e ? 0L : iv6Var.a.h());
            iv6 iv6Var2 = this.K.i;
            long j = t0(this.b0.a, iv6Var.g.a) ? this.M.h : -9223372036854775807L;
            yi8 yi8Var = this.O;
            dze dzeVar = this.b0.a;
            c17 c17Var = iv6Var.g.a;
            float f = this.y.g().a;
            boolean z = this.b0.l;
            ob6 ob6Var = new ob6(yi8Var, dzeVar, c17Var, o, f, this.g0, j);
            c = this.f.c(ob6Var);
            iv6 iv6Var3 = this.K.i;
            if (!c && iv6Var3.e && o < 500000 && this.x > 0) {
                iv6Var3.a.m(this.b0.s);
                c = this.f.c(ob6Var);
            }
        } else {
            c = false;
        }
        this.i0 = c;
        if (c) {
            iv6 iv6Var4 = this.K.l;
            iv6Var4.getClass();
            fc6 fc6Var = new fc6();
            fc6Var.a = this.q0 - iv6Var4.p;
            float f2 = this.y.g().a;
            d7i.f(f2 > 0.0f || f2 == -3.4028235E38f);
            fc6Var.b = f2;
            long j2 = this.h0;
            d7i.f(j2 >= 0 || j2 == -9223372036854775807L);
            fc6Var.c = j2;
            gc6 gc6Var = new gc6(fc6Var);
            d7i.q(iv6Var4.m == null);
            iv6Var4.a.s(gc6Var);
        }
        x0();
    }

    public final void C0(dze dzeVar, c17 c17Var, dze dzeVar2, c17 c17Var2, long j, boolean z) {
        boolean t0 = t0(dzeVar, c17Var);
        Object obj = c17Var.a;
        if (!t0) {
            di8 di8Var = c17Var.c() ? di8.d : this.b0.o;
            cc3 cc3Var = this.y;
            if (cc3Var.g().equals(di8Var)) {
                return;
            }
            this.h.i(16);
            cc3Var.e(di8Var);
            w(this.b0.o, di8Var.a, false, false);
            return;
        }
        aze azeVar = this.w;
        int i = dzeVar.g(obj, azeVar).c;
        cze czeVar = this.s;
        dzeVar.n(i, czeVar);
        ju6 ju6Var = czeVar.i;
        String str = ojf.a;
        zb3 zb3Var = this.M;
        zb3Var.getClass();
        zb3Var.c = ojf.X(ju6Var.a);
        zb3Var.f = ojf.X(ju6Var.b);
        zb3Var.g = ojf.X(ju6Var.c);
        float f = ju6Var.d;
        if (f == -3.4028235E38f) {
            f = 0.97f;
        }
        zb3Var.j = f;
        float f2 = ju6Var.e;
        if (f2 == -3.4028235E38f) {
            f2 = 1.03f;
        }
        zb3Var.i = f2;
        if (f == 1.0f && f2 == 1.0f) {
            zb3Var.c = -9223372036854775807L;
        }
        zb3Var.a();
        if (j != -9223372036854775807L) {
            zb3Var.d = k(dzeVar, obj, j);
            zb3Var.a();
            return;
        }
        if (!Objects.equals(!dzeVar2.p() ? dzeVar2.m(dzeVar2.g(c17Var2.a, azeVar).c, czeVar, 0L).a : null, czeVar.a) || z) {
            zb3Var.d = -9223372036854775807L;
            zb3Var.a();
        }
    }

    public final void D() {
        kv6 kv6Var = this.K;
        kv6Var.p();
        iv6 iv6Var = kv6Var.m;
        if (iv6Var != null) {
            jn6 jn6Var = iv6Var.a;
            if ((!iv6Var.d || iv6Var.e) && !jn6Var.d()) {
                dze dzeVar = this.b0.a;
                if (iv6Var.e) {
                    jn6Var.t();
                }
                Iterator it = this.f.p.values().iterator();
                while (it.hasNext()) {
                    if (((ac3) it.next()).b) {
                        return;
                    }
                }
                if (!iv6Var.d) {
                    long j = iv6Var.g.b;
                    iv6Var.d = true;
                    jn6Var.q(this, j);
                    return;
                }
                fc6 fc6Var = new fc6();
                fc6Var.a = this.q0 - iv6Var.p;
                float f = this.y.g().a;
                d7i.f(f > 0.0f || f == -3.4028235E38f);
                fc6Var.b = f;
                long j2 = this.h0;
                d7i.f(j2 >= 0 || j2 == -9223372036854775807L);
                fc6Var.c = j2;
                gc6 gc6Var = new gc6(fc6Var);
                d7i.q(iv6Var.m == null);
                jn6Var.s(gc6Var);
            }
        }
    }

    public final void D0(boolean z, boolean z2) {
        long j;
        this.g0 = z;
        if (!z || z2) {
            j = -9223372036854775807L;
        } else {
            this.I.getClass();
            j = SystemClock.elapsedRealtime();
        }
        this.h0 = j;
    }

    public final void E(int i) {
        t64 t64Var = this.c0;
        ci8 ci8Var = this.b0;
        boolean z = t64Var.a | (t64Var.b != ci8Var);
        t64Var.a = z;
        t64Var.b = ci8Var;
        if (z) {
            if (!ci8Var.a.p()) {
                ci8 ci8Var2 = this.b0;
                boolean z2 = ci8Var2.a.b(ci8Var2.b.a) != -1;
                Locale locale = Locale.US;
                ci8 ci8Var3 = this.b0;
                d7i.p(String.format(locale, "periodUid %s not found in timeline %s with size %d triggered by msg %d", ci8Var3.b.a, ci8Var3.a.getClass().getName(), Integer.valueOf(this.b0.a.o()), Integer.valueOf(i)), z2);
            }
            t64 t64Var2 = this.c0;
            m64 m64Var = this.J.b;
            m64Var.j.f(new yw3(m64Var, t64Var2, (byte) 10));
            this.c0 = new t64(this.b0);
        }
    }

    public final void F(int i) {
        lb9 lb9Var = this.a[i];
        try {
            iv6 iv6Var = this.K.i;
            iv6Var.getClass();
            ni0 d = lb9Var.d(iv6Var);
            d.getClass();
            ss9 ss9Var = d.r;
            ss9Var.getClass();
            ss9Var.e();
        } catch (IOException | RuntimeException e) {
            byte b = lb9Var.a.b;
            if (b != 3 && b != 5) {
                throw e;
            }
            hm6 hm6Var = this.K.i.o;
            dog.e("ExoPlayerImplInternal", "Disabling track due to error: ".concat(wo4.d(((z64[]) hm6Var.d)[i].n())), e);
            hm6 hm6Var2 = new hm6((kb9[]) ((kb9[]) hm6Var.c).clone(), (z64[]) ((z64[]) hm6Var.d).clone(), (w8f) hm6Var.e, (jv4) hm6Var.f);
            ((kb9[]) hm6Var2.c)[i] = null;
            ((z64[]) hm6Var2.d)[i] = null;
            g(i);
            iv6 iv6Var2 = this.K.i;
            iv6Var2.a(hm6Var2, this.b0.s, false, new boolean[iv6Var2.j.length]);
        }
    }

    public final void G(int i, boolean z) {
        boolean[] zArr = this.c;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.R.f(new n64((Object) this, i, z, (byte) 0));
        }
    }

    public final void H() {
        u(this.L.b(), true);
    }

    public final void I(s64 s64Var) {
        dze b;
        this.c0.a(1);
        int i = s64Var.a;
        int i2 = s64Var.b;
        int i3 = s64Var.c;
        jia jiaVar = s64Var.d;
        p17 p17Var = this.L;
        ArrayList arrayList = p17Var.c;
        d7i.f(i >= 0 && i <= i2 && i2 <= arrayList.size() && i3 >= 0);
        p17Var.k = jiaVar;
        if (i == i2 || i == i3) {
            b = p17Var.b();
        } else {
            int min = Math.min(i, i3);
            int max = Math.max(((i2 - i) + i3) - 1, i2 - 1);
            int i4 = ((o17) arrayList.get(min)).d;
            ojf.W(i, i2, i3, arrayList);
            while (min <= max) {
                o17 o17Var = (o17) arrayList.get(min);
                o17Var.d = i4;
                i4 += o17Var.a.o.e.o();
                min++;
            }
            b = p17Var.b();
        }
        u(b, false);
    }

    public final void J() {
        this.c0.a(1);
        O(false, false, false, true);
        bc3 bc3Var = this.f;
        ConcurrentHashMap concurrentHashMap = bc3Var.p;
        long id = Thread.currentThread().getId();
        long j = bc3Var.q;
        d7i.p("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j == -1 || j == id);
        bc3Var.q = id;
        yi8 yi8Var = this.O;
        ac3 ac3Var = (ac3) concurrentHashMap.get(yi8Var);
        if (ac3Var == null) {
            ac3 ac3Var2 = new ac3();
            ac3Var2.a = 1;
            concurrentHashMap.put(yi8Var, ac3Var2);
        } else {
            ac3Var.a++;
        }
        ac3 ac3Var3 = (ac3) concurrentHashMap.get(yi8Var);
        ac3Var3.getClass();
        Integer num = (Integer) bc3Var.o.get(yi8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? bc3Var.l : num.intValue();
        if (intValue == -1) {
            intValue = 13107200;
        }
        ac3Var3.c = intValue;
        ac3Var3.b = false;
        o0(this.b0.a.p() ? 4 : 2);
        ci8 ci8Var = this.b0;
        boolean z = ci8Var.l;
        A0(this.T.c(ci8Var.e, z), ci8Var.n, ci8Var.m, z);
        p17 p17Var = this.L;
        ArrayList arrayList = p17Var.c;
        d7i.q(!p17Var.l);
        for (int i = 0; i < arrayList.size(); i++) {
            o17 o17Var = (o17) arrayList.get(i);
            p17Var.e(o17Var);
            p17Var.h.add(o17Var);
        }
        p17Var.l = true;
        this.h.j(2);
    }

    public final void K(fr2 fr2Var) {
        vma vmaVar;
        try {
            O(true, false, true, false);
            L();
            bc3 bc3Var = this.f;
            yi8 yi8Var = this.O;
            ConcurrentHashMap concurrentHashMap = bc3Var.p;
            ac3 ac3Var = (ac3) concurrentHashMap.get(yi8Var);
            if (ac3Var != null) {
                int i = ac3Var.a - 1;
                ac3Var.a = i;
                if (i == 0) {
                    concurrentHashMap.remove(yi8Var);
                    bc3Var.d();
                }
            }
            if (bc3Var.p.isEmpty()) {
                bc3Var.q = -1L;
            }
            s10 s10Var = this.T;
            s10Var.c = null;
            s10Var.a();
            s10Var.b(0);
            md3 md3Var = this.d;
            if (md3Var.h != null) {
                d7i.p("DefaultTrackSelector is accessed on the wrong thread.", Thread.currentThread().equals(md3Var.h));
            }
            if (Build.VERSION.SDK_INT >= 32 && (vmaVar = md3Var.i) != null) {
                vmaVar.e();
                md3Var.i = null;
            }
            md3Var.a = null;
            md3Var.b = null;
            o0(1);
        } finally {
            this.h.h();
            this.n.r();
            fr2Var.e();
        }
    }

    public final void L() {
        for (int i = 0; i < this.a.length; i++) {
            ni0 ni0Var = this.b[i];
            synchronized (ni0Var.a) {
                ni0Var.M = null;
            }
            lb9 lb9Var = this.a[i];
            ni0 ni0Var2 = lb9Var.a;
            d7i.q(ni0Var2.n == 0);
            ni0Var2.s();
            lb9Var.e = false;
            ni0 ni0Var3 = lb9Var.c;
            if (ni0Var3 != null) {
                d7i.q(ni0Var3.n == 0);
                ni0Var3.s();
                lb9Var.f = false;
            }
        }
    }

    public final void M(int i, int i2, jia jiaVar) {
        this.c0.a(1);
        p17 p17Var = this.L;
        p17Var.getClass();
        d7i.f(i >= 0 && i <= i2 && i2 <= p17Var.c.size());
        p17Var.k = jiaVar;
        p17Var.f(i, i2);
        u(p17Var.b(), false);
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
        float f = this.y.g().a;
        kv6 kv6Var = this.K;
        iv6 iv6Var = kv6Var.i;
        iv6 f2 = kv6Var.f();
        hm6 hm6Var = null;
        iv6 iv6Var2 = iv6Var;
        boolean z2 = true;
        while (iv6Var2 != null && iv6Var2.e) {
            ci8 ci8Var = this.b0;
            hm6 j = iv6Var2.j(f, ci8Var.a, ci8Var.l);
            hm6 hm6Var2 = iv6Var2 == this.K.i ? j : hm6Var;
            hm6 hm6Var3 = iv6Var2.o;
            z64[] z64VarArr = (z64[]) j.d;
            boolean z3 = false;
            if (((z64[]) hm6Var3.d).length == z64VarArr.length) {
                int i3 = 0;
                while (i3 < z64VarArr.length) {
                    if (j.x(hm6Var3, i3)) {
                        i3++;
                        hm6Var2 = hm6Var2;
                        j = j;
                    }
                }
                hm6 hm6Var4 = hm6Var2;
                if (iv6Var2 == f2) {
                    z2 = false;
                }
                iv6Var2 = iv6Var2.m;
                hm6Var = hm6Var4;
            }
            kv6 kv6Var2 = this.K;
            if (z2) {
                iv6 iv6Var3 = kv6Var2.i;
                boolean z4 = (kv6Var2.s(iv6Var3) & 1) != 0;
                boolean[] zArr = new boolean[this.a.length];
                hm6Var2.getClass();
                long a = iv6Var3.a(hm6Var2, this.b0.s, z4, zArr);
                ci8 ci8Var2 = this.b0;
                if (ci8Var2.e == 4 || a == ci8Var2.s) {
                    z = false;
                } else {
                    z = false;
                    z3 = true;
                }
                ci8 ci8Var3 = this.b0;
                boolean z5 = z;
                i = 4;
                this.b0 = x(ci8Var3.b, a, ci8Var3.c, ci8Var3.d, z3, 5);
                if (z3) {
                    Q(a, true);
                }
                f();
                boolean[] zArr2 = new boolean[this.a.length];
                int i4 = z5;
                while (true) {
                    lb9[] lb9VarArr = this.a;
                    if (i4 >= lb9VarArr.length) {
                        break;
                    }
                    int c = lb9VarArr[i4].c();
                    zArr2[i4] = this.a[i4].j();
                    lb9 lb9Var = this.a[i4];
                    ss9 ss9Var = iv6Var3.c[i4];
                    cc3 cc3Var = this.y;
                    long j2 = this.q0;
                    boolean z6 = zArr[i4];
                    ni0 ni0Var = lb9Var.a;
                    if (lb9.k(ni0Var)) {
                        if (ss9Var != ni0Var.r) {
                            lb9Var.a(ni0Var, cc3Var);
                        } else if (z6) {
                            ni0Var.D(j2, z5, true);
                        }
                    }
                    ni0 ni0Var2 = lb9Var.c;
                    if (ni0Var2 != null && lb9.k(ni0Var2)) {
                        if (ss9Var != ni0Var2.r) {
                            lb9Var.a(ni0Var2, cc3Var);
                        } else if (z6) {
                            ni0Var2.D(j2, z5, true);
                        }
                    }
                    if (c - this.a[i4].c() > 0) {
                        G(i4, z5);
                    }
                    this.o0 -= c - this.a[i4].c();
                    i4++;
                }
                j(this.q0, zArr2);
                a0(iv6Var3);
            } else {
                i = 4;
                kv6Var2.s(iv6Var2);
                if (iv6Var2.e) {
                    long max = Math.max(iv6Var2.g.b, this.q0 - iv6Var2.p);
                    if (this.S) {
                        int i5 = 0;
                        while (true) {
                            lb9[] lb9VarArr2 = this.a;
                            if (i5 < lb9VarArr2.length) {
                                if (this.K.k[i5] == iv6Var2 && lb9VarArr2[i5].h(iv6Var2)) {
                                    f();
                                    break;
                                }
                                i5++;
                            } else {
                                break;
                            }
                        }
                    }
                    i2 = 4;
                    iv6Var2.a(j, max, false, new boolean[iv6Var2.j.length]);
                    t(true);
                    if (this.b0.e == i2) {
                        C();
                        B0();
                        this.h.j(2);
                        return;
                    }
                    return;
                }
            }
            i2 = i;
            t(true);
            if (this.b0.e == i2) {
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
        dze dzeVar;
        dze dzeVar2;
        c17 c17Var;
        m8f m8fVar;
        hm6 hm6Var;
        List list;
        this.h.i(2);
        this.Y = false;
        if (this.Z != null) {
            this.c0.a(1);
            this.Z = null;
        }
        this.u0 = null;
        D0(false, true);
        cc3 cc3Var = this.y;
        cc3Var.b = false;
        ke2 ke2Var = (ke2) cc3Var.c;
        if (ke2Var.c) {
            ke2Var.a(ke2Var.r());
            ke2Var.c = false;
        }
        this.q0 = 1000000000000L;
        for (int i = 0; i < this.a.length; i++) {
            try {
                g(i);
            } catch (RuntimeException | v54 e) {
                dog.e("ExoPlayerImplInternal", "Disable failed.", e);
            }
        }
        this.x0 = -9223372036854775807L;
        if (z) {
            for (lb9 lb9Var : this.a) {
                try {
                    lb9Var.n();
                } catch (RuntimeException e2) {
                    dog.e("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.o0 = 0;
        ci8 ci8Var = this.b0;
        c17 c17Var2 = ci8Var.b;
        long j4 = ci8Var.s;
        if (!this.b0.b.c()) {
            ci8 ci8Var2 = this.b0;
            aze azeVar = this.w;
            c17 c17Var3 = ci8Var2.b;
            dze dzeVar3 = ci8Var2.a;
            if (!dzeVar3.p() && !dzeVar3.g(c17Var3.a, azeVar).f) {
                j = this.b0.s;
                if (z2) {
                    j2 = j4;
                    j3 = j;
                    z5 = false;
                } else {
                    this.p0 = null;
                    Pair l = l(this.b0.a);
                    c17Var2 = (c17) l.first;
                    long longValue = ((Long) l.second).longValue();
                    z5 = c17Var2.equals(this.b0.b) ? false : true;
                    j2 = longValue;
                    j3 = -9223372036854775807L;
                }
                this.K.b();
                this.i0 = false;
                dzeVar = this.b0.a;
                if (z3 || !(dzeVar instanceof hj8)) {
                    dzeVar2 = dzeVar;
                } else {
                    hj8 hj8Var = (hj8) dzeVar;
                    jia jiaVar = this.L.k;
                    dze[] dzeVarArr = hj8Var.k;
                    dze[] dzeVarArr2 = new dze[dzeVarArr.length];
                    for (int i2 = 0; i2 < dzeVarArr.length; i2++) {
                        dzeVarArr2[i2] = new gj8(dzeVarArr[i2]);
                    }
                    dzeVar2 = new hj8(dzeVarArr2, hj8Var.l, jiaVar);
                    if (c17Var2.b != -1) {
                        dzeVar2.g(c17Var2.a, this.w);
                        int i3 = this.w.c;
                        cze czeVar = this.s;
                        dzeVar2.m(i3, czeVar, 0L);
                        if (czeVar.a()) {
                            c17Var = new c17(c17Var2.d, c17Var2.a);
                            ci8 ci8Var3 = this.b0;
                            int i4 = ci8Var3.e;
                            v54 v54Var = z4 ? null : ci8Var3.f;
                            if (z5) {
                                m8fVar = m8f.d;
                                hm6Var = this.e;
                                sn4 sn4Var = xp5.b;
                                list = da9.e;
                            } else {
                                m8fVar = ci8Var3.h;
                                hm6Var = ci8Var3.i;
                                list = ci8Var3.j;
                            }
                            this.b0 = new ci8(dzeVar2, c17Var, j3, j2, i4, v54Var, false, m8fVar, hm6Var, list, c17Var, ci8Var3.l, ci8Var3.m, ci8Var3.n, ci8Var3.o, j2, 0L, j2, 0L, false);
                            if (z3) {
                                kv6 kv6Var = this.K;
                                if (!kv6Var.q.isEmpty()) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i5 = 0; i5 < kv6Var.q.size(); i5++) {
                                        ((iv6) kv6Var.q.get(i5)).i();
                                    }
                                    kv6Var.q = arrayList;
                                    kv6Var.m = null;
                                    kv6Var.p();
                                }
                                p17 p17Var = this.L;
                                HashMap hashMap = p17Var.g;
                                for (n17 n17Var : hashMap.values()) {
                                    try {
                                        n17Var.a.p(n17Var.b);
                                    } catch (RuntimeException e3) {
                                        dog.e("MediaSourceList", "Failed to release child source.", e3);
                                    }
                                    ki0 ki0Var = n17Var.a;
                                    m17 m17Var = n17Var.c;
                                    ki0Var.s(m17Var);
                                    n17Var.a.r(m17Var);
                                }
                                hashMap.clear();
                                p17Var.h.clear();
                                p17Var.l = false;
                                return;
                            }
                            return;
                        }
                    }
                }
                c17Var = c17Var2;
                ci8 ci8Var32 = this.b0;
                int i42 = ci8Var32.e;
                if (z4) {
                }
                if (z5) {
                }
                this.b0 = new ci8(dzeVar2, c17Var, j3, j2, i42, v54Var, false, m8fVar, hm6Var, list, c17Var, ci8Var32.l, ci8Var32.m, ci8Var32.n, ci8Var32.o, j2, 0L, j2, 0L, false);
                if (z3) {
                }
            }
        }
        j = this.b0.c;
        if (z2) {
        }
        this.K.b();
        this.i0 = false;
        dzeVar = this.b0.a;
        if (z3) {
        }
        dzeVar2 = dzeVar;
        c17Var = c17Var2;
        ci8 ci8Var322 = this.b0;
        int i422 = ci8Var322.e;
        if (z4) {
        }
        if (z5) {
        }
        this.b0 = new ci8(dzeVar2, c17Var, j3, j2, i422, v54Var, false, m8fVar, hm6Var, list, c17Var, ci8Var322.l, ci8Var322.m, ci8Var322.n, ci8Var322.o, j2, 0L, j2, 0L, false);
        if (z3) {
        }
    }

    public final void P() {
        iv6 iv6Var = this.K.i;
        this.f0 = iv6Var != null && iv6Var.g.h && this.e0;
    }

    public final void Q(long j, boolean z) {
        iv6 iv6Var = this.K.i;
        long j2 = j + (iv6Var == null ? 1000000000000L : iv6Var.p);
        this.q0 = j2;
        ((ke2) this.y.c).a(j2);
        for (lb9 lb9Var : this.a) {
            long j3 = this.q0;
            ni0 d = lb9Var.d(iv6Var);
            if (d != null) {
                d.D(j3, false, z);
            }
        }
        for (iv6 iv6Var2 = r0.i; iv6Var2 != null; iv6Var2 = iv6Var2.m) {
            for (z64 z64Var : (z64[]) iv6Var2.o.d) {
                if (z64Var != null) {
                    z64Var.s();
                }
            }
        }
    }

    public final void R(dze dzeVar, dze dzeVar2) {
        if (dzeVar.p() && dzeVar2.p()) {
            return;
        }
        ArrayList arrayList = this.H;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            sr2.t(arrayList.get(size));
            throw null;
        }
    }

    public final void U(long j) {
        boolean z = this.P;
        long j2 = A0;
        if (!z) {
            if (!this.X) {
                if (this.b0.e != 3 || s0()) {
                    r2 = j2;
                }
                this.h.a.sendEmptyMessageAtTime(2, j + r2);
            }
            this.W.getClass();
        }
        r2 = this.b0.e != 3 ? j2 : 1000L;
        for (lb9 lb9Var : this.a) {
            long j3 = this.q0;
            long j4 = this.r0;
            ni0 ni0Var = lb9Var.c;
            ni0 ni0Var2 = lb9Var.a;
            long h = lb9.k(ni0Var2) ? ni0Var2.h(j3, j4) : Long.MAX_VALUE;
            if (ni0Var != null && ni0Var.n != 0) {
                h = Math.min(h, ni0Var.h(j3, j4));
            }
            r2 = Math.min(r2, ojf.n0(h));
        }
        if (this.b0.m()) {
            iv6 iv6Var = this.K.i;
            if ((iv6Var != null ? iv6Var.m : null) != null) {
                if ((ojf.X(r2) * this.b0.o.a) + this.q0 >= r1.e()) {
                    r2 = Math.min(r2, j2);
                }
            }
        }
        this.h.a.sendEmptyMessageAtTime(2, j + r2);
    }

    public final void V(boolean z) {
        c17 c17Var = this.K.i.g.a;
        long X = X(c17Var, this.b0.s, true, false);
        if (X != this.b0.s) {
            ci8 ci8Var = this.b0;
            this.b0 = x(c17Var, X, ci8Var.c, ci8Var.d, z, 5);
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
    public final void W(v64 v64Var) {
        c17 u;
        boolean z;
        long j;
        long j2;
        boolean z2;
        c17 c17Var;
        long j3;
        long j4;
        long j5;
        long j6;
        ci8 ci8Var;
        int i;
        long j7;
        int i2;
        long j8;
        c17 c17Var2;
        long j9;
        long X;
        ci8 ci8Var2;
        c17 c17Var3;
        dze dzeVar;
        long j10;
        w64 w64Var = this;
        if (w64Var.Y) {
            if (w64Var.Z != null) {
                w64Var.a0++;
                w64Var.c0.a(1);
            }
            w64Var.Z = v64Var;
            return;
        }
        w64Var.c0.a(1);
        Pair S = S(w64Var.b0.a, v64Var, true, w64Var.j0, w64Var.k0, w64Var.s, w64Var.w);
        if (S == null) {
            Pair l = w64Var.l(w64Var.b0.a);
            u = (c17) l.first;
            j2 = ((Long) l.second).longValue();
            z = !w64Var.b0.a.p();
            j = -9223372036854775807L;
        } else {
            Object obj = S.first;
            long longValue = ((Long) S.second).longValue();
            long j11 = v64Var.c == -9223372036854775807L ? -9223372036854775807L : longValue;
            kv6 kv6Var = w64Var.K;
            ci8 ci8Var3 = w64Var.b0;
            u = kv6Var.u(ci8Var3, ci8Var3.a, obj, longValue, true, false);
            if (u.c()) {
                w64Var.b0.a.g(u.a, w64Var.w);
                if (w64Var.w.e(u.b) == u.c) {
                    w64Var.w.getClass();
                    ha haVar = ha.c;
                }
                w64Var.w.getClass();
                ha.c.a(u.b).getClass();
                z = true;
                j = Math.max(j11, 0L);
                j2 = 0;
            } else {
                z = v64Var.c == -9223372036854775807L;
                j = j11;
                j2 = longValue;
            }
        }
        try {
            try {
                if (w64Var.b0.a.p()) {
                    w64Var.p0 = v64Var;
                } else {
                    ci8 ci8Var4 = w64Var.b0;
                    if (S == null) {
                        if (ci8Var4.e != 1) {
                            w64Var.o0(4);
                        }
                        w64Var.O(false, true, false, true);
                    } else {
                        try {
                            if (u.equals(ci8Var4.b)) {
                                try {
                                    iv6 iv6Var = w64Var.K.i;
                                    if (iv6Var == null || !iv6Var.e || j2 == 0) {
                                        j6 = j2;
                                    } else {
                                        jn6 jn6Var = iv6Var.a;
                                        long j12 = w64Var.s.l;
                                        if (w64Var.X && j12 != -9223372036854775807L) {
                                            w64Var.W.getClass();
                                        }
                                        j6 = jn6Var.i(j2, w64Var.V);
                                    }
                                    if (ojf.n0(j6) == ojf.n0(w64Var.b0.s) && ((i = (ci8Var = w64Var.b0).e) == 2 || i == 3)) {
                                        j7 = ci8Var.s;
                                        i2 = 2;
                                        j8 = j7;
                                        z2 = z;
                                        c17Var2 = u;
                                        j9 = j;
                                        w64Var.b0 = w64Var.x(c17Var2, j7, j9, j8, z2, i2);
                                    }
                                    z2 = z;
                                    c17Var = u;
                                    j5 = j;
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = z;
                                    c17Var = u;
                                    j5 = j;
                                    j3 = j5;
                                    j4 = j2;
                                    w64Var.b0 = w64Var.x(c17Var, j4, j3, j4, z2, 2);
                                    throw th;
                                }
                            } else {
                                z2 = z;
                                c17Var = u;
                                j5 = j;
                                j6 = j2;
                            }
                            w64Var.C0(dzeVar, c17Var3, dzeVar, ci8Var2.b, j10, true);
                            c17Var2 = c17Var3;
                            j9 = j10;
                            j7 = X;
                            i2 = 2;
                            j8 = j7;
                            w64Var = this;
                            w64Var.b0 = w64Var.x(c17Var2, j7, j9, j8, z2, i2);
                        } catch (Throwable th2) {
                            th = th2;
                            c17Var = c17Var3;
                            j3 = j10;
                            j4 = X;
                            w64Var.b0 = w64Var.x(c17Var, j4, j3, j4, z2, 2);
                            throw th;
                        }
                        X = w64Var.X(c17Var, j6, w64Var.z(), w64Var.b0.e == 4);
                        z2 |= j2 != X;
                        ci8Var2 = w64Var.b0;
                        c17Var3 = c17Var;
                        dzeVar = ci8Var2.a;
                        j10 = j5;
                    }
                }
                z2 = z;
                c17Var2 = u;
                j7 = j2;
                j9 = j;
                i2 = 2;
                j8 = j7;
                w64Var = this;
                w64Var.b0 = w64Var.x(c17Var2, j7, j9, j8, z2, i2);
            } catch (Throwable th3) {
                th = th3;
                z2 = z;
                c17Var = u;
                j4 = j2;
                j3 = j;
            }
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            c17Var = u;
            j3 = j;
        }
    }

    public final long X(c17 c17Var, long j, boolean z, boolean z2) {
        kv6 kv6Var;
        byte b;
        w0();
        boolean z3 = true;
        D0(false, true);
        if (z2 || this.b0.e == 3) {
            o0(2);
        }
        iv6 iv6Var = this.K.i;
        iv6 iv6Var2 = iv6Var;
        while (iv6Var2 != null && !c17Var.equals(iv6Var2.g.a)) {
            iv6Var2 = iv6Var2.m;
        }
        if (z || iv6Var != iv6Var2 || (iv6Var2 != null && iv6Var2.p + j < 0)) {
            for (int i = 0; i < this.a.length; i++) {
                g(i);
            }
            this.x0 = -9223372036854775807L;
            if (iv6Var2 != null) {
                while (true) {
                    kv6Var = this.K;
                    if (kv6Var.i == iv6Var2) {
                        break;
                    }
                    kv6Var.a();
                }
                kv6Var.s(iv6Var2);
                iv6Var2.p = 1000000000000L;
                d7i.q(!z());
                j(this.K.d().e(), new boolean[this.a.length]);
                a0(iv6Var2);
            }
        }
        f();
        if (this.X) {
            for (lb9 lb9Var : this.a) {
                if (lb9Var.j() && ((b = lb9Var.a.b) == 2 || b == 4)) {
                    this.Y = true;
                    break;
                }
            }
        }
        kv6 kv6Var2 = this.K;
        if (iv6Var2 != null) {
            kv6Var2.s(iv6Var2);
            if (!iv6Var2.e) {
                iv6Var2.g = iv6Var2.g.b(j, -9223372036854775807L);
            } else if (iv6Var2.f) {
                if (this.X) {
                    this.W.getClass();
                    if (!this.b0.a.p() && iv6Var2.g.a.equals(this.b0.b)) {
                        long j2 = iv6Var2.p + j;
                        boolean z4 = true;
                        for (lb9 lb9Var2 : this.a) {
                            if (lb9Var2.j()) {
                                ni0 d = lb9Var2.d(iv6Var2);
                                z4 &= d != null && d.I(j2);
                            }
                        }
                        if (z4) {
                            jn6 jn6Var = iv6Var2.a;
                            long j3 = this.b0.s;
                            ry9 ry9Var = ry9.e;
                            if (jn6Var.i(j3, ry9Var) == iv6Var2.a.i(j, ry9Var)) {
                                z3 = false;
                            }
                        }
                    }
                }
                j = iv6Var2.a.l(j);
                iv6Var2.a.m(j - this.x);
            }
            Q(j, z3);
            C();
        } else {
            kv6Var2.b();
            Q(j, true);
        }
        t(false);
        this.h.j(2);
        return j;
    }

    public final void Y(cj8 cj8Var) {
        cj8Var.getClass();
        reb rebVar = this.h;
        if (cj8Var.e != this.r) {
            rebVar.c(15, cj8Var).b();
            return;
        }
        synchronized (cj8Var) {
        }
        try {
            cj8Var.a.c(cj8Var.c, cj8Var.d);
            cj8Var.a(true);
            int i = this.b0.e;
            if (i == 3 || i == 2) {
                rebVar.j(2);
            }
        } catch (Throwable th) {
            cj8Var.a(true);
            throw th;
        }
    }

    public final void Z(cj8 cj8Var) {
        Looper looper = cj8Var.e;
        if (looper.getThread().isAlive()) {
            this.I.a(looper, null).f(new mw3(this, cj8Var));
        } else {
            dog.g("TAG", "Trying to send message on a dead thread.");
            cj8Var.a(false);
        }
    }

    @Override // gv6
    public final void a(hv6 hv6Var) {
        this.h.c(8, hv6Var).b();
    }

    public final void a0(iv6 iv6Var) {
        for (int i = 0; i < this.a.length; i++) {
            iv6Var.h[i] = true;
        }
    }

    @Override // jmf
    public final void b(long j, long j2, wo4 wo4Var, MediaFormat mediaFormat) {
        if (this.Y) {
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
    public final void b0(h10 h10Var, boolean z) {
        byte b;
        vma vmaVar;
        w64 w64Var;
        md3 md3Var = this.d;
        if (!md3Var.j.equals(h10Var)) {
            md3Var.j = h10Var;
            if (md3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && (vmaVar = md3Var.i) != null && vmaVar.b && (w64Var = md3Var.a) != null) {
                w64Var.h.c(10, null).b();
            }
        }
        if (!z) {
            h10Var = null;
        }
        s10 s10Var = this.T;
        if (!Objects.equals(s10Var.d, h10Var)) {
            s10Var.d = h10Var;
            if (h10Var != null) {
                int i = h10Var.c;
                b = 3;
                switch (i) {
                    case 0:
                        dog.g("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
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
                        qm8.q(i, "Unidentified audio usage: ", "AudioFocusManager");
                        break;
                    case 16:
                        b = 4;
                        break;
                }
                s10Var.f = b;
                d7i.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
            }
            b = 0;
            s10Var.f = b;
            d7i.e("Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.", b != 1 || b == 0);
        }
        ci8 ci8Var = this.b0;
        boolean z2 = ci8Var.l;
        A0(s10Var.c(ci8Var.e, z2), ci8Var.n, ci8Var.m, z2);
    }

    public final void c(r64 r64Var, int i) {
        this.c0.a(1);
        p17 p17Var = this.L;
        if (i == -1) {
            i = p17Var.c.size();
        }
        u(p17Var.a(i, r64Var.a, r64Var.b), false);
    }

    public final void c0(int i) {
        for (lb9 lb9Var : this.a) {
            ni0 ni0Var = lb9Var.a;
            byte b = ni0Var.b;
            if (b == 1 || b == 2) {
                ni0Var.c(10, Integer.valueOf(i));
                ni0 ni0Var2 = lb9Var.c;
                if (ni0Var2 != null) {
                    ni0Var2.c(10, Integer.valueOf(i));
                }
            }
        }
    }

    public final void d() {
        for (lb9 lb9Var : this.a) {
            yu9 yu9Var = this.X ? this.W : null;
            lb9Var.a.c(18, yu9Var);
            ni0 ni0Var = lb9Var.c;
            if (ni0Var != null) {
                ni0Var.c(18, yu9Var);
            }
        }
    }

    public final void d0(boolean z, fr2 fr2Var) {
        if (this.l0 != z) {
            this.l0 = z;
            if (!z) {
                for (lb9 lb9Var : this.a) {
                    lb9Var.n();
                }
            }
        }
        if (fr2Var != null) {
            fr2Var.e();
        }
    }

    public final boolean e() {
        if (this.S) {
            for (lb9 lb9Var : this.a) {
                if (lb9Var.g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e0(p64 p64Var) {
        for (lb9 lb9Var : this.a) {
            ni0 ni0Var = lb9Var.a;
            if (ni0Var.b == 4) {
                ni0Var.c(23, p64Var);
                ni0 ni0Var2 = lb9Var.c;
                if (ni0Var2 != null) {
                    ni0Var2.c(23, p64Var);
                }
            }
        }
    }

    public final void f() {
        ni0 ni0Var;
        if (this.S && e()) {
            for (lb9 lb9Var : this.a) {
                int c = lb9Var.c();
                cc3 cc3Var = this.y;
                if (lb9Var.g()) {
                    byte b = lb9Var.d;
                    byte b2 = 1;
                    boolean z = b == 5 || b == 2;
                    if (b != 5 && b != 3) {
                        b2 = 0;
                    }
                    if (z) {
                        try {
                            ni0Var = lb9Var.a;
                        } catch (RuntimeException e) {
                            dog.e("RendererHolder", "Disable prewarming failed.", e);
                        }
                    } else {
                        ni0Var = lb9Var.c;
                        ni0Var.getClass();
                    }
                    lb9Var.a(ni0Var, cc3Var);
                    try {
                        lb9Var.l(z);
                    } catch (RuntimeException e2) {
                        dog.e("RendererHolder", "Reset prewarming failed.", e2);
                    }
                    lb9Var.d = b2;
                }
                this.o0 -= c - lb9Var.c();
            }
            this.x0 = -9223372036854775807L;
        }
    }

    public final void f0(r64 r64Var) {
        this.c0.a(1);
        int i = r64Var.c;
        jia jiaVar = r64Var.b;
        ArrayList arrayList = r64Var.a;
        if (i != -1) {
            this.p0 = new v64(new hj8(arrayList, jiaVar), r64Var.c, r64Var.d);
        }
        p17 p17Var = this.L;
        ArrayList arrayList2 = p17Var.c;
        p17Var.f(0, arrayList2.size());
        u(p17Var.a(arrayList2.size(), arrayList, jiaVar), false);
    }

    public final void g(int i) {
        lb9[] lb9VarArr = this.a;
        int c = lb9VarArr[i].c();
        lb9 lb9Var = lb9VarArr[i];
        ni0 ni0Var = lb9Var.a;
        cc3 cc3Var = this.y;
        lb9Var.a(ni0Var, cc3Var);
        ni0 ni0Var2 = lb9Var.c;
        if (ni0Var2 != null) {
            byte b = lb9Var.d;
            boolean z = true;
            if (b != 5 && b != 1 && b != 3) {
                z = false;
            }
            lb9Var.a(ni0Var2, cc3Var);
            lb9Var.l(false);
            if (z) {
                ni0 ni0Var3 = lb9Var.a;
                ni0Var2.getClass();
                ni0Var2.c(17, ni0Var3);
            }
        }
        lb9Var.d = (byte) 0;
        G(i, false);
        this.o0 -= c;
    }

    public final void g0(boolean z) {
        this.e0 = z;
        P();
        if (this.f0 && z()) {
            V(true);
            t(false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:489:0x088a, code lost:
    
        if (r4 >= r5.c) goto L468;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x02f9, code lost:
    
        if (((long) ((r4.e() - r30.q0) / r30.y.g().a)) <= r18) goto L151;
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
    public final void h() {
        long j;
        int i;
        boolean z;
        boolean z2;
        long j2;
        boolean z3;
        ci8 ci8Var;
        long j3;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        boolean z7;
        ci8 ci8Var2;
        int i2;
        byte b;
        long j5;
        jv6 e;
        iv6 iv6Var;
        long j6;
        int i3;
        iv6 d;
        iv6 d2;
        byte b2;
        lb9[] lb9VarArr;
        kv6 kv6Var;
        boolean z8;
        iv6 iv6Var2;
        iv6 iv6Var3;
        int i4;
        iv6 a;
        boolean z9;
        byte b3;
        int i5;
        int i6;
        int i7;
        boolean z10;
        iv6[] iv6VarArr;
        byte b4;
        iv6 iv6Var4;
        byte b5;
        byte b6;
        iv6 c;
        iv6 iv6Var5;
        boolean z11;
        hm6 hm6Var;
        long j7;
        boolean z12;
        this.I.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        this.h.i(2);
        ci8 ci8Var3 = this.b0;
        int i8 = ci8Var3.e;
        if (i8 == 1 || i8 == 4) {
            return;
        }
        int i9 = 0;
        if (ci8Var3.a.p() || !this.L.l) {
            j = uptimeMillis;
            i = 5;
        } else {
            this.K.r(this.q0);
            kv6 kv6Var2 = this.K;
            iv6 iv6Var6 = kv6Var2.l;
            if (iv6Var6 == null || (!iv6Var6.g.i && iv6Var6.g() && kv6Var2.l.g.e != -9223372036854775807L && kv6Var2.n < 100)) {
                kv6 kv6Var3 = this.K;
                long j8 = this.q0;
                ci8 ci8Var4 = this.b0;
                j5 = -9223372036854775807L;
                iv6 iv6Var7 = kv6Var3.l;
                if (iv6Var7 == null) {
                    j = uptimeMillis;
                    e = kv6Var3.h(ci8Var4.a, ci8Var4.b, ci8Var4.c, ci8Var4.s, -9223372036854775807L);
                } else {
                    j = uptimeMillis;
                    e = kv6Var3.e(ci8Var4.a, iv6Var7, j8);
                }
                if (e != null) {
                    kv6 kv6Var4 = this.K;
                    iv6 iv6Var8 = kv6Var4.l;
                    long j9 = iv6Var8 == null ? 1000000000000L : (iv6Var8.p + iv6Var8.g.e) - e.b;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= kv6Var4.q.size()) {
                            iv6Var = null;
                            break;
                        }
                        jv6 jv6Var = ((iv6) kv6Var4.q.get(i10)).g;
                        long j10 = jv6Var.e;
                        long j11 = e.e;
                        if ((j10 == -9223372036854775807L || j10 == j11) && jv6Var.b == e.b && jv6Var.a.equals(e.a)) {
                            iv6Var = (iv6) kv6Var4.q.remove(i10);
                            break;
                        }
                        i10++;
                    }
                    if (iv6Var == null) {
                        w64 w64Var = (w64) kv6Var4.e.b;
                        ni0[] ni0VarArr = w64Var.b;
                        md3 md3Var = w64Var.d;
                        bc3 bc3Var = w64Var.f;
                        yi8 yi8Var = w64Var.O;
                        bc3Var.getClass();
                        qg2 qg2Var = new qg2(bc3Var, yi8Var);
                        p17 p17Var = w64Var.L;
                        hm6 hm6Var2 = w64Var.e;
                        w64Var.w0.getClass();
                        iv6Var = new iv6(ni0VarArr, j9, md3Var, qg2Var, p17Var, e, hm6Var2);
                    } else {
                        iv6Var.g = e;
                        iv6Var.p = j9;
                    }
                    iv6 iv6Var9 = kv6Var4.l;
                    if (iv6Var9 == null) {
                        kv6Var4.i = iv6Var;
                        Arrays.fill(kv6Var4.j, iv6Var);
                        Arrays.fill(kv6Var4.k, iv6Var);
                    } else if (iv6Var != iv6Var9.m) {
                        iv6Var9.b();
                        iv6Var9.m = iv6Var;
                        iv6Var9.c();
                    }
                    kv6Var4.o = null;
                    kv6Var4.l = iv6Var;
                    kv6Var4.n++;
                    kv6Var4.q();
                    if (!iv6Var.d) {
                        long j12 = e.b;
                        iv6Var.d = true;
                        iv6Var.a.q(this, j12);
                    } else if (iv6Var.e) {
                        this.h.c(8, iv6Var.a).b();
                    }
                    if (this.K.i == iv6Var) {
                        Q(e.b, true);
                    }
                    t(false);
                }
            } else {
                j5 = -9223372036854775807L;
                j = uptimeMillis;
            }
            if (this.i0) {
                this.i0 = y(this.K.l);
                x0();
            } else {
                C();
            }
            kv6 kv6Var5 = this.K;
            long j13 = 10000000;
            if (!this.f0 && this.S && !this.y0 && !e() && (c = kv6Var5.c()) != null && c == kv6Var5.d() && (iv6Var5 = c.m) != null && (z11 = iv6Var5.e)) {
                d7i.q(z11);
                if (((long) ((iv6Var5.e() - this.q0) / this.y.g().a)) > 10000000) {
                    j6 = 10000000;
                    i3 = 0;
                } else {
                    int i11 = 0;
                    while (true) {
                        iv6[] iv6VarArr2 = kv6Var5.k;
                        if (i11 >= iv6VarArr2.length) {
                            break;
                        }
                        iv6 iv6Var10 = iv6VarArr2[i11];
                        iv6Var10.getClass();
                        iv6VarArr2[i11] = iv6Var10.m;
                        kv6Var5.q();
                        i11++;
                    }
                    lb9[] lb9VarArr2 = this.a;
                    i9 = 0;
                    iv6 c2 = kv6Var5.c();
                    if (c2 != null) {
                        hm6 hm6Var3 = c2.o;
                        boolean z13 = false;
                        while (i9 < lb9VarArr2.length) {
                            if (hm6Var3.z(i9)) {
                                lb9 lb9Var = lb9VarArr2[i9];
                                if (lb9Var.c == null || lb9Var.g()) {
                                    hm6Var = hm6Var3;
                                    j7 = j13;
                                    z12 = false;
                                } else {
                                    lb9 lb9Var2 = lb9VarArr2[i9];
                                    d7i.q(!lb9Var2.g());
                                    if (lb9.k(lb9Var2.a)) {
                                        lb9Var2.d = (byte) 4;
                                    } else {
                                        ni0 ni0Var = lb9Var2.c;
                                        if (ni0Var != null && ni0Var.n != 0) {
                                            lb9Var2.d = (byte) 5;
                                        } else if (lb9Var2.d == 0) {
                                            lb9Var2.d = (byte) 2;
                                        } else {
                                            lb9Var2.d = (byte) 3;
                                        }
                                    }
                                    hm6Var = hm6Var3;
                                    j7 = j13;
                                    z12 = false;
                                    i(c2, i9, false, c2.e());
                                }
                            } else {
                                hm6Var = hm6Var3;
                                j7 = j13;
                                z12 = z13;
                            }
                            i9++;
                            z13 = z12;
                            hm6Var3 = hm6Var;
                            j13 = j7;
                        }
                        j6 = j13;
                        boolean z14 = z13;
                        i3 = z14;
                        if (e()) {
                            this.x0 = c2.a.p();
                            i3 = z14;
                            if (!c2.g()) {
                                kv6Var5.s(c2);
                                t(z14);
                                C();
                                i3 = z14;
                            }
                        }
                    }
                }
                boolean z15 = this.S;
                lb9[] lb9VarArr3 = this.a;
                kv6 kv6Var6 = this.K;
                d = kv6Var6.d();
                if (d != null) {
                    if (d.m != null && !this.f0) {
                        iv6 d3 = kv6Var6.d();
                        if (d3.e) {
                            lb9[] lb9VarArr4 = this.a;
                            int length = lb9VarArr4.length;
                            int i12 = i3;
                            while (true) {
                                if (i12 < length) {
                                    lb9 lb9Var3 = lb9VarArr4[i12];
                                    if (!lb9Var3.e(d3, lb9Var3.a) || !lb9Var3.e(d3, lb9Var3.c)) {
                                        break;
                                    } else {
                                        i12++;
                                    }
                                } else if (!e() || kv6Var6.c() != kv6Var6.d()) {
                                    iv6 iv6Var11 = d.m;
                                    if (iv6Var11.e || this.q0 >= iv6Var11.e()) {
                                        boolean z16 = d.m.e;
                                        if (z16) {
                                            d7i.q(z16);
                                        }
                                        hm6 hm6Var4 = d.o;
                                        int i13 = i3;
                                        while (true) {
                                            iv6VarArr = kv6Var6.j;
                                            if (i13 >= iv6VarArr.length) {
                                                break;
                                            }
                                            iv6[] iv6VarArr3 = kv6Var6.k;
                                            iv6 iv6Var12 = iv6VarArr3[i13];
                                            iv6 iv6Var13 = iv6VarArr[i13];
                                            if (iv6Var12 == iv6Var13) {
                                                iv6Var13.getClass();
                                                iv6VarArr3[i13] = iv6Var13.m;
                                            }
                                            iv6 iv6Var14 = iv6VarArr[i13];
                                            iv6Var14.getClass();
                                            iv6VarArr[i13] = iv6Var14.m;
                                            kv6Var6.q();
                                            iv6VarArr[i13].getClass();
                                            i13++;
                                        }
                                        iv6 iv6Var15 = iv6VarArr[i3];
                                        iv6Var15.getClass();
                                        hm6 hm6Var5 = iv6Var15.o;
                                        dze dzeVar = this.b0.a;
                                        long j14 = j5;
                                        C0(dzeVar, iv6Var15.g.a, dzeVar, d.g.a, -9223372036854775807L, false);
                                        if (iv6Var15.e && ((z15 && this.x0 != j14) || iv6Var15.a.p() != j14)) {
                                            this.x0 = j14;
                                            boolean z17 = z15 && !this.y0;
                                            if (z17) {
                                                int i14 = 0;
                                                while (true) {
                                                    if (i14 >= lb9VarArr3.length) {
                                                        break;
                                                    }
                                                    boolean z18 = hm6Var5.z(i14);
                                                    z64[] z64VarArr = (z64[]) hm6Var5.d;
                                                    if (z18 && lb9VarArr3[i14].a.b != -2 && !ch7.a(z64VarArr[i14].n().t, z64VarArr[i14].n().l) && !lb9VarArr3[i14].g()) {
                                                        z17 = false;
                                                        break;
                                                    }
                                                    i14++;
                                                }
                                            }
                                            if (!z17) {
                                                long e2 = iv6Var15.e();
                                                int length2 = lb9VarArr3.length;
                                                int i15 = 0;
                                                while (i15 < length2) {
                                                    lb9 lb9Var4 = lb9VarArr3[i15];
                                                    ni0 ni0Var2 = lb9Var4.c;
                                                    ni0 ni0Var3 = lb9Var4.a;
                                                    if (lb9.k(ni0Var3) && (b6 = lb9Var4.d) != 5 && b6 != 2) {
                                                        lb9.o(ni0Var3, e2);
                                                    }
                                                    if (ni0Var2 == null || ni0Var2.n == 0 || (b5 = lb9Var4.d) == 4 || b5 == 3) {
                                                        iv6Var4 = iv6Var15;
                                                    } else {
                                                        iv6Var4 = iv6Var15;
                                                        lb9.o(ni0Var2, e2);
                                                    }
                                                    i15++;
                                                    iv6Var15 = iv6Var4;
                                                }
                                                iv6 iv6Var16 = iv6Var15;
                                                if (!iv6Var16.g()) {
                                                    kv6Var6.s(iv6Var16);
                                                    t(false);
                                                    C();
                                                }
                                            }
                                        }
                                        for (lb9 lb9Var5 : lb9VarArr3) {
                                            long e3 = iv6Var15.e();
                                            ni0 ni0Var4 = lb9Var5.a;
                                            int i16 = lb9Var5.b;
                                            boolean z19 = hm6Var4.z(i16);
                                            boolean z20 = hm6Var5.z(i16);
                                            ni0 ni0Var5 = lb9Var5.c;
                                            if (ni0Var5 == null || (b4 = lb9Var5.d) == 4 || b4 == 3 || (b4 == 0 && lb9.k(ni0Var4))) {
                                                ni0Var5 = ni0Var4;
                                            }
                                            if (z19 && !ni0Var5.H) {
                                                boolean z21 = ni0Var4.b == -2;
                                                kb9 kb9Var = ((kb9[]) hm6Var4.c)[i16];
                                                kb9 kb9Var2 = ((kb9[]) hm6Var5.c)[i16];
                                                if (!z20 || !Objects.equals(kb9Var2, kb9Var) || z21 || lb9Var5.g()) {
                                                    lb9.o(ni0Var5, e3);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else if (d.g.i || this.f0) {
                        for (lb9 lb9Var6 : lb9VarArr3) {
                            if (lb9Var6.i(d)) {
                                ni0 d4 = lb9Var6.d(d);
                                d4.getClass();
                                if (d4.k()) {
                                    long j15 = d.g.e;
                                    long j16 = (j15 == j5 || j15 == Long.MIN_VALUE) ? j5 : j15 + d.p;
                                    ni0 d5 = lb9Var6.d(d);
                                    d5.getClass();
                                    lb9.o(d5, j16);
                                }
                            }
                        }
                    }
                }
                kv6 kv6Var7 = this.K;
                d2 = kv6Var7.d();
                if (d2 != null && kv6Var7.i != d2) {
                    for (i7 = 0; i7 < this.a.length; i7++) {
                        if (!d2.h[i7]) {
                            iv6 d6 = kv6Var7.d();
                            hm6 hm6Var6 = d6.o;
                            lb9[] lb9VarArr5 = this.a;
                            boolean z22 = true;
                            for (lb9 lb9Var7 : lb9VarArr5) {
                                int c3 = lb9Var7.c();
                                cc3 cc3Var = this.y;
                                int m = lb9Var7.m(lb9Var7.a, d6, hm6Var6, cc3Var);
                                int m2 = lb9Var7.m(lb9Var7.c, d6, hm6Var6, cc3Var);
                                if (m == 1) {
                                    m = m2;
                                }
                                if ((m & 2) != 0 && (z10 = this.n0) && z10) {
                                    this.n0 = false;
                                    if (this.b0.p) {
                                        this.h.j(2);
                                    }
                                }
                                this.o0 -= c3 - lb9Var7.c();
                                z22 &= (m & 1) != 0;
                            }
                            if (z22) {
                                for (int i17 = 0; i17 < lb9VarArr5.length; i17++) {
                                    if (hm6Var6.z(i17) && !lb9VarArr5[i17].i(d6)) {
                                        i(d6, i17, false, d6.e());
                                    }
                                }
                            }
                            b2 = 3;
                            if (z22) {
                                a0(kv6Var7.d());
                            }
                            lb9VarArr = this.a;
                            kv6Var = this.K;
                            z8 = false;
                            loop9: while (s0() && !this.f0 && (iv6Var2 = kv6Var.i) != null && (iv6Var3 = iv6Var2.m) != null && this.q0 >= iv6Var3.e()) {
                                for (i4 = 0; i4 < this.a.length; i4++) {
                                    if (!iv6Var3.h[i4]) {
                                        break loop9;
                                    }
                                }
                                if (z8) {
                                    E(-1);
                                }
                                this.y0 = false;
                                a = kv6Var.a();
                                a.getClass();
                                if (this.b0.b.a.equals(a.g.a.a)) {
                                    c17 c17Var = this.b0.b;
                                    if (c17Var.b == -1) {
                                        c17 c17Var2 = a.g.a;
                                        if (c17Var2.b == -1 && c17Var.e != c17Var2.e) {
                                            z9 = true;
                                            jv6 jv6Var2 = a.g;
                                            c17 c17Var3 = jv6Var2.a;
                                            boolean z23 = z9;
                                            long j17 = jv6Var2.b;
                                            b3 = b2;
                                            this.b0 = x(c17Var3, j17, jv6Var2.d, j17, !z23, 0);
                                            P();
                                            B0();
                                            for (i5 = 0; i5 < lb9VarArr.length; i5++) {
                                                if ((!this.S ? false : this.a[i5].g()) && a == kv6Var.k[i5]) {
                                                    lb9 lb9Var8 = lb9VarArr[i5];
                                                    byte b7 = lb9Var8.d;
                                                    if (b7 == 4 || b7 == 5) {
                                                        boolean z24 = b7 == 5;
                                                        ni0 ni0Var6 = lb9Var8.a;
                                                        ni0 ni0Var7 = lb9Var8.c;
                                                        if (z24) {
                                                            ni0Var7.getClass();
                                                            ni0Var7.c(17, ni0Var6);
                                                        } else {
                                                            ni0Var7.getClass();
                                                            ni0Var6.c(17, ni0Var7);
                                                        }
                                                        lb9Var8.d = lb9Var8.d == 5 ? (byte) 0 : (byte) 1;
                                                    } else if (b7 == 2) {
                                                        lb9Var8.d = (byte) 0;
                                                    } else if (b7 == b3) {
                                                        lb9Var8.d = (byte) 1;
                                                    }
                                                }
                                            }
                                            if (this.b0.e == b3) {
                                                u0();
                                            }
                                            hm6 hm6Var7 = kv6Var.i.o;
                                            for (i6 = 0; i6 < lb9VarArr.length; i6++) {
                                                if (hm6Var7.z(i6)) {
                                                    lb9 lb9Var9 = lb9VarArr[i6];
                                                    ni0 ni0Var8 = lb9Var9.c;
                                                    ni0 ni0Var9 = lb9Var9.a;
                                                    if (lb9.k(ni0Var9)) {
                                                        ni0Var9.f();
                                                    } else if (ni0Var8 != null && ni0Var8.n != 0) {
                                                        ni0Var8.f();
                                                    }
                                                }
                                            }
                                            b2 = b3;
                                            z8 = true;
                                        }
                                    }
                                }
                                z9 = false;
                                jv6 jv6Var22 = a.g;
                                c17 c17Var32 = jv6Var22.a;
                                boolean z232 = z9;
                                long j172 = jv6Var22.b;
                                b3 = b2;
                                this.b0 = x(c17Var32, j172, jv6Var22.d, j172, !z232, 0);
                                P();
                                B0();
                                while (i5 < lb9VarArr.length) {
                                }
                                if (this.b0.e == b3) {
                                }
                                hm6 hm6Var72 = kv6Var.i.o;
                                while (i6 < lb9VarArr.length) {
                                }
                                b2 = b3;
                                z8 = true;
                            }
                            i = 5;
                            this.w0.getClass();
                        }
                    }
                }
                b2 = 3;
                lb9VarArr = this.a;
                kv6Var = this.K;
                z8 = false;
                loop9: while (s0()) {
                    while (i4 < this.a.length) {
                    }
                    if (z8) {
                    }
                    this.y0 = false;
                    a = kv6Var.a();
                    a.getClass();
                    if (this.b0.b.a.equals(a.g.a.a)) {
                    }
                    z9 = false;
                    jv6 jv6Var222 = a.g;
                    c17 c17Var322 = jv6Var222.a;
                    boolean z2322 = z9;
                    long j1722 = jv6Var222.b;
                    b3 = b2;
                    this.b0 = x(c17Var322, j1722, jv6Var222.d, j1722, !z2322, 0);
                    P();
                    B0();
                    while (i5 < lb9VarArr.length) {
                    }
                    if (this.b0.e == b3) {
                    }
                    hm6 hm6Var722 = kv6Var.i.o;
                    while (i6 < lb9VarArr.length) {
                    }
                    b2 = b3;
                    z8 = true;
                }
                i = 5;
                this.w0.getClass();
            }
            j6 = 10000000;
            i3 = i9;
            boolean z152 = this.S;
            lb9[] lb9VarArr32 = this.a;
            kv6 kv6Var62 = this.K;
            d = kv6Var62.d();
            if (d != null) {
            }
            kv6 kv6Var72 = this.K;
            d2 = kv6Var72.d();
            if (d2 != null) {
                while (i7 < this.a.length) {
                }
            }
            b2 = 3;
            lb9VarArr = this.a;
            kv6Var = this.K;
            z8 = false;
            loop9: while (s0()) {
            }
            i = 5;
            this.w0.getClass();
        }
        iv6 iv6Var17 = this.K.i;
        long j18 = j;
        if (iv6Var17 == null) {
            U(j18);
            return;
        }
        Trace.beginSection("doSomeWork");
        B0();
        if (iv6Var17.e) {
            this.I.getClass();
            this.r0 = ojf.X(SystemClock.elapsedRealtime());
            iv6Var17.a.m(this.b0.s - this.x);
            int i18 = 0;
            boolean z25 = false;
            z = true;
            z2 = true;
            while (true) {
                lb9[] lb9VarArr6 = this.a;
                if (i18 >= lb9VarArr6.length) {
                    break;
                }
                lb9 lb9Var10 = lb9VarArr6[i18];
                if (lb9Var10.c() == 0) {
                    G(i18, false);
                } else {
                    long j19 = this.q0;
                    long j20 = this.r0;
                    ni0 ni0Var10 = lb9Var10.c;
                    ni0 ni0Var11 = lb9Var10.a;
                    if (lb9.k(ni0Var11)) {
                        ni0Var11.B(j19, j20);
                    }
                    if (ni0Var10 != null && ni0Var10.n != 0) {
                        ni0Var10.B(j19, j20);
                    }
                    boolean z26 = z2 && lb9Var10.f();
                    boolean z27 = (this.Y && lb9Var10.j() && ((b = lb9Var10.a.b) == 2 || b == 4) && !lb9Var10.f()) ? true : z25;
                    ni0 d7 = lb9Var10.d(iv6Var17);
                    boolean z28 = d7 == null || d7.k() || d7.m() || d7.l();
                    G(i18, z28);
                    z = z && z28;
                    if (!z28) {
                        F(i18);
                    }
                    z25 = z27;
                    z2 = z26;
                }
                i18++;
            }
            if (this.Y && !z25 && !this.h.a.hasMessages(37)) {
                this.h.a(37).b();
            }
        } else {
            iv6Var17.a.k();
            z = true;
            z2 = true;
        }
        long j21 = iv6Var17.g.e;
        if (z2 && iv6Var17.e) {
            j2 = -9223372036854775807L;
            if (j21 == -9223372036854775807L || j21 <= this.b0.s) {
                z3 = true;
                if (z3 && this.f0) {
                    this.f0 = false;
                    int i19 = this.b0.n;
                    this.c0.a(0);
                    A0(this.T.c(this.b0.e, false), i19, i, false);
                }
                if (z3 || !iv6Var17.g.i) {
                    ci8Var = this.b0;
                    if (ci8Var.e != 2) {
                        kv6 kv6Var8 = this.K;
                        if (this.o0 == 0) {
                            z6 = B();
                            j3 = j2;
                        } else {
                            if (z) {
                                if (ci8Var.g) {
                                    iv6 iv6Var18 = kv6Var8.i;
                                    long j22 = t0(ci8Var.a, iv6Var18.g.a) ? this.M.h : j2;
                                    iv6 iv6Var19 = kv6Var8.l;
                                    boolean z29 = iv6Var19.g() && iv6Var19.g.i;
                                    boolean z30 = iv6Var19.g.a.c() && !iv6Var19.e;
                                    if (!z29 && !z30) {
                                        long o = o(iv6Var19.d());
                                        bc3 bc3Var2 = this.f;
                                        yi8 yi8Var2 = this.O;
                                        dze dzeVar2 = this.b0.a;
                                        c17 c17Var4 = iv6Var18.g.a;
                                        float f = this.y.g().a;
                                        j3 = j2;
                                        boolean z31 = this.b0.l;
                                        boolean z32 = this.g0;
                                        bc3Var2.getClass();
                                        long j23 = j22;
                                        ku6 ku6Var = dzeVar2.m(dzeVar2.g(c17Var4.a, bc3Var2.b).c, bc3Var2.a, 0L).b.b;
                                        if (ku6Var != null) {
                                            String scheme = ku6Var.a.getScheme();
                                            if (TextUtils.isEmpty(scheme) || bc3.r.contains(scheme)) {
                                                z5 = true;
                                                long J = ojf.J(o, f);
                                                j4 = !z32 ? z5 ? bc3Var2.k : bc3Var2.j : z5 ? bc3Var2.i : bc3Var2.h;
                                                if (j23 != j3) {
                                                    j4 = Math.min(j23 / 2, j4);
                                                }
                                                if (j4 > 0 && J < j4) {
                                                    if (!(!z5 ? bc3Var2.m : false)) {
                                                        int b8 = bc3Var2.b(yi8Var2);
                                                        ac3 ac3Var = (ac3) bc3Var2.p.get(yi8Var2);
                                                        ac3Var.getClass();
                                                    }
                                                }
                                                z6 = true;
                                            }
                                        }
                                        z5 = false;
                                        long J2 = ojf.J(o, f);
                                        if (!z32) {
                                        }
                                        if (j23 != j3) {
                                        }
                                        if (j4 > 0) {
                                            if (!(!z5 ? bc3Var2.m : false)) {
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
                            this.u0 = null;
                            if (s0()) {
                                D0(false, false);
                                cc3 cc3Var2 = this.y;
                                z4 = true;
                                cc3Var2.b = true;
                                ((ke2) cc3Var2.c).b();
                                u0();
                                if (this.b0.e == 2) {
                                    int i20 = 0;
                                    while (true) {
                                        lb9[] lb9VarArr7 = this.a;
                                        if (i20 >= lb9VarArr7.length) {
                                            break;
                                        }
                                        if (lb9VarArr7[i20].i(iv6Var17)) {
                                            F(i20);
                                        }
                                        i20++;
                                    }
                                    ci8 ci8Var5 = this.b0;
                                    if (!ci8Var5.g && ci8Var5.r < 500000 && y(this.K.l) && s0()) {
                                        long j24 = this.v0;
                                        peb pebVar = this.I;
                                        if (j24 == -9223372036854775807L) {
                                            pebVar.getClass();
                                            this.v0 = SystemClock.elapsedRealtime();
                                        } else {
                                            pebVar.getClass();
                                            if (SystemClock.elapsedRealtime() - this.v0 >= 4000) {
                                                throw new lbb(0, 4000);
                                            }
                                        }
                                        boolean z33 = (s0() || this.b0.e != 3) ? false : z4;
                                        z7 = (!this.n0 && this.m0 && z33) ? z4 : false;
                                        ci8Var2 = this.b0;
                                        if (ci8Var2.p != z7) {
                                            ci8Var2 = ci8Var2.i(z7);
                                            this.b0 = ci8Var2;
                                        }
                                        this.m0 = false;
                                        if (!z7 && (i2 = ci8Var2.e) != 4 && (z33 || i2 == 2 || (i2 == 3 && this.o0 != 0))) {
                                            U(j18);
                                        }
                                        Trace.endSection();
                                    }
                                }
                                this.v0 = -9223372036854775807L;
                                if (s0()) {
                                }
                                if (!this.n0) {
                                }
                                ci8Var2 = this.b0;
                                if (ci8Var2.p != z7) {
                                }
                                this.m0 = false;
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
                    if (this.b0.e == 3 && (this.o0 != 0 ? !z : !B())) {
                        D0(s0(), false);
                        o0(2);
                        if (this.g0) {
                            for (iv6 iv6Var20 = this.K.i; iv6Var20 != null; iv6Var20 = iv6Var20.m) {
                                for (z64 z64Var : (z64[]) iv6Var20.o.d) {
                                    if (z64Var != null) {
                                        z64Var.t();
                                    }
                                }
                            }
                            zb3 zb3Var = this.M;
                            long j25 = zb3Var.h;
                            if (j25 != j3) {
                                long j26 = j25 + zb3Var.b;
                                zb3Var.h = j26;
                                long j27 = zb3Var.g;
                                if (j27 != j3 && j26 > j27) {
                                    zb3Var.h = j27;
                                }
                                zb3Var.l = j3;
                            }
                        }
                        w0();
                    }
                    if (this.b0.e == 2) {
                    }
                    this.v0 = -9223372036854775807L;
                    if (s0()) {
                    }
                    if (!this.n0) {
                    }
                    ci8Var2 = this.b0;
                    if (ci8Var2.p != z7) {
                    }
                    this.m0 = false;
                    if (!z7) {
                    }
                    Trace.endSection();
                }
                o0(4);
                w0();
                z4 = true;
                if (this.b0.e == 2) {
                }
                this.v0 = -9223372036854775807L;
                if (s0()) {
                }
                if (!this.n0) {
                }
                ci8Var2 = this.b0;
                if (ci8Var2.p != z7) {
                }
                this.m0 = false;
                if (!z7) {
                }
                Trace.endSection();
            }
        } else {
            j2 = -9223372036854775807L;
        }
        z3 = false;
        if (z3) {
            this.f0 = false;
            int i192 = this.b0.n;
            this.c0.a(0);
            A0(this.T.c(this.b0.e, false), i192, i, false);
        }
        if (z3) {
        }
        ci8Var = this.b0;
        if (ci8Var.e != 2) {
        }
        z4 = true;
        if (this.b0.e == 3) {
            D0(s0(), false);
            o0(2);
            if (this.g0) {
            }
            w0();
        }
        if (this.b0.e == 2) {
        }
        this.v0 = -9223372036854775807L;
        if (s0()) {
        }
        if (!this.n0) {
        }
        ci8Var2 = this.b0;
        if (ci8Var2.p != z7) {
        }
        this.m0 = false;
        if (!z7) {
        }
        Trace.endSection();
    }

    public final void h0(di8 di8Var) {
        this.h.i(16);
        cc3 cc3Var = this.y;
        cc3Var.e(di8Var);
        di8 g = cc3Var.g();
        w(g, g.a, true, true);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        reb rebVar;
        int i;
        iv6 iv6Var;
        c17 c17Var;
        int i2;
        try {
            switch (message.what) {
                case 1:
                    boolean z = message.arg1 != 0;
                    int i3 = message.arg2;
                    this.c0.a(1);
                    A0(this.T.c(this.b0.e, z), i3 >> 4, i3 & 15, z);
                    break;
                case 2:
                    h();
                    break;
                case 3:
                    W((v64) message.obj);
                    break;
                case 4:
                    h0((di8) message.obj);
                    break;
                case 5:
                    this.V = (ry9) message.obj;
                    break;
                case 6:
                    v0(false, true);
                    break;
                case 7:
                    K((fr2) message.obj);
                    return true;
                case 8:
                    v((hv6) message.obj);
                    break;
                case 9:
                    r((hv6) message.obj);
                    break;
                case 10:
                    this.d.i((u8f) message.obj);
                    N();
                    break;
                case 11:
                    j0(message.arg1);
                    break;
                case 12:
                    m0(message.arg1 != 0);
                    break;
                case 13:
                    d0(message.arg1 != 0, (fr2) message.obj);
                    break;
                case 14:
                    Y((cj8) message.obj);
                    break;
                case 15:
                    Z((cj8) message.obj);
                    break;
                case 16:
                    di8 di8Var = (di8) message.obj;
                    w(di8Var, di8Var.a, true, false);
                    break;
                case 17:
                    f0((r64) message.obj);
                    break;
                case 18:
                    c((r64) message.obj, message.arg1);
                    break;
                case 19:
                    I((s64) message.obj);
                    break;
                case 20:
                    M(message.arg1, message.arg2, (jia) message.obj);
                    break;
                case 21:
                    n0((jia) message.obj);
                    break;
                case 22:
                    H();
                    break;
                case 23:
                    g0(message.arg1 != 0);
                    break;
                case 24:
                    this.U = message.arg1 != 0;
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
                    i0((x54) message.obj);
                    break;
                case 29:
                    J();
                    break;
                case jq7.S /* 30 */:
                    Pair pair = (Pair) message.obj;
                    q0(pair.first, (fr2) pair.second);
                    break;
                case 31:
                    b0((h10) message.obj, message.arg1 != 0);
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
                    p0((jmf) message.obj);
                    break;
                case 36:
                    k0(((Boolean) message.obj).booleanValue());
                    break;
                case 37:
                    this.Y = false;
                    v64 v64Var = this.Z;
                    if (v64Var != null) {
                        W(v64Var);
                        this.Z = null;
                        break;
                    }
                    break;
                case 38:
                    l0((yu9) message.obj);
                    break;
                case 39:
                    e0((p64) message.obj);
                    break;
                case 40:
                    c0(message.arg1);
                    break;
                default:
                    return false;
            }
        } catch (cj0 e) {
            s(e, 1002);
        } catch (RuntimeException e2) {
            v54 v54Var = new v54(2, e2, ((e2 instanceof IllegalStateException) || (e2 instanceof IllegalArgumentException)) ? 1004 : 1000);
            dog.e("ExoPlayerImplInternal", "Playback error", v54Var);
            v0(true, false);
            this.b0 = this.b0.f(v54Var);
        } catch (s63 e3) {
            s(e3, e3.a);
        } catch (u18 e4) {
            boolean z2 = e4.a;
            byte b = e4.b;
            if (b == 1) {
                i2 = z2 ? 3001 : 3003;
            } else {
                if (b == 4) {
                    i2 = z2 ? 3002 : 3004;
                }
                s(e4, r3);
            }
            r3 = i2;
            s(e4, r3);
        } catch (v54 e5) {
            e = e5;
            byte b2 = e.d;
            kv6 kv6Var = this.K;
            if (b2 == 1 && e.r == null) {
                lb9 lb9Var = this.a[e.f];
                iv6 iv6Var2 = kv6Var.i;
                while (true) {
                    if (iv6Var2 == null) {
                        iv6Var2 = kv6Var.d();
                        break;
                    }
                    if (lb9Var.i(iv6Var2)) {
                        break;
                    }
                    iv6Var2 = iv6Var2.m;
                }
                if (iv6Var2 != null) {
                    e = e.a(iv6Var2.g.a);
                }
            }
            int i4 = e.f;
            byte b3 = e.d;
            reb rebVar2 = this.h;
            if (b3 == 1 && (c17Var = e.r) != null && A(i4, c17Var)) {
                this.y0 = true;
                f();
                iv6 k = kv6Var.k(i4);
                iv6 iv6Var3 = kv6Var.i;
                if (iv6Var3 != k) {
                    while (iv6Var3 != null) {
                        iv6 iv6Var4 = iv6Var3.m;
                        if (iv6Var4 == k) {
                            break;
                        }
                        iv6Var3 = iv6Var4;
                    }
                }
                kv6Var.s(iv6Var3);
                if (this.b0.e != 4) {
                    C();
                    rebVar2.j(2);
                }
            } else {
                v54 v54Var2 = this.u0;
                if (v54Var2 != null) {
                    v54Var2.addSuppressed(e);
                    e = this.u0;
                }
                if (e.d != 1 || kv6Var.i == kv6Var.f()) {
                    rebVar = rebVar2;
                } else {
                    iv6 iv6Var5 = kv6Var.i;
                    while (true) {
                        if (iv6Var5 == null) {
                            iv6Var5 = kv6Var.d();
                            break;
                        }
                        if (iv6Var5.g.a.equals(e.r)) {
                            break;
                        }
                        iv6Var5 = iv6Var5.m;
                    }
                    while (true) {
                        iv6Var = kv6Var.i;
                        if (iv6Var == iv6Var5) {
                            break;
                        }
                        kv6Var.a();
                    }
                    d7i.k(iv6Var);
                    E(message.what);
                    jv6 jv6Var = iv6Var.g;
                    c17 c17Var2 = jv6Var.a;
                    long j = jv6Var.b;
                    rebVar = rebVar2;
                    this.b0 = x(c17Var2, j, jv6Var.d, j, true, 0);
                }
                if (e.s && (this.u0 == null || (i = e.a) == 5004 || i == 5003)) {
                    dog.h("ExoPlayerImplInternal", "Recoverable renderer error", e);
                    if (this.u0 == null) {
                        this.u0 = e;
                    }
                    qeb c = rebVar.c(25, e);
                    Handler handler = rebVar.a;
                    Message message2 = c.a;
                    message2.getClass();
                    handler.sendMessageAtFrontOfQueue(message2);
                    c.a();
                } else {
                    dog.e("ExoPlayerImplInternal", "Playback error", e);
                    v0(true, false);
                    this.b0 = this.b0.f(e);
                }
            }
        } catch (yr3 e6) {
            s(e6, e6.a);
        } catch (IOException e7) {
            s(e7, 2000);
        }
        E(message.what);
        return true;
    }

    public final void i(iv6 iv6Var, int i, boolean z, long j) {
        lb9 lb9Var = this.a[i];
        boolean j2 = lb9Var.j();
        ni0 ni0Var = lb9Var.a;
        if (j2) {
            return;
        }
        boolean z2 = iv6Var == this.K.i;
        hm6 hm6Var = iv6Var.o;
        kb9 kb9Var = ((kb9[]) hm6Var.c)[i];
        z64 z64Var = ((z64[]) hm6Var.d)[i];
        boolean z3 = s0() && this.b0.e == 3;
        boolean z4 = !z && z3;
        this.o0++;
        ss9 ss9Var = iv6Var.c[i];
        long j3 = iv6Var.p;
        c17 c17Var = iv6Var.g.a;
        ni0 ni0Var2 = lb9Var.c;
        int length = z64Var != null ? z64Var.length() : 0;
        wo4[] wo4VarArr = new wo4[length];
        for (int i2 = 0; i2 < length; i2++) {
            z64Var.getClass();
            wo4VarArr[i2] = z64Var.i(i2);
        }
        byte b = lb9Var.d;
        cc3 cc3Var = this.y;
        if (b == 0 || b == 2 || b == 5) {
            lb9Var.e = true;
            d7i.q(ni0Var.n == 0);
            ni0Var.d = kb9Var;
            ni0Var.K = c17Var;
            ni0Var.n = (byte) 1;
            ni0Var.p(z4, z2);
            ni0Var.C(wo4VarArr, ss9Var, j, j3, c17Var);
            ni0Var.D(j, z4, true);
            cc3Var.f(ni0Var);
        } else {
            lb9Var.f = true;
            ni0Var2.getClass();
            d7i.q(ni0Var2.n == 0);
            ni0Var2.d = kb9Var;
            ni0Var2.K = c17Var;
            ni0Var2.n = (byte) 1;
            ni0Var2.p(z4, z2);
            ni0Var2.C(wo4VarArr, ss9Var, j, j3, c17Var);
            ni0Var2.D(j, z4, true);
            cc3Var.f(ni0Var2);
        }
        q64 q64Var = new q64(this);
        ni0 d = lb9Var.d(iv6Var);
        d.getClass();
        d.c(11, q64Var);
        if (z3 && z2) {
            lb9Var.p();
        }
    }

    public final void i0(x54 x54Var) {
        this.w0 = x54Var;
        dze dzeVar = this.b0.a;
        kv6 kv6Var = this.K;
        kv6Var.getClass();
        x54Var.getClass();
        if (kv6Var.q.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < kv6Var.q.size(); i++) {
            ((iv6) kv6Var.q.get(i)).i();
        }
        kv6Var.q = arrayList;
        kv6Var.m = null;
        kv6Var.p();
    }

    public final void j(long j, boolean[] zArr) {
        lb9[] lb9VarArr;
        w64 w64Var;
        long j2;
        d7i.q(!z());
        iv6 d = this.K.d();
        hm6 hm6Var = d.o;
        int i = 0;
        while (true) {
            lb9VarArr = this.a;
            if (i >= lb9VarArr.length) {
                break;
            }
            if (!hm6Var.z(i)) {
                lb9VarArr[i].n();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < lb9VarArr.length) {
            if (!hm6Var.z(i2) || lb9VarArr[i2].i(d)) {
                w64Var = this;
                j2 = j;
            } else {
                w64Var = this;
                j2 = j;
                w64Var.i(d, i2, zArr[i2], j2);
            }
            i2++;
            this = w64Var;
            j = j2;
        }
    }

    public final void j0(int i) {
        this.j0 = i;
        dze dzeVar = this.b0.a;
        kv6 kv6Var = this.K;
        kv6Var.g = i;
        int w = kv6Var.w(dzeVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    public final long k(dze dzeVar, Object obj, long j) {
        aze azeVar = this.w;
        int i = dzeVar.g(obj, azeVar).c;
        cze czeVar = this.s;
        dzeVar.n(i, czeVar);
        if (czeVar.e != -9223372036854775807L && czeVar.a() && czeVar.h) {
            return ojf.X(ojf.G(czeVar.f) - czeVar.e) - (j + azeVar.e);
        }
        return -9223372036854775807L;
    }

    public final void k0(boolean z) {
        if (!z) {
            v64 v64Var = this.Z;
            reb rebVar = this.h;
            if (v64Var != null && this.Y && !rebVar.a.hasMessages(37)) {
                this.a0++;
            }
            int i = this.a0;
            if (i > 0) {
                this.R.f(new wz2((Object) this, i, (byte) 8));
            }
            this.a0 = 0;
            this.Y = false;
            rebVar.i(37);
            v64 v64Var2 = this.Z;
            if (v64Var2 != null) {
                W(v64Var2);
                this.Z = null;
                this.Y = false;
            }
        }
        this.X = z;
        d();
    }

    public final Pair l(dze dzeVar) {
        long j = 0;
        if (dzeVar.p()) {
            return Pair.create(ci8.u, 0L);
        }
        int a = dzeVar.a(this.k0);
        Pair i = dzeVar.i(this.s, this.w, a, -9223372036854775807L);
        c17 u = this.K.u(this.b0, dzeVar, i.first, 0L, true, false);
        long longValue = ((Long) i.second).longValue();
        if (u.c()) {
            Object obj = u.a;
            aze azeVar = this.w;
            dzeVar.g(obj, azeVar);
            if (u.c == azeVar.e(u.b)) {
                ha haVar = ha.c;
            }
        } else {
            j = longValue;
        }
        return Pair.create(u, Long.valueOf(j));
    }

    public final void l0(yu9 yu9Var) {
        this.W = yu9Var;
        d();
    }

    public final long m(iv6 iv6Var, int i) {
        if (iv6Var == null) {
            return 0L;
        }
        if (iv6Var.e) {
            lb9[] lb9VarArr = this.a;
            if (lb9VarArr[i].i(iv6Var)) {
                ni0 d = lb9VarArr[i].d(iv6Var);
                Objects.requireNonNull(d);
                return d.y;
            }
        }
        return iv6Var.p;
    }

    public final void m0(boolean z) {
        this.k0 = z;
        dze dzeVar = this.b0.a;
        kv6 kv6Var = this.K;
        kv6Var.h = z;
        int w = kv6Var.w(dzeVar);
        if ((w & 1) != 0) {
            V(true);
        } else if ((w & 2) != 0) {
            f();
        }
        t(false);
    }

    @Override // n7a
    public final void n(o7a o7aVar) {
        this.h.c(9, (hv6) o7aVar).b();
    }

    public final void n0(jia jiaVar) {
        this.c0.a(1);
        p17 p17Var = this.L;
        int size = p17Var.c.size();
        if (jiaVar.c() != size) {
            jiaVar = jiaVar.a().b(0, size);
        }
        p17Var.k = jiaVar;
        u(p17Var.b(), false);
    }

    public final long o(long j) {
        iv6 iv6Var = this.K.l;
        if (iv6Var == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.q0 - iv6Var.p));
    }

    public final void o0(int i) {
        ci8 ci8Var = this.b0;
        if (ci8Var.e != i) {
            if (i != 2) {
                this.v0 = -9223372036854775807L;
            }
            if (i != 3 && ci8Var.p) {
                ci8Var = ci8Var.i(false);
                this.b0 = ci8Var;
            }
            this.b0 = ci8Var.h(i);
        }
    }

    public final void p(int i) {
        ci8 ci8Var = this.b0;
        A0(i, ci8Var.n, ci8Var.m, ci8Var.l);
    }

    public final void p0(jmf jmfVar) {
        for (lb9 lb9Var : this.a) {
            ni0 ni0Var = lb9Var.a;
            byte b = ni0Var.b;
            if (b == 2 || b == 4) {
                ni0Var.c(7, jmfVar);
                ni0 ni0Var2 = lb9Var.c;
                if (ni0Var2 != null) {
                    ni0Var2.c(7, jmfVar);
                }
            }
        }
    }

    public final void q() {
        r0(this.z0);
    }

    public final void q0(Object obj, fr2 fr2Var) {
        for (lb9 lb9Var : this.a) {
            ni0 ni0Var = lb9Var.a;
            if (ni0Var.b == 2) {
                byte b = lb9Var.d;
                if (b == 5 || b == 3 || b == 1) {
                    ni0 ni0Var2 = lb9Var.c;
                    ni0Var2.getClass();
                    ni0Var2.c(1, obj);
                } else {
                    ni0Var.c(1, obj);
                }
            }
        }
        int i = this.b0.e;
        if (i == 3 || i == 2) {
            this.h.j(2);
        }
        if (fr2Var != null) {
            fr2Var.e();
        }
    }

    public final void r(hv6 hv6Var) {
        kv6 kv6Var = this.K;
        iv6 iv6Var = kv6Var.l;
        if (iv6Var != null && iv6Var.a == hv6Var) {
            kv6Var.r(this.q0);
            C();
            return;
        }
        iv6 iv6Var2 = kv6Var.m;
        if (iv6Var2 == null || iv6Var2.a != hv6Var) {
            return;
        }
        D();
    }

    public final void r0(float f) {
        this.z0 = f;
        float f2 = f * this.T.g;
        for (lb9 lb9Var : this.a) {
            ni0 ni0Var = lb9Var.a;
            if (ni0Var.b == 1) {
                ni0Var.c(2, Float.valueOf(f2));
                ni0 ni0Var2 = lb9Var.c;
                if (ni0Var2 != null) {
                    ni0Var2.c(2, Float.valueOf(f2));
                }
            }
        }
    }

    public final void s(IOException iOException, int i) {
        v54 v54Var = new v54(0, iOException, i);
        iv6 iv6Var = this.K.i;
        if (iv6Var != null) {
            v54Var = v54Var.a(iv6Var.g.a);
        }
        dog.e("ExoPlayerImplInternal", "Playback error", v54Var);
        v0(false, false);
        this.b0 = this.b0.f(v54Var);
    }

    public final boolean s0() {
        ci8 ci8Var = this.b0;
        return ci8Var.l && ci8Var.n == 0;
    }

    public final void t(boolean z) {
        iv6 iv6Var = this.K.l;
        c17 c17Var = iv6Var == null ? this.b0.b : iv6Var.g.a;
        boolean equals = this.b0.k.equals(c17Var);
        if (!equals) {
            this.b0 = this.b0.c(c17Var);
        }
        ci8 ci8Var = this.b0;
        ci8Var.q = iv6Var == null ? ci8Var.s : iv6Var.d();
        ci8 ci8Var2 = this.b0;
        ci8Var2.r = o(ci8Var2.q);
        if ((!equals || z) && iv6Var != null && iv6Var.e) {
            y0(iv6Var.g.a, iv6Var.o);
        }
    }

    public final boolean t0(dze dzeVar, c17 c17Var) {
        if (c17Var.c() || dzeVar.p()) {
            return false;
        }
        int i = dzeVar.g(c17Var.a, this.w).c;
        cze czeVar = this.s;
        dzeVar.n(i, czeVar);
        return czeVar.a() && czeVar.h && czeVar.e != -9223372036854775807L;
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
    public final void u(dze dzeVar, boolean z) {
        kv6 kv6Var;
        boolean z2;
        c17 c17Var;
        long j;
        dze dzeVar2;
        cze czeVar;
        long j2;
        int i;
        long j3;
        int i2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i3;
        boolean z6;
        ci8 ci8Var;
        aze azeVar;
        boolean z7;
        kv6 kv6Var2;
        long j4;
        dze dzeVar3;
        long j5;
        long j6;
        int i4;
        dze dzeVar4;
        u64 u64Var;
        int i5;
        long longValue;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        dze dzeVar5;
        c17 c17Var2;
        lb9[] lb9VarArr;
        kv6 kv6Var3;
        boolean z12;
        long j7;
        long j8;
        ci8 ci8Var2 = this.b0;
        v64 v64Var = this.p0;
        kv6 kv6Var4 = this.K;
        int i6 = this.j0;
        boolean z13 = this.k0;
        cze czeVar2 = this.s;
        aze azeVar2 = this.w;
        boolean z14 = this.U;
        if (dzeVar.p()) {
            c17 c17Var3 = ci8.u;
            boolean z15 = (c17Var3.equals(ci8Var2.b) && ci8Var2.s == 0) ? false : true;
            dzeVar3 = dzeVar;
            u64Var = new u64(c17Var3, 0L, -9223372036854775807L, false, true, false, z15, z15 && z && !ci8Var2.a.p() && !ci8Var2.a.g(ci8Var2.b.a, azeVar2).f, 4);
        } else {
            c17 c17Var4 = ci8Var2.b;
            Object obj = c17Var4.a;
            dze dzeVar6 = ci8Var2.a;
            if (dzeVar6.p() || dzeVar6.g(c17Var4.a, azeVar2).f) {
                kv6Var = kv6Var4;
                z2 = true;
            } else {
                kv6Var = kv6Var4;
                z2 = false;
            }
            long j9 = (ci8Var2.b.c() || z2) ? ci8Var2.c : ci8Var2.s;
            if (v64Var != null) {
                c17Var = c17Var4;
                j = 1;
                dzeVar2 = dzeVar;
                Pair S = S(dzeVar2, v64Var, true, i6, z13, czeVar2, azeVar2);
                if (S == null) {
                    i = dzeVar2.a(z13);
                    longValue = j9;
                    z11 = true;
                    z10 = false;
                    z9 = false;
                } else {
                    long j10 = v64Var.c;
                    Object obj2 = S.first;
                    if (j10 == -9223372036854775807L) {
                        i = dzeVar2.g(obj2, azeVar2).c;
                        longValue = j9;
                        z8 = false;
                    } else {
                        longValue = ((Long) S.second).longValue();
                        obj = obj2;
                        i = -1;
                        z8 = true;
                    }
                    z9 = ci8Var2.e == 4;
                    z10 = z8;
                    z11 = false;
                }
                z4 = z11;
                z5 = z10;
                z3 = z9;
                i2 = -1;
                long j11 = longValue;
                czeVar = czeVar2;
                j2 = j11;
            } else {
                c17Var = c17Var4;
                j = 1;
                dzeVar2 = dzeVar;
                if (ci8Var2.a.p()) {
                    i = dzeVar2.a(z13);
                    czeVar = czeVar2;
                } else if (dzeVar2.b(obj) == -1) {
                    int T = T(czeVar2, azeVar2, i6, z13, obj, ci8Var2.a, dzeVar2);
                    czeVar = czeVar2;
                    dzeVar2 = dzeVar2;
                    azeVar2 = azeVar2;
                    if (T == -1) {
                        i3 = dzeVar2.a(z13);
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
                    czeVar = czeVar2;
                    if (j9 == -9223372036854775807L) {
                        int i7 = dzeVar2.g(obj, azeVar2).c;
                        obj = obj;
                        i = i7;
                    } else if (z2) {
                        ci8Var2.a.g(c17Var.a, azeVar2);
                        if (ci8Var2.a.m(azeVar2.c, czeVar, 0L).m == ci8Var2.a.b(c17Var.a)) {
                            Pair i8 = dzeVar2.i(czeVar, azeVar2, dzeVar2.g(obj, azeVar2).c, j9 + azeVar2.e);
                            obj = i8.first;
                            j3 = ((Long) i8.second).longValue();
                        } else if (dzeVar2.g(obj, azeVar2).d != -9223372036854775807L) {
                            j3 = ojf.k(j9, 0L, azeVar2.d - 1);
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
                Pair i9 = dzeVar2.i(czeVar, azeVar2, i, -9223372036854775807L);
                obj = i9.first;
                j2 = ((Long) i9.second).longValue();
                ci8Var = ci8Var2;
                azeVar = azeVar2;
                z7 = z14;
                kv6Var2 = kv6Var;
                j4 = -9223372036854775807L;
            } else {
                ci8Var = ci8Var2;
                azeVar = azeVar2;
                z7 = z14;
                kv6Var2 = kv6Var;
                j4 = j2;
            }
            Object obj3 = obj;
            c17 u = kv6Var2.u(ci8Var, dzeVar, obj3, j2, z7, z2);
            ci8 ci8Var3 = ci8Var;
            dzeVar3 = dzeVar;
            int i10 = u.e;
            boolean z16 = i10 == i2 || ((i5 = c17Var.e) != i2 && i10 >= i5);
            boolean equals = c17Var.a.equals(obj3);
            boolean z17 = equals && !c17Var.c() && !u.c() && z16;
            if (!z2 && j9 == j4) {
                Object obj4 = c17Var.a;
                int i11 = c17Var.b;
                if (obj4.equals(u.a)) {
                    dzeVar3.g(u.a, azeVar);
                    if (c17Var.c()) {
                        azeVar.g(i11);
                    }
                    if (u.c()) {
                        azeVar.g(u.b);
                    }
                }
            }
            if (z17) {
                u = c17Var;
            }
            if (!u.c()) {
                if (equals && c17Var.c()) {
                    dzeVar3.g(obj3, azeVar).getClass();
                    fa a = ha.c.a(c17Var.b);
                    a.getClass();
                    long j12 = ci8Var3.c;
                    if (j12 == -9223372036854775807L || 0 > j12) {
                        int i12 = a.a;
                        int i13 = c17Var.c;
                        if (i12 > i13 && a.d[i13] == 2) {
                            long j13 = dzeVar3.g(obj3, azeVar).d;
                            j5 = j13 != -9223372036854775807L ? Math.min(j13 - j, j2) : j2;
                            j6 = j5;
                        }
                    }
                }
                j5 = j2;
                j6 = j4;
            } else if (u.equals(c17Var)) {
                j6 = j4;
                j5 = ci8Var3.s;
            } else {
                dzeVar3.g(u.a, azeVar);
                if (u.c == azeVar.e(u.b)) {
                    ha haVar = ha.c;
                }
                j6 = j4;
                j5 = 0;
            }
            boolean z18 = (u.equals(ci8Var3.b) && j5 == ci8Var3.s) ? false : true;
            int i14 = dzeVar3.b(ci8Var3.b.a) == -1 ? 4 : 3;
            Object obj5 = u.a;
            Object obj6 = ci8Var3.b.a;
            boolean equals2 = obj5.equals(obj6);
            dze dzeVar7 = obj6;
            if (equals2) {
                dzeVar7 = obj6;
                if (u.b != -1) {
                    dzeVar3.g(u.a, azeVar).getClass();
                    fa a2 = ha.c.a(u.b);
                    int i15 = u.c;
                    int[] iArr = a2.d;
                    if (i15 < iArr.length) {
                        int i16 = iArr[i15];
                        dzeVar7 = i15;
                    }
                    i4 = 0;
                    dzeVar4 = i15;
                    u64Var = new u64(u, j5, j6, z3, z4, z5, z18, (z18 || !z || ci8Var3.a.p() || ci8Var3.a.g(ci8Var3.b.a, azeVar).f) ? false : true, i4);
                }
            }
            i4 = i14;
            dzeVar4 = dzeVar7;
            u64Var = new u64(u, j5, j6, z3, z4, z5, z18, (z18 || !z || ci8Var3.a.p() || ci8Var3.a.g(ci8Var3.b.a, azeVar).f) ? false : true, i4);
        }
        c17 c17Var5 = u64Var.a;
        long j14 = u64Var.b;
        try {
            if (u64Var.e) {
                if (this.b0.e != 1) {
                    o0(4);
                }
                O(false, false, false, true);
            }
            lb9[] lb9VarArr2 = this.a;
            int length = lb9VarArr2.length;
            int i17 = 0;
            dze dzeVar8 = dzeVar4;
            while (i17 < length) {
                lb9 lb9Var = lb9VarArr2[i17];
                ni0 ni0Var = lb9Var.a;
                boolean equals3 = ni0Var.J.equals(dzeVar3);
                if (equals3 == 0) {
                    ni0Var.J = dzeVar3;
                    ni0Var.J();
                    ni0Var.z();
                }
                ni0 ni0Var2 = lb9Var.c;
                if (ni0Var2 != null && !ni0Var2.J.equals(dzeVar3)) {
                    ni0Var2.J = dzeVar3;
                    ni0Var2.J();
                    ni0Var2.z();
                }
                i17++;
                dzeVar8 = equals3;
            }
            try {
                if (u64Var.g) {
                    dze dzeVar9 = dzeVar3;
                    if (!dzeVar9.p()) {
                        try {
                            for (iv6 iv6Var = this.K.i; iv6Var != null; iv6Var = iv6Var.m) {
                                if (iv6Var.g.a.equals(c17Var5)) {
                                    iv6Var.g = this.K.l(dzeVar9, iv6Var.g);
                                }
                            }
                            c17Var2 = c17Var5;
                            try {
                                j14 = X(c17Var2, j14, z(), u64Var.d);
                                ci8 ci8Var4 = this.b0;
                                c17 c17Var6 = c17Var2;
                                C0(dzeVar, c17Var6, ci8Var4.a, ci8Var4.b, !u64Var.f ? j14 : -9223372036854775807L, false);
                                if (!u64Var.g || u64Var.c != this.b0.c) {
                                    long j15 = u64Var.c;
                                    z12 = u64Var.h;
                                    if (z12) {
                                        j7 = this.b0.d;
                                        j8 = j14;
                                    } else {
                                        j8 = j14;
                                        j7 = j8;
                                    }
                                    this.b0 = x(c17Var6, j8, j15, j7, z12, u64Var.i);
                                }
                                P();
                                R(dzeVar, this.b0.a);
                                this.b0 = this.b0.j(dzeVar);
                                if (!dzeVar.p()) {
                                    this.p0 = null;
                                }
                                t(false);
                                this.h.j(2);
                            } catch (Throwable th) {
                                th = th;
                                j14 = j14;
                                dzeVar5 = dzeVar9;
                                ci8 ci8Var5 = this.b0;
                                dze dzeVar10 = ci8Var5.a;
                                c17 c17Var7 = ci8Var5.b;
                                c17 c17Var8 = c17Var2;
                                C0(dzeVar5, c17Var8, dzeVar10, c17Var7, !u64Var.f ? j14 : -9223372036854775807L, false);
                                if (!u64Var.g) {
                                }
                                long j16 = u64Var.c;
                                boolean z19 = u64Var.h;
                                this.b0 = x(c17Var8, j14, j16, !z19 ? j14 : this.b0.d, z19, u64Var.i);
                                P();
                                R(dzeVar5, this.b0.a);
                                this.b0 = this.b0.j(dzeVar5);
                                if (!dzeVar5.p()) {
                                }
                                t(false);
                                this.h.j(2);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            c17Var2 = c17Var5;
                        }
                    }
                } else {
                    try {
                        long[] jArr = new long[this.a.length];
                        int i18 = 0;
                        while (true) {
                            lb9VarArr = this.a;
                            if (i18 >= lb9VarArr.length) {
                                break;
                            }
                            jArr[i18] = m(this.K.j[i18], i18);
                            i18++;
                        }
                        long[] jArr2 = new long[lb9VarArr.length];
                        int i19 = 0;
                        while (true) {
                            int length2 = this.a.length;
                            kv6Var3 = this.K;
                            if (i19 >= length2) {
                                break;
                            }
                            jArr2[i19] = m(kv6Var3.k[i19], i19);
                            i19++;
                        }
                        int x = kv6Var3.x(dzeVar3, this.q0, jArr, jArr2);
                        if ((x & 1) != 0) {
                            V(false);
                        } else if ((x & 2) != 0) {
                            f();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        dzeVar8 = dzeVar3;
                        dzeVar5 = dzeVar8;
                        c17Var2 = c17Var5;
                        ci8 ci8Var52 = this.b0;
                        dze dzeVar102 = ci8Var52.a;
                        c17 c17Var72 = ci8Var52.b;
                        c17 c17Var82 = c17Var2;
                        C0(dzeVar5, c17Var82, dzeVar102, c17Var72, !u64Var.f ? j14 : -9223372036854775807L, false);
                        if (!u64Var.g || u64Var.c != this.b0.c) {
                            long j162 = u64Var.c;
                            boolean z192 = u64Var.h;
                            this.b0 = x(c17Var82, j14, j162, !z192 ? j14 : this.b0.d, z192, u64Var.i);
                        }
                        P();
                        R(dzeVar5, this.b0.a);
                        this.b0 = this.b0.j(dzeVar5);
                        if (!dzeVar5.p()) {
                            this.p0 = null;
                        }
                        t(false);
                        this.h.j(2);
                        throw th;
                    }
                }
                c17Var2 = c17Var5;
                ci8 ci8Var42 = this.b0;
                c17 c17Var62 = c17Var2;
                C0(dzeVar, c17Var62, ci8Var42.a, ci8Var42.b, !u64Var.f ? j14 : -9223372036854775807L, false);
                if (!u64Var.g) {
                }
                long j152 = u64Var.c;
                z12 = u64Var.h;
                if (z12) {
                }
                this.b0 = x(c17Var62, j8, j152, j7, z12, u64Var.i);
                P();
                R(dzeVar, this.b0.a);
                this.b0 = this.b0.j(dzeVar);
                if (!dzeVar.p()) {
                }
                t(false);
                this.h.j(2);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            dzeVar5 = dzeVar3;
        }
    }

    public final void u0() {
        iv6 iv6Var = this.K.i;
        if (iv6Var == null) {
            return;
        }
        hm6 hm6Var = iv6Var.o;
        int i = 0;
        while (true) {
            lb9[] lb9VarArr = this.a;
            if (i >= lb9VarArr.length) {
                return;
            }
            if (hm6Var.z(i)) {
                lb9VarArr[i].p();
            }
            i++;
        }
    }

    public final void v(hv6 hv6Var) {
        iv6 iv6Var;
        w64 w64Var;
        kv6 kv6Var = this.K;
        iv6 iv6Var2 = kv6Var.l;
        cc3 cc3Var = this.y;
        if (iv6Var2 == null || iv6Var2.a != hv6Var) {
            int i = 0;
            while (true) {
                if (i >= kv6Var.q.size()) {
                    iv6Var = null;
                    break;
                }
                iv6Var = (iv6) kv6Var.q.get(i);
                if (iv6Var.a == hv6Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (iv6Var != null) {
                d7i.q(!iv6Var.e);
                float f = cc3Var.g().a;
                ci8 ci8Var = this.b0;
                iv6Var.f(f, ci8Var.a, ci8Var.l);
                iv6 iv6Var3 = kv6Var.m;
                if (iv6Var3 == null || iv6Var3.a != hv6Var) {
                    return;
                }
                D();
                return;
            }
            return;
        }
        iv6Var2.getClass();
        if (!iv6Var2.e) {
            float f2 = cc3Var.g().a;
            ci8 ci8Var2 = this.b0;
            iv6Var2.f(f2, ci8Var2.a, ci8Var2.l);
        }
        y0(iv6Var2.g.a, iv6Var2.o);
        if (iv6Var2 == kv6Var.i) {
            Q(iv6Var2.g.b, true);
            d7i.q(!z());
            j(kv6Var.d().e(), new boolean[this.a.length]);
            a0(iv6Var2);
            ci8 ci8Var3 = this.b0;
            c17 c17Var = ci8Var3.b;
            long j = iv6Var2.g.b;
            w64Var = this;
            w64Var.b0 = x(c17Var, j, ci8Var3.c, j, false, 5);
        } else {
            w64Var = this;
        }
        w64Var.C();
    }

    public final void v0(boolean z, boolean z2) {
        O(z || !this.l0, false, true, false);
        this.c0.a(z2 ? 1 : 0);
        bc3 bc3Var = this.f;
        ConcurrentHashMap concurrentHashMap = bc3Var.p;
        yi8 yi8Var = this.O;
        ac3 ac3Var = (ac3) concurrentHashMap.get(yi8Var);
        if (ac3Var != null) {
            int i = ac3Var.a - 1;
            ac3Var.a = i;
            if (i == 0) {
                concurrentHashMap.remove(yi8Var);
                bc3Var.d();
            }
        }
        this.T.c(1, this.b0.l);
        o0(1);
    }

    public final void w(di8 di8Var, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.c0.a(1);
            }
            this.b0 = this.b0.g(di8Var);
        }
        float f2 = di8Var.a;
        iv6 iv6Var = this.K.i;
        while (true) {
            i = 0;
            if (iv6Var == null) {
                break;
            }
            z64[] z64VarArr = (z64[]) iv6Var.o.d;
            int length = z64VarArr.length;
            while (i < length) {
                z64 z64Var = z64VarArr[i];
                if (z64Var != null) {
                    z64Var.q(f2);
                }
                i++;
            }
            iv6Var = iv6Var.m;
        }
        lb9[] lb9VarArr = this.a;
        int length2 = lb9VarArr.length;
        while (i < length2) {
            lb9 lb9Var = lb9VarArr[i];
            float f3 = di8Var.a;
            lb9Var.a.E(f, f3);
            ni0 ni0Var = lb9Var.c;
            if (ni0Var != null) {
                ni0Var.E(f, f3);
            }
            i++;
        }
    }

    public final void w0() {
        cc3 cc3Var = this.y;
        cc3Var.b = false;
        ke2 ke2Var = (ke2) cc3Var.c;
        if (ke2Var.c) {
            ke2Var.a(ke2Var.r());
            ke2Var.c = false;
        }
        for (lb9 lb9Var : this.a) {
            ni0 ni0Var = lb9Var.c;
            ni0 ni0Var2 = lb9Var.a;
            if (lb9.k(ni0Var2)) {
                lb9.b(ni0Var2);
            }
            if (ni0Var != null && ni0Var.n != 0) {
                lb9.b(ni0Var);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ci8 x(c17 c17Var, long j, long j2, long j3, boolean z, int i) {
        da9 da9Var;
        iv6 iv6Var;
        boolean z2;
        this.t0 = (!this.t0 && j == this.b0.s && c17Var.equals(this.b0.b)) ? false : true;
        P();
        ci8 ci8Var = this.b0;
        m8f m8fVar = ci8Var.h;
        hm6 hm6Var = ci8Var.i;
        List list = ci8Var.j;
        if (this.L.l) {
            iv6 iv6Var2 = this.K.i;
            if (iv6Var2 == null) {
                m8fVar = m8f.d;
                hm6Var = this.e;
            } else {
                m8fVar = iv6Var2.n;
                hm6Var = iv6Var2.o;
            }
            z64[] z64VarArr = (z64[]) hm6Var.d;
            vp5 vp5Var = new vp5(4);
            boolean z3 = false;
            for (z64 z64Var : z64VarArr) {
                if (z64Var != null) {
                    tg7 tg7Var = z64Var.i(0).m;
                    if (tg7Var == null) {
                        vp5Var.c(new tg7(new rg7[0]));
                    } else {
                        vp5Var.c(tg7Var);
                        z3 = true;
                    }
                }
            }
            if (z3) {
                da9Var = vp5Var.g();
            } else {
                sn4 sn4Var = xp5.b;
                da9Var = da9.e;
            }
            list = da9Var;
            if (iv6Var2 != null) {
                jv6 jv6Var = iv6Var2.g;
                if (jv6Var.d != j2) {
                    iv6Var2.g = jv6Var.a(j2);
                }
            }
            lb9[] lb9VarArr = this.a;
            if (!z() && (iv6Var = this.K.i) != null) {
                hm6 hm6Var2 = iv6Var.o;
                int i2 = 0;
                boolean z4 = false;
                while (true) {
                    if (i2 >= lb9VarArr.length) {
                        z2 = true;
                        break;
                    }
                    if (hm6Var2.z(i2)) {
                        if (lb9VarArr[i2].a.b != 1) {
                            z2 = false;
                            break;
                        }
                        if (((kb9[]) hm6Var2.c)[i2].a != 0) {
                            z4 = true;
                        }
                    }
                    i2++;
                }
                boolean z5 = z4 && z2;
                if (z5 != this.n0) {
                    this.n0 = z5;
                    if (!z5 && this.b0.p) {
                        this.h.j(2);
                    }
                }
            }
        } else if (!c17Var.equals(ci8Var.b)) {
            m8fVar = m8f.d;
            hm6Var = this.e;
            sn4 sn4Var2 = xp5.b;
            list = da9.e;
        }
        hm6 hm6Var3 = hm6Var;
        List list2 = list;
        m8f m8fVar2 = m8fVar;
        if (z) {
            t64 t64Var = this.c0;
            if (!t64Var.d || t64Var.e == 5) {
                t64Var.a = true;
                t64Var.d = true;
                t64Var.e = i;
            } else {
                d7i.f(i == 5);
            }
        }
        ci8 ci8Var2 = this.b0;
        return ci8Var2.d(c17Var, j, j2, j3, o(ci8Var2.q), m8fVar2, hm6Var3, list2);
    }

    public final void x0() {
        iv6 iv6Var = this.K.l;
        boolean z = this.i0 || (iv6Var != null && iv6Var.a.d());
        ci8 ci8Var = this.b0;
        if (z != ci8Var.g) {
            this.b0 = ci8Var.b(z);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y0(c17 c17Var, hm6 hm6Var) {
        boolean z;
        int length;
        int i;
        iv6 iv6Var = this.K.l;
        iv6Var.getClass();
        o(iv6Var.d());
        if (t0(this.b0.a, iv6Var.g.a)) {
            long j = this.M.h;
        }
        dze dzeVar = this.b0.a;
        float f = this.y.g().a;
        boolean z2 = this.b0.l;
        z64[] z64VarArr = (z64[]) hm6Var.d;
        bc3 bc3Var = this.f;
        bc3Var.getClass();
        bq5 bq5Var = bc3Var.o;
        yi8 yi8Var = this.O;
        Integer num = (Integer) bq5Var.get(yi8Var.a);
        int intValue = (num == null || num.intValue() == -1) ? bc3Var.l : num.intValue();
        ac3 ac3Var = (ac3) bc3Var.p.get(yi8Var);
        ac3Var.getClass();
        if (intValue == -1) {
            ku6 ku6Var = dzeVar.m(dzeVar.g(c17Var.a, bc3Var.b).c, bc3Var.a, 0L).b.b;
            if (ku6Var != null) {
                String scheme = ku6Var.a.getScheme();
                if (TextUtils.isEmpty(scheme) || bc3.r.contains(scheme)) {
                    z = true;
                    length = z64VarArr.length;
                    i = 0;
                    int i2 = 0;
                    while (true) {
                        int i3 = 13107200;
                        if (i >= length) {
                            z64 z64Var = z64VarArr[i];
                            if (z64Var != null) {
                                switch (z64Var.c().c) {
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
                                        r28.d();
                                        break;
                                }
                                return;
                            }
                            i++;
                        } else {
                            intValue = ojf.j(i2, 13107200, 210239488);
                        }
                    }
                }
            }
            z = false;
            length = z64VarArr.length;
            i = 0;
            int i22 = 0;
            while (true) {
                int i32 = 13107200;
                if (i >= length) {
                }
                i++;
            }
        }
        ac3Var.c = intValue;
        bc3Var.d();
    }

    public final boolean z() {
        for (int i = 0; i < this.a.length; i++) {
            kv6 kv6Var = this.K;
            if (kv6Var.i != kv6Var.j[i]) {
                return true;
            }
        }
        return false;
    }

    public final void z0(List list, int i, int i2) {
        this.c0.a(1);
        p17 p17Var = this.L;
        p17Var.getClass();
        ArrayList arrayList = p17Var.c;
        d7i.f(i >= 0 && i <= i2 && i2 <= arrayList.size());
        d7i.f(list.size() == i2 - i);
        for (int i3 = i; i3 < i2; i3++) {
            ((o17) arrayList.get(i3)).a.t((pu6) list.get(i3 - i));
        }
        u(p17Var.b(), false);
    }
}
