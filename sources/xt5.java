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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xt5 implements mn6, qn6, rqa, of4, raa {
    public static final Set t0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList H;
    public final List I;
    public final ut5 J;
    public final ut5 K;
    public final Handler L;
    public final ArrayList M;
    public final Map N;
    public yl2 O;
    public wt5[] P;
    public int[] Q;
    public final HashSet R;
    public final SparseIntArray S;
    public vt5 T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public int Y;
    public cx4 Z;
    public final String a;
    public cx4 a0;
    public final byte b;
    public boolean b0;
    public final kc5 c;
    public w5e c0;
    public final vs5 d;
    public Set d0;
    public final t63 e;
    public int[] e0;
    public final cx4 f;
    public int f0;
    public boolean g0;
    public final fy3 h;
    public boolean[] h0;
    public boolean[] i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public final cy3 n;
    public boolean n0;
    public long o0;
    public boolean p0;
    public long q0;
    public final yhg r;
    public xx3 r0;
    public final ta7 s;
    public xs5 s0;
    public final jr w;
    public final boolean x;
    public final rz y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [ut5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [ut5] */
    public xt5(String str, int i, kc5 kc5Var, vs5 vs5Var, Map map, t63 t63Var, long j, cx4 cx4Var, fy3 fy3Var, cy3 cy3Var, yhg yhgVar, jr jrVar, int i2, br9 br9Var) {
        this.a = str;
        this.b = i;
        this.c = kc5Var;
        this.d = vs5Var;
        this.N = map;
        this.e = t63Var;
        this.f = cx4Var;
        this.h = fy3Var;
        this.n = cy3Var;
        this.r = yhgVar;
        this.w = jrVar;
        this.x = i2;
        this.s = br9Var != null ? new ta7((Object) br9Var, (byte) 5) : new ta7("Loader:HlsSampleStreamWrapper");
        rz rzVar = new rz();
        rzVar.c = null;
        final byte b = 0;
        rzVar.b = false;
        rzVar.d = null;
        this.y = rzVar;
        this.Q = new int[0];
        Set set = t0;
        this.R = new HashSet(set.size());
        this.S = new SparseIntArray(set.size());
        this.P = new wt5[0];
        this.i0 = new boolean[0];
        this.h0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.H = arrayList;
        this.I = DesugarCollections.unmodifiableList(arrayList);
        this.M = new ArrayList();
        this.J = new Runnable(this) { // from class: ut5
            public final /* synthetic */ xt5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                xt5 xt5Var = this.b;
                switch (b2) {
                    case 0:
                        xt5Var.B();
                        break;
                    default:
                        for (wt5 wt5Var : xt5Var.P) {
                            wt5Var.K(xt5Var.o0);
                        }
                        xt5Var.W = true;
                        xt5Var.B();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.K = new Runnable(this) { // from class: ut5
            public final /* synthetic */ xt5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                xt5 xt5Var = this.b;
                switch (b22) {
                    case 0:
                        xt5Var.B();
                        break;
                    default:
                        for (wt5 wt5Var : xt5Var.P) {
                            wt5Var.K(xt5Var.o0);
                        }
                        xt5Var.W = true;
                        xt5Var.B();
                        break;
                }
            }
        };
        this.L = ghe.r(null);
        this.j0 = j;
        this.k0 = j;
        this.o0 = Long.MIN_VALUE;
    }

    public static fv3 n(int i, int i2) {
        rmf.g("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new fv3();
    }

    public static cx4 w(cx4 cx4Var, cx4 cx4Var2, boolean z) {
        String b;
        if (cx4Var == null) {
            return cx4Var2;
        }
        String str = cx4Var.l;
        String str2 = cx4Var2.t;
        int h = vt7.h(str2);
        if (ghe.x(h, str) == 1) {
            b = ghe.y(h, str);
            str2 = vt7.d(b);
        } else {
            b = vt7.b(str, str2);
        }
        cx4Var2.o = cx4Var.o;
        cx4Var2.p = cx4Var.p;
        cx4Var2.q = cx4Var.q;
        cx4Var2.r = cx4Var.r;
        bx4 a = cx4Var2.a();
        a.a = cx4Var.a;
        a.b = cx4Var.b;
        a.c = t06.q(cx4Var.c);
        a.d = cx4Var.d;
        a.e = cx4Var.e;
        a.f = cx4Var.f;
        a.i = z ? cx4Var.i : -1;
        a.j = z ? cx4Var.j : -1;
        a.k = b;
        a.q = cx4Var.q;
        a.o = cx4Var.p;
        a.n = cx4Var.o;
        a.p = cx4Var.r;
        if (h == 2) {
            a.z = cx4Var.A;
            a.A = cx4Var.B;
            a.a(cx4Var.F);
        }
        if (str2 != null) {
            a.s = vt7.n(str2);
        }
        int i = cx4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        mt7 mt7Var = cx4Var.m;
        if (mt7Var != null) {
            mt7 mt7Var2 = cx4Var2.m;
            if (mt7Var2 != null) {
                mt7Var = mt7Var2.b(mt7Var);
            }
            a.l = mt7Var;
        }
        return new cx4(a);
    }

    public static int z(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    public final boolean A() {
        return this.k0 != -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B() {
        int i;
        if (!this.b0 && this.e0 == null && this.W) {
            int i2 = 0;
            for (wt5 wt5Var : this.P) {
                if (wt5Var.y() == null) {
                    return;
                }
            }
            w5e w5eVar = this.c0;
            if (w5eVar != null) {
                int i3 = w5eVar.a;
                int[] iArr = new int[i3];
                this.e0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        wt5[] wt5VarArr = this.P;
                        if (i5 < wt5VarArr.length) {
                            cx4 y = wt5VarArr[i5].y();
                            y.getClass();
                            cx4 cx4Var = this.c0.a(i4).d[0];
                            String str = y.t;
                            String str2 = cx4Var.t;
                            int h = vt7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == cx4Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == vt7.h(str2)) {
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
                    ((tt5) obj).c();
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
                cx4 y2 = this.P[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (vt7.m(str3)) {
                    i9 = 2;
                } else if (!vt7.i(str3)) {
                    i9 = vt7.l(str3) ? 3 : -2;
                }
                if (z(i9) > z(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            v5e v5eVar = this.d.i;
            int i10 = v5eVar.a;
            this.f0 = -1;
            this.e0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.e0[i11] = i11;
            }
            v5e[] v5eVarArr = new v5e[length];
            int i12 = 0;
            while (i12 < length) {
                cx4 y3 = this.P[i12].y();
                y3.getClass();
                cx4 cx4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    cx4[] cx4VarArr = new cx4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        cx4 cx4Var3 = v5eVar.d[i13];
                        if (i8 == 1 && cx4Var2 != null) {
                            cx4Var3 = cx4Var3.e(cx4Var2);
                        }
                        cx4VarArr[i13] = i10 == 1 ? y3.e(cx4Var3) : w(cx4Var3, y3, true);
                    }
                    v5eVarArr[i12] = new v5e(str4, cx4VarArr);
                    this.f0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !vt7.i(y3.t)) {
                        cx4Var2 = null;
                    }
                    StringBuilder l = w50.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    bx4 a = w(cx4Var2, y3, false).a();
                    a.m = str4;
                    v5eVarArr[i12] = new v5e(sb, new cx4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.c0 = u(v5eVarArr);
            i4h.q(this.d0 == null ? 1 : i14);
            this.d0 = Collections.EMPTY_SET;
            this.X = true;
            this.c.b1();
        }
    }

    public final void C() {
        this.s.b();
        vs5 vs5Var = this.d;
        ck0 ck0Var = vs5Var.o;
        if (ck0Var != null) {
            throw ck0Var;
        }
        Uri uri = vs5Var.p;
        if (uri == null || !uri.equals(vs5Var.q)) {
            return;
        }
        vs5Var.g.i(vs5Var.p);
    }

    public final void D(v5e[] v5eVarArr, int... iArr) {
        this.c0 = u(v5eVarArr);
        this.d0 = new HashSet();
        for (int i : iArr) {
            this.d0.add(this.c0.a(i));
        }
        this.f0 = 0;
        this.L.post(new lb5(this.c, (byte) 22));
        this.X = true;
    }

    public final void E() {
        for (wt5 wt5Var : this.P) {
            wt5Var.G(this.l0);
        }
        this.l0 = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [wt5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [wt5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [z5e] */
    /* JADX WARN: Type inference failed for: r5v4, types: [saa, wt5] */
    /* JADX WARN: Type inference failed for: r5v6, types: [fv3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // of4
    public final z5e E0(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = t0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.R;
        SparseIntArray sparseIntArray = this.S;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            i4h.f(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.Q[i3] = i;
                }
                r5 = this.Q[i3] == i ? this.P[i3] : n(i, i2);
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
                return n(i, i2);
            }
            int length = this.P.length;
            boolean z = i2 == 1 || i2 == 2;
            r5 = new wt5(this.e, this.h, this.n, this.N);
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
            wt5[] wt5VarArr = this.P;
            String str = ghe.a;
            ?? copyOf2 = Arrays.copyOf(wt5VarArr, wt5VarArr.length + 1);
            copyOf2[wt5VarArr.length] = r5;
            this.P = (wt5[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.i0, i5);
            this.i0 = copyOf3;
            copyOf3[length] = z;
            this.g0 |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (z(i2) > z(this.U)) {
                this.V = length;
                this.U = i2;
            }
            this.h0 = Arrays.copyOf(this.h0, i5);
        }
        if (i2 != 5) {
            return r5;
        }
        vt5 vt5Var = this.T;
        if (vt5Var != null) {
            return vt5Var;
        }
        vt5 vt5Var2 = new vt5(r5, this.x ? 1 : 0);
        this.T = vt5Var2;
        return vt5Var2;
    }

    public final boolean F(long j, boolean z) {
        xs5 xs5Var;
        int i;
        boolean J;
        this.j0 = j;
        if (A()) {
            this.k0 = j;
            return true;
        }
        boolean z2 = this.d.r;
        ArrayList arrayList = this.H;
        if (z2) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                xs5Var = (xs5) arrayList.get(i2);
                if (xs5Var.h == j) {
                    break;
                }
            }
        }
        xs5Var = null;
        if (this.W && !z && !arrayList.isEmpty()) {
            int length = this.P.length;
            for (0; i < length; i + 1) {
                wt5 wt5Var = this.P[i];
                if (xs5Var != null) {
                    J = wt5Var.I(xs5Var.f(i));
                } else {
                    long h = h();
                    J = wt5Var.J(j, h == Long.MIN_VALUE || j < h);
                }
                i = (J || (!this.i0[i] && this.g0)) ? i + 1 : 0;
            }
            return false;
        }
        this.k0 = j;
        this.n0 = false;
        arrayList.clear();
        ta7 ta7Var = this.s;
        if (!ta7Var.b0()) {
            ta7Var.d = null;
            E();
            return true;
        }
        if (this.W) {
            for (wt5 wt5Var2 : this.P) {
                wt5Var2.l();
            }
        }
        ta7Var.r();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mn6
    public final void G(pn6 pn6Var, long j, long j2) {
        yl2 yl2Var = (yl2) pn6Var;
        this.O = null;
        if (yl2Var instanceof rs5) {
            rs5 rs5Var = (rs5) yl2Var;
            byte[] bArr = rs5Var.s;
            vs5 vs5Var = this.d;
            vs5Var.n = bArr;
            zo4 zo4Var = vs5Var.k;
            Uri uri = rs5Var.b.a;
            byte[] bArr2 = rs5Var.x;
            bArr2.getClass();
            t05 t05Var = (t05) zo4Var.b;
            uri.getClass();
        }
        jn6 jn6Var = new jn6(yl2Var.a, yl2Var.b, j);
        jlb jlbVar = yl2Var.r;
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        kn6 kn6Var = new kn6(jn6Var);
        this.r.getClass();
        this.w.r(kn6Var, yl2Var.c, this.b, yl2Var.d, yl2Var.e, yl2Var.f, yl2Var.h, yl2Var.n);
        if (this.X) {
            this.c.b0(this);
            return;
        }
        xn6 xn6Var = new xn6();
        xn6Var.a = this.j0;
        s(new yn6(xn6Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void H(long j) {
        boolean z;
        if (this.n0) {
            long j2 = this.o0;
            if (j2 != Long.MIN_VALUE && (j == Long.MIN_VALUE || j > j2)) {
                z = true;
                this.o0 = j;
                if (this.W) {
                    for (wt5 wt5Var : this.P) {
                        wt5Var.K(j);
                    }
                }
                if (z) {
                    return;
                }
                this.n0 = false;
                this.c.b0(this);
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

    /* JADX WARN: Removed duplicated region for block: B:22:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013a  */
    @Override // mn6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final nn6 N0(pn6 pn6Var, long j, long j2, IOException iOException, int i) {
        hn6 hn6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        nn6 nn6Var;
        boolean a2;
        int i2;
        yl2 yl2Var = (yl2) pn6Var;
        vs5 vs5Var = this.d;
        ws5 ws5Var = vs5Var.h;
        boolean z3 = yl2Var instanceof xs5;
        if (z3 && !((xs5) yl2Var).g() && (iOException instanceof pu5) && ((i2 = ((pu5) iOException).c) == 410 || i2 == 404)) {
            return ta7.x;
        }
        long j4 = yl2Var.r.b;
        jn6 jn6Var = new jn6(yl2Var.a, yl2Var.b, j);
        jlb jlbVar = yl2Var.r;
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = j4;
        kn6 kn6Var = new kn6(jn6Var);
        ghe.n0(yl2Var.h);
        ghe.n0(yl2Var.n);
        re reVar = new re((Object) iOException, i, (byte) 6);
        boolean z4 = yl2Var instanceof xs5;
        if (z4) {
            hn6Var = vs5Var.a(((xs5) yl2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = vs5Var.s.length();
            boolean z5 = ws5Var != null && ws5Var.k;
            hn6Var = new hn6(z5, 1, 0, length, vs5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        in6 d = yhg.d(hn6Var, reVar);
        if (d != null) {
            byte b = d.a;
            if (ws5Var == null || !ws5Var.k) {
                ws5Var = null;
            }
            int i3 = d.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (ws5Var != null) {
                    vs5Var.s.f();
                    a = ws5Var.a(j5);
                } else if (z4) {
                    zg3 zg3Var = vs5Var.g;
                    Uri uri = ((xs5) yl2Var).y;
                    yg3 yg3Var = (yg3) zg3Var.d.get(uri);
                    a = yg3Var != null ? yg3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    dld.b(ayb.i(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = vs5Var.i.a(yl2Var.d);
                if (a3 != -1 && (u = vs5Var.s.u(a3)) != -1) {
                    a = vs5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long f = yhg.f(reVar);
                nn6Var = f != -9223372036854775807L ? new nn6(0, f) : ta7.H;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.H;
                    i4h.q(((xs5) kl4.n(1, arrayList)) == yl2Var);
                    if (arrayList.isEmpty()) {
                        this.k0 = this.j0;
                    } else {
                        ((xs5) hyg.c(arrayList)).d0 = true;
                    }
                }
                nn6Var = ta7.y;
            }
            nn6 nn6Var2 = nn6Var;
            a2 = nn6Var2.a();
            this.w.s(kn6Var, yl2Var.c, this.b, yl2Var.d, yl2Var.e, yl2Var.f, yl2Var.h, yl2Var.n, iOException, !a2);
            if (!a2) {
                this.O = null;
            }
            if (z2) {
                if (!this.X) {
                    xn6 xn6Var = new xn6();
                    xn6Var.a = this.j0;
                    s(new yn6(xn6Var));
                    return nn6Var2;
                }
                this.c.b0(this);
            }
            return nn6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        nn6 nn6Var22 = nn6Var;
        a2 = nn6Var22.a();
        this.w.s(kn6Var, yl2Var.c, this.b, yl2Var.d, yl2Var.e, yl2Var.f, yl2Var.h, yl2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return nn6Var22;
    }

    @Override // of4
    public final void S() {
        this.p0 = true;
        this.L.post(this.K);
    }

    @Override // raa
    public final void a() {
        this.L.post(this.J);
    }

    public final void b() {
        i4h.q(this.X);
        this.c0.getClass();
        this.d0.getClass();
    }

    @Override // qn6
    public final void d() {
        for (wt5 wt5Var : this.P) {
            wt5Var.G(true);
            zx3 zx3Var = wt5Var.h;
            if (zx3Var != null) {
                zx3Var.c(wt5Var.e);
                wt5Var.h = null;
                wt5Var.g = null;
            }
        }
    }

    @Override // rqa
    public final boolean f() {
        return this.s.b0();
    }

    @Override // rqa
    public final long h() {
        if (A()) {
            return this.k0;
        }
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        return y().n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0031, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean j(int i) {
        int i2 = i;
        while (true) {
            ArrayList arrayList = this.H;
            if (i2 >= arrayList.size()) {
                xs5 xs5Var = (xs5) arrayList.get(i);
                for (int i3 = 0; i3 < this.P.length; i3++) {
                    if (this.P[i3].v() <= xs5Var.f(i3)) {
                    }
                }
                return true;
            }
            if (((xs5) arrayList.get(i2)).f0) {
                break;
            }
            i2++;
        }
    }

    @Override // mn6
    public final void p(pn6 pn6Var, long j, long j2, boolean z) {
        yl2 yl2Var = (yl2) pn6Var;
        this.O = null;
        jn6 jn6Var = new jn6(yl2Var.a, yl2Var.b, j);
        jlb jlbVar = yl2Var.r;
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        kn6 kn6Var = new kn6(jn6Var);
        this.r.getClass();
        this.w.p(kn6Var, yl2Var.c, this.b, yl2Var.d, yl2Var.e, yl2Var.f, yl2Var.h, yl2Var.n);
        if (z) {
            return;
        }
        if (A() || this.Y == 0) {
            E();
        }
        if (this.Y > 0) {
            this.c.b0(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0572  */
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
    /* JADX WARN: Removed duplicated region for block: B:230:0x0452  */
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
    /* JADX WARN: Removed duplicated region for block: B:54:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x049b  */
    @Override // rqa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(yn6 yn6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        yn6 yn6Var2;
        t05 t05Var;
        long j3;
        vs5 vs5Var;
        boolean z;
        Uri b;
        long j4;
        vs5 vs5Var2;
        xs5 xs5Var;
        long j5;
        rz rzVar;
        boolean z2;
        byte[] bArr;
        ta7 ta7Var;
        boolean z3;
        byte[] bArr2;
        ec3 ec3Var;
        et5 et5Var;
        ex8 ex8Var;
        kc3 kc3Var;
        ec3 ec3Var2;
        boolean z4;
        yx5 yx5Var;
        te8 te8Var;
        k61 k61Var;
        ywd ywdVar;
        byte[] bArr3;
        ec3 ec3Var3;
        String str;
        yg3 yg3Var;
        us5 f;
        boolean z5;
        yl2 yl2Var;
        boolean z6;
        long j6;
        yg3 yg3Var2;
        if (!this.n0) {
            ta7 ta7Var2 = this.s;
            if (!ta7Var2.b0() && !ta7Var2.X()) {
                if (A()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.k0;
                    for (wt5 wt5Var : this.P) {
                        wt5Var.t = this.k0;
                    }
                    list = list2;
                    j = max;
                } else {
                    xs5 y = y();
                    boolean z7 = y.b0;
                    long j7 = y.h;
                    if (z7 && y.g()) {
                        long j8 = y.e0;
                        max = j8 != -9223372036854775807L ? j7 + j8 : -9223372036854775807L;
                    } else {
                        max = Math.max(this.j0, j7);
                    }
                    long j9 = this.j0;
                    boolean z8 = this.W;
                    List list3 = this.I;
                    if (z8) {
                        for (wt5 wt5Var2 : this.P) {
                            j9 = Math.max(j9, wt5Var2.t());
                        }
                    }
                    j = j9;
                    list = list3;
                }
                rz rzVar2 = this.y;
                rzVar2.c = null;
                rzVar2.b = false;
                rzVar2.d = null;
                boolean z9 = this.X || !list.isEmpty();
                vs5 vs5Var3 = this.d;
                t05 t05Var2 = (t05) vs5Var3.k.b;
                st5[] st5VarArr = vs5Var3.e;
                zg3 zg3Var = vs5Var3.g;
                xs5 xs5Var2 = list.isEmpty() ? null : (xs5) hyg.c(list);
                if (xs5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    t05Var = t05Var2;
                    yn6Var2 = yn6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = vs5Var3.i.a(xs5Var2.d);
                    yn6Var2 = yn6Var;
                    t05Var = t05Var2;
                }
                long j10 = yn6Var2.a;
                long j11 = max - j10;
                long j12 = vs5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (xs5Var2 == null || vs5Var3.r) {
                    j3 = j13;
                    vs5Var = vs5Var3;
                } else {
                    vs5Var = vs5Var3;
                    j3 = j13;
                    long j14 = xs5Var2.n - xs5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                zz6[] b2 = vs5Var.b(xs5Var2, max);
                if (a != -1) {
                    ge4 ge4Var = vs5Var.s;
                    if (ge4Var.a(ge4Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        xs5 xs5Var3 = xs5Var2;
                        vs5Var.s.b(j10, j11, j3, list, b2);
                        int m = vs5Var.s.m();
                        boolean z10 = a == m;
                        b = st5VarArr[m].b();
                        ws5 ws5Var = vs5Var.h;
                        String str2 = (ws5Var == null && ws5Var.k) ? st5VarArr[m].d : null;
                        if (zg3Var.g(b)) {
                            rzVar2.d = b;
                            vs5Var.q = b;
                            ta7Var = ta7Var2;
                            rzVar = rzVar2;
                        } else {
                            ht5 b3 = zg3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            vs5Var.r = b3.c;
                            vs5Var.t = b3.o ? j2 : (j16 + b3.u) - zg3Var.P;
                            long j17 = j16 - zg3Var.P;
                            t05 t05Var3 = t05Var;
                            vs5 vs5Var4 = vs5Var;
                            Pair e = vs5Var4.e(xs5Var3, z10, b3, j17, j15);
                            boolean z11 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z10 || z11 || xs5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = vs5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = st5VarArr[a].b();
                                    b3 = zg3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - zg3Var.P;
                                    Pair e2 = vs5Var4.e(xs5Var3, false, b3, j18, j15);
                                    xs5Var = xs5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    vs5Var2 = vs5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z12 = b3.c;
                                    j5 = b3.k;
                                    t06 t06Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = st5VarArr[a].b();
                                        yg3Var = (yg3) zg3Var.d.get(b4);
                                        if (yg3Var != null) {
                                            HashMap hashMap = yg3Var.b;
                                            i4h.q(hashMap.containsKey(b4));
                                            xg3 xg3Var = (xg3) hashMap.get(b4);
                                            xg3Var.getClass();
                                            xg3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        vs5Var2.o = new ck0();
                                        ta7Var = ta7Var2;
                                        rzVar = rzVar2;
                                    } else {
                                        us5 f2 = vs5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            rzVar = rzVar2;
                                            if (!b3.o) {
                                                rzVar.d = b;
                                                vs5Var2.q = b;
                                            } else if (z9 || t06Var.isEmpty()) {
                                                rzVar.b = true;
                                            } else {
                                                f2 = new us5((ft5) hyg.c(t06Var), (j5 + t06Var.size()) - 1, -1);
                                            }
                                            ta7Var = ta7Var2;
                                        } else {
                                            rzVar = rzVar2;
                                        }
                                        boolean z13 = f2.d;
                                        ft5 ft5Var = f2.a;
                                        vs5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        et5 et5Var2 = ft5Var.b;
                                        long j19 = ft5Var.e;
                                        Uri d = (et5Var2 == null || (str = et5Var2.h) == null) ? null : oah.d(str3, str);
                                        rs5 g = vs5Var2.g(d, m, true);
                                        rzVar.c = g;
                                        if (g == null) {
                                            String str4 = ft5Var.h;
                                            Uri d2 = str4 == null ? null : oah.d(str3, str4);
                                            rs5 g2 = vs5Var2.g(d2, m, false);
                                            rzVar.c = g2;
                                            if (g2 == null) {
                                                boolean z14 = ft5Var instanceof ct5 ? ((ct5) ft5Var).x || (f2.c == 0 && z12) : z12;
                                                if (xs5Var == null) {
                                                    AtomicInteger atomicInteger = xs5.g0;
                                                } else if (!b.equals(xs5Var.y) || !xs5Var.b0) {
                                                    long j20 = j4 + j19;
                                                    if (!z14 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z13) {
                                                            vg3 vg3Var = vs5Var2.a;
                                                            ec3 ec3Var4 = vs5Var2.b;
                                                            cx4 cx4Var = vs5Var2.f[m];
                                                            List list4 = vs5Var2.j;
                                                            int o = vs5Var2.s.o();
                                                            Object r = vs5Var2.s.r();
                                                            boolean z15 = vs5Var2.m;
                                                            h35 h35Var = vs5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) t05Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) t05Var3.get(d);
                                                            ex8 ex8Var2 = vs5Var2.l;
                                                            AtomicInteger atomicInteger2 = xs5.g0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = oah.d(str3, ft5Var.a);
                                                            ta7Var = ta7Var2;
                                                            long j21 = ft5Var.r;
                                                            long j22 = ft5Var.s;
                                                            int i = !z13 ? 8 : 0;
                                                            i4h.l(d3, "The uri must be set.");
                                                            kc3 kc3Var2 = new kc3(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = ft5Var.n;
                                                                str5.getClass();
                                                                bArr2 = xs5.e(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                ec3Var = new qb(ec3Var4, bArr, bArr2);
                                                            } else {
                                                                ec3Var = ec3Var4;
                                                            }
                                                            et5Var = ft5Var.b;
                                                            if (et5Var == null) {
                                                                boolean z16 = bArr4 != null;
                                                                if (z16) {
                                                                    String str6 = et5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = xs5.e(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z17 = z16;
                                                                Uri d4 = oah.d(str3, et5Var.a);
                                                                ex8Var = ex8Var2;
                                                                long j23 = et5Var.r;
                                                                long j24 = et5Var.s;
                                                                i4h.l(d4, "The uri must be set.");
                                                                kc3 kc3Var3 = new kc3(d4, 1, null, map, j23, j24, null, 0);
                                                                if (bArr4 != null) {
                                                                    bArr3.getClass();
                                                                    ec3Var3 = new qb(ec3Var4, bArr4, bArr3);
                                                                } else {
                                                                    ec3Var3 = ec3Var4;
                                                                }
                                                                ec3Var2 = ec3Var3;
                                                                z4 = z17;
                                                                kc3Var = kc3Var3;
                                                            } else {
                                                                ex8Var = ex8Var2;
                                                                kc3Var = null;
                                                                ec3Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + ft5Var.c;
                                                            int i2 = b3.j + ft5Var.d;
                                                            if (xs5Var == null) {
                                                                kc3 kc3Var4 = xs5Var.K;
                                                                boolean z18 = kc3Var == kc3Var4 || (kc3Var != null && kc3Var4 != null && kc3Var.a.equals(kc3Var4.a) && kc3Var.e == kc3Var4.e);
                                                                boolean z19 = b.equals(xs5Var.y) && xs5Var.b0;
                                                                yx5Var = xs5Var.S;
                                                                te8Var = xs5Var.T;
                                                                k61Var = (z18 && z19 && !xs5Var.d0 && xs5Var.x == i2) ? xs5Var.W : null;
                                                            } else {
                                                                yx5Var = new yx5(null);
                                                                te8Var = new te8(10);
                                                                k61Var = null;
                                                            }
                                                            yx5 yx5Var2 = yx5Var;
                                                            te8 te8Var2 = te8Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z20 = !z13;
                                                            boolean z21 = ft5Var.w;
                                                            SparseArray sparseArray = h35Var.a;
                                                            ywdVar = (ywd) sparseArray.get(i2);
                                                            if (ywdVar == null) {
                                                                ywdVar = new ywd(9223372036854775806L);
                                                                sparseArray.put(i2, ywdVar);
                                                            }
                                                            rzVar.c = new xs5(vg3Var, ec3Var, kc3Var2, cx4Var, z3, ec3Var2, kc3Var, z4, b, list4, o, r, j25, j26, j27, i3, z20, i2, z21, z15, ywdVar, ft5Var.f, k61Var, yx5Var2, te8Var2, z2, z14, ex8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                vg3 vg3Var2 = vs5Var2.a;
                                                ec3 ec3Var42 = vs5Var2.b;
                                                cx4 cx4Var2 = vs5Var2.f[m];
                                                List list42 = vs5Var2.j;
                                                int o2 = vs5Var2.s.o();
                                                Object r2 = vs5Var2.s.r();
                                                boolean z152 = vs5Var2.m;
                                                h35 h35Var2 = vs5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                ex8 ex8Var22 = vs5Var2.l;
                                                AtomicInteger atomicInteger22 = xs5.g0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = oah.d(str3, ft5Var.a);
                                                ta7Var = ta7Var2;
                                                long j212 = ft5Var.r;
                                                long j222 = ft5Var.s;
                                                if (!z13) {
                                                }
                                                i4h.l(d32, "The uri must be set.");
                                                kc3 kc3Var22 = new kc3(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                et5Var = ft5Var.b;
                                                if (et5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + ft5Var.c;
                                                int i22 = b3.j + ft5Var.d;
                                                if (xs5Var == null) {
                                                }
                                                yx5 yx5Var22 = yx5Var;
                                                te8 te8Var22 = te8Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z202 = !z13;
                                                boolean z212 = ft5Var.w;
                                                SparseArray sparseArray2 = h35Var2.a;
                                                ywdVar = (ywd) sparseArray2.get(i22);
                                                if (ywdVar == null) {
                                                }
                                                rzVar.c = new xs5(vg3Var2, ec3Var, kc3Var22, cx4Var2, z3, ec3Var2, kc3Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z202, i22, z212, z152, ywdVar, ft5Var.f, k61Var, yx5Var22, te8Var22, z2, z14, ex8Var, str2);
                                            }
                                        }
                                        ta7Var = ta7Var2;
                                    }
                                }
                            }
                            xs5Var = xs5Var3;
                            vs5Var2 = vs5Var4;
                            String str32 = b3.a;
                            boolean z122 = b3.c;
                            j5 = b3.k;
                            t06 t06Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = st5VarArr[a].b();
                                yg3Var = (yg3) zg3Var.d.get(b42);
                                if (yg3Var != null) {
                                }
                            }
                            if (longValue >= j5) {
                            }
                        }
                        z5 = rzVar.b;
                        yl2Var = (yl2) rzVar.c;
                        Uri uri = (Uri) rzVar.d;
                        if (yl2Var != null) {
                            long j28 = this.o0;
                            if (j28 != Long.MIN_VALUE && yl2Var.h >= j28) {
                                z6 = true;
                                if (z5) {
                                    j6 = -9223372036854775807L;
                                } else {
                                    if (!z6) {
                                        if (yl2Var == null) {
                                            if (uri == null || (yg3Var2 = (yg3) ((ys5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            yg3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (yl2Var instanceof xs5) {
                                            xs5 xs5Var4 = (xs5) yl2Var;
                                            ArrayList arrayList = this.H;
                                            if (!arrayList.isEmpty()) {
                                                if (!y().g()) {
                                                    x(arrayList.size() - 1);
                                                }
                                                if (xs5Var4.H && xs5Var4.f0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((xs5) arrayList.get(size)).h;
                                                        long j30 = xs5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && j(size)) {
                                                            x(size);
                                                            xs5Var4.f0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.s0 = xs5Var4;
                                            this.Z = xs5Var4.d;
                                            this.k0 = j2;
                                            arrayList.add(xs5Var4);
                                            r06 p = t06.p();
                                            for (wt5 wt5Var3 : this.P) {
                                                p.c(Integer.valueOf(wt5Var3.z()));
                                            }
                                            tq9 g3 = p.g();
                                            xs5Var4.X = this;
                                            xs5Var4.c0 = g3;
                                            for (wt5 wt5Var4 : this.P) {
                                                wt5Var4.getClass();
                                                wt5Var4.F = xs5Var4.w;
                                                if (xs5Var4.f0) {
                                                    wt5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.O = yl2Var;
                                        ta7Var.B0(yl2Var, this, this.r.e(yl2Var.c));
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
                xs5 xs5Var32 = xs5Var2;
                vs5Var.s.b(j10, j11, j3, list, b2);
                int m2 = vs5Var.s.m();
                if (a == m2) {
                }
                b = st5VarArr[m2].b();
                ws5 ws5Var2 = vs5Var.h;
                if (ws5Var2 == null) {
                }
                if (zg3Var.g(b)) {
                }
                z5 = rzVar.b;
                yl2Var = (yl2) rzVar.c;
                Uri uri2 = (Uri) rzVar.d;
                if (yl2Var != null) {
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

    @Override // rqa
    public final long t() {
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        if (A()) {
            return this.k0;
        }
        long j = this.j0;
        xs5 y = y();
        if (!y.b0) {
            ArrayList arrayList = this.H;
            y = arrayList.size() > 1 ? (xs5) w50.g(2, arrayList) : null;
        }
        if (y != null) {
            j = Math.max(j, y.n);
        }
        if (this.W) {
            for (wt5 wt5Var : this.P) {
                j = Math.max(j, wt5Var.s());
            }
        }
        return j;
    }

    public final w5e u(v5e[] v5eVarArr) {
        for (int i = 0; i < v5eVarArr.length; i++) {
            v5e v5eVar = v5eVarArr[i];
            cx4[] cx4VarArr = new cx4[v5eVar.a];
            for (int i2 = 0; i2 < v5eVar.a; i2++) {
                cx4 cx4Var = v5eVar.d[i2];
                int C0 = this.h.C0(cx4Var);
                bx4 a = cx4Var.a();
                a.W = C0;
                cx4VarArr[i2] = new cx4(a);
            }
            v5eVarArr[i] = new v5e(v5eVar.b, cx4VarArr);
        }
        return new w5e(v5eVarArr);
    }

    @Override // rqa
    public final void v(long j) {
        ta7 ta7Var = this.s;
        if (ta7Var.X() || A()) {
            return;
        }
        boolean b0 = ta7Var.b0();
        vs5 vs5Var = this.d;
        ArrayList arrayList = this.H;
        List list = this.I;
        if (b0) {
            yl2 yl2Var = this.O;
            yl2Var.getClass();
            if (!(yl2Var instanceof xs5) || j(arrayList.size() - 1)) {
                long j2 = this.o0;
                if (j2 == Long.MIN_VALUE || yl2Var.h < j2) {
                    if (!(vs5Var.o == null ? vs5Var.s.g(j, yl2Var, list) : false)) {
                        return;
                    }
                }
                ta7Var.r();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && vs5Var.c((xs5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            x(size);
        }
        int min = Math.min(arrayList.size(), (vs5Var.o != null || vs5Var.s.length() < 2) ? list.size() : vs5Var.s.k(j, list));
        if (this.o0 != Long.MIN_VALUE) {
            while (min > 0 && ((xs5) arrayList.get(min - 1)).h >= this.o0) {
                min--;
                r2 = true;
            }
        }
        if (min < arrayList.size()) {
            x(min);
        }
        if (r2) {
            this.k0 = -9223372036854775807L;
            this.n0 = true;
        }
    }

    @Override // mn6
    public final void w0(pn6 pn6Var, long j, long j2, int i) {
        yl2 yl2Var = (yl2) pn6Var;
        jn6 jn6Var = new jn6(yl2Var.a, yl2Var.b, j);
        if (i != 0) {
            jlb jlbVar = yl2Var.r;
            jn6Var.d = jlbVar.c;
            jn6Var.e = jlbVar.d;
            jn6Var.f = j2;
            jn6Var.g = jlbVar.b;
        }
        this.w.v(new kn6(jn6Var), yl2Var.c, this.b, yl2Var.d, yl2Var.e, yl2Var.f, yl2Var.h, yl2Var.n, i);
    }

    public final void x(int i) {
        ArrayList arrayList;
        i4h.q(!this.s.b0());
        while (true) {
            arrayList = this.H;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (j(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = y().n;
        xs5 xs5Var = (xs5) arrayList.get(i);
        ghe.d0(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.P.length; i2++) {
            this.P[i2].o(xs5Var.f(i2));
        }
        if (arrayList.isEmpty()) {
            this.k0 = Math.max(this.j0, xs5Var.h);
        } else {
            ((xs5) hyg.c(arrayList)).d0 = true;
        }
        this.n0 = false;
        this.w.C(xs5Var.h, this.U, j);
    }

    public final xs5 y() {
        return (xs5) w50.g(1, this.H);
    }

    @Override // of4
    public final void F0(aha ahaVar) {
    }
}
