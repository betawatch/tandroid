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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class vt5 implements kn6, on6, spa, nf4, s9a {
    public static final Set t0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList H;
    public final List I;
    public final st5 J;
    public final st5 K;
    public final Handler L;
    public final ArrayList M;
    public final Map N;
    public xl2 O;
    public ut5[] P;
    public int[] Q;
    public final HashSet R;
    public final SparseIntArray S;
    public tt5 T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public int Y;
    public bx4 Z;
    public final String a;
    public bx4 a0;
    public final byte b;
    public boolean b0;
    public final jc5 c;
    public j4e c0;
    public final ts5 d;
    public Set d0;
    public final s63 e;
    public int[] e0;
    public final bx4 f;
    public int f0;
    public boolean g0;
    public final ey3 h;
    public boolean[] h0;
    public boolean[] i0;
    public long j0;
    public long k0;
    public boolean l0;
    public boolean m0;
    public final by3 n;
    public boolean n0;
    public long o0;
    public boolean p0;
    public long q0;
    public final jgg r;
    public wx3 r0;
    public final fa7 s;
    public vs5 s0;
    public final jr w;
    public final boolean x;
    public final rz y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [st5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [st5] */
    public vt5(String str, int i, jc5 jc5Var, ts5 ts5Var, Map map, s63 s63Var, long j, bx4 bx4Var, ey3 ey3Var, by3 by3Var, jgg jggVar, jr jrVar, int i2, cq9 cq9Var) {
        this.a = str;
        this.b = i;
        this.c = jc5Var;
        this.d = ts5Var;
        this.N = map;
        this.e = s63Var;
        this.f = bx4Var;
        this.h = ey3Var;
        this.n = by3Var;
        this.r = jggVar;
        this.w = jrVar;
        this.x = i2;
        this.s = cq9Var != null ? new fa7((Object) cq9Var, (byte) 5) : new fa7("Loader:HlsSampleStreamWrapper");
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
        this.P = new ut5[0];
        this.i0 = new boolean[0];
        this.h0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.H = arrayList;
        this.I = DesugarCollections.unmodifiableList(arrayList);
        this.M = new ArrayList();
        this.J = new Runnable(this) { // from class: st5
            public final /* synthetic */ vt5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                vt5 vt5Var = this.b;
                switch (b2) {
                    case 0:
                        vt5Var.B();
                        break;
                    default:
                        for (ut5 ut5Var : vt5Var.P) {
                            ut5Var.K(vt5Var.o0);
                        }
                        vt5Var.W = true;
                        vt5Var.B();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.K = new Runnable(this) { // from class: st5
            public final /* synthetic */ vt5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                vt5 vt5Var = this.b;
                switch (b22) {
                    case 0:
                        vt5Var.B();
                        break;
                    default:
                        for (ut5 ut5Var : vt5Var.P) {
                            ut5Var.K(vt5Var.o0);
                        }
                        vt5Var.W = true;
                        vt5Var.B();
                        break;
                }
            }
        };
        this.L = ufe.r(null);
        this.j0 = j;
        this.k0 = j;
        this.o0 = Long.MIN_VALUE;
    }

    public static ev3 n(int i, int i2) {
        flf.g("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new ev3();
    }

    public static bx4 w(bx4 bx4Var, bx4 bx4Var2, boolean z) {
        String b;
        if (bx4Var == null) {
            return bx4Var2;
        }
        String str = bx4Var.l;
        String str2 = bx4Var2.t;
        int h = ht7.h(str2);
        if (ufe.x(h, str) == 1) {
            b = ufe.y(h, str);
            str2 = ht7.d(b);
        } else {
            b = ht7.b(str, str2);
        }
        bx4Var2.o = bx4Var.o;
        bx4Var2.p = bx4Var.p;
        bx4Var2.q = bx4Var.q;
        bx4Var2.r = bx4Var.r;
        ax4 a = bx4Var2.a();
        a.a = bx4Var.a;
        a.b = bx4Var.b;
        a.c = r06.q(bx4Var.c);
        a.d = bx4Var.d;
        a.e = bx4Var.e;
        a.f = bx4Var.f;
        a.i = z ? bx4Var.i : -1;
        a.j = z ? bx4Var.j : -1;
        a.k = b;
        a.q = bx4Var.q;
        a.o = bx4Var.p;
        a.n = bx4Var.o;
        a.p = bx4Var.r;
        if (h == 2) {
            a.z = bx4Var.A;
            a.A = bx4Var.B;
            a.a(bx4Var.F);
        }
        if (str2 != null) {
            a.s = ht7.n(str2);
        }
        int i = bx4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        ys7 ys7Var = bx4Var.m;
        if (ys7Var != null) {
            ys7 ys7Var2 = bx4Var2.m;
            if (ys7Var2 != null) {
                ys7Var = ys7Var2.b(ys7Var);
            }
            a.l = ys7Var;
        }
        return new bx4(a);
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
            for (ut5 ut5Var : this.P) {
                if (ut5Var.y() == null) {
                    return;
                }
            }
            j4e j4eVar = this.c0;
            if (j4eVar != null) {
                int i3 = j4eVar.a;
                int[] iArr = new int[i3];
                this.e0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        ut5[] ut5VarArr = this.P;
                        if (i5 < ut5VarArr.length) {
                            bx4 y = ut5VarArr[i5].y();
                            y.getClass();
                            bx4 bx4Var = this.c0.a(i4).d[0];
                            String str = y.t;
                            String str2 = bx4Var.t;
                            int h = ht7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == bx4Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == ht7.h(str2)) {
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
                    ((rt5) obj).c();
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
                bx4 y2 = this.P[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (ht7.m(str3)) {
                    i9 = 2;
                } else if (!ht7.i(str3)) {
                    i9 = ht7.l(str3) ? 3 : -2;
                }
                if (z(i9) > z(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            i4e i4eVar = this.d.i;
            int i10 = i4eVar.a;
            this.f0 = -1;
            this.e0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.e0[i11] = i11;
            }
            i4e[] i4eVarArr = new i4e[length];
            int i12 = 0;
            while (i12 < length) {
                bx4 y3 = this.P[i12].y();
                y3.getClass();
                bx4 bx4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    bx4[] bx4VarArr = new bx4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        bx4 bx4Var3 = i4eVar.d[i13];
                        if (i8 == 1 && bx4Var2 != null) {
                            bx4Var3 = bx4Var3.e(bx4Var2);
                        }
                        bx4VarArr[i13] = i10 == 1 ? y3.e(bx4Var3) : w(bx4Var3, y3, true);
                    }
                    i4eVarArr[i12] = new i4e(str4, bx4VarArr);
                    this.f0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !ht7.i(y3.t)) {
                        bx4Var2 = null;
                    }
                    StringBuilder l = w50.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    ax4 a = w(bx4Var2, y3, false).a();
                    a.m = str4;
                    i4eVarArr[i12] = new i4e(sb, new bx4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.c0 = u(i4eVarArr);
            v2h.q(this.d0 == null ? 1 : i14);
            this.d0 = Collections.EMPTY_SET;
            this.X = true;
            this.c.e1();
        }
    }

    public final void C() {
        this.s.b();
        ts5 ts5Var = this.d;
        ck0 ck0Var = ts5Var.o;
        if (ck0Var != null) {
            throw ck0Var;
        }
        Uri uri = ts5Var.p;
        if (uri == null || !uri.equals(ts5Var.q)) {
            return;
        }
        ts5Var.g.i(ts5Var.p);
    }

    public final void D(i4e[] i4eVarArr, int... iArr) {
        this.c0 = u(i4eVarArr);
        this.d0 = new HashSet();
        for (int i : iArr) {
            this.d0.add(this.c0.a(i));
        }
        this.f0 = 0;
        this.L.post(new kb5(this.c, (byte) 22));
        this.X = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [ut5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [ut5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [m4e] */
    /* JADX WARN: Type inference failed for: r5v4, types: [t9a, ut5] */
    /* JADX WARN: Type inference failed for: r5v6, types: [ev3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // nf4
    public final m4e D0(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = t0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.R;
        SparseIntArray sparseIntArray = this.S;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            v2h.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new ut5(this.e, this.h, this.n, this.N);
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
            ut5[] ut5VarArr = this.P;
            String str = ufe.a;
            ?? copyOf2 = Arrays.copyOf(ut5VarArr, ut5VarArr.length + 1);
            copyOf2[ut5VarArr.length] = r5;
            this.P = (ut5[]) copyOf2;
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
        tt5 tt5Var = this.T;
        if (tt5Var != null) {
            return tt5Var;
        }
        tt5 tt5Var2 = new tt5(r5, this.x ? 1 : 0);
        this.T = tt5Var2;
        return tt5Var2;
    }

    public final void E() {
        for (ut5 ut5Var : this.P) {
            ut5Var.G(this.l0);
        }
        this.l0 = false;
    }

    public final boolean F(long j, boolean z) {
        vs5 vs5Var;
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
                vs5Var = (vs5) arrayList.get(i2);
                if (vs5Var.h == j) {
                    break;
                }
            }
        }
        vs5Var = null;
        if (this.W && !z && !arrayList.isEmpty()) {
            int length = this.P.length;
            for (0; i < length; i + 1) {
                ut5 ut5Var = this.P[i];
                if (vs5Var != null) {
                    J = ut5Var.I(vs5Var.f(i));
                } else {
                    long h = h();
                    J = ut5Var.J(j, h == Long.MIN_VALUE || j < h);
                }
                i = (J || (!this.i0[i] && this.g0)) ? i + 1 : 0;
            }
            return false;
        }
        this.k0 = j;
        this.n0 = false;
        arrayList.clear();
        fa7 fa7Var = this.s;
        if (!fa7Var.b0()) {
            fa7Var.d = null;
            E();
            return true;
        }
        if (this.W) {
            for (ut5 ut5Var2 : this.P) {
                ut5Var2.l();
            }
        }
        fa7Var.r();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kn6
    public final void G(nn6 nn6Var, long j, long j2) {
        xl2 xl2Var = (xl2) nn6Var;
        this.O = null;
        if (xl2Var instanceof ps5) {
            ps5 ps5Var = (ps5) xl2Var;
            byte[] bArr = ps5Var.s;
            ts5 ts5Var = this.d;
            ts5Var.n = bArr;
            yo4 yo4Var = ts5Var.k;
            Uri uri = ps5Var.b.a;
            byte[] bArr2 = ps5Var.x;
            bArr2.getClass();
            s05 s05Var = (s05) yo4Var.b;
            uri.getClass();
        }
        hn6 hn6Var = new hn6(xl2Var.a, xl2Var.b, j);
        kkb kkbVar = xl2Var.r;
        hn6Var.d = kkbVar.c;
        hn6Var.e = kkbVar.d;
        hn6Var.f = j2;
        hn6Var.g = kkbVar.b;
        in6 in6Var = new in6(hn6Var);
        this.r.getClass();
        this.w.r(in6Var, xl2Var.c, this.b, xl2Var.d, xl2Var.e, xl2Var.f, xl2Var.h, xl2Var.n);
        if (this.X) {
            this.c.c0(this);
            return;
        }
        vn6 vn6Var = new vn6();
        vn6Var.a = this.j0;
        s(new wn6(vn6Var));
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
                    for (ut5 ut5Var : this.P) {
                        ut5Var.K(j);
                    }
                }
                if (z) {
                    return;
                }
                this.n0 = false;
                this.c.c0(this);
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
    @Override // kn6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ln6 M0(nn6 nn6Var, long j, long j2, IOException iOException, int i) {
        fn6 fn6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        ln6 ln6Var;
        boolean a2;
        int i2;
        xl2 xl2Var = (xl2) nn6Var;
        ts5 ts5Var = this.d;
        us5 us5Var = ts5Var.h;
        boolean z3 = xl2Var instanceof vs5;
        if (z3 && !((vs5) xl2Var).g() && (iOException instanceof nu5) && ((i2 = ((nu5) iOException).c) == 410 || i2 == 404)) {
            return fa7.x;
        }
        long j4 = xl2Var.r.b;
        hn6 hn6Var = new hn6(xl2Var.a, xl2Var.b, j);
        kkb kkbVar = xl2Var.r;
        hn6Var.d = kkbVar.c;
        hn6Var.e = kkbVar.d;
        hn6Var.f = j2;
        hn6Var.g = j4;
        in6 in6Var = new in6(hn6Var);
        ufe.n0(xl2Var.h);
        ufe.n0(xl2Var.n);
        re reVar = new re((Object) iOException, i, (byte) 6);
        boolean z4 = xl2Var instanceof vs5;
        if (z4) {
            fn6Var = ts5Var.a(((vs5) xl2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = ts5Var.s.length();
            boolean z5 = us5Var != null && us5Var.k;
            fn6Var = new fn6(z5, 1, 0, length, ts5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        gn6 d = jgg.d(fn6Var, reVar);
        if (d != null) {
            byte b = d.a;
            if (us5Var == null || !us5Var.k) {
                us5Var = null;
            }
            int i3 = d.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (us5Var != null) {
                    ts5Var.s.f();
                    a = us5Var.a(j5);
                } else if (z4) {
                    yg3 yg3Var = ts5Var.g;
                    Uri uri = ((vs5) xl2Var).y;
                    xg3 xg3Var = (xg3) yg3Var.d.get(uri);
                    a = xg3Var != null ? xg3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    ujd.b(uwb.i(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = ts5Var.i.a(xl2Var.d);
                if (a3 != -1 && (u = ts5Var.s.u(a3)) != -1) {
                    a = ts5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long g = jgg.g(reVar);
                ln6Var = g != -9223372036854775807L ? new ln6(0, g) : fa7.H;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.H;
                    v2h.q(((vs5) jl4.n(1, arrayList)) == xl2Var);
                    if (arrayList.isEmpty()) {
                        this.k0 = this.j0;
                    } else {
                        ((vs5) hxg.c(arrayList)).d0 = true;
                    }
                }
                ln6Var = fa7.y;
            }
            ln6 ln6Var2 = ln6Var;
            a2 = ln6Var2.a();
            this.w.s(in6Var, xl2Var.c, this.b, xl2Var.d, xl2Var.e, xl2Var.f, xl2Var.h, xl2Var.n, iOException, !a2);
            if (!a2) {
                this.O = null;
            }
            if (z2) {
                if (!this.X) {
                    vn6 vn6Var = new vn6();
                    vn6Var.a = this.j0;
                    s(new wn6(vn6Var));
                    return ln6Var2;
                }
                this.c.c0(this);
            }
            return ln6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        ln6 ln6Var22 = ln6Var;
        a2 = ln6Var22.a();
        this.w.s(in6Var, xl2Var.c, this.b, xl2Var.d, xl2Var.e, xl2Var.f, xl2Var.h, xl2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return ln6Var22;
    }

    @Override // nf4
    public final void S() {
        this.p0 = true;
        this.L.post(this.K);
    }

    @Override // s9a
    public final void a() {
        this.L.post(this.J);
    }

    public final void b() {
        v2h.q(this.X);
        this.c0.getClass();
        this.d0.getClass();
    }

    @Override // on6
    public final void d() {
        for (ut5 ut5Var : this.P) {
            ut5Var.G(true);
            yx3 yx3Var = ut5Var.h;
            if (yx3Var != null) {
                yx3Var.c(ut5Var.e);
                ut5Var.h = null;
                ut5Var.g = null;
            }
        }
    }

    @Override // spa
    public final boolean f() {
        return this.s.b0();
    }

    @Override // spa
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
                vs5 vs5Var = (vs5) arrayList.get(i);
                for (int i3 = 0; i3 < this.P.length; i3++) {
                    if (this.P[i3].v() <= vs5Var.f(i3)) {
                    }
                }
                return true;
            }
            if (((vs5) arrayList.get(i2)).f0) {
                break;
            }
            i2++;
        }
    }

    @Override // kn6
    public final void p(nn6 nn6Var, long j, long j2, boolean z) {
        xl2 xl2Var = (xl2) nn6Var;
        this.O = null;
        hn6 hn6Var = new hn6(xl2Var.a, xl2Var.b, j);
        kkb kkbVar = xl2Var.r;
        hn6Var.d = kkbVar.c;
        hn6Var.e = kkbVar.d;
        hn6Var.f = j2;
        hn6Var.g = kkbVar.b;
        in6 in6Var = new in6(hn6Var);
        this.r.getClass();
        this.w.p(in6Var, xl2Var.c, this.b, xl2Var.d, xl2Var.e, xl2Var.f, xl2Var.h, xl2Var.n);
        if (z) {
            return;
        }
        if (A() || this.Y == 0) {
            E();
        }
        if (this.Y > 0) {
            this.c.c0(this);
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
    @Override // spa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean s(wn6 wn6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        wn6 wn6Var2;
        s05 s05Var;
        long j3;
        ts5 ts5Var;
        boolean z;
        Uri b;
        long j4;
        ts5 ts5Var2;
        vs5 vs5Var;
        long j5;
        rz rzVar;
        boolean z2;
        byte[] bArr;
        fa7 fa7Var;
        boolean z3;
        byte[] bArr2;
        dc3 dc3Var;
        ct5 ct5Var;
        ew8 ew8Var;
        jc3 jc3Var;
        dc3 dc3Var2;
        boolean z4;
        wx5 wx5Var;
        td8 td8Var;
        j61 j61Var;
        lvd lvdVar;
        byte[] bArr3;
        dc3 dc3Var3;
        String str;
        xg3 xg3Var;
        ss5 f;
        boolean z5;
        xl2 xl2Var;
        boolean z6;
        long j6;
        xg3 xg3Var2;
        if (!this.n0) {
            fa7 fa7Var2 = this.s;
            if (!fa7Var2.b0() && !fa7Var2.X()) {
                if (A()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.k0;
                    for (ut5 ut5Var : this.P) {
                        ut5Var.t = this.k0;
                    }
                    list = list2;
                    j = max;
                } else {
                    vs5 y = y();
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
                        for (ut5 ut5Var2 : this.P) {
                            j9 = Math.max(j9, ut5Var2.t());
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
                ts5 ts5Var3 = this.d;
                s05 s05Var2 = (s05) ts5Var3.k.b;
                qt5[] qt5VarArr = ts5Var3.e;
                yg3 yg3Var = ts5Var3.g;
                vs5 vs5Var2 = list.isEmpty() ? null : (vs5) hxg.c(list);
                if (vs5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    s05Var = s05Var2;
                    wn6Var2 = wn6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = ts5Var3.i.a(vs5Var2.d);
                    wn6Var2 = wn6Var;
                    s05Var = s05Var2;
                }
                long j10 = wn6Var2.a;
                long j11 = max - j10;
                long j12 = ts5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (vs5Var2 == null || ts5Var3.r) {
                    j3 = j13;
                    ts5Var = ts5Var3;
                } else {
                    ts5Var = ts5Var3;
                    j3 = j13;
                    long j14 = vs5Var2.n - vs5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                lz6[] b2 = ts5Var.b(vs5Var2, max);
                if (a != -1) {
                    fe4 fe4Var = ts5Var.s;
                    if (fe4Var.a(fe4Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        vs5 vs5Var3 = vs5Var2;
                        ts5Var.s.b(j10, j11, j3, list, b2);
                        int m = ts5Var.s.m();
                        boolean z10 = a == m;
                        b = qt5VarArr[m].b();
                        us5 us5Var = ts5Var.h;
                        String str2 = (us5Var == null && us5Var.k) ? qt5VarArr[m].d : null;
                        if (yg3Var.g(b)) {
                            rzVar2.d = b;
                            ts5Var.q = b;
                            fa7Var = fa7Var2;
                            rzVar = rzVar2;
                        } else {
                            ft5 b3 = yg3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            ts5Var.r = b3.c;
                            ts5Var.t = b3.o ? j2 : (j16 + b3.u) - yg3Var.P;
                            long j17 = j16 - yg3Var.P;
                            s05 s05Var3 = s05Var;
                            ts5 ts5Var4 = ts5Var;
                            Pair e = ts5Var4.e(vs5Var3, z10, b3, j17, j15);
                            boolean z11 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z10 || z11 || vs5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = ts5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = qt5VarArr[a].b();
                                    b3 = yg3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - yg3Var.P;
                                    Pair e2 = ts5Var4.e(vs5Var3, false, b3, j18, j15);
                                    vs5Var = vs5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    ts5Var2 = ts5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z12 = b3.c;
                                    j5 = b3.k;
                                    r06 r06Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = qt5VarArr[a].b();
                                        xg3Var = (xg3) yg3Var.d.get(b4);
                                        if (xg3Var != null) {
                                            HashMap hashMap = xg3Var.b;
                                            v2h.q(hashMap.containsKey(b4));
                                            wg3 wg3Var = (wg3) hashMap.get(b4);
                                            wg3Var.getClass();
                                            wg3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        ts5Var2.o = new ck0();
                                        fa7Var = fa7Var2;
                                        rzVar = rzVar2;
                                    } else {
                                        ss5 f2 = ts5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            rzVar = rzVar2;
                                            if (!b3.o) {
                                                rzVar.d = b;
                                                ts5Var2.q = b;
                                            } else if (z9 || r06Var.isEmpty()) {
                                                rzVar.b = true;
                                            } else {
                                                f2 = new ss5((dt5) hxg.c(r06Var), (j5 + r06Var.size()) - 1, -1);
                                            }
                                            fa7Var = fa7Var2;
                                        } else {
                                            rzVar = rzVar2;
                                        }
                                        boolean z13 = f2.d;
                                        dt5 dt5Var = f2.a;
                                        ts5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        ct5 ct5Var2 = dt5Var.b;
                                        long j19 = dt5Var.e;
                                        Uri d = (ct5Var2 == null || (str = ct5Var2.h) == null) ? null : b9h.d(str3, str);
                                        ps5 g = ts5Var2.g(d, m, true);
                                        rzVar.c = g;
                                        if (g == null) {
                                            String str4 = dt5Var.h;
                                            Uri d2 = str4 == null ? null : b9h.d(str3, str4);
                                            ps5 g2 = ts5Var2.g(d2, m, false);
                                            rzVar.c = g2;
                                            if (g2 == null) {
                                                boolean z14 = dt5Var instanceof at5 ? ((at5) dt5Var).x || (f2.c == 0 && z12) : z12;
                                                if (vs5Var == null) {
                                                    AtomicInteger atomicInteger = vs5.g0;
                                                } else if (!b.equals(vs5Var.y) || !vs5Var.b0) {
                                                    long j20 = j4 + j19;
                                                    if (!z14 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z13) {
                                                            ug3 ug3Var = ts5Var2.a;
                                                            dc3 dc3Var4 = ts5Var2.b;
                                                            bx4 bx4Var = ts5Var2.f[m];
                                                            List list4 = ts5Var2.j;
                                                            int o = ts5Var2.s.o();
                                                            Object r = ts5Var2.s.r();
                                                            boolean z15 = ts5Var2.m;
                                                            g35 g35Var = ts5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) s05Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) s05Var3.get(d);
                                                            ew8 ew8Var2 = ts5Var2.l;
                                                            AtomicInteger atomicInteger2 = vs5.g0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = b9h.d(str3, dt5Var.a);
                                                            fa7Var = fa7Var2;
                                                            long j21 = dt5Var.r;
                                                            long j22 = dt5Var.s;
                                                            int i = !z13 ? 8 : 0;
                                                            v2h.l(d3, "The uri must be set.");
                                                            jc3 jc3Var2 = new jc3(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = dt5Var.n;
                                                                str5.getClass();
                                                                bArr2 = vs5.e(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                dc3Var = new qb(dc3Var4, bArr, bArr2);
                                                            } else {
                                                                dc3Var = dc3Var4;
                                                            }
                                                            ct5Var = dt5Var.b;
                                                            if (ct5Var == null) {
                                                                boolean z16 = bArr4 != null;
                                                                if (z16) {
                                                                    String str6 = ct5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = vs5.e(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z17 = z16;
                                                                Uri d4 = b9h.d(str3, ct5Var.a);
                                                                ew8Var = ew8Var2;
                                                                long j23 = ct5Var.r;
                                                                long j24 = ct5Var.s;
                                                                v2h.l(d4, "The uri must be set.");
                                                                jc3 jc3Var3 = new jc3(d4, 1, null, map, j23, j24, null, 0);
                                                                if (bArr4 != null) {
                                                                    bArr3.getClass();
                                                                    dc3Var3 = new qb(dc3Var4, bArr4, bArr3);
                                                                } else {
                                                                    dc3Var3 = dc3Var4;
                                                                }
                                                                dc3Var2 = dc3Var3;
                                                                z4 = z17;
                                                                jc3Var = jc3Var3;
                                                            } else {
                                                                ew8Var = ew8Var2;
                                                                jc3Var = null;
                                                                dc3Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + dt5Var.c;
                                                            int i2 = b3.j + dt5Var.d;
                                                            if (vs5Var == null) {
                                                                jc3 jc3Var4 = vs5Var.K;
                                                                boolean z18 = jc3Var == jc3Var4 || (jc3Var != null && jc3Var4 != null && jc3Var.a.equals(jc3Var4.a) && jc3Var.e == jc3Var4.e);
                                                                boolean z19 = b.equals(vs5Var.y) && vs5Var.b0;
                                                                wx5Var = vs5Var.S;
                                                                td8Var = vs5Var.T;
                                                                j61Var = (z18 && z19 && !vs5Var.d0 && vs5Var.x == i2) ? vs5Var.W : null;
                                                            } else {
                                                                wx5Var = new wx5(null);
                                                                td8Var = new td8(10);
                                                                j61Var = null;
                                                            }
                                                            wx5 wx5Var2 = wx5Var;
                                                            td8 td8Var2 = td8Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z20 = !z13;
                                                            boolean z21 = dt5Var.w;
                                                            SparseArray sparseArray = g35Var.a;
                                                            lvdVar = (lvd) sparseArray.get(i2);
                                                            if (lvdVar == null) {
                                                                lvdVar = new lvd(9223372036854775806L);
                                                                sparseArray.put(i2, lvdVar);
                                                            }
                                                            rzVar.c = new vs5(ug3Var, dc3Var, jc3Var2, bx4Var, z3, dc3Var2, jc3Var, z4, b, list4, o, r, j25, j26, j27, i3, z20, i2, z21, z15, lvdVar, dt5Var.f, j61Var, wx5Var2, td8Var2, z2, z14, ew8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                ug3 ug3Var2 = ts5Var2.a;
                                                dc3 dc3Var42 = ts5Var2.b;
                                                bx4 bx4Var2 = ts5Var2.f[m];
                                                List list42 = ts5Var2.j;
                                                int o2 = ts5Var2.s.o();
                                                Object r2 = ts5Var2.s.r();
                                                boolean z152 = ts5Var2.m;
                                                g35 g35Var2 = ts5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                ew8 ew8Var22 = ts5Var2.l;
                                                AtomicInteger atomicInteger22 = vs5.g0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = b9h.d(str3, dt5Var.a);
                                                fa7Var = fa7Var2;
                                                long j212 = dt5Var.r;
                                                long j222 = dt5Var.s;
                                                if (!z13) {
                                                }
                                                v2h.l(d32, "The uri must be set.");
                                                jc3 jc3Var22 = new jc3(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                ct5Var = dt5Var.b;
                                                if (ct5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + dt5Var.c;
                                                int i22 = b3.j + dt5Var.d;
                                                if (vs5Var == null) {
                                                }
                                                wx5 wx5Var22 = wx5Var;
                                                td8 td8Var22 = td8Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z202 = !z13;
                                                boolean z212 = dt5Var.w;
                                                SparseArray sparseArray2 = g35Var2.a;
                                                lvdVar = (lvd) sparseArray2.get(i22);
                                                if (lvdVar == null) {
                                                }
                                                rzVar.c = new vs5(ug3Var2, dc3Var, jc3Var22, bx4Var2, z3, dc3Var2, jc3Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z202, i22, z212, z152, lvdVar, dt5Var.f, j61Var, wx5Var22, td8Var22, z2, z14, ew8Var, str2);
                                            }
                                        }
                                        fa7Var = fa7Var2;
                                    }
                                }
                            }
                            vs5Var = vs5Var3;
                            ts5Var2 = ts5Var4;
                            String str32 = b3.a;
                            boolean z122 = b3.c;
                            j5 = b3.k;
                            r06 r06Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = qt5VarArr[a].b();
                                xg3Var = (xg3) yg3Var.d.get(b42);
                                if (xg3Var != null) {
                                }
                            }
                            if (longValue >= j5) {
                            }
                        }
                        z5 = rzVar.b;
                        xl2Var = (xl2) rzVar.c;
                        Uri uri = (Uri) rzVar.d;
                        if (xl2Var != null) {
                            long j28 = this.o0;
                            if (j28 != Long.MIN_VALUE && xl2Var.h >= j28) {
                                z6 = true;
                                if (z5) {
                                    j6 = -9223372036854775807L;
                                } else {
                                    if (!z6) {
                                        if (xl2Var == null) {
                                            if (uri == null || (xg3Var2 = (xg3) ((ws5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            xg3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (xl2Var instanceof vs5) {
                                            vs5 vs5Var4 = (vs5) xl2Var;
                                            ArrayList arrayList = this.H;
                                            if (!arrayList.isEmpty()) {
                                                if (!y().g()) {
                                                    x(arrayList.size() - 1);
                                                }
                                                if (vs5Var4.H && vs5Var4.f0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((vs5) arrayList.get(size)).h;
                                                        long j30 = vs5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && j(size)) {
                                                            x(size);
                                                            vs5Var4.f0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.s0 = vs5Var4;
                                            this.Z = vs5Var4.d;
                                            this.k0 = j2;
                                            arrayList.add(vs5Var4);
                                            p06 p = r06.p();
                                            for (ut5 ut5Var3 : this.P) {
                                                p.c(Integer.valueOf(ut5Var3.z()));
                                            }
                                            up9 g3 = p.g();
                                            vs5Var4.X = this;
                                            vs5Var4.c0 = g3;
                                            for (ut5 ut5Var4 : this.P) {
                                                ut5Var4.getClass();
                                                ut5Var4.F = vs5Var4.w;
                                                if (vs5Var4.f0) {
                                                    ut5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.O = xl2Var;
                                        fa7Var.B0(xl2Var, this, this.r.f(xl2Var.c));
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
                vs5 vs5Var32 = vs5Var2;
                ts5Var.s.b(j10, j11, j3, list, b2);
                int m2 = ts5Var.s.m();
                if (a == m2) {
                }
                b = qt5VarArr[m2].b();
                us5 us5Var2 = ts5Var.h;
                if (us5Var2 == null) {
                }
                if (yg3Var.g(b)) {
                }
                z5 = rzVar.b;
                xl2Var = (xl2) rzVar.c;
                Uri uri2 = (Uri) rzVar.d;
                if (xl2Var != null) {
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

    @Override // spa
    public final long t() {
        if (this.n0) {
            return Long.MIN_VALUE;
        }
        if (A()) {
            return this.k0;
        }
        long j = this.j0;
        vs5 y = y();
        if (!y.b0) {
            ArrayList arrayList = this.H;
            y = arrayList.size() > 1 ? (vs5) w50.g(2, arrayList) : null;
        }
        if (y != null) {
            j = Math.max(j, y.n);
        }
        if (this.W) {
            for (ut5 ut5Var : this.P) {
                j = Math.max(j, ut5Var.s());
            }
        }
        return j;
    }

    public final j4e u(i4e[] i4eVarArr) {
        for (int i = 0; i < i4eVarArr.length; i++) {
            i4e i4eVar = i4eVarArr[i];
            bx4[] bx4VarArr = new bx4[i4eVar.a];
            for (int i2 = 0; i2 < i4eVar.a; i2++) {
                bx4 bx4Var = i4eVar.d[i2];
                int B0 = this.h.B0(bx4Var);
                ax4 a = bx4Var.a();
                a.W = B0;
                bx4VarArr[i2] = new bx4(a);
            }
            i4eVarArr[i] = new i4e(i4eVar.b, bx4VarArr);
        }
        return new j4e(i4eVarArr);
    }

    @Override // spa
    public final void v(long j) {
        fa7 fa7Var = this.s;
        if (fa7Var.X() || A()) {
            return;
        }
        boolean b0 = fa7Var.b0();
        ts5 ts5Var = this.d;
        ArrayList arrayList = this.H;
        List list = this.I;
        if (b0) {
            xl2 xl2Var = this.O;
            xl2Var.getClass();
            if (!(xl2Var instanceof vs5) || j(arrayList.size() - 1)) {
                long j2 = this.o0;
                if (j2 == Long.MIN_VALUE || xl2Var.h < j2) {
                    if (!(ts5Var.o == null ? ts5Var.s.g(j, xl2Var, list) : false)) {
                        return;
                    }
                }
                fa7Var.r();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && ts5Var.c((vs5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            x(size);
        }
        int min = Math.min(arrayList.size(), (ts5Var.o != null || ts5Var.s.length() < 2) ? list.size() : ts5Var.s.k(j, list));
        if (this.o0 != Long.MIN_VALUE) {
            while (min > 0 && ((vs5) arrayList.get(min - 1)).h >= this.o0) {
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

    @Override // kn6
    public final void v0(nn6 nn6Var, long j, long j2, int i) {
        xl2 xl2Var = (xl2) nn6Var;
        hn6 hn6Var = new hn6(xl2Var.a, xl2Var.b, j);
        if (i != 0) {
            kkb kkbVar = xl2Var.r;
            hn6Var.d = kkbVar.c;
            hn6Var.e = kkbVar.d;
            hn6Var.f = j2;
            hn6Var.g = kkbVar.b;
        }
        this.w.v(new in6(hn6Var), xl2Var.c, this.b, xl2Var.d, xl2Var.e, xl2Var.f, xl2Var.h, xl2Var.n, i);
    }

    public final void x(int i) {
        ArrayList arrayList;
        v2h.q(!this.s.b0());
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
        vs5 vs5Var = (vs5) arrayList.get(i);
        ufe.d0(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.P.length; i2++) {
            this.P[i2].o(vs5Var.f(i2));
        }
        if (arrayList.isEmpty()) {
            this.k0 = Math.max(this.j0, vs5Var.h);
        } else {
            ((vs5) hxg.c(arrayList)).d0 = true;
        }
        this.n0 = false;
        this.w.C(vs5Var.h, this.U, j);
    }

    public final vs5 y() {
        return (vs5) w50.g(1, this.H);
    }

    @Override // nf4
    public final void E0(bga bgaVar) {
    }
}
