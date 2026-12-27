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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ws5 implements o67, ot5 {
    public final boolean H;
    public final ew8 I;
    public final jc5 J = new jc5(this, 2);
    public n67 K;
    public int L;
    public j4e M;
    public vt5[] N;
    public vt5[] O;
    public int P;
    public tv2 Q;
    public long R;
    public final ug3 a;
    public final yg3 b;
    public final vv6 c;
    public final k5e d;
    public final ey3 e;
    public final by3 f;
    public final jgg h;
    public final jr n;
    public final s63 r;
    public final IdentityHashMap s;
    public final g35 w;
    public final yn2 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public ws5(ug3 ug3Var, yg3 yg3Var, vv6 vv6Var, k5e k5eVar, ey3 ey3Var, by3 by3Var, jgg jggVar, jr jrVar, s63 s63Var, yn2 yn2Var, boolean z, int i, ew8 ew8Var) {
        this.a = ug3Var;
        this.b = yg3Var;
        this.c = vv6Var;
        this.d = k5eVar;
        this.e = ey3Var;
        this.f = by3Var;
        this.h = jggVar;
        this.n = jrVar;
        this.r = s63Var;
        this.x = yn2Var;
        this.y = z;
        this.H = i;
        this.I = ew8Var;
        yn2Var.getClass();
        uv4 uv4Var = r06.b;
        up9 up9Var = up9.e;
        this.Q = new tv2(up9Var, up9Var);
        this.s = new IdentityHashMap();
        this.w = new g35((byte) 1);
        this.N = new vt5[0];
        this.O = new vt5[0];
        this.R = Long.MIN_VALUE;
    }

    public static bx4 j(bx4 bx4Var, bx4 bx4Var2, boolean z) {
        ys7 ys7Var;
        int i;
        String str;
        String str2;
        r06 r06Var;
        int i2;
        int i3;
        String str3;
        int i4;
        uv4 uv4Var = r06.b;
        up9 up9Var = up9.e;
        int i5 = -1;
        if (bx4Var2 != null) {
            str2 = bx4Var2.l;
            ys7Var = bx4Var2.m;
            i2 = bx4Var2.N;
            i = bx4Var2.e;
            i3 = bx4Var2.f;
            str = bx4Var2.d;
            str3 = bx4Var2.b;
            r06Var = bx4Var2.c;
        } else {
            String y = ufe.y(1, bx4Var.l);
            ys7Var = bx4Var.m;
            if (z) {
                i2 = bx4Var.N;
                i = bx4Var.e;
                i3 = bx4Var.f;
                str = bx4Var.d;
                str3 = bx4Var.b;
                str2 = y;
                r06Var = bx4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = y;
                r06Var = up9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = ht7.d(str2);
        if (z) {
            int i6 = bx4Var.i;
            i5 = bx4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        ax4 ax4Var = new ax4();
        ax4Var.a = bx4Var.a;
        ax4Var.b = str3;
        ax4Var.c = r06.q(r06Var);
        ax4Var.r = ht7.n(bx4Var.s);
        ax4Var.s = ht7.n(d);
        ax4Var.k = str2;
        ax4Var.l = ys7Var;
        ax4Var.i = i4;
        ax4Var.j = i5;
        ax4Var.M = i2;
        ax4Var.e = i;
        ax4Var.f = i3;
        ax4Var.d = str;
        return new bx4(ax4Var);
    }

    @Override // ot5
    public final void a() {
        for (vt5 vt5Var : this.N) {
            fa7 fa7Var = vt5Var.s;
            ts5 ts5Var = vt5Var.d;
            ArrayList arrayList = vt5Var.H;
            if (!arrayList.isEmpty()) {
                vs5 vs5Var = (vs5) hxg.c(arrayList);
                int c = ts5Var.c(vs5Var);
                int i = vs5Var.I;
                if (c == 1) {
                    if (!vs5Var.g()) {
                        v2h.q(i != -1);
                        ft5 b = ts5Var.g.b(vs5Var.y, false);
                        b.getClass();
                        r06 r06Var = b.r;
                        int i2 = (int) (vs5Var.s - b.k);
                        vs5Var.e0 = i2 < 0 ? 0L : ((at5) (i2 < r06Var.size() ? ((ct5) r06Var.get(i2)).y : b.s).get(i)).c;
                    }
                } else if (c == 0) {
                    vt5Var.L.post(new xe5(vt5Var, vs5Var, (byte) 14));
                } else if (c == 2 && !vt5Var.n0 && fa7Var.b0()) {
                    fa7Var.r();
                }
            }
        }
        this.K.c0(this);
    }

    @Override // ot5
    public final boolean b(Uri uri, re reVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        gn6 gn6Var;
        int u;
        vt5[] vt5VarArr = this.N;
        int length = vt5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            vt5 vt5Var = vt5VarArr[i2];
            ts5 ts5Var = vt5Var.d;
            qt5[] qt5VarArr = ts5Var.e;
            HashMap hashMap = ts5Var.g.d;
            int length2 = qt5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                qt5 qt5Var = qt5VarArr[i3];
                xg3 xg3Var = (xg3) hashMap.get(uri);
                if (qt5Var.equals(xg3Var != null ? xg3Var.a : null)) {
                    if (z) {
                        gn6Var = null;
                    } else {
                        fn6 a = ts5Var.a(uri);
                        vt5Var.r.getClass();
                        gn6Var = jgg.d(a, reVar);
                    }
                    ts5Var.p = uri;
                    if (gn6Var != null) {
                        byte b = gn6Var.a;
                        us5 us5Var = ts5Var.h;
                        if (us5Var == null || !us5Var.k) {
                            us5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = gn6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (us5Var != null) {
                                ts5Var.s.f();
                                z3 = us5Var.a(j);
                            } else {
                                xg3 xg3Var2 = (xg3) hashMap.get(uri);
                                if (xg3Var2 != null) {
                                    z3 = xg3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                ujd.b(uwb.i(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= qt5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                qt5 qt5Var2 = qt5VarArr[i4];
                                z2 = z5;
                                xg3 xg3Var3 = (xg3) hashMap.get(uri);
                                if (qt5Var2.equals(xg3Var3 != null ? xg3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = ts5Var.s.u(i4)) != -1 && ts5Var.s.p(u, j)) {
                                xg3 xg3Var4 = (xg3) hashMap.get(uri);
                                if (xg3Var4 != null ? xg3Var4.a(j, uri, null) : z2) {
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
        this.K.c0(this);
        return z4;
    }

    @Override // o67
    public final long c(long j) {
        this.R = j;
        for (vt5 vt5Var : this.N) {
            vt5Var.H(j);
        }
        return j;
    }

    public final vt5 d(String str, int i, qt5[] qt5VarArr, bx4[] bx4VarArr, bx4 bx4Var, List list, Map map, long j) {
        vt5 vt5Var = new vt5(str, i, this.J, new ts5(this.a, this.b, qt5VarArr, bx4VarArr, this.c, this.d, this.w, list, this.I), map, this.r, j, bx4Var, this.e, this.f, this.h, this.n, this.H ? 1 : 0, null);
        vt5Var.H(this.R);
        return vt5Var;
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
    @Override // o67
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long e(fe4[] fe4VarArr, boolean[] zArr, v9a[] v9aVarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        v9a[] v9aVarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        ts5 ts5Var;
        int i;
        int i2;
        v9a[] v9aVarArr3;
        int i3;
        int[] iArr2;
        vt5[] vt5VarArr;
        vt5 vt5Var;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        ?? r10;
        int i7;
        fe4[] fe4VarArr2;
        int[] iArr3 = new int[fe4VarArr.length];
        int[] iArr4 = new int[fe4VarArr.length];
        int i8 = 0;
        while (true) {
            int length = fe4VarArr.length;
            identityHashMap = this.s;
            if (i8 >= length) {
                break;
            }
            v9a v9aVar = v9aVarArr[i8];
            iArr3[i8] = v9aVar == null ? -1 : ((Integer) identityHashMap.get(v9aVar)).intValue();
            iArr4[i8] = -1;
            fe4 fe4Var = fe4VarArr[i8];
            if (fe4Var != null) {
                i4e c = fe4Var.c();
                int i9 = 0;
                while (true) {
                    vt5[] vt5VarArr2 = this.N;
                    if (i9 < vt5VarArr2.length) {
                        vt5 vt5Var2 = vt5VarArr2[i9];
                        vt5Var2.b();
                        if (vt5Var2.c0.b(c) != -1) {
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
        int length2 = fe4VarArr.length;
        v9a[] v9aVarArr4 = new v9a[length2];
        int length3 = fe4VarArr.length;
        v9a[] v9aVarArr5 = new v9a[length3];
        int length4 = fe4VarArr.length;
        fe4[] fe4VarArr3 = new fe4[length4];
        boolean z5 = false;
        vt5[] vt5VarArr3 = new vt5[this.N.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.N.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                v9aVarArr2 = v9aVarArr4;
                if (r7 >= fe4VarArr.length) {
                    break;
                }
                v9aVarArr5[r7] = iArr3[r7] == i11 ? v9aVarArr[r7] : null;
                fe4VarArr3[r7] = iArr4[r7] == i11 ? fe4VarArr[r7] : null;
                v9aVarArr4 = v9aVarArr2;
                r7++;
            }
            vt5 vt5Var3 = this.N[i11];
            fa7 fa7Var = vt5Var3.s;
            int i14 = i11;
            ts5 ts5Var2 = vt5Var3.d;
            qt5[] qt5VarArr = ts5Var2.e;
            yg3 yg3Var = ts5Var2.g;
            ArrayList arrayList = vt5Var3.H;
            vt5Var3.b();
            int i15 = vt5Var3.Y;
            ?? r29 = v9aVarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                rt5 rt5Var = (rt5) r29[r72];
                if (rt5Var == null || (fe4VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    fe4VarArr2 = fe4VarArr3;
                } else {
                    i7 = r72;
                    vt5Var3.Y--;
                    fe4VarArr2 = fe4VarArr3;
                    if (rt5Var.c != -1) {
                        vt5 vt5Var4 = rt5Var.b;
                        int i16 = rt5Var.a;
                        vt5Var4.b();
                        vt5Var4.e0.getClass();
                        int i17 = vt5Var4.e0[i16];
                        if (i17 >= 0) {
                            v2h.q(vt5Var4.h0[i17]);
                            vt5Var4.h0[i17] = z5;
                        }
                        rt5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                fe4VarArr3 = fe4VarArr2;
                r72 = i7 + 1;
            }
            fe4[] fe4VarArr4 = fe4VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!vt5Var3.m0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                fe4 fe4Var2 = ts5Var2.s;
                boolean z8 = z;
                fe4 fe4Var3 = fe4Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    fe4 fe4Var4 = fe4VarArr4[i18];
                    int i19 = length4;
                    if (fe4Var4 != null) {
                        boolean z9 = z8;
                        int b = vt5Var3.c0.b(fe4Var4.c());
                        if (b == vt5Var3.f0) {
                            Uri b2 = qt5VarArr[ts5Var2.s.m()].b();
                            xg3 xg3Var = (xg3) yg3Var.d.get(b2);
                            if (xg3Var != null) {
                                HashMap hashMap = xg3Var.b;
                                v2h.q(hashMap.containsKey(b2));
                                wg3 wg3Var = (wg3) hashMap.get(b2);
                                wg3Var.getClass();
                                wg3Var.x = z5;
                            }
                            ts5Var2.s = fe4Var4;
                            fe4Var3 = fe4Var4;
                        }
                        if (r29[i18] == 0) {
                            vt5Var3.Y++;
                            rt5 rt5Var2 = new rt5(vt5Var3, b);
                            r29[i18] = rt5Var2;
                            zArr2[i18] = z7;
                            if (vt5Var3.e0 != null) {
                                rt5Var2.c();
                                int i20 = vt5Var3.e0[b];
                                if (!z9 && i20 >= 0) {
                                    ut5 ut5Var = vt5Var3.P[i20];
                                    z8 = (ut5Var.v() == 0 || ut5Var.J(j, z7)) ? false : true;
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
                if (vt5Var3.Y != 0) {
                    Uri b3 = qt5VarArr[ts5Var2.s.m()].b();
                    xg3 xg3Var2 = (xg3) yg3Var.d.get(b3);
                    if (xg3Var2 != null) {
                        HashMap hashMap2 = xg3Var2.b;
                        v2h.q(hashMap2.containsKey(b3));
                        wg3 wg3Var2 = (wg3) hashMap2.get(b3);
                        wg3Var2.getClass();
                        wg3Var2.x = false;
                    }
                    ts5Var2.o = null;
                    vt5Var3.a0 = null;
                    vt5Var3.l0 = true;
                    arrayList.clear();
                    if (fa7Var.b0()) {
                        if (vt5Var3.W) {
                            for (ut5 ut5Var2 : vt5Var3.P) {
                                ut5Var2.l();
                            }
                        }
                        fa7Var.r();
                    } else {
                        vt5Var3.E();
                    }
                    ts5Var = ts5Var2;
                    i4 = i10;
                    i2 = i13;
                    v9aVarArr3 = v9aVarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    vt5VarArr = vt5VarArr3;
                    vt5Var = vt5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(fe4Var3, fe4Var2)) {
                        ts5Var = ts5Var2;
                        i = i10;
                        i2 = i13;
                        v9aVarArr3 = v9aVarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        vt5VarArr = vt5VarArr3;
                        vt5Var = vt5Var3;
                    } else {
                        if (vt5Var3.m0) {
                            ts5Var = ts5Var2;
                            i = i10;
                            i2 = i13;
                            v9aVarArr3 = v9aVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            vt5VarArr = vt5VarArr3;
                            vt5Var = vt5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            vs5 y = vt5Var3.y();
                            long j3 = j2;
                            lz6[] b4 = ts5Var2.b(y, j);
                            ts5Var = ts5Var2;
                            List list = vt5Var3.I;
                            i = i10;
                            i2 = i13;
                            v9aVarArr3 = v9aVarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            vt5VarArr = vt5VarArr3;
                            vt5Var = vt5Var3;
                            fe4 fe4Var5 = fe4Var3;
                            fe4Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        vt5Var.l0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            vt5Var.F(j, z3);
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
                ArrayList arrayList2 = vt5Var.M;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((rt5) r8);
                    }
                }
                vt5Var.m0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < fe4VarArr.length) {
                    ?? r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = v9aVarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = v9aVarArr3;
                        if (iArr[i6] == i23) {
                            v2h.q(r82 == 0);
                        }
                    }
                    i6++;
                    v9aVarArr3 = r10;
                    i3 = i23;
                }
                v9a[] v9aVarArr6 = v9aVarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    vt5VarArr[i25] = vt5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        ts5Var.m = true;
                        if (!z2) {
                            vt5[] vt5VarArr4 = this.O;
                            if (vt5VarArr4.length != 0 && vt5Var == vt5VarArr4[0]) {
                            }
                        }
                        this.w.a.clear();
                        z6 = true;
                    } else {
                        ts5Var.m = i24 < this.P;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                vt5VarArr3 = vt5VarArr;
                v9aVarArr5 = r29;
                fe4VarArr3 = fe4VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                v9aVarArr4 = v9aVarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            fe4 fe4Var22 = ts5Var2.s;
            boolean z82 = z;
            fe4 fe4Var32 = fe4Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (vt5Var3.Y != 0) {
            }
            ArrayList arrayList22 = vt5Var.M;
            arrayList22.clear();
            while (i5 < i4) {
            }
            vt5Var.m0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < fe4VarArr.length) {
            }
            v9a[] v9aVarArr62 = v9aVarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            vt5VarArr3 = vt5VarArr;
            v9aVarArr5 = r29;
            fe4VarArr3 = fe4VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            v9aVarArr4 = v9aVarArr62;
            length4 = i212;
        }
        boolean z12 = z5;
        System.arraycopy(v9aVarArr4, z12 ? 1 : 0, v9aVarArr, z12 ? 1 : 0, length2);
        vt5[] vt5VarArr5 = (vt5[]) ufe.Z(i12, vt5VarArr3);
        this.O = vt5VarArr5;
        up9 r = r06.r(vt5VarArr5);
        AbstractList b5 = wyg.b(r, new i61((byte) 8));
        this.x.getClass();
        this.Q = new tv2(r, b5);
        return j;
    }

    @Override // spa
    public final boolean f() {
        return this.Q.f();
    }

    @Override // spa
    public final long h() {
        return this.Q.h();
    }

    @Override // o67
    public final long i(long j, cga cgaVar) {
        vt5[] vt5VarArr = this.O;
        int length = vt5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            vt5 vt5Var = vt5VarArr[i];
            if (vt5Var.U == 2) {
                ts5 ts5Var = vt5Var.d;
                yg3 yg3Var = ts5Var.g;
                int d = ts5Var.s.d();
                qt5[] qt5VarArr = ts5Var.e;
                ft5 b = (d >= qt5VarArr.length || d == -1) ? null : yg3Var.b(qt5VarArr[ts5Var.s.m()].b(), true);
                if (b != null) {
                    r06 r06Var = b.r;
                    if (!r06Var.isEmpty()) {
                        long j2 = b.h - yg3Var.P;
                        long j3 = j - j2;
                        int d2 = ufe.d(r06Var, Long.valueOf(j3), true);
                        long j4 = ((ct5) r06Var.get(d2)).e;
                        return cgaVar.a(j3, j4, (!b.c || d2 == r06Var.size() - 1) ? j4 : ((ct5) r06Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // o67
    public final void k() {
        for (vt5 vt5Var : this.N) {
            vt5Var.C();
            if (vt5Var.n0 && !vt5Var.X) {
                throw wd8.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // o67
    public final long l(long j) {
        vt5[] vt5VarArr = this.O;
        if (vt5VarArr.length > 0) {
            boolean F = vt5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                vt5[] vt5VarArr2 = this.O;
                if (i >= vt5VarArr2.length) {
                    break;
                }
                vt5VarArr2[i].F(j, F);
                i++;
            }
            if (F) {
                this.w.a.clear();
            }
        }
        return j;
    }

    @Override // o67
    public final void m(long j) {
        for (vt5 vt5Var : this.O) {
            if (vt5Var.W && !vt5Var.A()) {
                int length = vt5Var.P.length;
                for (int i = 0; i < length; i++) {
                    vt5Var.P[i].k(j, vt5Var.h0[i]);
                }
            }
        }
    }

    @Override // o67
    public final long o() {
        return -9223372036854775807L;
    }

    @Override // o67
    public final void q(n67 n67Var, long j) {
        String str;
        ug3 ug3Var;
        boolean z;
        Map map;
        vt5[] vt5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        r06 r06Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.K = n67Var;
        yg3 yg3Var = this.b;
        yg3Var.e.add(this);
        jt5 jt5Var = yg3Var.w;
        jt5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        r06 c = yg3Var.c(0);
        c.getClass();
        r06 c2 = yg3Var.c(2);
        c2.getClass();
        r06 c3 = yg3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.L = 0;
        ArrayList arrayList3 = new ArrayList();
        ug3 ug3Var2 = this.a;
        boolean z4 = this.y;
        if (isEmpty) {
            str = "ID3";
            ug3Var = ug3Var2;
            z = z4;
            map = map3;
        } else {
            bx4 bx4Var = jt5Var.j;
            List list2 = jt5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                bx4 bx4Var2 = ((qt5) c.get(i6)).a.a;
                int i7 = bx4Var2.B;
                String str2 = bx4Var2.l;
                if (i7 > 0 || ufe.y(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (ufe.y(1, str2) != null) {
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
            qt5[] qt5VarArr = new qt5[i3];
            bx4[] bx4VarArr = new bx4[i3];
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
                    qt5 qt5Var = (qt5) c.get(i11);
                    qt5VarArr[i10] = qt5Var;
                    bx4VarArr[i10] = qt5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = bx4VarArr[0].l;
            int x = ufe.x(2, str3);
            int x2 = ufe.x(1, str3);
            boolean z6 = (x2 == 1 || (x2 == 0 && c2.isEmpty())) && x <= 1 && x2 + x > 0;
            z = z4;
            vt5 d = d("main", (z5 || x2 <= 0) ? 0 : 1, qt5VarArr, bx4VarArr, bx4Var, list3, map3, j);
            arrayList3.add(d);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (x > 0) {
                    bx4[] bx4VarArr2 = new bx4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        bx4 bx4Var3 = bx4VarArr[i12];
                        bx4[] bx4VarArr3 = bx4VarArr;
                        String y = ufe.y(2, bx4Var3.l);
                        String d2 = ht7.d(y);
                        ax4 ax4Var = new ax4();
                        ax4Var.a = bx4Var3.a;
                        ax4Var.b = bx4Var3.b;
                        ax4Var.c = r06.q(bx4Var3.c);
                        ax4Var.r = ht7.n(bx4Var3.s);
                        ax4Var.s = ht7.n(d2);
                        ax4Var.k = y;
                        ax4Var.l = bx4Var3.m;
                        ax4Var.i = bx4Var3.i;
                        ax4Var.j = bx4Var3.j;
                        ax4Var.z = bx4Var3.A;
                        ax4Var.A = bx4Var3.B;
                        ax4Var.a(bx4Var3.F);
                        ax4Var.e = bx4Var3.e;
                        ax4Var.f = bx4Var3.f;
                        ax4Var.K = bx4Var3.L;
                        bx4VarArr2[i12] = new bx4(ax4Var);
                        i12++;
                        bx4VarArr = bx4VarArr3;
                        map3 = map3;
                    }
                    bx4[] bx4VarArr4 = bx4VarArr;
                    map = map3;
                    arrayList4.add(new i4e("main", bx4VarArr2));
                    if (x2 > 0 && (bx4Var != null || c2.isEmpty())) {
                        ax4 a = j(bx4VarArr4[0], bx4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new i4e("main:audio", new bx4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String i14 = uwb.i(i13, "main:cc:");
                            ax4 a2 = ug3Var2.e((bx4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new i4e(i14, new bx4(a2)));
                        }
                    }
                    ug3Var = ug3Var2;
                } else {
                    map = map3;
                    ug3Var = ug3Var2;
                    bx4[] bx4VarArr5 = new bx4[i3];
                    for (int i15 = 0; i15 < i3; i15++) {
                        bx4VarArr5[i15] = j(bx4VarArr[i15], bx4Var, true);
                    }
                    arrayList4.add(new i4e("main", bx4VarArr5));
                }
                ax4 ax4Var2 = new ax4();
                str = "ID3";
                ax4Var2.a = str;
                ax4Var2.s = ht7.n("application/id3");
                ax4Var2.m = "main";
                i4e i4eVar = new i4e("main:id3", new bx4(ax4Var2));
                arrayList4.add(i4eVar);
                d.D((i4e[]) arrayList4.toArray(new i4e[0]), arrayList4.indexOf(i4eVar));
            } else {
                map = map3;
                str = "ID3";
                ug3Var = ug3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i16 = 0;
        while (i16 < c2.size()) {
            String str4 = ((qt5) c2.get(i16)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i17 = 0; i17 < c2.size(); i17++) {
                    if (str4.equals(((qt5) c2.get(i17)).a.c)) {
                        qt5 qt5Var2 = (qt5) c2.get(i17);
                        bx4 bx4Var4 = qt5Var2.a.a;
                        arrayList5.add(qt5Var2);
                        arrayList6.add(bx4Var4);
                        z7 &= ufe.x(1, bx4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = ufe.a;
                arrayList = arrayList5;
                i2 = i16;
                r06Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                vt5 d3 = d(concat, 1, (qt5[]) arrayList5.toArray(new qt5[0]), (bx4[]) arrayList6.toArray(new bx4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(d3);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    ax4 ax4Var3 = new ax4();
                    ax4Var3.a = str;
                    ax4Var3.s = ht7.n("application/id3");
                    ax4Var3.m = concat;
                    d3.D(new i4e[]{new i4e(concat, (bx4[]) arrayList2.toArray(new bx4[0])), new i4e(concat2, new bx4(ax4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i16;
                r06Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i16 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = r06Var;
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
            String str6 = ((qt5) c3.get(i18)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i19 = 0; i19 < c3.size(); i19++) {
                    if (str6.equals(((qt5) c3.get(i19)).a.c)) {
                        qt5 qt5Var3 = (qt5) c3.get(i19);
                        arrayList7.add(qt5Var3);
                        arrayList8.add(qt5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                bx4[] bx4VarArr6 = (bx4[]) arrayList8.toArray(new bx4[0]);
                String str7 = ufe.a;
                qt5[] qt5VarArr2 = (qt5[]) arrayList7.toArray(new qt5[0]);
                uv4 uv4Var = r06.b;
                i = i18;
                vt5 d4 = d(concat3, 3, qt5VarArr2, bx4VarArr6, null, up9.e, map4, j);
                arrayList3.add(d4);
                int length = bx4VarArr6.length;
                bx4[] bx4VarArr7 = new bx4[length];
                for (int i20 = 0; i20 < length; i20++) {
                    bx4VarArr7[i20] = ug3Var.e(bx4VarArr6[i20]);
                }
                d4.D(new i4e[]{new i4e(concat3, bx4VarArr7)}, new int[0]);
            } else {
                i = i18;
            }
            i18 = i + 1;
        }
        vt5[] vt5VarArr2 = (vt5[]) arrayList3.toArray(new vt5[0]);
        this.N = vt5VarArr2;
        this.L = vt5VarArr2.length;
        int i21 = 0;
        while (true) {
            int i22 = this.P;
            vt5VarArr = this.N;
            if (i21 >= i22) {
                break;
            }
            vt5VarArr[i21].d.m = true;
            i21++;
        }
        for (vt5 vt5Var : vt5VarArr) {
            if (!vt5Var.X) {
                vn6 vn6Var = new vn6();
                vn6Var.a = vt5Var.j0;
                vt5Var.s(new wn6(vn6Var));
            }
        }
        this.O = this.N;
    }

    @Override // o67
    public final j4e r() {
        j4e j4eVar = this.M;
        j4eVar.getClass();
        return j4eVar;
    }

    @Override // spa
    public final boolean s(wn6 wn6Var) {
        if (this.M != null) {
            return this.Q.s(wn6Var);
        }
        for (vt5 vt5Var : this.N) {
            if (!vt5Var.X) {
                vn6 vn6Var = new vn6();
                vn6Var.a = vt5Var.j0;
                vt5Var.s(new wn6(vn6Var));
            }
        }
        return false;
    }

    @Override // spa
    public final long t() {
        return this.Q.t();
    }

    @Override // spa
    public final void v(long j) {
        this.Q.v(j);
    }

    @Override // o67
    public final void g() {
    }
}
