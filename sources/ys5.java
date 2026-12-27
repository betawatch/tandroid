// default package

import android.net.Uri;
import j$.util.Objects;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ys5 implements c77, qt5 {
    public final boolean H;
    public final ex8 I;
    public final kc5 J = new kc5(this, 2);
    public b77 K;
    public int L;
    public w5e M;
    public xt5[] N;
    public xt5[] O;
    public int P;
    public uv2 Q;
    public long R;
    public final vg3 a;
    public final zg3 b;
    public final xv6 c;
    public final w6e d;
    public final fy3 e;
    public final cy3 f;
    public final yhg h;
    public final jr n;
    public final t63 r;
    public final IdentityHashMap s;
    public final h35 w;
    public final zn2 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public ys5(vg3 vg3Var, zg3 zg3Var, xv6 xv6Var, w6e w6eVar, fy3 fy3Var, cy3 cy3Var, yhg yhgVar, jr jrVar, t63 t63Var, zn2 zn2Var, boolean z, int i, ex8 ex8Var) {
        this.a = vg3Var;
        this.b = zg3Var;
        this.c = xv6Var;
        this.d = w6eVar;
        this.e = fy3Var;
        this.f = cy3Var;
        this.h = yhgVar;
        this.n = jrVar;
        this.r = t63Var;
        this.x = zn2Var;
        this.y = z;
        this.H = i;
        this.I = ex8Var;
        zn2Var.getClass();
        vv4 vv4Var = t06.b;
        tq9 tq9Var = tq9.e;
        this.Q = new uv2(tq9Var, tq9Var);
        this.s = new IdentityHashMap();
        this.w = new h35((byte) 1);
        this.N = new xt5[0];
        this.O = new xt5[0];
        this.R = Long.MIN_VALUE;
    }

    public static cx4 j(cx4 cx4Var, cx4 cx4Var2, boolean z) {
        mt7 mt7Var;
        int i;
        String str;
        String str2;
        t06 t06Var;
        int i2;
        int i3;
        String str3;
        int i4;
        vv4 vv4Var = t06.b;
        tq9 tq9Var = tq9.e;
        int i5 = -1;
        if (cx4Var2 != null) {
            str2 = cx4Var2.l;
            mt7Var = cx4Var2.m;
            i2 = cx4Var2.N;
            i = cx4Var2.e;
            i3 = cx4Var2.f;
            str = cx4Var2.d;
            str3 = cx4Var2.b;
            t06Var = cx4Var2.c;
        } else {
            String y = ghe.y(1, cx4Var.l);
            mt7Var = cx4Var.m;
            if (z) {
                i2 = cx4Var.N;
                i = cx4Var.e;
                i3 = cx4Var.f;
                str = cx4Var.d;
                str3 = cx4Var.b;
                str2 = y;
                t06Var = cx4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = y;
                t06Var = tq9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = vt7.d(str2);
        if (z) {
            int i6 = cx4Var.i;
            i5 = cx4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        bx4 bx4Var = new bx4();
        bx4Var.a = cx4Var.a;
        bx4Var.b = str3;
        bx4Var.c = t06.q(t06Var);
        bx4Var.r = vt7.n(cx4Var.s);
        bx4Var.s = vt7.n(d);
        bx4Var.k = str2;
        bx4Var.l = mt7Var;
        bx4Var.i = i4;
        bx4Var.j = i5;
        bx4Var.M = i2;
        bx4Var.e = i;
        bx4Var.f = i3;
        bx4Var.d = str;
        return new cx4(bx4Var);
    }

    @Override // qt5
    public final void a() {
        for (xt5 xt5Var : this.N) {
            ta7 ta7Var = xt5Var.s;
            vs5 vs5Var = xt5Var.d;
            ArrayList arrayList = xt5Var.H;
            if (!arrayList.isEmpty()) {
                xs5 xs5Var = (xs5) hyg.c(arrayList);
                int c = vs5Var.c(xs5Var);
                int i = xs5Var.I;
                if (c == 1) {
                    if (!xs5Var.g()) {
                        i4h.q(i != -1);
                        ht5 b = vs5Var.g.b(xs5Var.y, false);
                        b.getClass();
                        t06 t06Var = b.r;
                        int i2 = (int) (xs5Var.s - b.k);
                        xs5Var.e0 = i2 < 0 ? 0L : ((ct5) (i2 < t06Var.size() ? ((et5) t06Var.get(i2)).y : b.s).get(i)).c;
                    }
                } else if (c == 0) {
                    xt5Var.L.post(new xe5(xt5Var, xs5Var, (byte) 14));
                } else if (c == 2 && !xt5Var.n0 && ta7Var.b0()) {
                    ta7Var.r();
                }
            }
        }
        this.K.b0(this);
    }

    @Override // qt5
    public final boolean b(Uri uri, re reVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        in6 in6Var;
        int u;
        xt5[] xt5VarArr = this.N;
        int length = xt5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            xt5 xt5Var = xt5VarArr[i2];
            vs5 vs5Var = xt5Var.d;
            st5[] st5VarArr = vs5Var.e;
            HashMap hashMap = vs5Var.g.d;
            int length2 = st5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                st5 st5Var = st5VarArr[i3];
                yg3 yg3Var = (yg3) hashMap.get(uri);
                if (st5Var.equals(yg3Var != null ? yg3Var.a : null)) {
                    if (z) {
                        in6Var = null;
                    } else {
                        hn6 a = vs5Var.a(uri);
                        xt5Var.r.getClass();
                        in6Var = yhg.d(a, reVar);
                    }
                    vs5Var.p = uri;
                    if (in6Var != null) {
                        byte b = in6Var.a;
                        ws5 ws5Var = vs5Var.h;
                        if (ws5Var == null || !ws5Var.k) {
                            ws5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = in6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (ws5Var != null) {
                                vs5Var.s.f();
                                z3 = ws5Var.a(j);
                            } else {
                                yg3 yg3Var2 = (yg3) hashMap.get(uri);
                                if (yg3Var2 != null) {
                                    z3 = yg3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                dld.b(ayb.i(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= st5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                st5 st5Var2 = st5VarArr[i4];
                                z2 = z5;
                                yg3 yg3Var3 = (yg3) hashMap.get(uri);
                                if (st5Var2.equals(yg3Var3 != null ? yg3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = vs5Var.s.u(i4)) != -1 && vs5Var.s.p(u, j)) {
                                yg3 yg3Var4 = (yg3) hashMap.get(uri);
                                if (yg3Var4 != null ? yg3Var4.a(j, uri, null) : z2) {
                                    z3 = true;
                                }
                            }
                        }
                    }
                } else {
                    i3++;
                }
            }
            i = i2;
            z2 = false;
            z3 = z2;
            z4 |= z3;
            i2 = i + 1;
        }
        this.K.b0(this);
        return z4;
    }

    @Override // c77
    public final long c(long j) {
        this.R = j;
        for (xt5 xt5Var : this.N) {
            xt5Var.H(j);
        }
        return j;
    }

    public final xt5 d(String str, int i, st5[] st5VarArr, cx4[] cx4VarArr, cx4 cx4Var, List list, Map map, long j) {
        xt5 xt5Var = new xt5(str, i, this.J, new vs5(this.a, this.b, st5VarArr, cx4VarArr, this.c, this.d, this.w, list, this.I), map, this.r, j, cx4Var, this.e, this.f, this.h, this.n, this.H ? 1 : 0, null);
        xt5Var.H(this.R);
        return xt5Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x0272, code lost:
    
        if (r3.m() != r12.i.a(r6.d)) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x011a, code lost:
    
        if (r45 == r3.j0) goto L59;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x032b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x012b  */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r30v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [int] */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // c77
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long e(ge4[] ge4VarArr, boolean[] zArr, uaa[] uaaVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        uaa[] uaaVarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        vs5 vs5Var;
        int i;
        int i2;
        uaa[] uaaVarArr3;
        int i3;
        int[] iArr2;
        xt5[] xt5VarArr;
        xt5 xt5Var;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        ?? r10;
        int i7;
        ge4[] ge4VarArr2;
        int[] iArr3 = new int[ge4VarArr.length];
        int[] iArr4 = new int[ge4VarArr.length];
        int i8 = 0;
        while (true) {
            int length = ge4VarArr.length;
            identityHashMap = this.s;
            if (i8 >= length) {
                break;
            }
            uaa uaaVar = uaaVarArr[i8];
            iArr3[i8] = uaaVar == null ? -1 : ((Integer) identityHashMap.get(uaaVar)).intValue();
            iArr4[i8] = -1;
            ge4 ge4Var = ge4VarArr[i8];
            if (ge4Var != null) {
                v5e c = ge4Var.c();
                int i9 = 0;
                while (true) {
                    xt5[] xt5VarArr2 = this.N;
                    if (i9 < xt5VarArr2.length) {
                        xt5 xt5Var2 = xt5VarArr2[i9];
                        xt5Var2.b();
                        if (xt5Var2.c0.b(c) != -1) {
                            iArr4[i8] = i9;
                            break;
                        }
                        i9++;
                    }
                }
            }
            i8++;
        }
        identityHashMap.clear();
        int length2 = ge4VarArr.length;
        uaa[] uaaVarArr4 = new uaa[length2];
        int length3 = ge4VarArr.length;
        uaa[] uaaVarArr5 = new uaa[length3];
        int length4 = ge4VarArr.length;
        ge4[] ge4VarArr3 = new ge4[length4];
        boolean z5 = false;
        xt5[] xt5VarArr3 = new xt5[this.N.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.N.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                uaaVarArr2 = uaaVarArr4;
                if (r7 >= ge4VarArr.length) {
                    break;
                }
                uaaVarArr5[r7] = iArr3[r7] == i11 ? uaaVarArr[r7] : null;
                ge4VarArr3[r7] = iArr4[r7] == i11 ? ge4VarArr[r7] : null;
                uaaVarArr4 = uaaVarArr2;
                r7++;
            }
            xt5 xt5Var3 = this.N[i11];
            ta7 ta7Var = xt5Var3.s;
            int i14 = i11;
            vs5 vs5Var2 = xt5Var3.d;
            st5[] st5VarArr = vs5Var2.e;
            zg3 zg3Var = vs5Var2.g;
            ArrayList arrayList = xt5Var3.H;
            xt5Var3.b();
            int i15 = xt5Var3.Y;
            ?? r29 = uaaVarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                tt5 tt5Var = (tt5) r29[r72];
                if (tt5Var == null || (ge4VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    ge4VarArr2 = ge4VarArr3;
                } else {
                    i7 = r72;
                    xt5Var3.Y--;
                    ge4VarArr2 = ge4VarArr3;
                    if (tt5Var.c != -1) {
                        xt5 xt5Var4 = tt5Var.b;
                        int i16 = tt5Var.a;
                        xt5Var4.b();
                        xt5Var4.e0.getClass();
                        int i17 = xt5Var4.e0[i16];
                        if (i17 >= 0) {
                            i4h.q(xt5Var4.h0[i17]);
                            xt5Var4.h0[i17] = z5;
                        }
                        tt5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                ge4VarArr3 = ge4VarArr2;
                r72 = i7 + 1;
            }
            ge4[] ge4VarArr4 = ge4VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!xt5Var3.m0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                ge4 ge4Var2 = vs5Var2.s;
                boolean z8 = z;
                ge4 ge4Var3 = ge4Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    ge4 ge4Var4 = ge4VarArr4[i18];
                    int i19 = length4;
                    if (ge4Var4 != null) {
                        boolean z9 = z8;
                        int b = xt5Var3.c0.b(ge4Var4.c());
                        if (b == xt5Var3.f0) {
                            Uri b2 = st5VarArr[vs5Var2.s.m()].b();
                            yg3 yg3Var = (yg3) zg3Var.d.get(b2);
                            if (yg3Var != null) {
                                HashMap hashMap = yg3Var.b;
                                i4h.q(hashMap.containsKey(b2));
                                xg3 xg3Var = (xg3) hashMap.get(b2);
                                xg3Var.getClass();
                                xg3Var.x = z5;
                            }
                            vs5Var2.s = ge4Var4;
                            ge4Var3 = ge4Var4;
                        }
                        if (r29[i18] == 0) {
                            xt5Var3.Y++;
                            tt5 tt5Var2 = new tt5(xt5Var3, b);
                            r29[i18] = tt5Var2;
                            zArr2[i18] = z7;
                            if (xt5Var3.e0 != null) {
                                tt5Var2.c();
                                int i20 = xt5Var3.e0[b];
                                if (!z9 && i20 >= 0) {
                                    wt5 wt5Var = xt5Var3.P[i20];
                                    z8 = (wt5Var.v() == 0 || wt5Var.J(j, z7)) ? false : true;
                                }
                            }
                        }
                        z8 = z9;
                    }
                    length4 = i19;
                    z5 = false;
                    z7 = true;
                    r9 = i18 + 1;
                }
                int i21 = length4;
                boolean z10 = z8;
                if (xt5Var3.Y != 0) {
                    Uri b3 = st5VarArr[vs5Var2.s.m()].b();
                    yg3 yg3Var2 = (yg3) zg3Var.d.get(b3);
                    if (yg3Var2 != null) {
                        HashMap hashMap2 = yg3Var2.b;
                        i4h.q(hashMap2.containsKey(b3));
                        xg3 xg3Var2 = (xg3) hashMap2.get(b3);
                        xg3Var2.getClass();
                        xg3Var2.x = false;
                    }
                    vs5Var2.o = null;
                    xt5Var3.a0 = null;
                    xt5Var3.l0 = true;
                    arrayList.clear();
                    if (ta7Var.b0()) {
                        if (xt5Var3.W) {
                            for (wt5 wt5Var2 : xt5Var3.P) {
                                wt5Var2.l();
                            }
                        }
                        ta7Var.r();
                    } else {
                        xt5Var3.E();
                    }
                    vs5Var = vs5Var2;
                    i4 = i10;
                    i2 = i13;
                    uaaVarArr3 = uaaVarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    xt5VarArr = xt5VarArr3;
                    xt5Var = xt5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(ge4Var3, ge4Var2)) {
                        vs5Var = vs5Var2;
                        i = i10;
                        i2 = i13;
                        uaaVarArr3 = uaaVarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        xt5VarArr = xt5VarArr3;
                        xt5Var = xt5Var3;
                    } else {
                        if (xt5Var3.m0) {
                            vs5Var = vs5Var2;
                            i = i10;
                            i2 = i13;
                            uaaVarArr3 = uaaVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            xt5VarArr = xt5VarArr3;
                            xt5Var = xt5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            xs5 y = xt5Var3.y();
                            long j3 = j2;
                            zz6[] b4 = vs5Var2.b(y, j);
                            vs5Var = vs5Var2;
                            List list = xt5Var3.I;
                            i = i10;
                            i2 = i13;
                            uaaVarArr3 = uaaVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            xt5VarArr = xt5VarArr3;
                            xt5Var = xt5Var3;
                            ge4 ge4Var5 = ge4Var3;
                            ge4Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        xt5Var.l0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            xt5Var.F(j, z3);
                            i4 = i;
                            int i22 = 0;
                            while (i22 < i4) {
                                if (r29[i22] != 0) {
                                    zArr2[i22] = z11;
                                }
                                i22++;
                                z11 = true;
                            }
                        }
                    }
                    z3 = z6;
                    z2 = z10;
                    if (z2) {
                    }
                }
                ArrayList arrayList2 = xt5Var.M;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((tt5) r8);
                    }
                }
                xt5Var.m0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < ge4VarArr.length) {
                    ?? r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = uaaVarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = uaaVarArr3;
                        if (iArr[i6] == i23) {
                            i4h.q(r82 == 0);
                        }
                    }
                    i6++;
                    uaaVarArr3 = r10;
                    i3 = i23;
                }
                uaa[] uaaVarArr6 = uaaVarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    xt5VarArr[i25] = xt5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        vs5Var.m = true;
                        if (!z2) {
                            xt5[] xt5VarArr4 = this.O;
                            if (xt5VarArr4.length != 0 && xt5Var == xt5VarArr4[0]) {
                            }
                        }
                        this.w.a.clear();
                        z6 = true;
                    } else {
                        vs5Var.m = i24 < this.P;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                xt5VarArr3 = xt5VarArr;
                uaaVarArr5 = r29;
                ge4VarArr3 = ge4VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                uaaVarArr4 = uaaVarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            ge4 ge4Var22 = vs5Var2.s;
            boolean z82 = z;
            ge4 ge4Var32 = ge4Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (xt5Var3.Y != 0) {
            }
            ArrayList arrayList22 = xt5Var.M;
            arrayList22.clear();
            while (i5 < i4) {
            }
            xt5Var.m0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < ge4VarArr.length) {
            }
            uaa[] uaaVarArr62 = uaaVarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            xt5VarArr3 = xt5VarArr;
            uaaVarArr5 = r29;
            ge4VarArr3 = ge4VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            uaaVarArr4 = uaaVarArr62;
            length4 = i212;
        }
        boolean z12 = z5;
        System.arraycopy(uaaVarArr4, z12 ? 1 : 0, uaaVarArr, z12 ? 1 : 0, length2);
        xt5[] xt5VarArr5 = (xt5[]) ghe.Z(i12, xt5VarArr3);
        this.O = xt5VarArr5;
        tq9 r = t06.r(xt5VarArr5);
        AbstractList b5 = j0h.b(r, new j61((byte) 8));
        this.x.getClass();
        this.Q = new uv2(r, b5);
        return j;
    }

    @Override // rqa
    public final boolean f() {
        return this.Q.f();
    }

    @Override // rqa
    public final long h() {
        return this.Q.h();
    }

    @Override // c77
    public final long i(long j, bha bhaVar) {
        xt5[] xt5VarArr = this.O;
        int length = xt5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            xt5 xt5Var = xt5VarArr[i];
            if (xt5Var.U == 2) {
                vs5 vs5Var = xt5Var.d;
                zg3 zg3Var = vs5Var.g;
                int d = vs5Var.s.d();
                st5[] st5VarArr = vs5Var.e;
                ht5 b = (d >= st5VarArr.length || d == -1) ? null : zg3Var.b(st5VarArr[vs5Var.s.m()].b(), true);
                if (b != null) {
                    t06 t06Var = b.r;
                    if (!t06Var.isEmpty()) {
                        long j2 = b.h - zg3Var.P;
                        long j3 = j - j2;
                        int d2 = ghe.d(t06Var, Long.valueOf(j3), true);
                        long j4 = ((et5) t06Var.get(d2)).e;
                        return bhaVar.a(j3, j4, (!b.c || d2 == t06Var.size() - 1) ? j4 : ((et5) t06Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // c77
    public final void k() {
        for (xt5 xt5Var : this.N) {
            xt5Var.C();
            if (xt5Var.n0 && !xt5Var.X) {
                throw we8.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // c77
    public final long l(long j) {
        xt5[] xt5VarArr = this.O;
        if (xt5VarArr.length > 0) {
            boolean F = xt5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                xt5[] xt5VarArr2 = this.O;
                if (i >= xt5VarArr2.length) {
                    break;
                }
                xt5VarArr2[i].F(j, F);
                i++;
            }
            if (F) {
                this.w.a.clear();
            }
        }
        return j;
    }

    @Override // c77
    public final void m(long j) {
        for (xt5 xt5Var : this.O) {
            if (xt5Var.W && !xt5Var.A()) {
                int length = xt5Var.P.length;
                for (int i = 0; i < length; i++) {
                    xt5Var.P[i].k(j, xt5Var.h0[i]);
                }
            }
        }
    }

    @Override // c77
    public final long o() {
        return -9223372036854775807L;
    }

    @Override // c77
    public final void q(b77 b77Var, long j) {
        String str;
        vg3 vg3Var;
        boolean z;
        Map map;
        xt5[] xt5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        t06 t06Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.K = b77Var;
        zg3 zg3Var = this.b;
        zg3Var.e.add(this);
        lt5 lt5Var = zg3Var.w;
        lt5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        t06 c = zg3Var.c(0);
        c.getClass();
        t06 c2 = zg3Var.c(2);
        c2.getClass();
        t06 c3 = zg3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.L = 0;
        ArrayList arrayList3 = new ArrayList();
        vg3 vg3Var2 = this.a;
        boolean z4 = this.y;
        if (isEmpty) {
            str = "ID3";
            vg3Var = vg3Var2;
            z = z4;
            map = map3;
        } else {
            cx4 cx4Var = lt5Var.j;
            List list2 = lt5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                cx4 cx4Var2 = ((st5) c.get(i6)).a.a;
                int i7 = cx4Var2.B;
                String str2 = cx4Var2.l;
                if (i7 > 0 || ghe.y(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (ghe.y(1, str2) != null) {
                    iArr[i6] = 1;
                    i5++;
                } else {
                    iArr[i6] = -1;
                }
            }
            int i8 = i5;
            if (i4 > 0) {
                z3 = false;
                i3 = i4;
                z2 = true;
            } else if (i8 < size) {
                int i9 = size - i8;
                z2 = false;
                i3 = i9;
                z3 = true;
            } else {
                z2 = false;
                z3 = false;
                i3 = size;
            }
            st5[] st5VarArr = new st5[i3];
            cx4[] cx4VarArr = new cx4[i3];
            int i10 = 0;
            boolean z5 = z2;
            int i11 = 0;
            while (i11 < c.size()) {
                if (z5) {
                    list = list2;
                    if (iArr[i11] != 2) {
                        i11++;
                        list2 = list;
                    }
                } else {
                    list = list2;
                }
                if (!z3 || iArr[i11] != 1) {
                    st5 st5Var = (st5) c.get(i11);
                    st5VarArr[i10] = st5Var;
                    cx4VarArr[i10] = st5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = cx4VarArr[0].l;
            int x = ghe.x(2, str3);
            int x2 = ghe.x(1, str3);
            boolean z6 = (x2 == 1 || (x2 == 0 && c2.isEmpty())) && x <= 1 && x2 + x > 0;
            z = z4;
            xt5 d = d("main", (z5 || x2 <= 0) ? 0 : 1, st5VarArr, cx4VarArr, cx4Var, list3, map3, j);
            arrayList3.add(d);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (x > 0) {
                    cx4[] cx4VarArr2 = new cx4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        cx4 cx4Var3 = cx4VarArr[i12];
                        cx4[] cx4VarArr3 = cx4VarArr;
                        String y = ghe.y(2, cx4Var3.l);
                        String d2 = vt7.d(y);
                        bx4 bx4Var = new bx4();
                        bx4Var.a = cx4Var3.a;
                        bx4Var.b = cx4Var3.b;
                        bx4Var.c = t06.q(cx4Var3.c);
                        bx4Var.r = vt7.n(cx4Var3.s);
                        bx4Var.s = vt7.n(d2);
                        bx4Var.k = y;
                        bx4Var.l = cx4Var3.m;
                        bx4Var.i = cx4Var3.i;
                        bx4Var.j = cx4Var3.j;
                        bx4Var.z = cx4Var3.A;
                        bx4Var.A = cx4Var3.B;
                        bx4Var.a(cx4Var3.F);
                        bx4Var.e = cx4Var3.e;
                        bx4Var.f = cx4Var3.f;
                        bx4Var.K = cx4Var3.L;
                        cx4VarArr2[i12] = new cx4(bx4Var);
                        i12++;
                        cx4VarArr = cx4VarArr3;
                        map3 = map3;
                    }
                    cx4[] cx4VarArr4 = cx4VarArr;
                    map = map3;
                    arrayList4.add(new v5e("main", cx4VarArr2));
                    if (x2 > 0 && (cx4Var != null || c2.isEmpty())) {
                        bx4 a = j(cx4VarArr4[0], cx4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new v5e("main:audio", new cx4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String i14 = ayb.i(i13, "main:cc:");
                            bx4 a2 = vg3Var2.e((cx4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new v5e(i14, new cx4(a2)));
                        }
                    }
                    vg3Var = vg3Var2;
                } else {
                    map = map3;
                    vg3Var = vg3Var2;
                    cx4[] cx4VarArr5 = new cx4[i3];
                    for (int i15 = 0; i15 < i3; i15++) {
                        cx4VarArr5[i15] = j(cx4VarArr[i15], cx4Var, true);
                    }
                    arrayList4.add(new v5e("main", cx4VarArr5));
                }
                bx4 bx4Var2 = new bx4();
                str = "ID3";
                bx4Var2.a = str;
                bx4Var2.s = vt7.n("application/id3");
                bx4Var2.m = "main";
                v5e v5eVar = new v5e("main:id3", new cx4(bx4Var2));
                arrayList4.add(v5eVar);
                d.D((v5e[]) arrayList4.toArray(new v5e[0]), arrayList4.indexOf(v5eVar));
            } else {
                map = map3;
                str = "ID3";
                vg3Var = vg3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i16 = 0;
        while (i16 < c2.size()) {
            String str4 = ((st5) c2.get(i16)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((st5) c2.get(i17)).a.c)) {
                        st5 st5Var2 = (st5) c2.get(i17);
                        cx4 cx4Var4 = st5Var2.a.a;
                        arrayList5.add(st5Var2);
                        arrayList6.add(cx4Var4);
                        z7 &= ghe.x(1, cx4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = ghe.a;
                arrayList = arrayList5;
                i2 = i16;
                t06Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                xt5 d3 = d(concat, 1, (st5[]) arrayList5.toArray(new st5[0]), (cx4[]) arrayList6.toArray(new cx4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(d3);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    bx4 bx4Var3 = new bx4();
                    bx4Var3.a = str;
                    bx4Var3.s = vt7.n("application/id3");
                    bx4Var3.m = concat;
                    d3.D(new v5e[]{new v5e(concat, (cx4[]) arrayList2.toArray(new cx4[0])), new v5e(concat2, new cx4(bx4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i16;
                t06Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = t06Var;
            hashSet2 = hashSet;
            map = map2;
        }
        Map map4 = map;
        this.P = arrayList3.size();
        ArrayList arrayList7 = new ArrayList(c3.size());
        ArrayList arrayList8 = new ArrayList(c3.size());
        HashSet hashSet3 = new HashSet();
        int i18 = 0;
        while (i18 < c3.size()) {
            String str6 = ((st5) c3.get(i18)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((st5) c3.get(i19)).a.c)) {
                        st5 st5Var3 = (st5) c3.get(i19);
                        arrayList7.add(st5Var3);
                        arrayList8.add(st5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                cx4[] cx4VarArr6 = (cx4[]) arrayList8.toArray(new cx4[0]);
                String str7 = ghe.a;
                st5[] st5VarArr2 = (st5[]) arrayList7.toArray(new st5[0]);
                vv4 vv4Var = t06.b;
                i = i18;
                xt5 d4 = d(concat3, 3, st5VarArr2, cx4VarArr6, null, tq9.e, map4, j);
                arrayList3.add(d4);
                int length = cx4VarArr6.length;
                cx4[] cx4VarArr7 = new cx4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    cx4VarArr7[i20] = vg3Var.e(cx4VarArr6[i20]);
                }
                d4.D(new v5e[]{new v5e(concat3, cx4VarArr7)}, new int[0]);
            } else {
                i = i18;
            }
            i18 = i + 1;
        }
        xt5[] xt5VarArr2 = (xt5[]) arrayList3.toArray(new xt5[0]);
        this.N = xt5VarArr2;
        this.L = xt5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.P;
            xt5VarArr = this.N;
            if (i21 >= i22) {
                break;
            }
            xt5VarArr[i21].d.m = true;
            i21++;
        }
        for (xt5 xt5Var : xt5VarArr) {
            if (!xt5Var.X) {
                xn6 xn6Var = new xn6();
                xn6Var.a = xt5Var.j0;
                xt5Var.s(new yn6(xn6Var));
            }
        }
        this.O = this.N;
    }

    @Override // c77
    public final w5e r() {
        w5e w5eVar = this.M;
        w5eVar.getClass();
        return w5eVar;
    }

    @Override // rqa
    public final boolean s(yn6 yn6Var) {
        if (this.M != null) {
            return this.Q.s(yn6Var);
        }
        for (xt5 xt5Var : this.N) {
            if (!xt5Var.X) {
                xn6 xn6Var = new xn6();
                xn6Var.a = xt5Var.j0;
                xt5Var.s(new yn6(xn6Var));
            }
        }
        return false;
    }

    @Override // rqa
    public final long t() {
        return this.Q.t();
    }

    @Override // rqa
    public final void v(long j) {
        this.Q.v(j);
    }

    @Override // c77
    public final void g() {
    }
}
