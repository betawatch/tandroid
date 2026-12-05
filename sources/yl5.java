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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class yl5 implements we6, af6, cfa, ga4, oz9 {
    public static final Set q0 = DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList E;
    public final List F;
    public final vl5 G;
    public final vl5 H;
    public final Handler I;
    public final ArrayList J;
    public final Map K;
    public gj2 L;
    public xl5[] M;
    public int[] N;
    public final HashSet O;
    public final SparseIntArray P;
    public wl5 Q;
    public int R;
    public int S;
    public boolean T;
    public boolean U;
    public int V;
    public mr4 W;
    public mr4 X;
    public boolean Y;
    public g9c Z;
    public final String a;
    public Set a0;
    public final byte b;
    public int[] b0;
    public final yi4 c;
    public int c0;
    public final wk5 d;
    public boolean d0;
    public final z17 e;
    public boolean[] e0;
    public final mr4 f;
    public boolean[] f0;
    public long g0;
    public final st3 h;
    public long h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public long l0;
    public boolean m0;
    public final pt3 n;
    public long n0;
    public kt3 o0;
    public yk5 p0;
    public final fff r;
    public final z17 s;
    public final xp w;
    public final boolean x;
    public final ey y;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [vl5] */
    /* JADX WARN: Type inference failed for: r2v14, types: [vl5] */
    public yl5(String str, int i, yi4 yi4Var, wk5 wk5Var, Map map, z17 z17Var, long j, mr4 mr4Var, st3 st3Var, pt3 pt3Var, fff fffVar, xp xpVar, int i2, gg9 gg9Var) {
        this.a = str;
        this.b = i;
        this.c = yi4Var;
        this.d = wk5Var;
        this.K = map;
        this.e = z17Var;
        this.f = mr4Var;
        this.h = st3Var;
        this.n = pt3Var;
        this.r = fffVar;
        this.w = xpVar;
        this.x = i2;
        this.s = gg9Var != null ? new z17((Object) gg9Var, (byte) 5) : new z17("Loader:HlsSampleStreamWrapper");
        ey eyVar = new ey();
        eyVar.c = null;
        final byte b = 0;
        eyVar.b = false;
        eyVar.d = null;
        this.y = eyVar;
        this.N = new int[0];
        Set set = q0;
        this.O = new HashSet(set.size());
        this.P = new SparseIntArray(set.size());
        this.M = new xl5[0];
        this.f0 = new boolean[0];
        this.e0 = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.E = arrayList;
        this.F = DesugarCollections.unmodifiableList(arrayList);
        this.J = new ArrayList();
        this.G = new Runnable(this) { // from class: vl5
            public final /* synthetic */ yl5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                yl5 yl5Var = this.b;
                switch (b2) {
                    case 0:
                        yl5Var.A();
                        break;
                    default:
                        for (xl5 xl5Var : yl5Var.M) {
                            xl5Var.K(yl5Var.l0);
                        }
                        yl5Var.T = true;
                        yl5Var.A();
                        break;
                }
            }
        };
        final byte b2 = 1;
        this.H = new Runnable(this) { // from class: vl5
            public final /* synthetic */ yl5 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                yl5 yl5Var = this.b;
                switch (b22) {
                    case 0:
                        yl5Var.A();
                        break;
                    default:
                        for (xl5 xl5Var : yl5Var.M) {
                            xl5Var.K(yl5Var.l0);
                        }
                        yl5Var.T = true;
                        yl5Var.A();
                        break;
                }
            }
        };
        this.I = wjc.q(null);
        this.g0 = j;
        this.h0 = j;
        this.l0 = Long.MIN_VALUE;
    }

    public static rq3 m(int i, int i2) {
        qnd.f("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new rq3();
    }

    public static mr4 u(mr4 mr4Var, mr4 mr4Var2, boolean z) {
        String b;
        if (mr4Var == null) {
            return mr4Var2;
        }
        String str = mr4Var.l;
        String str2 = mr4Var2.t;
        int h = uk7.h(str2);
        if (wjc.v(h, str) == 1) {
            b = wjc.w(h, str);
            str2 = uk7.d(b);
        } else {
            b = uk7.b(str, str2);
        }
        mr4Var2.o = mr4Var.o;
        mr4Var2.p = mr4Var.p;
        mr4Var2.q = mr4Var.q;
        mr4Var2.r = mr4Var.r;
        lr4 a = mr4Var2.a();
        a.a = mr4Var.a;
        a.b = mr4Var.b;
        a.c = rs5.q(mr4Var.c);
        a.d = mr4Var.d;
        a.e = mr4Var.e;
        a.f = mr4Var.f;
        a.i = z ? mr4Var.i : -1;
        a.j = z ? mr4Var.j : -1;
        a.k = b;
        a.q = mr4Var.q;
        a.o = mr4Var.p;
        a.n = mr4Var.o;
        a.p = mr4Var.r;
        if (h == 2) {
            a.z = mr4Var.A;
            a.A = mr4Var.B;
            a.a(mr4Var.F);
        }
        if (str2 != null) {
            a.s = uk7.n(str2);
        }
        int i = mr4Var.N;
        if (i != -1 && h == 1) {
            a.M = i;
        }
        lk7 lk7Var = mr4Var.m;
        if (lk7Var != null) {
            lk7 lk7Var2 = mr4Var2.m;
            if (lk7Var2 != null) {
                lk7Var = lk7Var2.b(lk7Var);
            }
            a.l = lk7Var;
        }
        return new mr4(a);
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
            for (xl5 xl5Var : this.M) {
                if (xl5Var.y() == null) {
                    return;
                }
            }
            g9c g9cVar = this.Z;
            if (g9cVar != null) {
                int i3 = g9cVar.a;
                int[] iArr = new int[i3];
                this.b0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = 0;
                    while (true) {
                        xl5[] xl5VarArr = this.M;
                        if (i5 < xl5VarArr.length) {
                            mr4 y = xl5VarArr[i5].y();
                            y.getClass();
                            mr4 mr4Var = this.Z.a(i4).d[0];
                            String str = y.t;
                            String str2 = mr4Var.t;
                            int h = uk7.h(str);
                            if (h == 3) {
                                if (Objects.equals(str, str2)) {
                                    if ((!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) || y.T == mr4Var.T) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i5++;
                            } else if (h == uk7.h(str2)) {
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
                    ((ul5) obj).b();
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
                mr4 y2 = this.M[i6].y();
                y2.getClass();
                String str3 = y2.t;
                if (uk7.m(str3)) {
                    i9 = 2;
                } else if (!uk7.i(str3)) {
                    i9 = uk7.l(str3) ? 3 : -2;
                }
                if (y(i9) > y(i8)) {
                    i7 = i6;
                    i8 = i9;
                } else if (i9 == i8 && i7 != -1) {
                    i7 = -1;
                }
                i6++;
            }
            f9c f9cVar = this.d.i;
            int i10 = f9cVar.a;
            this.c0 = -1;
            this.b0 = new int[length];
            for (int i11 = 0; i11 < length; i11++) {
                this.b0[i11] = i11;
            }
            f9c[] f9cVarArr = new f9c[length];
            int i12 = 0;
            while (i12 < length) {
                mr4 y3 = this.M[i12].y();
                y3.getClass();
                mr4 mr4Var2 = this.f;
                String str4 = this.a;
                if (i12 == i7) {
                    mr4[] mr4VarArr = new mr4[i10];
                    for (int i13 = i2; i13 < i10; i13++) {
                        mr4 mr4Var3 = f9cVar.d[i13];
                        if (i8 == 1 && mr4Var2 != null) {
                            mr4Var3 = mr4Var3.d(mr4Var2);
                        }
                        mr4VarArr[i13] = i10 == 1 ? y3.d(mr4Var3) : u(mr4Var3, y3, true);
                    }
                    f9cVarArr[i12] = new f9c(str4, mr4VarArr);
                    this.c0 = i12;
                    i = 0;
                } else {
                    if (i8 != 2 || !uk7.i(y3.t)) {
                        mr4Var2 = null;
                    }
                    StringBuilder l = a10.l(str4, ":muxed:");
                    l.append(i12 < i7 ? i12 : i12 - 1);
                    String sb = l.toString();
                    i = 0;
                    lr4 a = u(mr4Var2, y3, false).a();
                    a.m = str4;
                    f9cVarArr[i12] = new f9c(sb, new mr4(a));
                }
                i12++;
                i2 = i;
            }
            int i14 = i2;
            this.Z = p(f9cVarArr);
            q4f.p(this.a0 == null ? 1 : i14);
            this.a0 = Collections.EMPTY_SET;
            this.U = true;
            this.c.z();
        }
    }

    @Override // ga4
    public final void B() {
        this.m0 = true;
        this.I.post(this.H);
    }

    public final void C() {
        this.s.g();
        wk5 wk5Var = this.d;
        ii0 ii0Var = wk5Var.o;
        if (ii0Var != null) {
            throw ii0Var;
        }
        Uri uri = wk5Var.p;
        if (uri == null || !uri.equals(wk5Var.q)) {
            return;
        }
        wk5Var.g.i(wk5Var.p);
    }

    public final void D(f9c[] f9cVarArr, int... iArr) {
        this.Z = p(f9cVarArr);
        this.a0 = new HashSet();
        for (int i : iArr) {
            this.a0.add(this.Z.a(i));
        }
        this.c0 = 0;
        this.I.post(new xc5(this.c, (byte) 13));
        this.U = true;
    }

    public final void E() {
        for (xl5 xl5Var : this.M) {
            xl5Var.G(this.i0);
        }
        this.i0 = false;
    }

    public final boolean F(long j, boolean z) {
        yk5 yk5Var;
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
                yk5Var = (yk5) arrayList.get(i2);
                if (yk5Var.h == j) {
                    break;
                }
            }
        }
        yk5Var = null;
        if (this.T && !z && !arrayList.isEmpty()) {
            int length = this.M.length;
            for (0; i < length; i + 1) {
                xl5 xl5Var = this.M[i];
                if (yk5Var != null) {
                    J = xl5Var.I(yk5Var.g(i));
                } else {
                    long e = e();
                    J = xl5Var.J(j, e == Long.MIN_VALUE || j < e);
                }
                i = (J || (!this.f0[i] && this.d0)) ? i + 1 : 0;
            }
            return false;
        }
        this.h0 = j;
        this.k0 = false;
        arrayList.clear();
        z17 z17Var = this.s;
        if (!z17Var.Z()) {
            z17Var.d = null;
            E();
            return true;
        }
        if (this.T) {
            for (xl5 xl5Var2 : this.M) {
                xl5Var2.l();
            }
        }
        z17Var.w();
        return true;
    }

    @Override // we6
    public final void S0(ze6 ze6Var, long j, long j2, int i) {
        gj2 gj2Var = (gj2) ze6Var;
        te6 te6Var = new te6(gj2Var.a, gj2Var.b, j);
        if (i != 0) {
            h9b h9bVar = gj2Var.r;
            te6Var.d = h9bVar.c;
            te6Var.e = h9bVar.d;
            te6Var.f = j2;
            te6Var.g = h9bVar.b;
        }
        this.w.v(new ue6(te6Var), gj2Var.c, this.b, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, i);
    }

    @Override // oz9
    public final void a() {
        this.I.post(this.G);
    }

    @Override // af6
    public final void b() {
        for (xl5 xl5Var : this.M) {
            xl5Var.G(true);
            mt3 mt3Var = xl5Var.h;
            if (mt3Var != null) {
                mt3Var.c(xl5Var.e);
                xl5Var.h = null;
                xl5Var.g = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013b  */
    @Override // we6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xe6 d2(ze6 ze6Var, long j, long j2, IOException iOException, int i) {
        re6 re6Var;
        boolean z;
        long j3;
        boolean a;
        boolean z2;
        int u;
        xe6 xe6Var;
        boolean a2;
        int i2;
        gj2 gj2Var = (gj2) ze6Var;
        wk5 wk5Var = this.d;
        xk5 xk5Var = wk5Var.h;
        boolean z3 = gj2Var instanceof yk5;
        if (z3 && !((yk5) gj2Var).h() && (iOException instanceof qm5) && ((i2 = ((qm5) iOException).c) == 410 || i2 == 404)) {
            return z17.x;
        }
        long j4 = gj2Var.r.b;
        te6 te6Var = new te6(gj2Var.a, gj2Var.b, j);
        h9b h9bVar = gj2Var.r;
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = j4;
        ue6 ue6Var = new ue6(te6Var);
        wjc.i0(gj2Var.h);
        wjc.i0(gj2Var.n);
        md mdVar = new md((Object) iOException, i, (byte) 8);
        boolean z4 = gj2Var instanceof yk5;
        if (z4) {
            re6Var = wk5Var.a(((yk5) gj2Var).y);
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            int length = wk5Var.s.length();
            boolean z5 = xk5Var != null && xk5Var.k;
            re6Var = new re6(z5, 1, 0, length, wk5Var.d(elapsedRealtime, z5));
        }
        this.r.getClass();
        se6 u3 = fff.u3(re6Var, mdVar);
        if (u3 != null) {
            byte b = u3.a;
            if (xk5Var == null || !xk5Var.k) {
                xk5Var = null;
            }
            int i3 = u3.b;
            z = z3;
            j3 = j4;
            long j5 = i3;
            if (b == 1) {
                if (xk5Var != null) {
                    wk5Var.s.f();
                    a = xk5Var.a(j5);
                } else if (z4) {
                    ld3 ld3Var = wk5Var.g;
                    Uri uri = ((yk5) gj2Var).y;
                    kd3 kd3Var = (kd3) ld3Var.d.get(uri);
                    a = kd3Var != null ? kd3Var.a(j5, uri, null) : false;
                }
                z2 = a;
            } else {
                if (b != 2) {
                    xob.c(io9.j(b, "Invalid fallback selection type: "));
                    return null;
                }
                int a3 = wk5Var.i.a(gj2Var.d);
                if (a3 != -1 && (u = wk5Var.s.u(a3)) != -1) {
                    a = wk5Var.s.p(u, j5);
                    z2 = a;
                }
            }
            if (z2) {
                long w3 = fff.w3(mdVar);
                xe6Var = w3 != -9223372036854775807L ? new xe6(0, w3) : z17.E;
            } else {
                if (z && j3 == 0) {
                    ArrayList arrayList = this.E;
                    q4f.p(((yk5) tg4.m(1, arrayList)) == gj2Var);
                    if (arrayList.isEmpty()) {
                        this.h0 = this.g0;
                    } else {
                        ((yk5) oye.b(arrayList)).a0 = true;
                    }
                }
                xe6Var = z17.y;
            }
            xe6 xe6Var2 = xe6Var;
            a2 = xe6Var2.a();
            this.w.s(ue6Var, gj2Var.c, this.b, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, iOException, !a2);
            if (!a2) {
                this.L = null;
            }
            if (z2) {
                if (!this.U) {
                    hf6 hf6Var = new hf6();
                    hf6Var.a = this.g0;
                    r(new if6(hf6Var));
                    return xe6Var2;
                }
                this.c.g(this);
            }
            return xe6Var2;
        }
        z = z3;
        j3 = j4;
        z2 = false;
        if (z2) {
        }
        xe6 xe6Var22 = xe6Var;
        a2 = xe6Var22.a();
        this.w.s(ue6Var, gj2Var.c, this.b, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, iOException, !a2);
        if (!a2) {
        }
        if (z2) {
        }
        return xe6Var22;
    }

    @Override // cfa
    public final long e() {
        if (z()) {
            return this.h0;
        }
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        return x().n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [xl5[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [xl5[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [j9c] */
    /* JADX WARN: Type inference failed for: r5v4, types: [pz9, xl5] */
    /* JADX WARN: Type inference failed for: r5v6, types: [rq3] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // ga4
    public final j9c e0(int i, int i2) {
        Integer valueOf = Integer.valueOf(i2);
        Set set = q0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.O;
        SparseIntArray sparseIntArray = this.P;
        ?? r5 = 0;
        r5 = 0;
        if (contains) {
            q4f.f(set.contains(Integer.valueOf(i2)));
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
            r5 = new xl5(this.e, this.h, this.n, this.K);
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
            xl5[] xl5VarArr = this.M;
            String str = wjc.a;
            ?? copyOf2 = Arrays.copyOf(xl5VarArr, xl5VarArr.length + 1);
            copyOf2[xl5VarArr.length] = r5;
            this.M = (xl5[]) copyOf2;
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
        wl5 wl5Var = this.Q;
        if (wl5Var != null) {
            return wl5Var;
        }
        wl5 wl5Var2 = new wl5(r5, this.x ? 1 : 0);
        this.Q = wl5Var2;
        return wl5Var2;
    }

    @Override // cfa
    public final boolean f() {
        return this.s.Z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // we6
    public final void f0(ze6 ze6Var, long j, long j2) {
        gj2 gj2Var = (gj2) ze6Var;
        this.L = null;
        if (gj2Var instanceof sk5) {
            sk5 sk5Var = (sk5) gj2Var;
            byte[] bArr = sk5Var.s;
            wk5 wk5Var = this.d;
            wk5Var.n = bArr;
            qj4 qj4Var = wk5Var.k;
            Uri uri = sk5Var.b.a;
            byte[] bArr2 = sk5Var.x;
            bArr2.getClass();
            su4 su4Var = (su4) qj4Var.b;
            uri.getClass();
        }
        te6 te6Var = new te6(gj2Var.a, gj2Var.b, j);
        h9b h9bVar = gj2Var.r;
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        ue6 ue6Var = new ue6(te6Var);
        this.r.getClass();
        this.w.r(ue6Var, gj2Var.c, this.b, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n);
        if (this.U) {
            this.c.g(this);
            return;
        }
        hf6 hf6Var = new hf6();
        hf6Var.a = this.g0;
        r(new if6(hf6Var));
    }

    public final void g() {
        q4f.p(this.U);
        this.Z.getClass();
        this.a0.getClass();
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
                yk5 yk5Var = (yk5) arrayList.get(i);
                for (int i3 = 0; i3 < this.M.length; i3++) {
                    if (this.M[i3].v() <= yk5Var.g(i3)) {
                    }
                }
                return true;
            }
            if (((yk5) arrayList.get(i2)).c0) {
                break;
            }
            i2++;
        }
    }

    public final g9c p(f9c[] f9cVarArr) {
        for (int i = 0; i < f9cVarArr.length; i++) {
            f9c f9cVar = f9cVarArr[i];
            mr4[] mr4VarArr = new mr4[f9cVar.a];
            for (int i2 = 0; i2 < f9cVar.a; i2++) {
                mr4 mr4Var = f9cVar.d[i2];
                int x = this.h.x(mr4Var);
                lr4 a = mr4Var.a();
                a.W = x;
                mr4VarArr[i2] = new mr4(a);
            }
            f9cVarArr[i] = new f9c(f9cVar.b, mr4VarArr);
        }
        return new g9c(f9cVarArr);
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
    @Override // cfa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(if6 if6Var) {
        long max;
        long j;
        List list;
        long j2;
        int a;
        if6 if6Var2;
        su4 su4Var;
        long j3;
        wk5 wk5Var;
        boolean z;
        Uri b;
        long j4;
        wk5 wk5Var2;
        yk5 yk5Var;
        long j5;
        ey eyVar;
        boolean z2;
        byte[] bArr;
        z17 z17Var;
        boolean z3;
        byte[] bArr2;
        g93 g93Var;
        fl5 fl5Var;
        vm8 vm8Var;
        m93 m93Var;
        g93 g93Var2;
        boolean z4;
        yp5 yp5Var;
        l48 l48Var;
        p41 p41Var;
        h0c h0cVar;
        byte[] bArr3;
        g93 g93Var3;
        String str;
        kd3 kd3Var;
        vk5 f;
        boolean z5;
        gj2 gj2Var;
        boolean z6;
        long j6;
        kd3 kd3Var2;
        if (!this.k0) {
            z17 z17Var2 = this.s;
            if (!z17Var2.Z() && !z17Var2.V()) {
                if (z()) {
                    List list2 = Collections.EMPTY_LIST;
                    max = this.h0;
                    for (xl5 xl5Var : this.M) {
                        xl5Var.t = this.h0;
                    }
                    list = list2;
                    j = max;
                } else {
                    yk5 x = x();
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
                        for (xl5 xl5Var2 : this.M) {
                            j9 = Math.max(j9, xl5Var2.t());
                        }
                    }
                    j = j9;
                    list = list3;
                }
                ey eyVar2 = this.y;
                eyVar2.c = null;
                eyVar2.b = false;
                eyVar2.d = null;
                boolean z9 = this.U || !list.isEmpty();
                wk5 wk5Var3 = this.d;
                su4 su4Var2 = (su4) wk5Var3.k.b;
                tl5[] tl5VarArr = wk5Var3.e;
                ld3 ld3Var = wk5Var3.g;
                yk5 yk5Var2 = list.isEmpty() ? null : (yk5) oye.b(list);
                if (yk5Var2 == null) {
                    j2 = -9223372036854775807L;
                    a = -1;
                    su4Var = su4Var2;
                    if6Var2 = if6Var;
                } else {
                    j2 = -9223372036854775807L;
                    a = wk5Var3.i.a(yk5Var2.d);
                    if6Var2 = if6Var;
                    su4Var = su4Var2;
                }
                long j10 = if6Var2.a;
                long j11 = max - j10;
                long j12 = wk5Var3.t;
                long j13 = j12 != j2 ? j12 - j10 : j2;
                if (yk5Var2 == null || wk5Var3.r) {
                    j3 = j13;
                    wk5Var = wk5Var3;
                } else {
                    wk5Var = wk5Var3;
                    j3 = j13;
                    long j14 = yk5Var2.n - yk5Var2.h;
                    j11 = Math.max(0L, j11 - j14);
                    if (j3 != j2) {
                        j3 = Math.max(0L, j3 - j14);
                    }
                }
                rq6[] b2 = wk5Var.b(yk5Var2, max);
                if (a != -1) {
                    f94 f94Var = wk5Var.s;
                    if (f94Var.a(f94Var.u(a), SystemClock.elapsedRealtime())) {
                        z = true;
                        long j15 = max;
                        yk5 yk5Var3 = yk5Var2;
                        wk5Var.s.b(j10, j11, j3, list, b2);
                        int m = wk5Var.s.m();
                        boolean z10 = a == m;
                        b = tl5VarArr[m].b();
                        xk5 xk5Var = wk5Var.h;
                        String str2 = (xk5Var == null && xk5Var.k) ? tl5VarArr[m].d : null;
                        if (ld3Var.g(b)) {
                            eyVar2.d = b;
                            wk5Var.q = b;
                            z17Var = z17Var2;
                            eyVar = eyVar2;
                        } else {
                            il5 b3 = ld3Var.b(b, true);
                            b3.getClass();
                            long j16 = b3.h;
                            wk5Var.r = b3.c;
                            wk5Var.t = b3.o ? j2 : (j16 + b3.u) - ld3Var.M;
                            long j17 = j16 - ld3Var.M;
                            su4 su4Var3 = su4Var;
                            wk5 wk5Var4 = wk5Var;
                            Pair e = wk5Var4.e(yk5Var3, z10, b3, j17, j15);
                            boolean z11 = z;
                            long longValue = ((Long) e.first).longValue();
                            int intValue = ((Integer) e.second).intValue();
                            if (!z10 || z11 || yk5Var3 == null) {
                                j4 = j17;
                            } else {
                                j4 = j17;
                                if (longValue < b3.k || ((f = wk5.f(b3, longValue, intValue)) != null && j4 + f.a.e < j)) {
                                    b = tl5VarArr[a].b();
                                    b3 = ld3Var.b(b, true);
                                    b3.getClass();
                                    long j18 = b3.h - ld3Var.M;
                                    Pair e2 = wk5Var4.e(yk5Var3, false, b3, j18, j15);
                                    yk5Var = yk5Var3;
                                    long longValue2 = ((Long) e2.first).longValue();
                                    intValue = ((Integer) e2.second).intValue();
                                    m = a;
                                    j4 = j18;
                                    wk5Var2 = wk5Var4;
                                    longValue = longValue2;
                                    String str3 = b3.a;
                                    boolean z12 = b3.c;
                                    j5 = b3.k;
                                    rs5 rs5Var = b3.r;
                                    if (m != a && a != -1) {
                                        Uri b4 = tl5VarArr[a].b();
                                        kd3Var = (kd3) ld3Var.d.get(b4);
                                        if (kd3Var != null) {
                                            HashMap hashMap = kd3Var.b;
                                            q4f.p(hashMap.containsKey(b4));
                                            jd3 jd3Var = (jd3) hashMap.get(b4);
                                            jd3Var.getClass();
                                            jd3Var.x = false;
                                        }
                                    }
                                    if (longValue >= j5) {
                                        wk5Var2.o = new ii0();
                                        z17Var = z17Var2;
                                        eyVar = eyVar2;
                                    } else {
                                        vk5 f2 = wk5.f(b3, longValue, intValue);
                                        if (f2 == null) {
                                            eyVar = eyVar2;
                                            if (!b3.o) {
                                                eyVar.d = b;
                                                wk5Var2.q = b;
                                            } else if (z9 || rs5Var.isEmpty()) {
                                                eyVar.b = true;
                                            } else {
                                                f2 = new vk5((gl5) oye.b(rs5Var), (j5 + rs5Var.size()) - 1, -1);
                                            }
                                            z17Var = z17Var2;
                                        } else {
                                            eyVar = eyVar2;
                                        }
                                        boolean z13 = f2.d;
                                        gl5 gl5Var = f2.a;
                                        wk5Var2.q = null;
                                        SystemClock.elapsedRealtime();
                                        fl5 fl5Var2 = gl5Var.b;
                                        long j19 = gl5Var.e;
                                        Uri d = (fl5Var2 == null || (str = fl5Var2.h) == null) ? null : saf.d(str3, str);
                                        sk5 g = wk5Var2.g(d, m, true);
                                        eyVar.c = g;
                                        if (g == null) {
                                            String str4 = gl5Var.h;
                                            Uri d2 = str4 == null ? null : saf.d(str3, str4);
                                            sk5 g2 = wk5Var2.g(d2, m, false);
                                            eyVar.c = g2;
                                            if (g2 == null) {
                                                boolean z14 = gl5Var instanceof dl5 ? ((dl5) gl5Var).x || (f2.c == 0 && z12) : z12;
                                                if (yk5Var == null) {
                                                    AtomicInteger atomicInteger = yk5.d0;
                                                } else if (!b.equals(yk5Var.y) || !yk5Var.Y) {
                                                    long j20 = j4 + j19;
                                                    if (!z14 || j20 < j15) {
                                                        z2 = true;
                                                        if (z2 || !z13) {
                                                            hd3 hd3Var = wk5Var2.a;
                                                            g93 g93Var4 = wk5Var2.b;
                                                            mr4 mr4Var = wk5Var2.f[m];
                                                            List list4 = wk5Var2.j;
                                                            int o = wk5Var2.s.o();
                                                            Object r = wk5Var2.s.r();
                                                            boolean z15 = wk5Var2.m;
                                                            mc9 mc9Var = wk5Var2.d;
                                                            bArr = d2 != null ? null : (byte[]) su4Var3.get(d2);
                                                            byte[] bArr4 = d != null ? null : (byte[]) su4Var3.get(d);
                                                            vm8 vm8Var2 = wk5Var2.l;
                                                            AtomicInteger atomicInteger2 = yk5.d0;
                                                            Map map = Collections.EMPTY_MAP;
                                                            Uri d3 = saf.d(str3, gl5Var.a);
                                                            z17Var = z17Var2;
                                                            long j21 = gl5Var.r;
                                                            long j22 = gl5Var.s;
                                                            int i = !z13 ? 8 : 0;
                                                            q4f.l(d3, "The uri must be set.");
                                                            m93 m93Var2 = new m93(d3, 1, null, map, j21, j22, null, i);
                                                            z3 = bArr == null;
                                                            if (z3) {
                                                                bArr2 = null;
                                                            } else {
                                                                String str5 = gl5Var.n;
                                                                str5.getClass();
                                                                bArr2 = yk5.f(str5);
                                                            }
                                                            if (bArr == null) {
                                                                bArr2.getClass();
                                                                g93Var = new nb(g93Var4, bArr, bArr2);
                                                            } else {
                                                                g93Var = g93Var4;
                                                            }
                                                            fl5Var = gl5Var.b;
                                                            if (fl5Var == null) {
                                                                boolean z16 = bArr4 != null;
                                                                if (z16) {
                                                                    String str6 = fl5Var.n;
                                                                    str6.getClass();
                                                                    bArr3 = yk5.f(str6);
                                                                } else {
                                                                    bArr3 = null;
                                                                }
                                                                boolean z17 = z16;
                                                                Uri d4 = saf.d(str3, fl5Var.a);
                                                                vm8Var = vm8Var2;
                                                                long j23 = fl5Var.r;
                                                                long j24 = fl5Var.s;
                                                                q4f.l(d4, "The uri must be set.");
                                                                m93 m93Var3 = new m93(d4, 1, null, map, j23, j24, null, 0);
                                                                if (bArr4 != null) {
                                                                    bArr3.getClass();
                                                                    g93Var3 = new nb(g93Var4, bArr4, bArr3);
                                                                } else {
                                                                    g93Var3 = g93Var4;
                                                                }
                                                                g93Var2 = g93Var3;
                                                                z4 = z17;
                                                                m93Var = m93Var3;
                                                            } else {
                                                                vm8Var = vm8Var2;
                                                                m93Var = null;
                                                                g93Var2 = null;
                                                                z4 = false;
                                                            }
                                                            long j25 = j4 + j19;
                                                            long j26 = j25 + gl5Var.c;
                                                            int i2 = b3.j + gl5Var.d;
                                                            if (yk5Var == null) {
                                                                m93 m93Var4 = yk5Var.H;
                                                                boolean z18 = m93Var == m93Var4 || (m93Var != null && m93Var4 != null && m93Var.a.equals(m93Var4.a) && m93Var.e == m93Var4.e);
                                                                boolean z19 = b.equals(yk5Var.y) && yk5Var.Y;
                                                                yp5Var = yk5Var.P;
                                                                l48Var = yk5Var.Q;
                                                                p41Var = (z18 && z19 && !yk5Var.a0 && yk5Var.x == i2) ? yk5Var.T : null;
                                                            } else {
                                                                yp5Var = new yp5(null);
                                                                l48Var = new l48(10);
                                                                p41Var = null;
                                                            }
                                                            yp5 yp5Var2 = yp5Var;
                                                            l48 l48Var2 = l48Var;
                                                            long j27 = f2.b;
                                                            int i3 = f2.c;
                                                            boolean z20 = !z13;
                                                            boolean z21 = gl5Var.w;
                                                            SparseArray sparseArray = (SparseArray) mc9Var.b;
                                                            h0cVar = (h0c) sparseArray.get(i2);
                                                            if (h0cVar == null) {
                                                                h0cVar = new h0c(9223372036854775806L);
                                                                sparseArray.put(i2, h0cVar);
                                                            }
                                                            eyVar.c = new yk5(hd3Var, g93Var, m93Var2, mr4Var, z3, g93Var2, m93Var, z4, b, list4, o, r, j25, j26, j27, i3, z20, i2, z21, z15, h0cVar, gl5Var.f, p41Var, yp5Var2, l48Var2, z2, z14, vm8Var, str2);
                                                        }
                                                    }
                                                }
                                                z2 = false;
                                                if (z2) {
                                                }
                                                hd3 hd3Var2 = wk5Var2.a;
                                                g93 g93Var42 = wk5Var2.b;
                                                mr4 mr4Var2 = wk5Var2.f[m];
                                                List list42 = wk5Var2.j;
                                                int o2 = wk5Var2.s.o();
                                                Object r2 = wk5Var2.s.r();
                                                boolean z152 = wk5Var2.m;
                                                mc9 mc9Var2 = wk5Var2.d;
                                                if (d2 != null) {
                                                }
                                                if (d != null) {
                                                }
                                                vm8 vm8Var22 = wk5Var2.l;
                                                AtomicInteger atomicInteger22 = yk5.d0;
                                                Map map2 = Collections.EMPTY_MAP;
                                                Uri d32 = saf.d(str3, gl5Var.a);
                                                z17Var = z17Var2;
                                                long j212 = gl5Var.r;
                                                long j222 = gl5Var.s;
                                                if (!z13) {
                                                }
                                                q4f.l(d32, "The uri must be set.");
                                                m93 m93Var22 = new m93(d32, 1, null, map2, j212, j222, null, i);
                                                if (bArr == null) {
                                                }
                                                if (z3) {
                                                }
                                                if (bArr == null) {
                                                }
                                                fl5Var = gl5Var.b;
                                                if (fl5Var == null) {
                                                }
                                                long j252 = j4 + j19;
                                                long j262 = j252 + gl5Var.c;
                                                int i22 = b3.j + gl5Var.d;
                                                if (yk5Var == null) {
                                                }
                                                yp5 yp5Var22 = yp5Var;
                                                l48 l48Var22 = l48Var;
                                                long j272 = f2.b;
                                                int i32 = f2.c;
                                                boolean z202 = !z13;
                                                boolean z212 = gl5Var.w;
                                                SparseArray sparseArray2 = (SparseArray) mc9Var2.b;
                                                h0cVar = (h0c) sparseArray2.get(i22);
                                                if (h0cVar == null) {
                                                }
                                                eyVar.c = new yk5(hd3Var2, g93Var, m93Var22, mr4Var2, z3, g93Var2, m93Var, z4, b, list42, o2, r2, j252, j262, j272, i32, z202, i22, z212, z152, h0cVar, gl5Var.f, p41Var, yp5Var22, l48Var22, z2, z14, vm8Var, str2);
                                            }
                                        }
                                        z17Var = z17Var2;
                                    }
                                }
                            }
                            yk5Var = yk5Var3;
                            wk5Var2 = wk5Var4;
                            String str32 = b3.a;
                            boolean z122 = b3.c;
                            j5 = b3.k;
                            rs5 rs5Var2 = b3.r;
                            if (m != a) {
                                Uri b42 = tl5VarArr[a].b();
                                kd3Var = (kd3) ld3Var.d.get(b42);
                                if (kd3Var != null) {
                                }
                            }
                            if (longValue >= j5) {
                            }
                        }
                        z5 = eyVar.b;
                        gj2Var = (gj2) eyVar.c;
                        Uri uri = (Uri) eyVar.d;
                        if (gj2Var != null) {
                            long j28 = this.l0;
                            if (j28 != Long.MIN_VALUE && gj2Var.h >= j28) {
                                z6 = true;
                                if (z5) {
                                    j6 = -9223372036854775807L;
                                } else {
                                    if (!z6) {
                                        if (gj2Var == null) {
                                            if (uri == null || (kd3Var2 = (kd3) ((zk5) this.c.b).b.d.get(uri)) == null) {
                                                return false;
                                            }
                                            kd3Var2.e(uri, true);
                                            return false;
                                        }
                                        if (gj2Var instanceof yk5) {
                                            yk5 yk5Var4 = (yk5) gj2Var;
                                            ArrayList arrayList = this.E;
                                            if (!arrayList.isEmpty()) {
                                                if (!x().h()) {
                                                    w(arrayList.size() - 1);
                                                }
                                                if (yk5Var4.E && yk5Var4.c0) {
                                                    int size = arrayList.size() - 1;
                                                    while (true) {
                                                        if (size < 0) {
                                                            break;
                                                        }
                                                        long j29 = ((yk5) arrayList.get(size)).h;
                                                        long j30 = yk5Var4.h;
                                                        if (j29 < j30) {
                                                            break;
                                                        }
                                                        if (j29 == j30 && i(size)) {
                                                            w(size);
                                                            yk5Var4.c0 = false;
                                                            break;
                                                        }
                                                        size--;
                                                    }
                                                }
                                            }
                                            this.p0 = yk5Var4;
                                            this.W = yk5Var4.d;
                                            this.h0 = j2;
                                            arrayList.add(yk5Var4);
                                            os5 p = rs5.p();
                                            for (xl5 xl5Var3 : this.M) {
                                                p.c(Integer.valueOf(xl5Var3.z()));
                                            }
                                            yf9 f3 = p.f();
                                            yk5Var4.U = this;
                                            yk5Var4.Z = f3;
                                            for (xl5 xl5Var4 : this.M) {
                                                xl5Var4.getClass();
                                                xl5Var4.F = yk5Var4.w;
                                                if (yk5Var4.c0) {
                                                    xl5Var4.J = true;
                                                }
                                            }
                                        }
                                        this.L = gj2Var;
                                        z17Var.y0(gj2Var, this, this.r.v3(gj2Var.c));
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
                yk5 yk5Var32 = yk5Var2;
                wk5Var.s.b(j10, j11, j3, list, b2);
                int m2 = wk5Var.s.m();
                if (a == m2) {
                }
                b = tl5VarArr[m2].b();
                xk5 xk5Var2 = wk5Var.h;
                if (xk5Var2 == null) {
                }
                if (ld3Var.g(b)) {
                }
                z5 = eyVar.b;
                gj2Var = (gj2) eyVar.c;
                Uri uri2 = (Uri) eyVar.d;
                if (gj2Var != null) {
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

    @Override // cfa
    public final long s() {
        if (this.k0) {
            return Long.MIN_VALUE;
        }
        if (z()) {
            return this.h0;
        }
        long j = this.g0;
        yk5 x = x();
        if (!x.Y) {
            ArrayList arrayList = this.E;
            x = arrayList.size() > 1 ? (yk5) a10.g(2, arrayList) : null;
        }
        if (x != null) {
            j = Math.max(j, x.n);
        }
        if (this.T) {
            for (xl5 xl5Var : this.M) {
                j = Math.max(j, xl5Var.s());
            }
        }
        return j;
    }

    @Override // cfa
    public final void t(long j) {
        z17 z17Var = this.s;
        if (z17Var.V() || z()) {
            return;
        }
        boolean Z = z17Var.Z();
        wk5 wk5Var = this.d;
        ArrayList arrayList = this.E;
        List list = this.F;
        if (Z) {
            gj2 gj2Var = this.L;
            gj2Var.getClass();
            if (!(gj2Var instanceof yk5) || i(arrayList.size() - 1)) {
                long j2 = this.l0;
                if (j2 == Long.MIN_VALUE || gj2Var.h < j2) {
                    if (!(wk5Var.o == null ? wk5Var.s.g(j, gj2Var, list) : false)) {
                        return;
                    }
                }
                z17Var.w();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && wk5Var.c((yk5) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            w(size);
        }
        int min = Math.min(arrayList.size(), (wk5Var.o != null || wk5Var.s.length() < 2) ? list.size() : wk5Var.s.k(j, list));
        if (this.l0 != Long.MIN_VALUE) {
            while (min > 0 && ((yk5) arrayList.get(min - 1)).h >= this.l0) {
                min--;
                r2 = true;
            }
        }
        if (min < arrayList.size()) {
            w(min);
        }
        if (r2) {
            this.h0 = -9223372036854775807L;
            this.k0 = true;
        }
    }

    @Override // we6
    public final void v(ze6 ze6Var, long j, long j2, boolean z) {
        gj2 gj2Var = (gj2) ze6Var;
        this.L = null;
        te6 te6Var = new te6(gj2Var.a, gj2Var.b, j);
        h9b h9bVar = gj2Var.r;
        te6Var.d = h9bVar.c;
        te6Var.e = h9bVar.d;
        te6Var.f = j2;
        te6Var.g = h9bVar.b;
        ue6 ue6Var = new ue6(te6Var);
        this.r.getClass();
        this.w.p(ue6Var, gj2Var.c, this.b, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n);
        if (z) {
            return;
        }
        if (z() || this.V == 0) {
            E();
        }
        if (this.V > 0) {
            this.c.g(this);
        }
    }

    public final void w(int i) {
        ArrayList arrayList;
        q4f.p(!this.s.Z());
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
        yk5 yk5Var = (yk5) arrayList.get(i);
        wjc.Y(i, arrayList.size(), arrayList);
        for (int i2 = 0; i2 < this.M.length; i2++) {
            this.M[i2].o(yk5Var.g(i2));
        }
        if (arrayList.isEmpty()) {
            this.h0 = Math.max(this.g0, yk5Var.h);
        } else {
            ((yk5) oye.b(arrayList)).a0 = true;
        }
        this.k0 = false;
        this.w.B(yk5Var.h, this.R, j);
    }

    public final yk5 x() {
        return (yk5) a10.g(1, this.E);
    }

    public final boolean z() {
        return this.h0 != -9223372036854775807L;
    }

    @Override // ga4
    public final void m0(s5a s5aVar) {
    }
}
