// default package

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zs5 implements km6, om6, ipa, re4, l9a {
    public static final Set t0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList H;
    public final List I;
    public final ws5 J;
    public final ws5 K;
    public final Handler L;
    public final ArrayList M;
    public final Map N;
    public el2 O;
    public ys5[] P;
    public int[] Q;
    public final HashSet R;
    public final SparseIntArray S;
    public xs5 T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public int Y;
    public ew4 Z;
    public final String a;
    public ew4 a0;
    public final byte b;
    public boolean b0;
    public final hn4 c;
    public okc c0;
    public final xr5 d;
    public Set d0;
    public final re3 e;
    public int[] e0;
    public final ew4 f;
    public int f0;
    public boolean g0;
    public final dx3 h;
    public boolean[] h0;
    public boolean[] i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public final ax3 n;
    public boolean n0;
    public long o0;
    public boolean p0;
    public long q0;
    public final ewe r;
    public vw3 r0;
    public final p97 s;
    public zr5 s0;
    public final lq w;
    public final boolean x;
    public final ty y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [ws5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [ws5] */
    public zs5(String str, int i, hn4 hn4Var, xr5 xr5Var, Map map, re3 re3Var, long j, ew4 ew4Var, dx3 dx3Var, ax3 ax3Var, ewe eweVar, lq lqVar, int i2, pp9 pp9Var) {
        this.a = str;
        this.b = i;
        this.c = hn4Var;
        this.d = xr5Var;
        this.N = map;
        this.e = re3Var;
        this.f = ew4Var;
        this.h = dx3Var;
        this.n = ax3Var;
        this.r = eweVar;
        this.w = lqVar;
        this.x = i2;
        this.s = pp9Var != null ? new p97((Object) pp9Var, (byte) 5) : new p97("Loader:HlsSampleStreamWrapper");
        ty tyVar = new ty();
        tyVar.c = null;
        final byte b = 0;
        tyVar.b = false;
        tyVar.d = null;
        this.y = tyVar;
        this.Q = new int[0];
        Set set = t0;
        this.R = new HashSet(set.size());
        this.S = new SparseIntArray(set.size());
        this.P = new ys5[0];
        this.i0 = new boolean[0];
        this.h0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.H = arrayList;
        this.I = DesugarCollections.unmodifiableList(arrayList);
        this.M = new ArrayList();
        this.J = new Runnable(this) { // from class: ws5
            public final /* synthetic */ zs5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                zs5 zs5Var = this.b;
                switch (b2) {
                    case 0:
                        zs5Var.C();
                        break;
                    default:
                        for (ys5 ys5Var : zs5Var.P) {
                            ys5Var.K(zs5Var.o0);
                        }
                        zs5Var.W = true;
                        zs5Var.C();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.K = new Runnable(this) { // from class: ws5
            public final /* synthetic */ zs5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                zs5 zs5Var = this.b;
                switch (b22) {
                    case 0:
                        zs5Var.C();
                        break;
                    default:
                        for (ys5 ys5Var : zs5Var.P) {
                            ys5Var.K(zs5Var.o0);
                        }
                        zs5Var.W = true;
                        zs5Var.C();
                        break;
                }
            }
        };
        this.L = ovc.r(null);
        this.j0 = j;
        this.k0 = j;
        this.o0 = Long.MIN_VALUE;
    }

    public static int A(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    public static eu3 k(int i, int i2) {
        v0e.g("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new eu3();
    }

    public static ew4 r(ew4 ew4Var, ew4 ew4Var2, boolean z) {
        String b;
        if (ew4Var == null) {
            return ew4Var2;
        }
        String str = ew4Var.l;
        String str2 = ew4Var2.t;
        int h = ns7.h(str2);
        if (ovc.x(h, str) == 1) {
            b = ovc.y(h, str);
            str2 = ns7.d(b);
        } else {
            b = ns7.b(str, str2);
        }
        ew4Var2.o = ew4Var.o;
        ew4Var2.p = ew4Var.p;
        ew4Var2.q = ew4Var.q;
        ew4Var2.r = ew4Var.r;
        dw4 a = ew4Var2.a();
        a.a = ew4Var.a;
        a.b = ew4Var.b;
        a.c = uz5.q(ew4Var.c);
        a.d = ew4Var.d;
        a.e = ew4Var.e;
        a.f = ew4Var.f;
        a.i = z ? ew4Var.i : -1;
        a.j = z ? ew4Var.j : -1;
        a.k = b;
        a.q = ew4Var.q;
        a.o = ew4Var.p;
        a.n = ew4Var.o;
        a.p = ew4Var.r;
        if (h == 2) {
            a.z = ew4Var.A;
            a.A = ew4Var.B;
            a.a(ew4Var.F);
        }
        if (str2 != null) {
            a.s = ns7.n(str2);
        }
        int i = ew4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        es7 es7Var = ew4Var.m;
        if (es7Var != null) {
            es7 es7Var2 = ew4Var2.m;
            if (es7Var2 != null) {
                es7Var = es7Var2.b(es7Var);
            }
            a.l = es7Var;
        }
        return new ew4(a);
    }

    public final boolean B() {
        return this.k0 != -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C() {
        int i;
        if (!this.b0 && this.e0 == null && this.W) {
            int i2 = 0;
            for (ys5 ys5Var : this.P) {
                if (ys5Var.y() == null) {
                    return;
                }
            }
            okc okcVar = this.c0;
            if (okcVar != null) {
                int i3 = okcVar.a;
                int[] iArr = new int[i3];
                this.e0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        ys5[] ys5VarArr = this.P;
                        if (i5 < ys5VarArr.length) {
                            ew4 y = ys5VarArr[i5].y();
                            y.getClass();
                            ew4 ew4Var = this.c0.a(i4).d[0];
                            String str = y.t;
                            String str2 = ew4Var.t;
                            int h = ns7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == ew4Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == ns7.h(str2)) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                    }
                    this.e0[i4] = i5;
                }
                ArrayList arrayList = this.M;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((vs5) obj).c();
                }
                return;
            }
            int length = this.P.length;
            int i6 = 0;
            int i7 = -1;
            int i8 = -2;
            while (true) {
                int i9 = 1;
                if (i6 >= length) {
                    break;
                }
                ew4 y2 = this.P[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (ns7.m(str3)) {
                    i9 = 2;
                } else if (!ns7.i(str3)) {
                    i9 = ns7.l(str3) ? 3 : -2;
                }
                if (A(i9) > A(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            nkc nkcVar = this.d.i;
            int i10 = nkcVar.a;
            this.f0 = -1;
            this.e0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.e0[i11] = i11;
            }
            nkc[] nkcVarArr = new nkc[length];
            int i12 = 0;
            while (i12 < length) {
                ew4 y3 = this.P[i12].y();
                y3.getClass();
                ew4 ew4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    ew4[] ew4VarArr = new ew4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        ew4 ew4Var3 = nkcVar.d[i13];
                        if (i8 == 1 && ew4Var2 != null) {
                            ew4Var3 = ew4Var3.e(ew4Var2);
                        }
                        ew4VarArr[i13] = i10 == 1 ? y3.e(ew4Var3) : r(ew4Var3, y3, true);
                    }
                    nkcVarArr[i12] = new nkc(str4, ew4VarArr);
                    this.f0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !ns7.i(y3.t)) {
                        ew4Var2 = null;
                    }
                    StringBuilder l = y40.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    dw4 a = r(ew4Var2, y3, false).a();
                    a.m = str4;
                    nkcVarArr[i12] = new nkc(sb, new ew4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.c0 = p(nkcVarArr);
            nif.q(this.d0 == null ? 1 : i14);
            this.d0 = Collections.EMPTY_SET;
            this.X = true;
            this.c.R0();
        }
    }

    public final void D() {
        this.s.g();
        xr5 xr5Var = this.d;
        fj0 fj0Var = xr5Var.o;
        if (fj0Var != null) {
            throw fj0Var;
        }
        Uri uri = xr5Var.p;
        if (uri == null || !uri.equals(xr5Var.q)) {
            return;
        }
        xr5Var.g.i(xr5Var.p);
    }

    public final void E(nkc[] nkcVarArr, int... iArr) {
        this.c0 = p(nkcVarArr);
        this.d0 = new HashSet();
        for (int i : iArr) {
            this.d0.add(this.c0.a(i));
        }
        this.f0 = 0;
        this.L.post(new ff5(this.c, (byte) 16));
        this.X = true;
    }

    @Override // re4
    public final void E0() {
        this.p0 = true;
        this.L.post(this.K);
    }

    public final void F() {
        for (ys5 ys5Var : this.P) {
            ys5Var.G(this.l0);
        }
        this.l0 = false;
    }

    @Override // km6
    public final void G(nm6 nm6Var, long j, long j2, int i) {
        el2 el2Var = (el2) nm6Var;
        hm6 hm6Var = new hm6(el2Var.a, el2Var.b, j);
        if (i != 0) {
            sjb sjbVar = el2Var.r;
            hm6Var.d = sjbVar.c;
            hm6Var.e = sjbVar.d;
            hm6Var.f = j2;
            hm6Var.g = sjbVar.b;
        }
        this.w.v(new im6(hm6Var), el2Var.c, this.b, el2Var.d, el2Var.e, el2Var.f, el2Var.h, el2Var.n, i);
    }

    public final boolean H(long j, boolean z) {
        zr5 zr5Var;
        int i;
        boolean J;
        this.j0 = j;
        if (B()) {
            this.k0 = j;
            return true;
        }
        boolean z2 = this.d.r;
        ArrayList arrayList = this.H;
        if (z2) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                zr5Var = (zr5) arrayList.get(i2);
                if (zr5Var.h == j) {
                    break;
                }
            }
        }
        zr5Var = null;
        if (this.W && !z && !arrayList.isEmpty()) {
            int length = this.P.length;
            for (0; i < length; i + 1) {
                ys5 ys5Var = this.P[i];
                if (zr5Var != null) {
                    J = ys5Var.I(zr5Var.f(i));
                } else {
                    long i3 = i();
                    J = ys5Var.J(j, i3 == Long.MIN_VALUE || j < i3);
                }
                i = (J || (!this.i0[i] && this.g0)) ? i + 1 : 0;
            }
            return false;
        }
        this.k0 = j;
        this.n0 = false;
        arrayList.clear();
        p97 p97Var = this.s;
        if (!p97Var.c0()) {
            p97Var.d = null;
            F();
            return true;
        }
        if (this.W) {
            for (ys5 ys5Var2 : this.P) {
                ys5Var2.l();
            }
        }
        p97Var.o();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(long j) {
        boolean z;
        if (this.n0) {
            long j2 = this.o0;
            if (j2 != Long.MIN_VALUE && (j == Long.MIN_VALUE || j > j2)) {
                z = true;
                this.o0 = j;
                if (this.W) {
                    for (ys5 ys5Var : this.P) {
                        ys5Var.K(j);
                    }
                }
                if (z) {
                    return;
                }
                this.n0 = false;
                this.c.V(this);
                return;
            }
        }
        z = false;
        this.o0 = j;
        if (this.W) {
        }
        if (z) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [ys5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [ys5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [rkc] */
    /* JADX WARN: Type inference failed for: r5v4, types: [m9a, ys5] */
    /* JADX WARN: Type inference failed for: r5v6, types: [eu3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // re4
    public final rkc I1(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = t0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.R;
        SparseIntArray sparseIntArray = this.S;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            nif.f(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.Q[i3] = i;
                }
                r5 = this.Q[i3] == i ? this.P[i3] : k(i, i2);
            }
        } else {
            int i4 = 0;
            while (true) {
                ?? r1 = this.P;
                if (i4 >= r1.length) {
                    break;
                }
                if (this.Q[i4] == i) {
                    r5 = r1[i4];
                    break;
                }
                i4++;
            }
        }
        if (r5 == 0) {
            if (this.p0) {
                return k(i, i2);
            }
            int length = this.P.length;
            boolean z = i2 == 1 || i2 == 2;
            r5 = new ys5(this.e, this.h, this.n, this.N);
            r5.t = this.j0;
            if (z) {
                r5.L = this.r0;
                r5.C = true;
            }
            long j = this.q0;
            if (r5.I != j) {
                r5.I = j;
                r5.C = true;
            }
            if (this.s0 != null) {
                r5.F = r6.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.Q, i5);
            this.Q = copyOf;
            copyOf[length] = i;
            ys5[] ys5VarArr = this.P;
            String str = ovc.a;
            ?? copyOf2 = Arrays.copyOf(ys5VarArr, ys5VarArr.length + 1);
            copyOf2[ys5VarArr.length] = r5;
            this.P = (ys5[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.i0, i5);
            this.i0 = copyOf3;
            copyOf3[length] = z;
            this.g0 |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (A(i2) > A(this.U)) {
                this.V = length;
                this.U = i2;
            }
            this.h0 = Arrays.copyOf(this.h0, i5);
        }
        if (i2 != 5) {
            return r5;
        }
        xs5 xs5Var = this.T;
        if (xs5Var != null) {
            return xs5Var;
        }
        xs5 xs5Var2 = new xs5(r5, this.x ? 1 : 0);
        this.T = xs5Var2;
        return xs5Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013a  */
    @Override // km6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lm6 V(nm6 nm6Var, long j, long j2, IOException iOException, int i) {
        fm6 fm6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        lm6 lm6Var;
        boolean a2;
        int i2;
        el2 el2Var = (el2) nm6Var;
        xr5 xr5Var = this.d;
        yr5 yr5Var = xr5Var.h;
        boolean z3 = el2Var instanceof zr5;
        if (z3 && !((zr5) el2Var).h() && (iOException instanceof rt5) && ((i2 = ((rt5) iOException).c) == 410 || i2 == 404)) {
            return p97.x;
        }
        long j4 = el2Var.r.b;
        hm6 hm6Var = new hm6(el2Var.a, el2Var.b, j);
        sjb sjbVar = el2Var.r;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = j4;
        im6 im6Var = new im6(hm6Var);
        ovc.n0(el2Var.h);
        ovc.n0(el2Var.n);
        rd rdVar = new rd((Object) iOException, i, (byte) 6);
        boolean z4 = el2Var instanceof zr5;
        if (z4) {
            fm6Var = xr5Var.a(((zr5) el2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = xr5Var.s.length();
            boolean z5 = yr5Var != null && yr5Var.k;
            fm6Var = new fm6(z5, 1, 0, length, xr5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        gm6 e = ewe.e(fm6Var, rdVar);
        if (e != null) {
            byte b = e.a;
            if (yr5Var == null || !yr5Var.k) {
                yr5Var = null;
            }
            int i3 = e.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (yr5Var != null) {
                    xr5Var.s.f();
                    a = yr5Var.a(j5);
                } else if (z4) {
                    dg3 dg3Var = xr5Var.g;
                    Uri uri = ((zr5) el2Var).y;
                    cg3 cg3Var = (cg3) dg3Var.d.get(uri);
                    a = cg3Var != null ? cg3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    wzb.b(le9.l(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = xr5Var.i.a(el2Var.d);
                if (a3 != -1 && (u = xr5Var.s.u(a3)) != -1) {
                    a = xr5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long g = ewe.g(rdVar);
                lm6Var = g != -9223372036854775807L ? new lm6(0, g) : p97.H;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.H;
                    nif.q(((zr5) nk4.n(1, arrayList)) == el2Var);
                    if (arrayList.isEmpty()) {
                        this.k0 = this.j0;
                    } else {
                        ((zr5) kcf.c(arrayList)).d0 = true;
                    }
                }
                lm6Var = p97.y;
            }
            lm6 lm6Var2 = lm6Var;
            a2 = lm6Var2.a();
            this.w.s(im6Var, el2Var.c, this.b, el2Var.d, el2Var.e, el2Var.f, el2Var.h, el2Var.n, iOException, !a2);
            if (!a2) {
                this.O = null;
            }
            if (z2) {
                if (!this.X) {
                    vm6 vm6Var = new vm6();
                    vm6Var.a = this.j0;
                    u(new wm6(vm6Var));
                    return lm6Var2;
                }
                this.c.V(this);
            }
            return lm6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        lm6 lm6Var22 = lm6Var;
        a2 = lm6Var22.a();
        this.w.s(im6Var, el2Var.c, this.b, el2Var.d, el2Var.e, el2Var.f, el2Var.h, el2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return lm6Var22;
    }

    @Override // l9a
    public final void a() {
        this.L.post(this.J);
    }

    public final void b() {
        nif.q(this.X);
        this.c0.getClass();
        this.d0.getClass();
    }

    @Override // om6
    public final void d() {
        for (ys5 ys5Var : this.P) {
            ys5Var.G(true);
            xw3 xw3Var = ys5Var.h;
            if (xw3Var != null) {
                xw3Var.c(ys5Var.e);
                ys5Var.h = null;
                ys5Var.g = null;
            }
        }
    }

    @Override // ipa
    public final boolean f() {
        return this.s.c0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0031, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(int i) {
        int i2 = i;
        while (true) {
            ArrayList arrayList = this.H;
            if (i2 >= arrayList.size()) {
                zr5 zr5Var = (zr5) arrayList.get(i);
                for (int i3 = 0; i3 < this.P.length; i3++) {
                    if (this.P[i3].v() <= zr5Var.f(i3)) {
                    }
                }
                return true;
            }
            if (((zr5) arrayList.get(i2)).f0) {
                break;
            }
            i2++;
        }
    }

    @Override // ipa
    public final long i() {
        if (B()) {
            return this.k0;
        }
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        return z().n;
    }

    @Override // km6
    public final void o(nm6 nm6Var, long j, long j2, boolean z) {
        el2 el2Var = (el2) nm6Var;
        this.O = null;
        hm6 hm6Var = new hm6(el2Var.a, el2Var.b, j);
        sjb sjbVar = el2Var.r;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        this.r.getClass();
        this.w.p(im6Var, el2Var.c, this.b, el2Var.d, el2Var.e, el2Var.f, el2Var.h, el2Var.n);
        if (z) {
            return;
        }
        if (B() || this.Y == 0) {
            F();
        }
        if (this.Y > 0) {
            this.c.V(this);
        }
    }

    public final okc p(nkc[] nkcVarArr) {
        for (int i = 0; i < nkcVarArr.length; i++) {
            nkc nkcVar = nkcVarArr[i];
            ew4[] ew4VarArr = new ew4[nkcVar.a];
            for (int i2 = 0; i2 < nkcVar.a; i2++) {
                ew4 ew4Var = nkcVar.d[i2];
                int X0 = this.h.X0(ew4Var);
                dw4 a = ew4Var.a();
                a.W = X0;
                ew4VarArr[i2] = new ew4(a);
            }
            nkcVarArr[i] = new nkc(nkcVar.b, ew4VarArr);
        }
        return new okc(nkcVarArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x049d  */
    @Override // ipa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u(wm6 wm6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        wm6 wm6Var2;
        uz4 uz4Var;
        long j3;
        xr5 xr5Var;
        boolean z;
        Uri b;
        long j4;
        xr5 xr5Var2;
        zr5 zr5Var;
        long j5;
        ty tyVar;
        boolean z2;
        byte[] bArr;
        p97 p97Var;
        boolean z3;
        byte[] bArr2;
        ib3 ib3Var;
        gs5 gs5Var;
        wv8 wv8Var;
        ob3 ob3Var;
        ib3 ib3Var2;
        boolean z4;
        ax5 ax5Var;
        jd8 jd8Var;
        q51 q51Var;
        pbc pbcVar;
        byte[] bArr3;
        ib3 ib3Var3;
        String str;
        cg3 cg3Var;
        wr5 f;
        boolean z5;
        el2 el2Var;
        boolean z6;
        long j6;
        cg3 cg3Var2;
        if (!this.n0) {
            p97 p97Var2 = this.s;
            if (!p97Var2.c0() && !p97Var2.Y()) {
                if (B()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.k0;
                    for (ys5 ys5Var : this.P) {
                        ys5Var.t = this.k0;
                    }
                    list = list2;
                    j = max;
                } else {
                    zr5 z7 = z();
                    boolean z8 = z7.b0;
                    long j7 = z7.h;
                    if (z8 && z7.h()) {
                        long j8 = z7.e0;
                        max = j8 != -9223372036854775807L ? j7 + j8 : -9223372036854775807L;
                    } else {
                        max = Math.max(this.j0, j7);
                    }
                    long j9 = this.j0;
                    boolean z9 = this.W;
                    List list3 = this.I;
                    if (z9) {
                        for (ys5 ys5Var2 : this.P) {
                            j9 = Math.max(j9, ys5Var2.t());
                        }
                    }
                    j = j9;
                    list = list3;
                }
                ty tyVar2 = this.y;
                tyVar2.c = null;
                tyVar2.b = false;
                tyVar2.d = null;
                boolean z10 = this.X || !list.isEmpty();
                xr5 xr5Var3 = this.d;
                uz4 uz4Var2 = (uz4) xr5Var3.k.a;
                us5[] us5VarArr = xr5Var3.e;
                dg3 dg3Var = xr5Var3.g;
                zr5 zr5Var2 = list.isEmpty() ? null : (zr5) kcf.c(list);
                if (zr5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    uz4Var = uz4Var2;
                    wm6Var2 = wm6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = xr5Var3.i.a(zr5Var2.d);
                    wm6Var2 = wm6Var;
                    uz4Var = uz4Var2;
                }
                long j10 = wm6Var2.a;
                long j11 = max - j10;
                long j12 = xr5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (zr5Var2 == null || xr5Var3.r) {
                    j3 = j13;
                    xr5Var = xr5Var3;
                } else {
                    xr5Var = xr5Var3;
                    j3 = j13;
                    long j14 = zr5Var2.n - zr5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                wy6[] b2 = xr5Var.b(zr5Var2, max);
                if (a != -1) {
                    id4 id4Var = xr5Var.s;
                    if (id4Var.a(id4Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        zr5 zr5Var3 = zr5Var2;
                        xr5Var.s.b(j10, j11, j3, list, b2);
                        int m = xr5Var.s.m();
                        boolean z11 = a == m;
                        b = us5VarArr[m].b();
                        yr5 yr5Var = xr5Var.h;
                        String str2 = (yr5Var == null && yr5Var.k) ? us5VarArr[m].d : null;
                        if (dg3Var.g(b)) {
                            tyVar2.d = b;
                            xr5Var.q = b;
                            p97Var = p97Var2;
                            tyVar = tyVar2;
                        } else {
                            js5 b3 = dg3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            xr5Var.r = b3.c;
                            xr5Var.t = b3.o ? j2 : (j16 + b3.u) - dg3Var.P;
                            long j17 = j16 - dg3Var.P;
                            uz4 uz4Var3 = uz4Var;
                            xr5 xr5Var4 = xr5Var;
                            Pair e = xr5Var4.e(zr5Var3, z11, b3, j17, j15);
                            boolean z12 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z11 || z12 || zr5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = xr5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = us5VarArr[a].b();
                                    b3 = dg3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - dg3Var.P;
                                    Pair e2 = xr5Var4.e(zr5Var3, false, b3, j18, j15);
                                    zr5Var = zr5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    xr5Var2 = xr5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z13 = b3.c;
                                    j5 = b3.k;
                                    uz5 uz5Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = us5VarArr[a].b();
                                        cg3Var = (cg3) dg3Var.d.get(b4);
                                        if (cg3Var != null) {
                                            HashMap hashMap = cg3Var.b;
                                            nif.q(hashMap.containsKey(b4));
                                            bg3 bg3Var = (bg3) hashMap.get(b4);
                                            bg3Var.getClass();
                                            bg3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        xr5Var2.o = new fj0();
                                        p97Var = p97Var2;
                                        tyVar = tyVar2;
                                    } else {
                                        wr5 f2 = xr5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            tyVar = tyVar2;
                                            if (!b3.o) {
                                                tyVar.d = b;
                                                xr5Var2.q = b;
                                            } else if (z10 || uz5Var.isEmpty()) {
                                                tyVar.b = true;
                                            } else {
                                                f2 = new wr5((hs5) kcf.c(uz5Var), (j5 + uz5Var.size()) - 1, -1);
                                            }
                                            p97Var = p97Var2;
                                        } else {
                                            tyVar = tyVar2;
                                        }
                                        boolean z14 = f2.d;
                                        hs5 hs5Var = f2.a;
                                        xr5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        gs5 gs5Var2 = hs5Var.b;
                                        long j19 = hs5Var.e;
                                        Uri d = (gs5Var2 == null || (str = gs5Var2.h) == null) ? null : oof.d(str3, str);
                                        tr5 g = xr5Var2.g(d, m, true);
                                        tyVar.c = g;
                                        if (g == null) {
                                            String str4 = hs5Var.h;
                                            Uri d2 = str4 == null ? null : oof.d(str3, str4);
                                            tr5 g2 = xr5Var2.g(d2, m, false);
                                            tyVar.c = g2;
                                            if (g2 == null) {
                                                boolean z15 = hs5Var instanceof es5 ? ((es5) hs5Var).x || (f2.c == 0 && z13) : z13;
                                                if (zr5Var == null) {
                                                    AtomicInteger atomicInteger = zr5.g0;
                                                } else if (!b.equals(zr5Var.y) || !zr5Var.b0) {
                                                    long j20 = j4 + j19;
                                                    if (!z15 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z14) {
                                                            zf3 zf3Var = xr5Var2.a;
                                                            ib3 ib3Var4 = xr5Var2.b;
                                                            ew4 ew4Var = xr5Var2.f[m];
                                                            List list4 = xr5Var2.j;
                                                            int o = xr5Var2.s.o();
                                                            Object r = xr5Var2.s.r();
                                                            boolean z16 = xr5Var2.m;
                                                            zzb zzbVar = xr5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) uz4Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) uz4Var3.get(d);
                                                            wv8 wv8Var2 = xr5Var2.l;
                                                            AtomicInteger atomicInteger2 = zr5.g0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = oof.d(str3, hs5Var.a);
                                                            p97Var = p97Var2;
                                                            long j21 = hs5Var.r;
                                                            long j22 = hs5Var.s;
                                                            int i = !z14 ? 8 : 0;
                                                            nif.l(d3, "The uri must be set.");
                                                            ob3 ob3Var2 = new ob3(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = hs5Var.n;
                                                                str5.getClass();
                                                                bArr2 = zr5.e(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                ib3Var = new qb(ib3Var4, bArr, bArr2);
                                                            } else {
                                                                ib3Var = ib3Var4;
                                                            }
                                                            gs5Var = hs5Var.b;
                                                            if (gs5Var == null) {
                                                                boolean z17 = bArr4 != null;
                                                                if (z17) {
                                                                    String str6 = gs5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = zr5.e(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z18 = z17;
                                                                Uri d4 = oof.d(str3, gs5Var.a);
                                                                wv8Var = wv8Var2;
                                                                long j23 = gs5Var.r;
                                                                long j24 = gs5Var.s;
                                                                nif.l(d4, "The uri must be set.");
                                                                ob3 ob3Var3 = new ob3(d4, 1, null, map, j23, j24, null, 0);
                                                                if (bArr4 != null) {
                                                                    bArr3.getClass();
                                                                    ib3Var3 = new qb(ib3Var4, bArr4, bArr3);
                                                                } else {
                                                                    ib3Var3 = ib3Var4;
                                                                }
                                                                ib3Var2 = ib3Var3;
                                                                z4 = z18;
                                                                ob3Var = ob3Var3;
                                                            } else {
                                                                wv8Var = wv8Var2;
                                                                ob3Var = null;
                                                                ib3Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + hs5Var.c;
                                                            int i2 = b3.j + hs5Var.d;
                                                            if (zr5Var == null) {
                                                                ob3 ob3Var4 = zr5Var.K;
                                                                boolean z19 = ob3Var == ob3Var4 || (ob3Var != null && ob3Var4 != null && ob3Var.a.equals(ob3Var4.a) && ob3Var.e == ob3Var4.e);
                                                                boolean z20 = b.equals(zr5Var.y) && zr5Var.b0;
                                                                ax5Var = zr5Var.S;
                                                                jd8Var = zr5Var.T;
                                                                q51Var = (z19 && z20 && !zr5Var.d0 && zr5Var.x == i2) ? zr5Var.W : null;
                                                            } else {
                                                                ax5Var = new ax5(null);
                                                                jd8Var = new jd8(10);
                                                                q51Var = null;
                                                            }
                                                            ax5 ax5Var2 = ax5Var;
                                                            jd8 jd8Var2 = jd8Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z21 = !z14;
                                                            boolean z22 = hs5Var.w;
                                                            SparseArray sparseArray = (SparseArray) zzbVar.b;
                                                            pbcVar = (pbc) sparseArray.get(i2);
                                                            if (pbcVar == null) {
                                                                pbcVar = new pbc(9223372036854775806L);
                                                                sparseArray.put(i2, pbcVar);
                                                            }
                                                            tyVar.c = new zr5(zf3Var, ib3Var, ob3Var2, ew4Var, z3, ib3Var2, ob3Var, z4, b, list4, o, r, j25, j26, j27, i3, z21, i2, z22, z16, pbcVar, hs5Var.f, q51Var, ax5Var2, jd8Var2, z2, z15, wv8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                zf3 zf3Var2 = xr5Var2.a;
                                                ib3 ib3Var42 = xr5Var2.b;
                                                ew4 ew4Var2 = xr5Var2.f[m];
                                                List list42 = xr5Var2.j;
                                                int o2 = xr5Var2.s.o();
                                                Object r2 = xr5Var2.s.r();
                                                boolean z162 = xr5Var2.m;
                                                zzb zzbVar2 = xr5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                wv8 wv8Var22 = xr5Var2.l;
                                                AtomicInteger atomicInteger22 = zr5.g0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = oof.d(str3, hs5Var.a);
                                                p97Var = p97Var2;
                                                long j212 = hs5Var.r;
                                                long j222 = hs5Var.s;
                                                if (!z14) {
                                                }
                                                nif.l(d32, "The uri must be set.");
                                                ob3 ob3Var22 = new ob3(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                gs5Var = hs5Var.b;
                                                if (gs5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + hs5Var.c;
                                                int i22 = b3.j + hs5Var.d;
                                                if (zr5Var == null) {
                                                }
                                                ax5 ax5Var22 = ax5Var;
                                                jd8 jd8Var22 = jd8Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z212 = !z14;
                                                boolean z222 = hs5Var.w;
                                                SparseArray sparseArray2 = (SparseArray) zzbVar2.b;
                                                pbcVar = (pbc) sparseArray2.get(i22);
                                                if (pbcVar == null) {
                                                }
                                                tyVar.c = new zr5(zf3Var2, ib3Var, ob3Var22, ew4Var2, z3, ib3Var2, ob3Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z212, i22, z222, z162, pbcVar, hs5Var.f, q51Var, ax5Var22, jd8Var22, z2, z15, wv8Var, str2);
                                            }
                                        }
                                        p97Var = p97Var2;
                                    }
                                }
                            }
                            zr5Var = zr5Var3;
                            xr5Var2 = xr5Var4;
                            String str32 = b3.a;
                            boolean z132 = b3.c;
                            j5 = b3.k;
                            uz5 uz5Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = us5VarArr[a].b();
                                cg3Var = (cg3) dg3Var.d.get(b42);
                                if (cg3Var != null) {
                                }
                            }
                            if (longValue >= j5) {
                            }
                        }
                        z5 = tyVar.b;
                        el2Var = (el2) tyVar.c;
                        Uri uri = (Uri) tyVar.d;
                        if (el2Var != null) {
                            long j28 = this.o0;
                            if (j28 != Long.MIN_VALUE && el2Var.h >= j28) {
                                z6 = true;
                                if (z5) {
                                    j6 = -9223372036854775807L;
                                } else {
                                    if (!z6) {
                                        if (el2Var == null) {
                                            if (uri == null || (cg3Var2 = (cg3) ((as5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            cg3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (el2Var instanceof zr5) {
                                            zr5 zr5Var4 = (zr5) el2Var;
                                            ArrayList arrayList = this.H;
                                            if (!arrayList.isEmpty()) {
                                                if (!z().h()) {
                                                    y(arrayList.size() - 1);
                                                }
                                                if (zr5Var4.H && zr5Var4.f0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((zr5) arrayList.get(size)).h;
                                                        long j30 = zr5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && g(size)) {
                                                            y(size);
                                                            zr5Var4.f0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.s0 = zr5Var4;
                                            this.Z = zr5Var4.d;
                                            this.k0 = j2;
                                            arrayList.add(zr5Var4);
                                            sz5 p = uz5.p();
                                            for (ys5 ys5Var3 : this.P) {
                                                p.c(Integer.valueOf(ys5Var3.z()));
                                            }
                                            hp9 g3 = p.g();
                                            zr5Var4.X = this;
                                            zr5Var4.c0 = g3;
                                            for (ys5 ys5Var4 : this.P) {
                                                ys5Var4.getClass();
                                                ys5Var4.F = zr5Var4.w;
                                                if (zr5Var4.f0) {
                                                    ys5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.O = el2Var;
                                        p97Var.A0(el2Var, this, this.r.f(el2Var.c));
                                        return true;
                                    }
                                    j6 = j2;
                                }
                                this.k0 = j6;
                                this.n0 = true;
                                return true;
                            }
                        }
                        z6 = false;
                        if (z5) {
                        }
                        this.k0 = j6;
                        this.n0 = true;
                        return true;
                    }
                }
                z = false;
                long j152 = max;
                zr5 zr5Var32 = zr5Var2;
                xr5Var.s.b(j10, j11, j3, list, b2);
                int m2 = xr5Var.s.m();
                if (a == m2) {
                }
                b = us5VarArr[m2].b();
                yr5 yr5Var2 = xr5Var.h;
                if (yr5Var2 == null) {
                }
                if (dg3Var.g(b)) {
                }
                z5 = tyVar.b;
                el2Var = (el2) tyVar.c;
                Uri uri2 = (Uri) tyVar.d;
                if (el2Var != null) {
                }
                z6 = false;
                if (z5) {
                }
                this.k0 = j6;
                this.n0 = true;
                return true;
            }
        }
        return false;
    }

    @Override // ipa
    public final long v() {
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        if (B()) {
            return this.k0;
        }
        long j = this.j0;
        zr5 z = z();
        if (!z.b0) {
            ArrayList arrayList = this.H;
            z = arrayList.size() > 1 ? (zr5) y40.g(2, arrayList) : null;
        }
        if (z != null) {
            j = Math.max(j, z.n);
        }
        if (this.W) {
            for (ys5 ys5Var : this.P) {
                j = Math.max(j, ys5Var.s());
            }
        }
        return j;
    }

    @Override // ipa
    public final void w(long j) {
        p97 p97Var = this.s;
        if (p97Var.Y() || B()) {
            return;
        }
        boolean c0 = p97Var.c0();
        xr5 xr5Var = this.d;
        ArrayList arrayList = this.H;
        List list = this.I;
        if (c0) {
            el2 el2Var = this.O;
            el2Var.getClass();
            if (!(el2Var instanceof zr5) || g(arrayList.size() - 1)) {
                long j2 = this.o0;
                if (j2 == Long.MIN_VALUE || el2Var.h < j2) {
                    if (!(xr5Var.o == null ? xr5Var.s.g(j, el2Var, list) : false)) {
                        return;
                    }
                }
                p97Var.o();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && xr5Var.c((zr5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            y(size);
        }
        int min = Math.min(arrayList.size(), (xr5Var.o != null || xr5Var.s.length() < 2) ? list.size() : xr5Var.s.k(j, list));
        if (this.o0 != Long.MIN_VALUE) {
            while (min > 0 && ((zr5) arrayList.get(min - 1)).h >= this.o0) {
                min--;
                r2 = true;
            }
        }
        if (min < arrayList.size()) {
            y(min);
        }
        if (r2) {
            this.k0 = -9223372036854775807L;
            this.n0 = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // km6
    public final void x(nm6 nm6Var, long j, long j2) {
        el2 el2Var = (el2) nm6Var;
        this.O = null;
        if (el2Var instanceof tr5) {
            tr5 tr5Var = (tr5) el2Var;
            byte[] bArr = tr5Var.s;
            xr5 xr5Var = this.d;
            xr5Var.n = bArr;
            ah3 ah3Var = xr5Var.k;
            Uri uri = tr5Var.b.a;
            byte[] bArr2 = tr5Var.x;
            bArr2.getClass();
            uz4 uz4Var = (uz4) ah3Var.a;
            uri.getClass();
        }
        hm6 hm6Var = new hm6(el2Var.a, el2Var.b, j);
        sjb sjbVar = el2Var.r;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        this.r.getClass();
        this.w.r(im6Var, el2Var.c, this.b, el2Var.d, el2Var.e, el2Var.f, el2Var.h, el2Var.n);
        if (this.X) {
            this.c.V(this);
            return;
        }
        vm6 vm6Var = new vm6();
        vm6Var.a = this.j0;
        u(new wm6(vm6Var));
    }

    public final void y(int i) {
        ArrayList arrayList;
        nif.q(!this.s.c0());
        while (true) {
            arrayList = this.H;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (g(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = z().n;
        zr5 zr5Var = (zr5) arrayList.get(i);
        ovc.d0(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.P.length; i2++) {
            this.P[i2].o(zr5Var.f(i2));
        }
        if (arrayList.isEmpty()) {
            this.k0 = Math.max(this.j0, zr5Var.h);
        } else {
            ((zr5) kcf.c(arrayList)).d0 = true;
        }
        this.n0 = false;
        this.w.B(zr5Var.h, this.U, j);
    }

    public final zr5 z() {
        return (zr5) y40.g(1, this.H);
    }

    @Override // re4
    public final void S1(sfa sfaVar) {
    }
}
