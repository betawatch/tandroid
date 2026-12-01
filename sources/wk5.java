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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class wk5 implements rd6, vd6, fda, n94, qx9 {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final tk5 G;
    public final tk5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public ti2 L;
    public vk5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public uk5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public kq4 W;
    public kq4 X;
    public boolean Y;
    public x6c Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final uh4 c;
    public int c0;
    public final tj5 d;
    public boolean d0;
    public final v07 e;
    public boolean[] e0;
    public final kq4 f;
    public boolean[] f0;
    public long g0;
    public final xs3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final us3 n;
    public long n0;
    public ps3 o0;
    public wj5 p0;
    public final qcf r;
    public final v07 s;
    public final jp w;
    public final boolean x;
    public final px y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [tk5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [tk5] */
    public wk5(String str, int i, uh4 uh4Var, tj5 tj5Var, Map map, v07 v07Var, long j, kq4 kq4Var, xs3 xs3Var, us3 us3Var, qcf qcfVar, jp jpVar, int i2, ke9 ke9Var) {
        this.a = str;
        this.b = i;
        this.c = uh4Var;
        this.d = tj5Var;
        this.K = map;
        this.e = v07Var;
        this.f = kq4Var;
        this.h = xs3Var;
        this.n = us3Var;
        this.r = qcfVar;
        this.w = jpVar;
        this.x = i2;
        this.s = ke9Var != null ? new v07((Object) ke9Var, (byte) 5) : new v07("Loader:HlsSampleStreamWrapper");
        px pxVar = new px();
        pxVar.c = null;
        final byte b = 0;
        pxVar.b = false;
        pxVar.d = null;
        this.y = pxVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new vk5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) { // from class: tk5
            public final /* synthetic */ wk5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                wk5 wk5Var = this.b;
                switch (b2) {
                    case 0:
                        wk5Var.A();
                        break;
                    default:
                        for (vk5 vk5Var : wk5Var.M) {
                            vk5Var.K(wk5Var.l0);
                        }
                        wk5Var.T = true;
                        wk5Var.A();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new Runnable(this) { // from class: tk5
            public final /* synthetic */ wk5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                wk5 wk5Var = this.b;
                switch (b22) {
                    case 0:
                        wk5Var.A();
                        break;
                    default:
                        for (vk5 vk5Var : wk5Var.M) {
                            vk5Var.K(wk5Var.l0);
                        }
                        wk5Var.T = true;
                        wk5Var.A();
                        break;
                }
            }
        };
        this.I = jhc.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static wp3 m(int i, int i2) {
        ald.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new wp3();
    }

    public static kq4 u(kq4 kq4Var, kq4 kq4Var2, boolean z) {
        String b;
        if (kq4Var == null) {
            return kq4Var2;
        }
        String str = kq4Var.l;
        String str2 = kq4Var2.t;
        int h = pj7.h(str2);
        if (jhc.v(h, str) == 1) {
            b = jhc.w(h, str);
            str2 = pj7.d(b);
        } else {
            b = pj7.b(str, str2);
        }
        kq4Var2.o = kq4Var.o;
        kq4Var2.p = kq4Var.p;
        kq4Var2.q = kq4Var.q;
        kq4Var2.r = kq4Var.r;
        jq4 a = kq4Var2.a();
        a.a = kq4Var.a;
        a.b = kq4Var.b;
        a.c = pr5.q(kq4Var.c);
        a.d = kq4Var.d;
        a.e = kq4Var.e;
        a.f = kq4Var.f;
        a.i = z ? kq4Var.i : -1;
        a.j = z ? kq4Var.j : -1;
        a.k = b;
        a.q = kq4Var.q;
        a.o = kq4Var.p;
        a.n = kq4Var.o;
        a.p = kq4Var.r;
        if (h == 2) {
            a.z = kq4Var.A;
            a.A = kq4Var.B;
            a.a(kq4Var.F);
        }
        if (str2 != null) {
            a.s = pj7.n(str2);
        }
        int i = kq4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        gj7 gj7Var = kq4Var.m;
        if (gj7Var != null) {
            gj7 gj7Var2 = kq4Var2.m;
            if (gj7Var2 != null) {
                gj7Var = gj7Var2.b(gj7Var);
            }
            a.l = gj7Var;
        }
        return new kq4(a);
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
            for (vk5 vk5Var : this.M) {
                if (vk5Var.y() == null) {
                    return;
                }
            }
            x6c x6cVar = this.Z;
            if (x6cVar != null) {
                int i3 = x6cVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        vk5[] vk5VarArr = this.M;
                        if (i5 < vk5VarArr.length) {
                            kq4 y = vk5VarArr[i5].y();
                            y.getClass();
                            kq4 kq4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = kq4Var.t;
                            int h = pj7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == kq4Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == pj7.h(str2)) {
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
                    ((sk5) obj).b();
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
                kq4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (pj7.m(str3)) {
                    i9 = 2;
                } else if (!pj7.i(str3)) {
                    i9 = pj7.l(str3) ? 3 : -2;
                }
                if (y(i9) > y(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            w6c w6cVar = this.d.i;
            int i10 = w6cVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            w6c[] w6cVarArr = new w6c[length];
            int i12 = 0;
            while (i12 < length) {
                kq4 y3 = this.M[i12].y();
                y3.getClass();
                kq4 kq4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    kq4[] kq4VarArr = new kq4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        kq4 kq4Var3 = w6cVar.d[i13];
                        if (i8 == 1 && kq4Var2 != null) {
                            kq4Var3 = kq4Var3.d(kq4Var2);
                        }
                        kq4VarArr[i13] = i10 == 1 ? y3.d(kq4Var3) : u(kq4Var3, y3, true);
                    }
                    w6cVarArr[i12] = new w6c(str4, kq4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !pj7.i(y3.t)) {
                        kq4Var2 = null;
                    }
                    StringBuilder l = m00.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    jq4 a = u(kq4Var2, y3, false).a();
                    a.m = str4;
                    w6cVarArr[i12] = new w6c(sb, new kq4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = p(w6cVarArr);
            x1f.p(this.a0 == null ? 1 : i14);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.S();
        }
    }

    @Override // n94
    public final void B() {
        this.m0 = true;
        this.I.post(this.H);
    }

    public final void C() {
        this.s.g();
        tj5 tj5Var = this.d;
        uh0 uh0Var = tj5Var.o;
        if (uh0Var != null) {
            throw uh0Var;
        }
        Uri uri = tj5Var.p;
        if (uri == null || !uri.equals(tj5Var.q)) {
            return;
        }
        tj5Var.g.i(tj5Var.p);
    }

    public final void D(w6c[] w6cVarArr, int... iArr) {
        this.Z = p(w6cVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new kc5(this.c, (byte) 11));
        this.U = true;
    }

    public final void E() {
        for (vk5 vk5Var : this.M) {
            vk5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean F(long j, boolean z) {
        wj5 wj5Var;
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
                wj5Var = (wj5) arrayList.get(i2);
                if (wj5Var.h == j) {
                    break;
                }
            }
        }
        wj5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (0; i < length; i + 1) {
                vk5 vk5Var = this.M[i];
                if (wj5Var != null) {
                    J = vk5Var.I(wj5Var.g(i));
                } else {
                    long e = e();
                    J = vk5Var.J(j, e == Long.MIN_VALUE || j < e);
                }
                i = (J || (!this.f0[i] && this.d0)) ? i + 1 : 0;
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        v07 v07Var = this.s;
        if (!v07Var.Z()) {
            v07Var.d = null;
            E();
            return true;
        }
        if (this.T) {
            for (vk5 vk5Var2 : this.M) {
                vk5Var2.l();
            }
        }
        v07Var.w();
        return true;
    }

    @Override // rd6
    public final void W0(ud6 ud6Var, long j, long j2, int i) {
        ti2 ti2Var = (ti2) ud6Var;
        od6 od6Var = new od6(ti2Var.a, ti2Var.b, j);
        if (i != 0) {
            a7b a7bVar = ti2Var.r;
            od6Var.d = a7bVar.c;
            od6Var.e = a7bVar.d;
            od6Var.f = j2;
            od6Var.g = a7bVar.b;
        }
        this.w.u(new pd6(od6Var), ti2Var.c, this.b, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n, i);
    }

    @Override // qx9
    public final void a() {
        this.I.post(this.G);
    }

    @Override // vd6
    public final void b() {
        for (vk5 vk5Var : this.M) {
            vk5Var.G(true);
            rs3 rs3Var = vk5Var.h;
            if (rs3Var != null) {
                rs3Var.c(vk5Var.e);
                vk5Var.h = null;
                vk5Var.g = null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [vk5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [vk5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [a7c] */
    /* JADX WARN: Type inference failed for: r5v4, types: [rx9, vk5] */
    /* JADX WARN: Type inference failed for: r5v6, types: [wp3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // n94
    public final a7c c0(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            x1f.f(set.contains(Integer.valueOf(i2)));
            int i3 = sparseIntArray.get(i2, -1);
            if (i3 != -1) {
                if (hashSet.add(Integer.valueOf(i2))) {
                    this.N[i3] = i;
                }
                r5 = this.N[i3] == i ? this.M[i3] : m(i, i2);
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
                return m(i, i2);
            }
            int length = this.M.length;
            boolean z = i2 == 1 || i2 == 2;
            r5 = new vk5(this.e, this.h, this.n, this.K);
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
            vk5[] vk5VarArr = this.M;
            String str = jhc.a;
            ?? copyOf2 = Arrays.copyOf(vk5VarArr, vk5VarArr.length + 1);
            copyOf2[vk5VarArr.length] = r5;
            this.M = (vk5[]) copyOf2;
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
        uk5 uk5Var = this.Q;
        if (uk5Var != null) {
            return uk5Var;
        }
        uk5 uk5Var2 = new uk5(r5, this.x ? 1 : 0);
        this.Q = uk5Var2;
        return uk5Var2;
    }

    @Override // fda
    public final long e() {
        if (z()) {
            return this.h0;
        }
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        return x().n;
    }

    @Override // fda
    public final boolean f() {
        return this.s.Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013b  */
    @Override // rd6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final sd6 f2(ud6 ud6Var, long j, long j2, IOException iOException, int i) {
        md6 md6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        sd6 sd6Var;
        boolean a2;
        int i2;
        ti2 ti2Var = (ti2) ud6Var;
        tj5 tj5Var = this.d;
        vj5 vj5Var = tj5Var.h;
        boolean z3 = ti2Var instanceof wj5;
        if (z3 && !((wj5) ti2Var).h() && (iOException instanceof ol5) && ((i2 = ((ol5) iOException).c) == 410 || i2 == 404)) {
            return v07.x;
        }
        long j4 = ti2Var.r.b;
        od6 od6Var = new od6(ti2Var.a, ti2Var.b, j);
        a7b a7bVar = ti2Var.r;
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = j4;
        pd6 pd6Var = new pd6(od6Var);
        jhc.i0(ti2Var.h);
        jhc.i0(ti2Var.n);
        dd ddVar = new dd((Object) iOException, i, (byte) 8);
        boolean z4 = ti2Var instanceof wj5;
        if (z4) {
            md6Var = tj5Var.a(((wj5) ti2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = tj5Var.s.length();
            boolean z5 = vj5Var != null && vj5Var.k;
            md6Var = new md6(z5, 1, 0, length, tj5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        nd6 u3 = qcf.u3(md6Var, ddVar);
        if (u3 != null) {
            byte b = u3.a;
            if (vj5Var == null || !vj5Var.k) {
                vj5Var = null;
            }
            int i3 = u3.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (vj5Var != null) {
                    tj5Var.s.f();
                    a = vj5Var.a(j5);
                } else if (z4) {
                    sc3 sc3Var = tj5Var.g;
                    Uri uri = ((wj5) ti2Var).y;
                    rc3 rc3Var = (rc3) sc3Var.d.get(uri);
                    a = rc3Var != null ? rc3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    qmb.g(mm9.j(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = tj5Var.i.a(ti2Var.d);
                if (a3 != -1 && (u = tj5Var.s.u(a3)) != -1) {
                    a = tj5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long w3 = qcf.w3(ddVar);
                sd6Var = w3 != -9223372036854775807L ? new sd6(0, w3) : v07.E;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.E;
                    x1f.p(((wj5) of4.m(1, arrayList)) == ti2Var);
                    if (arrayList.isEmpty()) {
                        this.h0 = this.g0;
                    } else {
                        ((wj5) zve.b(arrayList)).a0 = true;
                    }
                }
                sd6Var = v07.y;
            }
            sd6 sd6Var2 = sd6Var;
            a2 = sd6Var2.a();
            this.w.r(pd6Var, ti2Var.c, this.b, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n, iOException, !a2);
            if (!a2) {
                this.L = null;
            }
            if (z2) {
                if (!this.U) {
                    ce6 ce6Var = new ce6();
                    ce6Var.a = this.g0;
                    r(new de6(ce6Var));
                    return sd6Var2;
                }
                this.c.z(this);
            }
            return sd6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        sd6 sd6Var22 = sd6Var;
        a2 = sd6Var22.a();
        this.w.r(pd6Var, ti2Var.c, this.b, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return sd6Var22;
    }

    public final void g() {
        x1f.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rd6
    public final void g0(ud6 ud6Var, long j, long j2) {
        ti2 ti2Var = (ti2) ud6Var;
        this.L = null;
        if (ti2Var instanceof pj5) {
            pj5 pj5Var = (pj5) ti2Var;
            byte[] bArr = pj5Var.s;
            tj5 tj5Var = this.d;
            tj5Var.n = bArr;
            mi4 mi4Var = tj5Var.k;
            Uri uri = pj5Var.b.a;
            byte[] bArr2 = pj5Var.x;
            bArr2.getClass();
            qt4 qt4Var = (qt4) mi4Var.b;
            uri.getClass();
        }
        od6 od6Var = new od6(ti2Var.a, ti2Var.b, j);
        a7b a7bVar = ti2Var.r;
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        pd6 pd6Var = new pd6(od6Var);
        this.r.getClass();
        this.w.q(pd6Var, ti2Var.c, this.b, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n);
        if (this.U) {
            this.c.z(this);
            return;
        }
        ce6 ce6Var = new ce6();
        ce6Var.a = this.g0;
        r(new de6(ce6Var));
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0031, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(int i) {
        int i2 = i;
        while (true) {
            ArrayList arrayList = this.E;
            if (i2 >= arrayList.size()) {
                wj5 wj5Var = (wj5) arrayList.get(i);
                for (int i3 = 0; i3 < this.M.length; i3++) {
                    if (this.M[i3].v() <= wj5Var.g(i3)) {
                    }
                }
                return true;
            }
            if (((wj5) arrayList.get(i2)).c0) {
                break;
            }
            i2++;
        }
    }

    public final x6c p(w6c[] w6cVarArr) {
        for (int i = 0; i < w6cVarArr.length; i++) {
            w6c w6cVar = w6cVarArr[i];
            kq4[] kq4VarArr = new kq4[w6cVar.a];
            for (int i2 = 0; i2 < w6cVar.a; i2++) {
                kq4 kq4Var = w6cVar.d[i2];
                int x = this.h.x(kq4Var);
                jq4 a = kq4Var.a();
                a.W = x;
                kq4VarArr[i2] = new kq4(a);
            }
            w6cVarArr[i] = new w6c(w6cVar.b, kq4VarArr);
        }
        return new x6c(w6cVarArr);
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
    @Override // fda
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(de6 de6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        de6 de6Var2;
        qt4 qt4Var;
        long j3;
        tj5 tj5Var;
        boolean z;
        Uri b;
        long j4;
        tj5 tj5Var2;
        wj5 wj5Var;
        long j5;
        px pxVar;
        boolean z2;
        byte[] bArr;
        v07 v07Var;
        boolean z3;
        byte[] bArr2;
        n83 n83Var;
        dk5 dk5Var;
        wk8 wk8Var;
        t83 t83Var;
        n83 n83Var2;
        boolean z4;
        wo5 wo5Var;
        m28 m28Var;
        c41 c41Var;
        xxb xxbVar;
        byte[] bArr3;
        n83 n83Var3;
        String str;
        rc3 rc3Var;
        sj5 f;
        boolean z5;
        ti2 ti2Var;
        boolean z6;
        long j6;
        rc3 rc3Var2;
        if (!this.k0) {
            v07 v07Var2 = this.s;
            if (!v07Var2.Z() && !v07Var2.V()) {
                if (z()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.h0;
                    for (vk5 vk5Var : this.M) {
                        vk5Var.t = this.h0;
                    }
                    list = list2;
                    j = max;
                } else {
                    wj5 x = x();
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
                        for (vk5 vk5Var2 : this.M) {
                            j9 = Math.max(j9, vk5Var2.t());
                        }
                    }
                    j = j9;
                    list = list3;
                }
                px pxVar2 = this.y;
                pxVar2.c = null;
                pxVar2.b = false;
                pxVar2.d = null;
                boolean z9 = this.U || !list.isEmpty();
                tj5 tj5Var3 = this.d;
                qt4 qt4Var2 = (qt4) tj5Var3.k.b;
                rk5[] rk5VarArr = tj5Var3.e;
                sc3 sc3Var = tj5Var3.g;
                wj5 wj5Var2 = list.isEmpty() ? null : (wj5) zve.b(list);
                if (wj5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    qt4Var = qt4Var2;
                    de6Var2 = de6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = tj5Var3.i.a(wj5Var2.d);
                    de6Var2 = de6Var;
                    qt4Var = qt4Var2;
                }
                long j10 = de6Var2.a;
                long j11 = max - j10;
                long j12 = tj5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (wj5Var2 == null || tj5Var3.r) {
                    j3 = j13;
                    tj5Var = tj5Var3;
                } else {
                    tj5Var = tj5Var3;
                    j3 = j13;
                    long j14 = wj5Var2.n - wj5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                mp6[] b2 = tj5Var.b(wj5Var2, max);
                if (a != -1) {
                    l84 l84Var = tj5Var.s;
                    if (l84Var.a(l84Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        wj5 wj5Var3 = wj5Var2;
                        tj5Var.s.b(j10, j11, j3, list, b2);
                        int m = tj5Var.s.m();
                        boolean z10 = a == m;
                        b = rk5VarArr[m].b();
                        vj5 vj5Var = tj5Var.h;
                        String str2 = (vj5Var == null && vj5Var.k) ? rk5VarArr[m].d : null;
                        if (sc3Var.g(b)) {
                            pxVar2.d = b;
                            tj5Var.q = b;
                            v07Var = v07Var2;
                            pxVar = pxVar2;
                        } else {
                            gk5 b3 = sc3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            tj5Var.r = b3.c;
                            tj5Var.t = b3.o ? j2 : (j16 + b3.u) - sc3Var.M;
                            long j17 = j16 - sc3Var.M;
                            qt4 qt4Var3 = qt4Var;
                            tj5 tj5Var4 = tj5Var;
                            Pair e = tj5Var4.e(wj5Var3, z10, b3, j17, j15);
                            boolean z11 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z10 || z11 || wj5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = tj5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = rk5VarArr[a].b();
                                    b3 = sc3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - sc3Var.M;
                                    Pair e2 = tj5Var4.e(wj5Var3, false, b3, j18, j15);
                                    wj5Var = wj5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    tj5Var2 = tj5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z12 = b3.c;
                                    j5 = b3.k;
                                    pr5 pr5Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = rk5VarArr[a].b();
                                        rc3Var = (rc3) sc3Var.d.get(b4);
                                        if (rc3Var != null) {
                                            HashMap hashMap = rc3Var.b;
                                            x1f.p(hashMap.containsKey(b4));
                                            qc3 qc3Var = (qc3) hashMap.get(b4);
                                            qc3Var.getClass();
                                            qc3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        tj5Var2.o = new uh0();
                                        v07Var = v07Var2;
                                        pxVar = pxVar2;
                                    } else {
                                        sj5 f2 = tj5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            pxVar = pxVar2;
                                            if (!b3.o) {
                                                pxVar.d = b;
                                                tj5Var2.q = b;
                                            } else if (z9 || pr5Var.isEmpty()) {
                                                pxVar.b = true;
                                            } else {
                                                f2 = new sj5((ek5) zve.b(pr5Var), (j5 + pr5Var.size()) - 1, -1);
                                            }
                                            v07Var = v07Var2;
                                        } else {
                                            pxVar = pxVar2;
                                        }
                                        boolean z13 = f2.d;
                                        ek5 ek5Var = f2.a;
                                        tj5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        dk5 dk5Var2 = ek5Var.b;
                                        long j19 = ek5Var.e;
                                        Uri d = (dk5Var2 == null || (str = dk5Var2.h) == null) ? null : z7f.d(str3, str);
                                        pj5 g = tj5Var2.g(d, m, true);
                                        pxVar.c = g;
                                        if (g == null) {
                                            String str4 = ek5Var.h;
                                            Uri d2 = str4 == null ? null : z7f.d(str3, str4);
                                            pj5 g2 = tj5Var2.g(d2, m, false);
                                            pxVar.c = g2;
                                            if (g2 == null) {
                                                boolean z14 = ek5Var instanceof bk5 ? ((bk5) ek5Var).x || (f2.c == 0 && z12) : z12;
                                                if (wj5Var == null) {
                                                    AtomicInteger atomicInteger = wj5.d0;
                                                } else if (!b.equals(wj5Var.y) || !wj5Var.Y) {
                                                    long j20 = j4 + j19;
                                                    if (!z14 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z13) {
                                                            oc3 oc3Var = tj5Var2.a;
                                                            n83 n83Var4 = tj5Var2.b;
                                                            kq4 kq4Var = tj5Var2.f[m];
                                                            List list4 = tj5Var2.j;
                                                            int o = tj5Var2.s.o();
                                                            Object r = tj5Var2.s.r();
                                                            boolean z15 = tj5Var2.m;
                                                            wm8 wm8Var = tj5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) qt4Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) qt4Var3.get(d);
                                                            wk8 wk8Var2 = tj5Var2.l;
                                                            AtomicInteger atomicInteger2 = wj5.d0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = z7f.d(str3, ek5Var.a);
                                                            v07Var = v07Var2;
                                                            long j21 = ek5Var.r;
                                                            long j22 = ek5Var.s;
                                                            int i = !z13 ? 8 : 0;
                                                            x1f.l(d3, "The uri must be set.");
                                                            t83 t83Var2 = new t83(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = ek5Var.n;
                                                                str5.getClass();
                                                                bArr2 = wj5.f(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                n83Var = new mb(n83Var4, bArr, bArr2);
                                                            } else {
                                                                n83Var = n83Var4;
                                                            }
                                                            dk5Var = ek5Var.b;
                                                            if (dk5Var == null) {
                                                                boolean z16 = bArr4 != null;
                                                                if (z16) {
                                                                    String str6 = dk5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = wj5.f(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z17 = z16;
                                                                Uri d4 = z7f.d(str3, dk5Var.a);
                                                                wk8Var = wk8Var2;
                                                                long j23 = dk5Var.r;
                                                                long j24 = dk5Var.s;
                                                                x1f.l(d4, "The uri must be set.");
                                                                t83 t83Var3 = new t83(d4, 1, null, map, j23, j24, null, 0);
                                                                if (bArr4 != null) {
                                                                    bArr3.getClass();
                                                                    n83Var3 = new mb(n83Var4, bArr4, bArr3);
                                                                } else {
                                                                    n83Var3 = n83Var4;
                                                                }
                                                                n83Var2 = n83Var3;
                                                                z4 = z17;
                                                                t83Var = t83Var3;
                                                            } else {
                                                                wk8Var = wk8Var2;
                                                                t83Var = null;
                                                                n83Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + ek5Var.c;
                                                            int i2 = b3.j + ek5Var.d;
                                                            if (wj5Var == null) {
                                                                t83 t83Var4 = wj5Var.H;
                                                                boolean z18 = t83Var == t83Var4 || (t83Var != null && t83Var4 != null && t83Var.a.equals(t83Var4.a) && t83Var.e == t83Var4.e);
                                                                boolean z19 = b.equals(wj5Var.y) && wj5Var.Y;
                                                                wo5Var = wj5Var.P;
                                                                m28Var = wj5Var.Q;
                                                                c41Var = (z18 && z19 && !wj5Var.a0 && wj5Var.x == i2) ? wj5Var.T : null;
                                                            } else {
                                                                wo5Var = new wo5(null);
                                                                m28Var = new m28(10);
                                                                c41Var = null;
                                                            }
                                                            wo5 wo5Var2 = wo5Var;
                                                            m28 m28Var2 = m28Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z20 = !z13;
                                                            boolean z21 = ek5Var.w;
                                                            SparseArray sparseArray = (SparseArray) wm8Var.b;
                                                            xxbVar = (xxb) sparseArray.get(i2);
                                                            if (xxbVar == null) {
                                                                xxbVar = new xxb(9223372036854775806L);
                                                                sparseArray.put(i2, xxbVar);
                                                            }
                                                            pxVar.c = new wj5(oc3Var, n83Var, t83Var2, kq4Var, z3, n83Var2, t83Var, z4, b, list4, o, r, j25, j26, j27, i3, z20, i2, z21, z15, xxbVar, ek5Var.f, c41Var, wo5Var2, m28Var2, z2, z14, wk8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                oc3 oc3Var2 = tj5Var2.a;
                                                n83 n83Var42 = tj5Var2.b;
                                                kq4 kq4Var2 = tj5Var2.f[m];
                                                List list42 = tj5Var2.j;
                                                int o2 = tj5Var2.s.o();
                                                Object r2 = tj5Var2.s.r();
                                                boolean z152 = tj5Var2.m;
                                                wm8 wm8Var2 = tj5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                wk8 wk8Var22 = tj5Var2.l;
                                                AtomicInteger atomicInteger22 = wj5.d0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = z7f.d(str3, ek5Var.a);
                                                v07Var = v07Var2;
                                                long j212 = ek5Var.r;
                                                long j222 = ek5Var.s;
                                                if (!z13) {
                                                }
                                                x1f.l(d32, "The uri must be set.");
                                                t83 t83Var22 = new t83(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                dk5Var = ek5Var.b;
                                                if (dk5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + ek5Var.c;
                                                int i22 = b3.j + ek5Var.d;
                                                if (wj5Var == null) {
                                                }
                                                wo5 wo5Var22 = wo5Var;
                                                m28 m28Var22 = m28Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z202 = !z13;
                                                boolean z212 = ek5Var.w;
                                                SparseArray sparseArray2 = (SparseArray) wm8Var2.b;
                                                xxbVar = (xxb) sparseArray2.get(i22);
                                                if (xxbVar == null) {
                                                }
                                                pxVar.c = new wj5(oc3Var2, n83Var, t83Var22, kq4Var2, z3, n83Var2, t83Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z202, i22, z212, z152, xxbVar, ek5Var.f, c41Var, wo5Var22, m28Var22, z2, z14, wk8Var, str2);
                                            }
                                        }
                                        v07Var = v07Var2;
                                    }
                                }
                            }
                            wj5Var = wj5Var3;
                            tj5Var2 = tj5Var4;
                            String str32 = b3.a;
                            boolean z122 = b3.c;
                            j5 = b3.k;
                            pr5 pr5Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = rk5VarArr[a].b();
                                rc3Var = (rc3) sc3Var.d.get(b42);
                                if (rc3Var != null) {
                                }
                            }
                            if (longValue >= j5) {
                            }
                        }
                        z5 = pxVar.b;
                        ti2Var = (ti2) pxVar.c;
                        Uri uri = (Uri) pxVar.d;
                        if (ti2Var != null) {
                            long j28 = this.l0;
                            if (j28 != Long.MIN_VALUE && ti2Var.h >= j28) {
                                z6 = true;
                                if (z5) {
                                    j6 = -9223372036854775807L;
                                } else {
                                    if (!z6) {
                                        if (ti2Var == null) {
                                            if (uri == null || (rc3Var2 = (rc3) ((xj5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            rc3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (ti2Var instanceof wj5) {
                                            wj5 wj5Var4 = (wj5) ti2Var;
                                            ArrayList arrayList = this.E;
                                            if (!arrayList.isEmpty()) {
                                                if (!x().h()) {
                                                    v(arrayList.size() - 1);
                                                }
                                                if (wj5Var4.E && wj5Var4.c0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((wj5) arrayList.get(size)).h;
                                                        long j30 = wj5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && i(size)) {
                                                            v(size);
                                                            wj5Var4.c0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.p0 = wj5Var4;
                                            this.W = wj5Var4.d;
                                            this.h0 = j2;
                                            arrayList.add(wj5Var4);
                                            mr5 p = pr5.p();
                                            for (vk5 vk5Var3 : this.M) {
                                                p.c(Integer.valueOf(vk5Var3.z()));
                                            }
                                            ce9 f3 = p.f();
                                            wj5Var4.U = this;
                                            wj5Var4.Z = f3;
                                            for (vk5 vk5Var4 : this.M) {
                                                vk5Var4.getClass();
                                                vk5Var4.F = wj5Var4.w;
                                                if (wj5Var4.c0) {
                                                    vk5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.L = ti2Var;
                                        v07Var.x0(ti2Var, this, this.r.v3(ti2Var.c));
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
                wj5 wj5Var32 = wj5Var2;
                tj5Var.s.b(j10, j11, j3, list, b2);
                int m2 = tj5Var.s.m();
                if (a == m2) {
                }
                b = rk5VarArr[m2].b();
                vj5 vj5Var2 = tj5Var.h;
                if (vj5Var2 == null) {
                }
                if (sc3Var.g(b)) {
                }
                z5 = pxVar.b;
                ti2Var = (ti2) pxVar.c;
                Uri uri2 = (Uri) pxVar.d;
                if (ti2Var != null) {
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

    @Override // fda
    public final long s() {
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.h0;
        }
        long j = this.g0;
        wj5 x = x();
        if (!x.Y) {
            ArrayList arrayList = this.E;
            x = arrayList.size() > 1 ? (wj5) m00.g(2, arrayList) : null;
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        if (this.T) {
            for (vk5 vk5Var : this.M) {
                j = Math.max(j, vk5Var.s());
            }
        }
        return j;
    }

    @Override // fda
    public final void t(long j) {
        v07 v07Var = this.s;
        if (v07Var.V() || z()) {
            return;
        }
        boolean Z = v07Var.Z();
        tj5 tj5Var = this.d;
        ArrayList arrayList = this.E;
        List list = this.F;
        if (Z) {
            ti2 ti2Var = this.L;
            ti2Var.getClass();
            if (!(ti2Var instanceof wj5) || i(arrayList.size() - 1)) {
                long j2 = this.l0;
                if (j2 == Long.MIN_VALUE || ti2Var.h < j2) {
                    if (!(tj5Var.o == null ? tj5Var.s.g(j, ti2Var, list) : false)) {
                        return;
                    }
                }
                v07Var.w();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && tj5Var.c((wj5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            v(size);
        }
        int min = Math.min(arrayList.size(), (tj5Var.o != null || tj5Var.s.length() < 2) ? list.size() : tj5Var.s.k(j, list));
        if (this.l0 != Long.MIN_VALUE) {
            while (min > 0 && ((wj5) arrayList.get(min - 1)).h >= this.l0) {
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
        x1f.p(!this.s.Z());
        while (true) {
            arrayList = this.E;
            if (i >= arrayList.size()) {
                i = -1;
                break;
            } else if (i(i)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            return;
        }
        long j = x().n;
        wj5 wj5Var = (wj5) arrayList.get(i);
        jhc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(wj5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, wj5Var.h);
        } else {
            ((wj5) zve.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.B(wj5Var.h, this.R, j);
    }

    @Override // rd6
    public final void w(ud6 ud6Var, long j, long j2, boolean z) {
        ti2 ti2Var = (ti2) ud6Var;
        this.L = null;
        od6 od6Var = new od6(ti2Var.a, ti2Var.b, j);
        a7b a7bVar = ti2Var.r;
        od6Var.d = a7bVar.c;
        od6Var.e = a7bVar.d;
        od6Var.f = j2;
        od6Var.g = a7bVar.b;
        pd6 pd6Var = new pd6(od6Var);
        this.r.getClass();
        this.w.o(pd6Var, ti2Var.c, this.b, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n);
        if (z) {
            return;
        }
        if (z() || this.V == 0) {
            E();
        }
        if (this.V > 0) {
            this.c.z(this);
        }
    }

    public final wj5 x() {
        return (wj5) m00.g(1, this.E);
    }

    public final boolean z() {
        return this.h0 != -9223372036854775807L;
    }

    @Override // n94
    public final void f0(t3a t3aVar) {
    }
}
