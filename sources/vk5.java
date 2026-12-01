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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class vk5 implements qd6, ud6, gda, m94, rx9 {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final sk5 G;
    public final sk5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public ti2 L;
    public uk5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public tk5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public jq4 W;
    public jq4 X;
    public boolean Y;
    public z6c Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final th4 c;
    public int c0;
    public final sj5 d;
    public boolean d0;
    public final u07 e;
    public boolean[] e0;
    public final jq4 f;
    public boolean[] f0;
    public long g0;
    public final ws3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final ts3 n;
    public long n0;
    public os3 o0;
    public vj5 p0;
    public final rcf r;
    public final u07 s;
    public final jp w;
    public final boolean x;
    public final px y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [sk5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [sk5] */
    public vk5(String str, int i, th4 th4Var, sj5 sj5Var, Map map, u07 u07Var, long j, jq4 jq4Var, ws3 ws3Var, ts3 ts3Var, rcf rcfVar, jp jpVar, int i2, le9 le9Var) {
        this.a = str;
        this.b = i;
        this.c = th4Var;
        this.d = sj5Var;
        this.K = map;
        this.e = u07Var;
        this.f = jq4Var;
        this.h = ws3Var;
        this.n = ts3Var;
        this.r = rcfVar;
        this.w = jpVar;
        this.x = i2;
        this.s = le9Var != null ? new u07((Object) le9Var, (byte) 5) : new u07("Loader:HlsSampleStreamWrapper");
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
        this.M = new uk5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) { // from class: sk5
            public final /* synthetic */ vk5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                vk5 vk5Var = this.b;
                switch (b2) {
                    case 0:
                        vk5Var.A();
                        break;
                    default:
                        for (uk5 uk5Var : vk5Var.M) {
                            uk5Var.K(vk5Var.l0);
                        }
                        vk5Var.T = true;
                        vk5Var.A();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new Runnable(this) { // from class: sk5
            public final /* synthetic */ vk5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                vk5 vk5Var = this.b;
                switch (b22) {
                    case 0:
                        vk5Var.A();
                        break;
                    default:
                        for (uk5 uk5Var : vk5Var.M) {
                            uk5Var.K(vk5Var.l0);
                        }
                        vk5Var.T = true;
                        vk5Var.A();
                        break;
                }
            }
        };
        this.I = mhc.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static vp3 m(int i, int i2) {
        bld.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new vp3();
    }

    public static jq4 u(jq4 jq4Var, jq4 jq4Var2, boolean z) {
        String b;
        if (jq4Var == null) {
            return jq4Var2;
        }
        String str = jq4Var.l;
        String str2 = jq4Var2.t;
        int h = pj7.h(str2);
        if (mhc.v(h, str) == 1) {
            b = mhc.w(h, str);
            str2 = pj7.d(b);
        } else {
            b = pj7.b(str, str2);
        }
        jq4Var2.o = jq4Var.o;
        jq4Var2.p = jq4Var.p;
        jq4Var2.q = jq4Var.q;
        jq4Var2.r = jq4Var.r;
        iq4 a = jq4Var2.a();
        a.a = jq4Var.a;
        a.b = jq4Var.b;
        a.c = or5.q(jq4Var.c);
        a.d = jq4Var.d;
        a.e = jq4Var.e;
        a.f = jq4Var.f;
        a.i = z ? jq4Var.i : -1;
        a.j = z ? jq4Var.j : -1;
        a.k = b;
        a.q = jq4Var.q;
        a.o = jq4Var.p;
        a.n = jq4Var.o;
        a.p = jq4Var.r;
        if (h == 2) {
            a.z = jq4Var.A;
            a.A = jq4Var.B;
            a.a(jq4Var.F);
        }
        if (str2 != null) {
            a.s = pj7.n(str2);
        }
        int i = jq4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        gj7 gj7Var = jq4Var.m;
        if (gj7Var != null) {
            gj7 gj7Var2 = jq4Var2.m;
            if (gj7Var2 != null) {
                gj7Var = gj7Var2.b(gj7Var);
            }
            a.l = gj7Var;
        }
        return new jq4(a);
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
            for (uk5 uk5Var : this.M) {
                if (uk5Var.y() == null) {
                    return;
                }
            }
            z6c z6cVar = this.Z;
            if (z6cVar != null) {
                int i3 = z6cVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        uk5[] uk5VarArr = this.M;
                        if (i5 < uk5VarArr.length) {
                            jq4 y = uk5VarArr[i5].y();
                            y.getClass();
                            jq4 jq4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = jq4Var.t;
                            int h = pj7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == jq4Var.T) {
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
                    ((rk5) obj).b();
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
                jq4 y2 = this.M[i6].y();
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
            y6c y6cVar = this.d.i;
            int i10 = y6cVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            y6c[] y6cVarArr = new y6c[length];
            int i12 = 0;
            while (i12 < length) {
                jq4 y3 = this.M[i12].y();
                y3.getClass();
                jq4 jq4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    jq4[] jq4VarArr = new jq4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        jq4 jq4Var3 = y6cVar.d[i13];
                        if (i8 == 1 && jq4Var2 != null) {
                            jq4Var3 = jq4Var3.d(jq4Var2);
                        }
                        jq4VarArr[i13] = i10 == 1 ? y3.d(jq4Var3) : u(jq4Var3, y3, true);
                    }
                    y6cVarArr[i12] = new y6c(str4, jq4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !pj7.i(y3.t)) {
                        jq4Var2 = null;
                    }
                    StringBuilder l = m00.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    iq4 a = u(jq4Var2, y3, false).a();
                    a.m = str4;
                    y6cVarArr[i12] = new y6c(sb, new jq4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = p(y6cVarArr);
            y1f.p(this.a0 == null ? 1 : i14);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.S();
        }
    }

    @Override // m94
    public final void B() {
        this.m0 = true;
        this.I.post(this.H);
    }

    public final void C() {
        this.s.g();
        sj5 sj5Var = this.d;
        uh0 uh0Var = sj5Var.o;
        if (uh0Var != null) {
            throw uh0Var;
        }
        Uri uri = sj5Var.p;
        if (uri == null || !uri.equals(sj5Var.q)) {
            return;
        }
        sj5Var.g.i(sj5Var.p);
    }

    public final void D(y6c[] y6cVarArr, int... iArr) {
        this.Z = p(y6cVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new tb5(this.c, (byte) 13));
        this.U = true;
    }

    public final void E() {
        for (uk5 uk5Var : this.M) {
            uk5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean F(long j, boolean z) {
        vj5 vj5Var;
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
                vj5Var = (vj5) arrayList.get(i2);
                if (vj5Var.h == j) {
                    break;
                }
            }
        }
        vj5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (0; i < length; i + 1) {
                uk5 uk5Var = this.M[i];
                if (vj5Var != null) {
                    J = uk5Var.I(vj5Var.g(i));
                } else {
                    long e = e();
                    J = uk5Var.J(j, e == Long.MIN_VALUE || j < e);
                }
                i = (J || (!this.f0[i] && this.d0)) ? i + 1 : 0;
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        u07 u07Var = this.s;
        if (!u07Var.Z()) {
            u07Var.d = null;
            E();
            return true;
        }
        if (this.T) {
            for (uk5 uk5Var2 : this.M) {
                uk5Var2.l();
            }
        }
        u07Var.w();
        return true;
    }

    @Override // qd6
    public final void W0(td6 td6Var, long j, long j2, int i) {
        ti2 ti2Var = (ti2) td6Var;
        nd6 nd6Var = new nd6(ti2Var.a, ti2Var.b, j);
        if (i != 0) {
            b7b b7bVar = ti2Var.r;
            nd6Var.d = b7bVar.c;
            nd6Var.e = b7bVar.d;
            nd6Var.f = j2;
            nd6Var.g = b7bVar.b;
        }
        this.w.u(new od6(nd6Var), ti2Var.c, this.b, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n, i);
    }

    @Override // rx9
    public final void a() {
        this.I.post(this.G);
    }

    @Override // ud6
    public final void b() {
        for (uk5 uk5Var : this.M) {
            uk5Var.G(true);
            qs3 qs3Var = uk5Var.h;
            if (qs3Var != null) {
                qs3Var.c(uk5Var.e);
                uk5Var.h = null;
                uk5Var.g = null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [uk5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [uk5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [c7c] */
    /* JADX WARN: Type inference failed for: r5v4, types: [sx9, uk5] */
    /* JADX WARN: Type inference failed for: r5v6, types: [vp3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // m94
    public final c7c c0(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            y1f.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new uk5(this.e, this.h, this.n, this.K);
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
            uk5[] uk5VarArr = this.M;
            String str = mhc.a;
            ?? copyOf2 = Arrays.copyOf(uk5VarArr, uk5VarArr.length + 1);
            copyOf2[uk5VarArr.length] = r5;
            this.M = (uk5[]) copyOf2;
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
        tk5 tk5Var = this.Q;
        if (tk5Var != null) {
            return tk5Var;
        }
        tk5 tk5Var2 = new tk5(r5, this.x ? 1 : 0);
        this.Q = tk5Var2;
        return tk5Var2;
    }

    @Override // gda
    public final long e() {
        if (z()) {
            return this.h0;
        }
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        return x().n;
    }

    @Override // gda
    public final boolean f() {
        return this.s.Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013b  */
    @Override // qd6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rd6 f2(td6 td6Var, long j, long j2, IOException iOException, int i) {
        ld6 ld6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        rd6 rd6Var;
        boolean a2;
        int i2;
        ti2 ti2Var = (ti2) td6Var;
        sj5 sj5Var = this.d;
        uj5 uj5Var = sj5Var.h;
        boolean z3 = ti2Var instanceof vj5;
        if (z3 && !((vj5) ti2Var).h() && (iOException instanceof nl5) && ((i2 = ((nl5) iOException).c) == 410 || i2 == 404)) {
            return u07.x;
        }
        long j4 = ti2Var.r.b;
        nd6 nd6Var = new nd6(ti2Var.a, ti2Var.b, j);
        b7b b7bVar = ti2Var.r;
        nd6Var.d = b7bVar.c;
        nd6Var.e = b7bVar.d;
        nd6Var.f = j2;
        nd6Var.g = j4;
        od6 od6Var = new od6(nd6Var);
        mhc.i0(ti2Var.h);
        mhc.i0(ti2Var.n);
        dd ddVar = new dd((Object) iOException, i, (byte) 8);
        boolean z4 = ti2Var instanceof vj5;
        if (z4) {
            ld6Var = sj5Var.a(((vj5) ti2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = sj5Var.s.length();
            boolean z5 = uj5Var != null && uj5Var.k;
            ld6Var = new ld6(z5, 1, 0, length, sj5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        md6 u3 = rcf.u3(ld6Var, ddVar);
        if (u3 != null) {
            byte b = u3.a;
            if (uj5Var == null || !uj5Var.k) {
                uj5Var = null;
            }
            int i3 = u3.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (uj5Var != null) {
                    sj5Var.s.f();
                    a = uj5Var.a(j5);
                } else if (z4) {
                    sc3 sc3Var = sj5Var.g;
                    Uri uri = ((vj5) ti2Var).y;
                    rc3 rc3Var = (rc3) sc3Var.d.get(uri);
                    a = rc3Var != null ? rc3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    rmb.g(nm9.j(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = sj5Var.i.a(ti2Var.d);
                if (a3 != -1 && (u = sj5Var.s.u(a3)) != -1) {
                    a = sj5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long w3 = rcf.w3(ddVar);
                rd6Var = w3 != -9223372036854775807L ? new rd6(0, w3) : u07.E;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.E;
                    y1f.p(((vj5) nf4.m(1, arrayList)) == ti2Var);
                    if (arrayList.isEmpty()) {
                        this.h0 = this.g0;
                    } else {
                        ((vj5) awe.b(arrayList)).a0 = true;
                    }
                }
                rd6Var = u07.y;
            }
            rd6 rd6Var2 = rd6Var;
            a2 = rd6Var2.a();
            this.w.r(od6Var, ti2Var.c, this.b, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n, iOException, !a2);
            if (!a2) {
                this.L = null;
            }
            if (z2) {
                if (!this.U) {
                    be6 be6Var = new be6();
                    be6Var.a = this.g0;
                    r(new ce6(be6Var));
                    return rd6Var2;
                }
                this.c.z(this);
            }
            return rd6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        rd6 rd6Var22 = rd6Var;
        a2 = rd6Var22.a();
        this.w.r(od6Var, ti2Var.c, this.b, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return rd6Var22;
    }

    public final void g() {
        y1f.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qd6
    public final void g0(td6 td6Var, long j, long j2) {
        ti2 ti2Var = (ti2) td6Var;
        this.L = null;
        if (ti2Var instanceof oj5) {
            oj5 oj5Var = (oj5) ti2Var;
            byte[] bArr = oj5Var.s;
            sj5 sj5Var = this.d;
            sj5Var.n = bArr;
            li4 li4Var = sj5Var.k;
            Uri uri = oj5Var.b.a;
            byte[] bArr2 = oj5Var.x;
            bArr2.getClass();
            pt4 pt4Var = (pt4) li4Var.b;
            uri.getClass();
        }
        nd6 nd6Var = new nd6(ti2Var.a, ti2Var.b, j);
        b7b b7bVar = ti2Var.r;
        nd6Var.d = b7bVar.c;
        nd6Var.e = b7bVar.d;
        nd6Var.f = j2;
        nd6Var.g = b7bVar.b;
        od6 od6Var = new od6(nd6Var);
        this.r.getClass();
        this.w.q(od6Var, ti2Var.c, this.b, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n);
        if (this.U) {
            this.c.z(this);
            return;
        }
        be6 be6Var = new be6();
        be6Var.a = this.g0;
        r(new ce6(be6Var));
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
                vj5 vj5Var = (vj5) arrayList.get(i);
                for (int i3 = 0; i3 < this.M.length; i3++) {
                    if (this.M[i3].v() <= vj5Var.g(i3)) {
                    }
                }
                return true;
            }
            if (((vj5) arrayList.get(i2)).c0) {
                break;
            }
            i2++;
        }
    }

    public final z6c p(y6c[] y6cVarArr) {
        for (int i = 0; i < y6cVarArr.length; i++) {
            y6c y6cVar = y6cVarArr[i];
            jq4[] jq4VarArr = new jq4[y6cVar.a];
            for (int i2 = 0; i2 < y6cVar.a; i2++) {
                jq4 jq4Var = y6cVar.d[i2];
                int x = this.h.x(jq4Var);
                iq4 a = jq4Var.a();
                a.W = x;
                jq4VarArr[i2] = new jq4(a);
            }
            y6cVarArr[i] = new y6c(y6cVar.b, jq4VarArr);
        }
        return new z6c(y6cVarArr);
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
    @Override // gda
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(ce6 ce6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        ce6 ce6Var2;
        pt4 pt4Var;
        long j3;
        sj5 sj5Var;
        boolean z;
        Uri b;
        long j4;
        sj5 sj5Var2;
        vj5 vj5Var;
        long j5;
        px pxVar;
        boolean z2;
        byte[] bArr;
        u07 u07Var;
        boolean z3;
        byte[] bArr2;
        n83 n83Var;
        ck5 ck5Var;
        yk8 yk8Var;
        t83 t83Var;
        n83 n83Var2;
        boolean z4;
        vo5 vo5Var;
        n28 n28Var;
        c41 c41Var;
        zxb zxbVar;
        byte[] bArr3;
        n83 n83Var3;
        String str;
        rc3 rc3Var;
        rj5 f;
        boolean z5;
        ti2 ti2Var;
        boolean z6;
        long j6;
        rc3 rc3Var2;
        if (!this.k0) {
            u07 u07Var2 = this.s;
            if (!u07Var2.Z() && !u07Var2.V()) {
                if (z()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.h0;
                    for (uk5 uk5Var : this.M) {
                        uk5Var.t = this.h0;
                    }
                    list = list2;
                    j = max;
                } else {
                    vj5 x = x();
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
                        for (uk5 uk5Var2 : this.M) {
                            j9 = Math.max(j9, uk5Var2.t());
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
                sj5 sj5Var3 = this.d;
                pt4 pt4Var2 = (pt4) sj5Var3.k.b;
                qk5[] qk5VarArr = sj5Var3.e;
                sc3 sc3Var = sj5Var3.g;
                vj5 vj5Var2 = list.isEmpty() ? null : (vj5) awe.b(list);
                if (vj5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    pt4Var = pt4Var2;
                    ce6Var2 = ce6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = sj5Var3.i.a(vj5Var2.d);
                    ce6Var2 = ce6Var;
                    pt4Var = pt4Var2;
                }
                long j10 = ce6Var2.a;
                long j11 = max - j10;
                long j12 = sj5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (vj5Var2 == null || sj5Var3.r) {
                    j3 = j13;
                    sj5Var = sj5Var3;
                } else {
                    sj5Var = sj5Var3;
                    j3 = j13;
                    long j14 = vj5Var2.n - vj5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                lp6[] b2 = sj5Var.b(vj5Var2, max);
                if (a != -1) {
                    k84 k84Var = sj5Var.s;
                    if (k84Var.a(k84Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        vj5 vj5Var3 = vj5Var2;
                        sj5Var.s.b(j10, j11, j3, list, b2);
                        int m = sj5Var.s.m();
                        boolean z10 = a == m;
                        b = qk5VarArr[m].b();
                        uj5 uj5Var = sj5Var.h;
                        String str2 = (uj5Var == null && uj5Var.k) ? qk5VarArr[m].d : null;
                        if (sc3Var.g(b)) {
                            pxVar2.d = b;
                            sj5Var.q = b;
                            u07Var = u07Var2;
                            pxVar = pxVar2;
                        } else {
                            fk5 b3 = sc3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            sj5Var.r = b3.c;
                            sj5Var.t = b3.o ? j2 : (j16 + b3.u) - sc3Var.M;
                            long j17 = j16 - sc3Var.M;
                            pt4 pt4Var3 = pt4Var;
                            sj5 sj5Var4 = sj5Var;
                            Pair e = sj5Var4.e(vj5Var3, z10, b3, j17, j15);
                            boolean z11 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z10 || z11 || vj5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = sj5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = qk5VarArr[a].b();
                                    b3 = sc3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - sc3Var.M;
                                    Pair e2 = sj5Var4.e(vj5Var3, false, b3, j18, j15);
                                    vj5Var = vj5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    sj5Var2 = sj5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z12 = b3.c;
                                    j5 = b3.k;
                                    or5 or5Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = qk5VarArr[a].b();
                                        rc3Var = (rc3) sc3Var.d.get(b4);
                                        if (rc3Var != null) {
                                            HashMap hashMap = rc3Var.b;
                                            y1f.p(hashMap.containsKey(b4));
                                            qc3 qc3Var = (qc3) hashMap.get(b4);
                                            qc3Var.getClass();
                                            qc3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        sj5Var2.o = new uh0();
                                        u07Var = u07Var2;
                                        pxVar = pxVar2;
                                    } else {
                                        rj5 f2 = sj5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            pxVar = pxVar2;
                                            if (!b3.o) {
                                                pxVar.d = b;
                                                sj5Var2.q = b;
                                            } else if (z9 || or5Var.isEmpty()) {
                                                pxVar.b = true;
                                            } else {
                                                f2 = new rj5((dk5) awe.b(or5Var), (j5 + or5Var.size()) - 1, -1);
                                            }
                                            u07Var = u07Var2;
                                        } else {
                                            pxVar = pxVar2;
                                        }
                                        boolean z13 = f2.d;
                                        dk5 dk5Var = f2.a;
                                        sj5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        ck5 ck5Var2 = dk5Var.b;
                                        long j19 = dk5Var.e;
                                        Uri d = (ck5Var2 == null || (str = ck5Var2.h) == null) ? null : a8f.d(str3, str);
                                        oj5 g = sj5Var2.g(d, m, true);
                                        pxVar.c = g;
                                        if (g == null) {
                                            String str4 = dk5Var.h;
                                            Uri d2 = str4 == null ? null : a8f.d(str3, str4);
                                            oj5 g2 = sj5Var2.g(d2, m, false);
                                            pxVar.c = g2;
                                            if (g2 == null) {
                                                boolean z14 = dk5Var instanceof ak5 ? ((ak5) dk5Var).x || (f2.c == 0 && z12) : z12;
                                                if (vj5Var == null) {
                                                    AtomicInteger atomicInteger = vj5.d0;
                                                } else if (!b.equals(vj5Var.y) || !vj5Var.Y) {
                                                    long j20 = j4 + j19;
                                                    if (!z14 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z13) {
                                                            oc3 oc3Var = sj5Var2.a;
                                                            n83 n83Var4 = sj5Var2.b;
                                                            jq4 jq4Var = sj5Var2.f[m];
                                                            List list4 = sj5Var2.j;
                                                            int o = sj5Var2.s.o();
                                                            Object r = sj5Var2.s.r();
                                                            boolean z15 = sj5Var2.m;
                                                            xm8 xm8Var = sj5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) pt4Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) pt4Var3.get(d);
                                                            yk8 yk8Var2 = sj5Var2.l;
                                                            AtomicInteger atomicInteger2 = vj5.d0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = a8f.d(str3, dk5Var.a);
                                                            u07Var = u07Var2;
                                                            long j21 = dk5Var.r;
                                                            long j22 = dk5Var.s;
                                                            int i = !z13 ? 8 : 0;
                                                            y1f.l(d3, "The uri must be set.");
                                                            t83 t83Var2 = new t83(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = dk5Var.n;
                                                                str5.getClass();
                                                                bArr2 = vj5.f(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                n83Var = new mb(n83Var4, bArr, bArr2);
                                                            } else {
                                                                n83Var = n83Var4;
                                                            }
                                                            ck5Var = dk5Var.b;
                                                            if (ck5Var == null) {
                                                                boolean z16 = bArr4 != null;
                                                                if (z16) {
                                                                    String str6 = ck5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = vj5.f(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z17 = z16;
                                                                Uri d4 = a8f.d(str3, ck5Var.a);
                                                                yk8Var = yk8Var2;
                                                                long j23 = ck5Var.r;
                                                                long j24 = ck5Var.s;
                                                                y1f.l(d4, "The uri must be set.");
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
                                                                yk8Var = yk8Var2;
                                                                t83Var = null;
                                                                n83Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + dk5Var.c;
                                                            int i2 = b3.j + dk5Var.d;
                                                            if (vj5Var == null) {
                                                                t83 t83Var4 = vj5Var.H;
                                                                boolean z18 = t83Var == t83Var4 || (t83Var != null && t83Var4 != null && t83Var.a.equals(t83Var4.a) && t83Var.e == t83Var4.e);
                                                                boolean z19 = b.equals(vj5Var.y) && vj5Var.Y;
                                                                vo5Var = vj5Var.P;
                                                                n28Var = vj5Var.Q;
                                                                c41Var = (z18 && z19 && !vj5Var.a0 && vj5Var.x == i2) ? vj5Var.T : null;
                                                            } else {
                                                                vo5Var = new vo5(null);
                                                                n28Var = new n28(10);
                                                                c41Var = null;
                                                            }
                                                            vo5 vo5Var2 = vo5Var;
                                                            n28 n28Var2 = n28Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z20 = !z13;
                                                            boolean z21 = dk5Var.w;
                                                            SparseArray sparseArray = (SparseArray) xm8Var.b;
                                                            zxbVar = (zxb) sparseArray.get(i2);
                                                            if (zxbVar == null) {
                                                                zxbVar = new zxb(9223372036854775806L);
                                                                sparseArray.put(i2, zxbVar);
                                                            }
                                                            pxVar.c = new vj5(oc3Var, n83Var, t83Var2, jq4Var, z3, n83Var2, t83Var, z4, b, list4, o, r, j25, j26, j27, i3, z20, i2, z21, z15, zxbVar, dk5Var.f, c41Var, vo5Var2, n28Var2, z2, z14, yk8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                oc3 oc3Var2 = sj5Var2.a;
                                                n83 n83Var42 = sj5Var2.b;
                                                jq4 jq4Var2 = sj5Var2.f[m];
                                                List list42 = sj5Var2.j;
                                                int o2 = sj5Var2.s.o();
                                                Object r2 = sj5Var2.s.r();
                                                boolean z152 = sj5Var2.m;
                                                xm8 xm8Var2 = sj5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                yk8 yk8Var22 = sj5Var2.l;
                                                AtomicInteger atomicInteger22 = vj5.d0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = a8f.d(str3, dk5Var.a);
                                                u07Var = u07Var2;
                                                long j212 = dk5Var.r;
                                                long j222 = dk5Var.s;
                                                if (!z13) {
                                                }
                                                y1f.l(d32, "The uri must be set.");
                                                t83 t83Var22 = new t83(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                ck5Var = dk5Var.b;
                                                if (ck5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + dk5Var.c;
                                                int i22 = b3.j + dk5Var.d;
                                                if (vj5Var == null) {
                                                }
                                                vo5 vo5Var22 = vo5Var;
                                                n28 n28Var22 = n28Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z202 = !z13;
                                                boolean z212 = dk5Var.w;
                                                SparseArray sparseArray2 = (SparseArray) xm8Var2.b;
                                                zxbVar = (zxb) sparseArray2.get(i22);
                                                if (zxbVar == null) {
                                                }
                                                pxVar.c = new vj5(oc3Var2, n83Var, t83Var22, jq4Var2, z3, n83Var2, t83Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z202, i22, z212, z152, zxbVar, dk5Var.f, c41Var, vo5Var22, n28Var22, z2, z14, yk8Var, str2);
                                            }
                                        }
                                        u07Var = u07Var2;
                                    }
                                }
                            }
                            vj5Var = vj5Var3;
                            sj5Var2 = sj5Var4;
                            String str32 = b3.a;
                            boolean z122 = b3.c;
                            j5 = b3.k;
                            or5 or5Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = qk5VarArr[a].b();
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
                                            if (uri == null || (rc3Var2 = (rc3) ((wj5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            rc3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (ti2Var instanceof vj5) {
                                            vj5 vj5Var4 = (vj5) ti2Var;
                                            ArrayList arrayList = this.E;
                                            if (!arrayList.isEmpty()) {
                                                if (!x().h()) {
                                                    v(arrayList.size() - 1);
                                                }
                                                if (vj5Var4.E && vj5Var4.c0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((vj5) arrayList.get(size)).h;
                                                        long j30 = vj5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && i(size)) {
                                                            v(size);
                                                            vj5Var4.c0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.p0 = vj5Var4;
                                            this.W = vj5Var4.d;
                                            this.h0 = j2;
                                            arrayList.add(vj5Var4);
                                            lr5 p = or5.p();
                                            for (uk5 uk5Var3 : this.M) {
                                                p.c(Integer.valueOf(uk5Var3.z()));
                                            }
                                            de9 f3 = p.f();
                                            vj5Var4.U = this;
                                            vj5Var4.Z = f3;
                                            for (uk5 uk5Var4 : this.M) {
                                                uk5Var4.getClass();
                                                uk5Var4.F = vj5Var4.w;
                                                if (vj5Var4.c0) {
                                                    uk5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.L = ti2Var;
                                        u07Var.x0(ti2Var, this, this.r.v3(ti2Var.c));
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
                vj5 vj5Var32 = vj5Var2;
                sj5Var.s.b(j10, j11, j3, list, b2);
                int m2 = sj5Var.s.m();
                if (a == m2) {
                }
                b = qk5VarArr[m2].b();
                uj5 uj5Var2 = sj5Var.h;
                if (uj5Var2 == null) {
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

    @Override // gda
    public final long s() {
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.h0;
        }
        long j = this.g0;
        vj5 x = x();
        if (!x.Y) {
            ArrayList arrayList = this.E;
            x = arrayList.size() > 1 ? (vj5) m00.g(2, arrayList) : null;
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        if (this.T) {
            for (uk5 uk5Var : this.M) {
                j = Math.max(j, uk5Var.s());
            }
        }
        return j;
    }

    @Override // gda
    public final void t(long j) {
        u07 u07Var = this.s;
        if (u07Var.V() || z()) {
            return;
        }
        boolean Z = u07Var.Z();
        sj5 sj5Var = this.d;
        ArrayList arrayList = this.E;
        List list = this.F;
        if (Z) {
            ti2 ti2Var = this.L;
            ti2Var.getClass();
            if (!(ti2Var instanceof vj5) || i(arrayList.size() - 1)) {
                long j2 = this.l0;
                if (j2 == Long.MIN_VALUE || ti2Var.h < j2) {
                    if (!(sj5Var.o == null ? sj5Var.s.g(j, ti2Var, list) : false)) {
                        return;
                    }
                }
                u07Var.w();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && sj5Var.c((vj5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            v(size);
        }
        int min = Math.min(arrayList.size(), (sj5Var.o != null || sj5Var.s.length() < 2) ? list.size() : sj5Var.s.k(j, list));
        if (this.l0 != Long.MIN_VALUE) {
            while (min > 0 && ((vj5) arrayList.get(min - 1)).h >= this.l0) {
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
        y1f.p(!this.s.Z());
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
        vj5 vj5Var = (vj5) arrayList.get(i);
        mhc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(vj5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, vj5Var.h);
        } else {
            ((vj5) awe.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.B(vj5Var.h, this.R, j);
    }

    @Override // qd6
    public final void w(td6 td6Var, long j, long j2, boolean z) {
        ti2 ti2Var = (ti2) td6Var;
        this.L = null;
        nd6 nd6Var = new nd6(ti2Var.a, ti2Var.b, j);
        b7b b7bVar = ti2Var.r;
        nd6Var.d = b7bVar.c;
        nd6Var.e = b7bVar.d;
        nd6Var.f = j2;
        nd6Var.g = b7bVar.b;
        od6 od6Var = new od6(nd6Var);
        this.r.getClass();
        this.w.o(od6Var, ti2Var.c, this.b, ti2Var.d, ti2Var.e, ti2Var.f, ti2Var.h, ti2Var.n);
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

    public final vj5 x() {
        return (vj5) m00.g(1, this.E);
    }

    public final boolean z() {
        return this.h0 != -9223372036854775807L;
    }

    @Override // m94
    public final void f0(u3a u3aVar) {
    }
}
