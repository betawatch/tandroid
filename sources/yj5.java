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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class yj5 implements tc6, xc6, bca, r84, ow9 {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final vj5 G;
    public final vj5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public ai2 L;
    public xj5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public wj5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public np4 W;
    public np4 X;
    public boolean Y;
    public s5c Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final bj4 c;
    public int c0;
    public final wi5 d;
    public boolean d0;
    public final wz6 e;
    public boolean[] e0;
    public final np4 f;
    public boolean[] f0;
    public long g0;
    public final cs3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final zr3 n;
    public long n0;
    public ur3 o0;
    public yi5 p0;
    public final obf r;
    public final wz6 s;
    public final kp w;
    public final boolean x;
    public final qx y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [vj5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [vj5] */
    public yj5(String str, int i, bj4 bj4Var, wi5 wi5Var, Map map, wz6 wz6Var, long j, np4 np4Var, cs3 cs3Var, zr3 zr3Var, obf obfVar, kp kpVar, int i2, gd9 gd9Var) {
        this.a = str;
        this.b = i;
        this.c = bj4Var;
        this.d = wi5Var;
        this.K = map;
        this.e = wz6Var;
        this.f = np4Var;
        this.h = cs3Var;
        this.n = zr3Var;
        this.r = obfVar;
        this.w = kpVar;
        this.x = i2;
        this.s = gd9Var != null ? new wz6((Object) gd9Var, (byte) 5) : new wz6("Loader:HlsSampleStreamWrapper");
        qx qxVar = new qx();
        qxVar.c = null;
        final byte b = 0;
        qxVar.b = false;
        qxVar.d = null;
        this.y = qxVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new xj5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) { // from class: vj5
            public final /* synthetic */ yj5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                yj5 yj5Var = this.b;
                switch (b2) {
                    case 0:
                        yj5Var.A();
                        break;
                    default:
                        for (xj5 xj5Var : yj5Var.M) {
                            xj5Var.K(yj5Var.l0);
                        }
                        yj5Var.T = true;
                        yj5Var.A();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new Runnable(this) { // from class: vj5
            public final /* synthetic */ yj5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                yj5 yj5Var = this.b;
                switch (b22) {
                    case 0:
                        yj5Var.A();
                        break;
                    default:
                        for (xj5 xj5Var : yj5Var.M) {
                            xj5Var.K(yj5Var.l0);
                        }
                        yj5Var.T = true;
                        yj5Var.A();
                        break;
                }
            }
        };
        this.I = egc.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static cp3 j(int i, int i2) {
        xjd.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new cp3();
    }

    public static np4 u(np4 np4Var, np4 np4Var2, boolean z) {
        String b;
        if (np4Var == null) {
            return np4Var2;
        }
        String str = np4Var.l;
        String str2 = np4Var2.t;
        int h = oi7.h(str2);
        if (egc.v(h, str) == 1) {
            b = egc.w(h, str);
            str2 = oi7.d(b);
        } else {
            b = oi7.b(str, str2);
        }
        np4Var2.o = np4Var.o;
        np4Var2.p = np4Var.p;
        np4Var2.q = np4Var.q;
        np4Var2.r = np4Var.r;
        mp4 a = np4Var2.a();
        a.a = np4Var.a;
        a.b = np4Var.b;
        a.c = sq5.q(np4Var.c);
        a.d = np4Var.d;
        a.e = np4Var.e;
        a.f = np4Var.f;
        a.i = z ? np4Var.i : -1;
        a.j = z ? np4Var.j : -1;
        a.k = b;
        a.q = np4Var.q;
        a.o = np4Var.p;
        a.n = np4Var.o;
        a.p = np4Var.r;
        if (h == 2) {
            a.z = np4Var.A;
            a.A = np4Var.B;
            a.a(np4Var.F);
        }
        if (str2 != null) {
            a.s = oi7.n(str2);
        }
        int i = np4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        fi7 fi7Var = np4Var.m;
        if (fi7Var != null) {
            fi7 fi7Var2 = np4Var2.m;
            if (fi7Var2 != null) {
                fi7Var = fi7Var2.b(fi7Var);
            }
            a.l = fi7Var;
        }
        return new np4(a);
    }

    public static int y(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A() {
        int i;
        if (!this.Y && this.b0 == null && this.T) {
            int i2 = 0;
            for (xj5 xj5Var : this.M) {
                if (xj5Var.y() == null) {
                    return;
                }
            }
            s5c s5cVar = this.Z;
            if (s5cVar != null) {
                int i3 = s5cVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        xj5[] xj5VarArr = this.M;
                        if (i5 < xj5VarArr.length) {
                            np4 y = xj5VarArr[i5].y();
                            y.getClass();
                            np4 np4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = np4Var.t;
                            int h = oi7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == np4Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == oi7.h(str2)) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                    }
                    this.b0[i4] = i5;
                }
                ArrayList arrayList = this.J;
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((uj5) obj).b();
                }
                return;
            }
            int length = this.M.length;
            int i6 = 0;
            int i7 = -1;
            int i8 = -2;
            while (true) {
                int i9 = 1;
                if (i6 >= length) {
                    break;
                }
                np4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (oi7.m(str3)) {
                    i9 = 2;
                } else if (!oi7.i(str3)) {
                    i9 = oi7.l(str3) ? 3 : -2;
                }
                if (y(i9) > y(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            r5c r5cVar = this.d.i;
            int i10 = r5cVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            r5c[] r5cVarArr = new r5c[length];
            int i12 = 0;
            while (i12 < length) {
                np4 y3 = this.M[i12].y();
                y3.getClass();
                np4 np4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    np4[] np4VarArr = new np4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        np4 np4Var3 = r5cVar.d[i13];
                        if (i8 == 1 && np4Var2 != null) {
                            np4Var3 = np4Var3.d(np4Var2);
                        }
                        np4VarArr[i13] = i10 == 1 ? y3.d(np4Var3) : u(np4Var3, y3, true);
                    }
                    r5cVarArr[i12] = new r5c(str4, np4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !oi7.i(y3.t)) {
                        np4Var2 = null;
                    }
                    StringBuilder l = b00.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    mp4 a = u(np4Var2, y3, false).a();
                    a.m = str4;
                    r5cVarArr[i12] = new r5c(sb, new np4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = n(r5cVarArr);
            u0f.p(this.a0 == null ? 1 : i14);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.W();
        }
    }

    public final void B() {
        this.s.g();
        wi5 wi5Var = this.d;
        kh0 kh0Var = wi5Var.o;
        if (kh0Var != null) {
            throw kh0Var;
        }
        Uri uri = wi5Var.p;
        if (uri == null || !uri.equals(wi5Var.q)) {
            return;
        }
        wi5Var.g.i(wi5Var.p);
    }

    @Override // r84
    public final void C() {
        this.m0 = true;
        this.I.post(this.H);
    }

    public final void D(r5c[] r5cVarArr, int... iArr) {
        this.Z = n(r5cVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new ub5(this.c, (byte) 10));
        this.U = true;
    }

    public final void E() {
        for (xj5 xj5Var : this.M) {
            xj5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean F(long j, boolean z) {
        yi5 yi5Var;
        int i;
        boolean J;
        this.g0 = j;
        if (z()) {
            this.h0 = j;
            return true;
        }
        boolean z2 = this.d.r;
        ArrayList arrayList = this.E;
        if (z2) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                yi5Var = (yi5) arrayList.get(i2);
                if (yi5Var.h == j) {
                    break;
                }
            }
        }
        yi5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (0; i < length; i + 1) {
                xj5 xj5Var = this.M[i];
                if (yi5Var != null) {
                    J = xj5Var.I(yi5Var.g(i));
                } else {
                    long f = f();
                    J = xj5Var.J(j, f == Long.MIN_VALUE || j < f);
                }
                i = (J || (!this.f0[i] && this.d0)) ? i + 1 : 0;
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        wz6 wz6Var = this.s;
        if (!wz6Var.X()) {
            wz6Var.d = null;
            E();
            return true;
        }
        if (this.T) {
            for (xj5 xj5Var2 : this.M) {
                xj5Var2.l();
            }
        }
        wz6Var.v();
        return true;
    }

    @Override // tc6
    public final void R0(wc6 wc6Var, long j, long j2, int i) {
        ai2 ai2Var = (ai2) wc6Var;
        qc6 qc6Var = new qc6(ai2Var.a, ai2Var.b, j);
        if (i != 0) {
            v5b v5bVar = ai2Var.r;
            qc6Var.d = v5bVar.c;
            qc6Var.e = v5bVar.d;
            qc6Var.f = j2;
            qc6Var.g = v5bVar.b;
        }
        this.w.v(new rc6(qc6Var), ai2Var.c, this.b, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n, i);
    }

    @Override // ow9
    public final void a() {
        this.I.post(this.G);
    }

    @Override // xc6
    public final void b() {
        for (xj5 xj5Var : this.M) {
            xj5Var.G(true);
            wr3 wr3Var = xj5Var.h;
            if (wr3Var != null) {
                wr3Var.c(xj5Var.e);
                xj5Var.h = null;
                xj5Var.g = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013b  */
    @Override // tc6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final uc6 c2(wc6 wc6Var, long j, long j2, IOException iOException, int i) {
        oc6 oc6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        uc6 uc6Var;
        boolean a2;
        int i2;
        ai2 ai2Var = (ai2) wc6Var;
        wi5 wi5Var = this.d;
        xi5 xi5Var = wi5Var.h;
        boolean z3 = ai2Var instanceof yi5;
        if (z3 && !((yi5) ai2Var).h() && (iOException instanceof qk5) && ((i2 = ((qk5) iOException).c) == 410 || i2 == 404)) {
            return wz6.x;
        }
        long j4 = ai2Var.r.b;
        qc6 qc6Var = new qc6(ai2Var.a, ai2Var.b, j);
        v5b v5bVar = ai2Var.r;
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = j4;
        rc6 rc6Var = new rc6(qc6Var);
        egc.i0(ai2Var.h);
        egc.i0(ai2Var.n);
        ed edVar = new ed((Object) iOException, i, (byte) 8);
        boolean z4 = ai2Var instanceof yi5;
        if (z4) {
            oc6Var = wi5Var.a(((yi5) ai2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = wi5Var.s.length();
            boolean z5 = xi5Var != null && xi5Var.k;
            oc6Var = new oc6(z5, 1, 0, length, wi5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        pc6 u3 = obf.u3(oc6Var, edVar);
        if (u3 != null) {
            byte b = u3.a;
            if (xi5Var == null || !xi5Var.k) {
                xi5Var = null;
            }
            int i3 = u3.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (xi5Var != null) {
                    wi5Var.s.f();
                    a = xi5Var.a(j5);
                } else if (z4) {
                    yb3 yb3Var = wi5Var.g;
                    Uri uri = ((yi5) ai2Var).y;
                    xb3 xb3Var = (xb3) yb3Var.d.get(uri);
                    a = xb3Var != null ? xb3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    llb.g(jl9.j(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = wi5Var.i.a(ai2Var.d);
                if (a3 != -1 && (u = wi5Var.s.u(a3)) != -1) {
                    a = wi5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long w3 = obf.w3(edVar);
                uc6Var = w3 != -9223372036854775807L ? new uc6(0, w3) : wz6.E;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.E;
                    u0f.p(((yi5) se4.m(1, arrayList)) == ai2Var);
                    if (arrayList.isEmpty()) {
                        this.h0 = this.g0;
                    } else {
                        ((yi5) wue.b(arrayList)).a0 = true;
                    }
                }
                uc6Var = wz6.y;
            }
            uc6 uc6Var2 = uc6Var;
            a2 = uc6Var2.a();
            this.w.r(rc6Var, ai2Var.c, this.b, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n, iOException, !a2);
            if (!a2) {
                this.L = null;
            }
            if (z2) {
                if (!this.U) {
                    ed6 ed6Var = new ed6();
                    ed6Var.a = this.g0;
                    r(new fd6(ed6Var));
                    return uc6Var2;
                }
                this.c.h(this);
            }
            return uc6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        uc6 uc6Var22 = uc6Var;
        a2 = uc6Var22.a();
        this.w.r(rc6Var, ai2Var.c, this.b, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return uc6Var22;
    }

    @Override // bca
    public final boolean e() {
        return this.s.X();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [xj5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [xj5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [v5c] */
    /* JADX WARN: Type inference failed for: r5v4, types: [pw9, xj5] */
    /* JADX WARN: Type inference failed for: r5v6, types: [cp3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // r84
    public final v5c e0(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            u0f.f(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.N[i3] = i;
                }
                r5 = this.N[i3] == i ? this.M[i3] : j(i, i2);
            }
        } else {
            int i4 = 0;
            while (true) {
                ?? r1 = this.M;
                if (i4 >= r1.length) {
                    break;
                }
                if (this.N[i4] == i) {
                    r5 = r1[i4];
                    break;
                }
                i4++;
            }
        }
        if (r5 == 0) {
            if (this.m0) {
                return j(i, i2);
            }
            int length = this.M.length;
            boolean z = i2 == 1 || i2 == 2;
            r5 = new xj5(this.e, this.h, this.n, this.K);
            r5.t = this.g0;
            if (z) {
                r5.L = this.o0;
                r5.C = true;
            }
            long j = this.n0;
            if (r5.I != j) {
                r5.I = j;
                r5.C = true;
            }
            if (this.p0 != null) {
                r5.F = r6.w;
            }
            r5.f = this;
            int i5 = length + 1;
            int[] copyOf = Arrays.copyOf(this.N, i5);
            this.N = copyOf;
            copyOf[length] = i;
            xj5[] xj5VarArr = this.M;
            String str = egc.a;
            ?? copyOf2 = Arrays.copyOf(xj5VarArr, xj5VarArr.length + 1);
            copyOf2[xj5VarArr.length] = r5;
            this.M = (xj5[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.f0, i5);
            this.f0 = copyOf3;
            copyOf3[length] = z;
            this.d0 |= z;
            hashSet.add(Integer.valueOf(i2));
            sparseIntArray.append(i2, length);
            if (y(i2) > y(this.R)) {
                this.S = length;
                this.R = i2;
            }
            this.e0 = Arrays.copyOf(this.e0, i5);
        }
        if (i2 != 5) {
            return r5;
        }
        wj5 wj5Var = this.Q;
        if (wj5Var != null) {
            return wj5Var;
        }
        wj5 wj5Var2 = new wj5(r5, this.x ? 1 : 0);
        this.Q = wj5Var2;
        return wj5Var2;
    }

    @Override // bca
    public final long f() {
        if (z()) {
            return this.h0;
        }
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        return x().n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tc6
    public final void f0(wc6 wc6Var, long j, long j2) {
        ai2 ai2Var = (ai2) wc6Var;
        this.L = null;
        if (ai2Var instanceof si5) {
            si5 si5Var = (si5) ai2Var;
            byte[] bArr = si5Var.s;
            wi5 wi5Var = this.d;
            wi5Var.n = bArr;
            h44 h44Var = wi5Var.k;
            Uri uri = si5Var.b.a;
            byte[] bArr2 = si5Var.x;
            bArr2.getClass();
            ts4 ts4Var = (ts4) h44Var.b;
            uri.getClass();
        }
        qc6 qc6Var = new qc6(ai2Var.a, ai2Var.b, j);
        v5b v5bVar = ai2Var.r;
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        rc6 rc6Var = new rc6(qc6Var);
        this.r.getClass();
        this.w.q(rc6Var, ai2Var.c, this.b, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n);
        if (this.U) {
            this.c.h(this);
            return;
        }
        ed6 ed6Var = new ed6();
        ed6Var.a = this.g0;
        r(new fd6(ed6Var));
    }

    public final void g() {
        u0f.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0031, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean h(int i) {
        int i2 = i;
        while (true) {
            ArrayList arrayList = this.E;
            if (i2 >= arrayList.size()) {
                yi5 yi5Var = (yi5) arrayList.get(i);
                for (int i3 = 0; i3 < this.M.length; i3++) {
                    if (this.M[i3].v() <= yi5Var.g(i3)) {
                    }
                }
                return true;
            }
            if (((yi5) arrayList.get(i2)).c0) {
                break;
            }
            i2++;
        }
    }

    public final s5c n(r5c[] r5cVarArr) {
        for (int i = 0; i < r5cVarArr.length; i++) {
            r5c r5cVar = r5cVarArr[i];
            np4[] np4VarArr = new np4[r5cVar.a];
            for (int i2 = 0; i2 < r5cVar.a; i2++) {
                np4 np4Var = r5cVar.d[i2];
                int x = this.h.x(np4Var);
                mp4 a = np4Var.a();
                a.W = x;
                np4VarArr[i2] = new np4(a);
            }
            r5cVarArr[i] = new r5c(r5cVar.b, np4VarArr);
        }
        return new s5c(r5cVarArr);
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
    @Override // bca
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(fd6 fd6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        fd6 fd6Var2;
        ts4 ts4Var;
        long j3;
        wi5 wi5Var;
        boolean z;
        Uri b;
        long j4;
        wi5 wi5Var2;
        yi5 yi5Var;
        long j5;
        qx qxVar;
        boolean z2;
        byte[] bArr;
        wz6 wz6Var;
        boolean z3;
        byte[] bArr2;
        t73 t73Var;
        fj5 fj5Var;
        sj8 sj8Var;
        z73 z73Var;
        t73 t73Var2;
        boolean z4;
        yn5 yn5Var;
        i18 i18Var;
        r31 r31Var;
        rwb rwbVar;
        byte[] bArr3;
        t73 t73Var3;
        String str;
        xb3 xb3Var;
        vi5 f;
        boolean z5;
        ai2 ai2Var;
        boolean z6;
        long j6;
        xb3 xb3Var2;
        if (!this.k0) {
            wz6 wz6Var2 = this.s;
            if (!wz6Var2.X() && !wz6Var2.T()) {
                if (z()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.h0;
                    for (xj5 xj5Var : this.M) {
                        xj5Var.t = this.h0;
                    }
                    list = list2;
                    j = max;
                } else {
                    yi5 x = x();
                    boolean z7 = x.Y;
                    long j7 = x.h;
                    if (z7 && x.h()) {
                        long j8 = x.b0;
                        max = j8 != -9223372036854775807L ? j7 + j8 : -9223372036854775807L;
                    } else {
                        max = Math.max(this.g0, j7);
                    }
                    long j9 = this.g0;
                    boolean z8 = this.T;
                    List list3 = this.F;
                    if (z8) {
                        for (xj5 xj5Var2 : this.M) {
                            j9 = Math.max(j9, xj5Var2.t());
                        }
                    }
                    j = j9;
                    list = list3;
                }
                qx qxVar2 = this.y;
                qxVar2.c = null;
                qxVar2.b = false;
                qxVar2.d = null;
                boolean z9 = this.U || !list.isEmpty();
                wi5 wi5Var3 = this.d;
                ts4 ts4Var2 = (ts4) wi5Var3.k.b;
                tj5[] tj5VarArr = wi5Var3.e;
                yb3 yb3Var = wi5Var3.g;
                yi5 yi5Var2 = list.isEmpty() ? null : (yi5) wue.b(list);
                if (yi5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    ts4Var = ts4Var2;
                    fd6Var2 = fd6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = wi5Var3.i.a(yi5Var2.d);
                    fd6Var2 = fd6Var;
                    ts4Var = ts4Var2;
                }
                long j10 = fd6Var2.a;
                long j11 = max - j10;
                long j12 = wi5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (yi5Var2 == null || wi5Var3.r) {
                    j3 = j13;
                    wi5Var = wi5Var3;
                } else {
                    wi5Var = wi5Var3;
                    j3 = j13;
                    long j14 = yi5Var2.n - yi5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                no6[] b2 = wi5Var.b(yi5Var2, max);
                if (a != -1) {
                    p74 p74Var = wi5Var.s;
                    if (p74Var.a(p74Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        yi5 yi5Var3 = yi5Var2;
                        wi5Var.s.b(j10, j11, j3, list, b2);
                        int m = wi5Var.s.m();
                        boolean z10 = a == m;
                        b = tj5VarArr[m].b();
                        xi5 xi5Var = wi5Var.h;
                        String str2 = (xi5Var == null && xi5Var.k) ? tj5VarArr[m].d : null;
                        if (yb3Var.g(b)) {
                            qxVar2.d = b;
                            wi5Var.q = b;
                            wz6Var = wz6Var2;
                            qxVar = qxVar2;
                        } else {
                            ij5 b3 = yb3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            wi5Var.r = b3.c;
                            wi5Var.t = b3.o ? j2 : (j16 + b3.u) - yb3Var.M;
                            long j17 = j16 - yb3Var.M;
                            ts4 ts4Var3 = ts4Var;
                            wi5 wi5Var4 = wi5Var;
                            Pair e = wi5Var4.e(yi5Var3, z10, b3, j17, j15);
                            boolean z11 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z10 || z11 || yi5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = wi5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = tj5VarArr[a].b();
                                    b3 = yb3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - yb3Var.M;
                                    Pair e2 = wi5Var4.e(yi5Var3, false, b3, j18, j15);
                                    yi5Var = yi5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    wi5Var2 = wi5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z12 = b3.c;
                                    j5 = b3.k;
                                    sq5 sq5Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = tj5VarArr[a].b();
                                        xb3Var = (xb3) yb3Var.d.get(b4);
                                        if (xb3Var != null) {
                                            HashMap hashMap = xb3Var.b;
                                            u0f.p(hashMap.containsKey(b4));
                                            wb3 wb3Var = (wb3) hashMap.get(b4);
                                            wb3Var.getClass();
                                            wb3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        wi5Var2.o = new kh0();
                                        wz6Var = wz6Var2;
                                        qxVar = qxVar2;
                                    } else {
                                        vi5 f2 = wi5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            qxVar = qxVar2;
                                            if (!b3.o) {
                                                qxVar.d = b;
                                                wi5Var2.q = b;
                                            } else if (z9 || sq5Var.isEmpty()) {
                                                qxVar.b = true;
                                            } else {
                                                f2 = new vi5((gj5) wue.b(sq5Var), (j5 + sq5Var.size()) - 1, -1);
                                            }
                                            wz6Var = wz6Var2;
                                        } else {
                                            qxVar = qxVar2;
                                        }
                                        boolean z13 = f2.d;
                                        gj5 gj5Var = f2.a;
                                        wi5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        fj5 fj5Var2 = gj5Var.b;
                                        long j19 = gj5Var.e;
                                        Uri d = (fj5Var2 == null || (str = fj5Var2.h) == null) ? null : w6f.d(str3, str);
                                        si5 g = wi5Var2.g(d, m, true);
                                        qxVar.c = g;
                                        if (g == null) {
                                            String str4 = gj5Var.h;
                                            Uri d2 = str4 == null ? null : w6f.d(str3, str4);
                                            si5 g2 = wi5Var2.g(d2, m, false);
                                            qxVar.c = g2;
                                            if (g2 == null) {
                                                boolean z14 = gj5Var instanceof dj5 ? ((dj5) gj5Var).x || (f2.c == 0 && z12) : z12;
                                                if (yi5Var == null) {
                                                    AtomicInteger atomicInteger = yi5.d0;
                                                } else if (!b.equals(yi5Var.y) || !yi5Var.Y) {
                                                    long j20 = j4 + j19;
                                                    if (!z14 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z13) {
                                                            ub3 ub3Var = wi5Var2.a;
                                                            t73 t73Var4 = wi5Var2.b;
                                                            np4 np4Var = wi5Var2.f[m];
                                                            List list4 = wi5Var2.j;
                                                            int o = wi5Var2.s.o();
                                                            Object r = wi5Var2.s.r();
                                                            boolean z15 = wi5Var2.m;
                                                            du8 du8Var = wi5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) ts4Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) ts4Var3.get(d);
                                                            sj8 sj8Var2 = wi5Var2.l;
                                                            AtomicInteger atomicInteger2 = yi5.d0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = w6f.d(str3, gj5Var.a);
                                                            wz6Var = wz6Var2;
                                                            long j21 = gj5Var.r;
                                                            long j22 = gj5Var.s;
                                                            int i = !z13 ? 8 : 0;
                                                            u0f.l(d3, "The uri must be set.");
                                                            z73 z73Var2 = new z73(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = gj5Var.n;
                                                                str5.getClass();
                                                                bArr2 = yi5.f(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                t73Var = new nb(t73Var4, bArr, bArr2);
                                                            } else {
                                                                t73Var = t73Var4;
                                                            }
                                                            fj5Var = gj5Var.b;
                                                            if (fj5Var == null) {
                                                                boolean z16 = bArr4 != null;
                                                                if (z16) {
                                                                    String str6 = fj5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = yi5.f(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z17 = z16;
                                                                Uri d4 = w6f.d(str3, fj5Var.a);
                                                                sj8Var = sj8Var2;
                                                                long j23 = fj5Var.r;
                                                                long j24 = fj5Var.s;
                                                                u0f.l(d4, "The uri must be set.");
                                                                z73 z73Var3 = new z73(d4, 1, null, map, j23, j24, null, 0);
                                                                if (bArr4 != null) {
                                                                    bArr3.getClass();
                                                                    t73Var3 = new nb(t73Var4, bArr4, bArr3);
                                                                } else {
                                                                    t73Var3 = t73Var4;
                                                                }
                                                                t73Var2 = t73Var3;
                                                                z4 = z17;
                                                                z73Var = z73Var3;
                                                            } else {
                                                                sj8Var = sj8Var2;
                                                                z73Var = null;
                                                                t73Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + gj5Var.c;
                                                            int i2 = b3.j + gj5Var.d;
                                                            if (yi5Var == null) {
                                                                z73 z73Var4 = yi5Var.H;
                                                                boolean z18 = z73Var == z73Var4 || (z73Var != null && z73Var4 != null && z73Var.a.equals(z73Var4.a) && z73Var.e == z73Var4.e);
                                                                boolean z19 = b.equals(yi5Var.y) && yi5Var.Y;
                                                                yn5Var = yi5Var.P;
                                                                i18Var = yi5Var.Q;
                                                                r31Var = (z18 && z19 && !yi5Var.a0 && yi5Var.x == i2) ? yi5Var.T : null;
                                                            } else {
                                                                yn5Var = new yn5(null);
                                                                i18Var = new i18(10);
                                                                r31Var = null;
                                                            }
                                                            yn5 yn5Var2 = yn5Var;
                                                            i18 i18Var2 = i18Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z20 = !z13;
                                                            boolean z21 = gj5Var.w;
                                                            SparseArray sparseArray = (SparseArray) du8Var.b;
                                                            rwbVar = (rwb) sparseArray.get(i2);
                                                            if (rwbVar == null) {
                                                                rwbVar = new rwb(9223372036854775806L);
                                                                sparseArray.put(i2, rwbVar);
                                                            }
                                                            qxVar.c = new yi5(ub3Var, t73Var, z73Var2, np4Var, z3, t73Var2, z73Var, z4, b, list4, o, r, j25, j26, j27, i3, z20, i2, z21, z15, rwbVar, gj5Var.f, r31Var, yn5Var2, i18Var2, z2, z14, sj8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                ub3 ub3Var2 = wi5Var2.a;
                                                t73 t73Var42 = wi5Var2.b;
                                                np4 np4Var2 = wi5Var2.f[m];
                                                List list42 = wi5Var2.j;
                                                int o2 = wi5Var2.s.o();
                                                Object r2 = wi5Var2.s.r();
                                                boolean z152 = wi5Var2.m;
                                                du8 du8Var2 = wi5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                sj8 sj8Var22 = wi5Var2.l;
                                                AtomicInteger atomicInteger22 = yi5.d0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = w6f.d(str3, gj5Var.a);
                                                wz6Var = wz6Var2;
                                                long j212 = gj5Var.r;
                                                long j222 = gj5Var.s;
                                                if (!z13) {
                                                }
                                                u0f.l(d32, "The uri must be set.");
                                                z73 z73Var22 = new z73(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                fj5Var = gj5Var.b;
                                                if (fj5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + gj5Var.c;
                                                int i22 = b3.j + gj5Var.d;
                                                if (yi5Var == null) {
                                                }
                                                yn5 yn5Var22 = yn5Var;
                                                i18 i18Var22 = i18Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z202 = !z13;
                                                boolean z212 = gj5Var.w;
                                                SparseArray sparseArray2 = (SparseArray) du8Var2.b;
                                                rwbVar = (rwb) sparseArray2.get(i22);
                                                if (rwbVar == null) {
                                                }
                                                qxVar.c = new yi5(ub3Var2, t73Var, z73Var22, np4Var2, z3, t73Var2, z73Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z202, i22, z212, z152, rwbVar, gj5Var.f, r31Var, yn5Var22, i18Var22, z2, z14, sj8Var, str2);
                                            }
                                        }
                                        wz6Var = wz6Var2;
                                    }
                                }
                            }
                            yi5Var = yi5Var3;
                            wi5Var2 = wi5Var4;
                            String str32 = b3.a;
                            boolean z122 = b3.c;
                            j5 = b3.k;
                            sq5 sq5Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = tj5VarArr[a].b();
                                xb3Var = (xb3) yb3Var.d.get(b42);
                                if (xb3Var != null) {
                                }
                            }
                            if (longValue >= j5) {
                            }
                        }
                        z5 = qxVar.b;
                        ai2Var = (ai2) qxVar.c;
                        Uri uri = (Uri) qxVar.d;
                        if (ai2Var != null) {
                            long j28 = this.l0;
                            if (j28 != Long.MIN_VALUE && ai2Var.h >= j28) {
                                z6 = true;
                                if (z5) {
                                    j6 = -9223372036854775807L;
                                } else {
                                    if (!z6) {
                                        if (ai2Var == null) {
                                            if (uri == null || (xb3Var2 = (xb3) ((zi5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            xb3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (ai2Var instanceof yi5) {
                                            yi5 yi5Var4 = (yi5) ai2Var;
                                            ArrayList arrayList = this.E;
                                            if (!arrayList.isEmpty()) {
                                                if (!x().h()) {
                                                    v(arrayList.size() - 1);
                                                }
                                                if (yi5Var4.E && yi5Var4.c0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((yi5) arrayList.get(size)).h;
                                                        long j30 = yi5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && h(size)) {
                                                            v(size);
                                                            yi5Var4.c0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.p0 = yi5Var4;
                                            this.W = yi5Var4.d;
                                            this.h0 = j2;
                                            arrayList.add(yi5Var4);
                                            pq5 p = sq5.p();
                                            for (xj5 xj5Var3 : this.M) {
                                                p.c(Integer.valueOf(xj5Var3.z()));
                                            }
                                            yc9 f3 = p.f();
                                            yi5Var4.U = this;
                                            yi5Var4.Z = f3;
                                            for (xj5 xj5Var4 : this.M) {
                                                xj5Var4.getClass();
                                                xj5Var4.F = yi5Var4.w;
                                                if (yi5Var4.c0) {
                                                    xj5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.L = ai2Var;
                                        wz6Var.t0(ai2Var, this, this.r.v3(ai2Var.c));
                                        return true;
                                    }
                                    j6 = j2;
                                }
                                this.h0 = j6;
                                this.k0 = true;
                                return true;
                            }
                        }
                        z6 = false;
                        if (z5) {
                        }
                        this.h0 = j6;
                        this.k0 = true;
                        return true;
                    }
                }
                z = false;
                long j152 = max;
                yi5 yi5Var32 = yi5Var2;
                wi5Var.s.b(j10, j11, j3, list, b2);
                int m2 = wi5Var.s.m();
                if (a == m2) {
                }
                b = tj5VarArr[m2].b();
                xi5 xi5Var2 = wi5Var.h;
                if (xi5Var2 == null) {
                }
                if (yb3Var.g(b)) {
                }
                z5 = qxVar.b;
                ai2Var = (ai2) qxVar.c;
                Uri uri2 = (Uri) qxVar.d;
                if (ai2Var != null) {
                }
                z6 = false;
                if (z5) {
                }
                this.h0 = j6;
                this.k0 = true;
                return true;
            }
        }
        return false;
    }

    @Override // bca
    public final long s() {
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.h0;
        }
        long j = this.g0;
        yi5 x = x();
        if (!x.Y) {
            ArrayList arrayList = this.E;
            x = arrayList.size() > 1 ? (yi5) b00.g(2, arrayList) : null;
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        if (this.T) {
            for (xj5 xj5Var : this.M) {
                j = Math.max(j, xj5Var.s());
            }
        }
        return j;
    }

    @Override // bca
    public final void t(long j) {
        wz6 wz6Var = this.s;
        if (wz6Var.T() || z()) {
            return;
        }
        boolean X = wz6Var.X();
        wi5 wi5Var = this.d;
        ArrayList arrayList = this.E;
        List list = this.F;
        if (X) {
            ai2 ai2Var = this.L;
            ai2Var.getClass();
            if (!(ai2Var instanceof yi5) || h(arrayList.size() - 1)) {
                long j2 = this.l0;
                if (j2 == Long.MIN_VALUE || ai2Var.h < j2) {
                    if (!(wi5Var.o == null ? wi5Var.s.g(j, ai2Var, list) : false)) {
                        return;
                    }
                }
                wz6Var.v();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && wi5Var.c((yi5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            v(size);
        }
        int min = Math.min(arrayList.size(), (wi5Var.o != null || wi5Var.s.length() < 2) ? list.size() : wi5Var.s.k(j, list));
        if (this.l0 != Long.MIN_VALUE) {
            while (min > 0 && ((yi5) arrayList.get(min - 1)).h >= this.l0) {
                min--;
                r2 = true;
            }
        }
        if (min < arrayList.size()) {
            v(min);
        }
        if (r2) {
            this.h0 = -9223372036854775807L;
            this.k0 = true;
        }
    }

    public final void v(int i) {
        ArrayList arrayList;
        u0f.p(!this.s.X());
        while (true) {
            arrayList = this.E;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (h(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = x().n;
        yi5 yi5Var = (yi5) arrayList.get(i);
        egc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(yi5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, yi5Var.h);
        } else {
            ((yi5) wue.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.C(yi5Var.h, this.R, j);
    }

    @Override // tc6
    public final void w(wc6 wc6Var, long j, long j2, boolean z) {
        ai2 ai2Var = (ai2) wc6Var;
        this.L = null;
        qc6 qc6Var = new qc6(ai2Var.a, ai2Var.b, j);
        v5b v5bVar = ai2Var.r;
        qc6Var.d = v5bVar.c;
        qc6Var.e = v5bVar.d;
        qc6Var.f = j2;
        qc6Var.g = v5bVar.b;
        rc6 rc6Var = new rc6(qc6Var);
        this.r.getClass();
        this.w.o(rc6Var, ai2Var.c, this.b, ai2Var.d, ai2Var.e, ai2Var.f, ai2Var.h, ai2Var.n);
        if (z) {
            return;
        }
        if (z() || this.V == 0) {
            E();
        }
        if (this.V > 0) {
            this.c.h(this);
        }
    }

    public final yi5 x() {
        return (yi5) b00.g(1, this.E);
    }

    public final boolean z() {
        return this.h0 != -9223372036854775807L;
    }

    @Override // r84
    public final void m0(r2a r2aVar) {
    }
}
