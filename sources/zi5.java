// default package

import android.net.Uri;
import android.util.SparseArray;
import j$.util.Objects;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zi5 implements ew6, rj5 {
    public final boolean E;
    public final sj8 F;
    public final bj4 G = new bj4((Object) this, (byte) 7);
    public dw6 H;
    public int I;
    public s5c J;
    public yj5[] K;
    public yj5[] L;
    public int M;
    public or2 N;
    public final long O;
    public final ub3 a;
    public final yb3 b;
    public final pdd c;
    public final t6c d;
    public final cs3 e;
    public final zr3 f;
    public final obf h;
    public final kp n;
    public final wz6 r;
    public final IdentityHashMap s;
    public final du8 w;
    public final cj7 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public zi5(ub3 ub3Var, yb3 yb3Var, pdd pddVar, t6c t6cVar, cs3 cs3Var, zr3 zr3Var, obf obfVar, kp kpVar, wz6 wz6Var, cj7 cj7Var, boolean z, int i, sj8 sj8Var) {
        this.a = ub3Var;
        this.b = yb3Var;
        this.c = pddVar;
        this.d = t6cVar;
        this.e = cs3Var;
        this.f = zr3Var;
        this.h = obfVar;
        this.n = kpVar;
        this.r = wz6Var;
        this.x = cj7Var;
        this.y = z;
        this.E = i;
        this.F = sj8Var;
        cj7Var.getClass();
        qq5 qq5Var = sq5.b;
        yc9 yc9Var = yc9.e;
        this.N = new or2(yc9Var, yc9Var);
        this.s = new IdentityHashMap();
        this.w = new du8();
        this.K = new yj5[0];
        this.L = new yj5[0];
        this.O = Long.MIN_VALUE;
    }

    public static np4 h(np4 np4Var, np4 np4Var2, boolean z) {
        fi7 fi7Var;
        int i;
        String str;
        String str2;
        sq5 sq5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        qq5 qq5Var = sq5.b;
        yc9 yc9Var = yc9.e;
        int i5 = -1;
        if (np4Var2 != null) {
            str2 = np4Var2.l;
            fi7Var = np4Var2.m;
            i2 = np4Var2.N;
            i = np4Var2.e;
            i3 = np4Var2.f;
            str = np4Var2.d;
            str3 = np4Var2.b;
            sq5Var = np4Var2.c;
        } else {
            String w = egc.w(1, np4Var.l);
            fi7Var = np4Var.m;
            if (z) {
                i2 = np4Var.N;
                i = np4Var.e;
                i3 = np4Var.f;
                str = np4Var.d;
                str3 = np4Var.b;
                str2 = w;
                sq5Var = np4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                sq5Var = yc9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = oi7.d(str2);
        if (z) {
            int i6 = np4Var.i;
            i5 = np4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        mp4 mp4Var = new mp4();
        mp4Var.a = np4Var.a;
        mp4Var.b = str3;
        mp4Var.c = sq5.q(sq5Var);
        mp4Var.r = oi7.n(np4Var.s);
        mp4Var.s = oi7.n(d);
        mp4Var.k = str2;
        mp4Var.l = fi7Var;
        mp4Var.i = i4;
        mp4Var.j = i5;
        mp4Var.M = i2;
        mp4Var.e = i;
        mp4Var.f = i3;
        mp4Var.d = str;
        return new np4(mp4Var);
    }

    @Override // rj5
    public final void a() {
        for (yj5 yj5Var : this.K) {
            wz6 wz6Var = yj5Var.s;
            wi5 wi5Var = yj5Var.d;
            ArrayList arrayList = yj5Var.E;
            if (!arrayList.isEmpty()) {
                yi5 yi5Var = (yi5) wue.b(arrayList);
                int c = wi5Var.c(yi5Var);
                int i = yi5Var.F;
                if (c != 1) {
                    byte b = 2;
                    if (c == 0) {
                        yj5Var.I.post(new qi5(yj5Var, yi5Var, b));
                    } else if (c == 2 && !yj5Var.k0 && wz6Var.X()) {
                        wz6Var.v();
                    }
                } else if (!yi5Var.h()) {
                    u0f.p(i != -1);
                    ij5 b2 = wi5Var.g.b(yi5Var.y, false);
                    b2.getClass();
                    sq5 sq5Var = b2.r;
                    int i2 = (int) (yi5Var.s - b2.k);
                    yi5Var.b0 = i2 < 0 ? 0L : ((dj5) (i2 < sq5Var.size() ? ((fj5) sq5Var.get(i2)).y : b2.s).get(i)).c;
                }
            }
        }
        this.H.h(this);
    }

    @Override // rj5
    public final boolean b(Uri uri, ed edVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        pc6 pc6Var;
        int u;
        yj5[] yj5VarArr = this.K;
        int length = yj5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            yj5 yj5Var = yj5VarArr[i2];
            wi5 wi5Var = yj5Var.d;
            tj5[] tj5VarArr = wi5Var.e;
            HashMap hashMap = wi5Var.g.d;
            int length2 = tj5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                tj5 tj5Var = tj5VarArr[i3];
                xb3 xb3Var = (xb3) hashMap.get(uri);
                if (tj5Var.equals(xb3Var != null ? xb3Var.a : null)) {
                    if (z) {
                        pc6Var = null;
                    } else {
                        oc6 a = wi5Var.a(uri);
                        yj5Var.r.getClass();
                        pc6Var = obf.u3(a, edVar);
                    }
                    wi5Var.p = uri;
                    if (pc6Var != null) {
                        byte b = pc6Var.a;
                        xi5 xi5Var = wi5Var.h;
                        if (xi5Var == null || !xi5Var.k) {
                            xi5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = pc6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (xi5Var != null) {
                                wi5Var.s.f();
                                z3 = xi5Var.a(j);
                            } else {
                                xb3 xb3Var2 = (xb3) hashMap.get(uri);
                                if (xb3Var2 != null) {
                                    z3 = xb3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                llb.g(jl9.j(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= tj5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                tj5 tj5Var2 = tj5VarArr[i4];
                                z2 = z5;
                                xb3 xb3Var3 = (xb3) hashMap.get(uri);
                                if (tj5Var2.equals(xb3Var3 != null ? xb3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = wi5Var.s.u(i4)) != -1 && wi5Var.s.p(u, j)) {
                                xb3 xb3Var4 = (xb3) hashMap.get(uri);
                                if (xb3Var4 != null ? xb3Var4.a(j, uri, null) : z2) {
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
        this.H.h(this);
        return z4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:171:0x0272, code lost:
    
        if (r3.m() != r12.i.a(r6.d)) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x011a, code lost:
    
        if (r45 == r3.g0) goto L59;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x032d A[SYNTHETIC] */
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
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v5 */
    @Override // ew6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(p74[] p74VarArr, boolean[] zArr, rw9[] rw9VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        rw9[] rw9VarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        wi5 wi5Var;
        int i;
        int i2;
        rw9[] rw9VarArr3;
        int i3;
        int[] iArr2;
        yj5[] yj5VarArr;
        yj5 yj5Var;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        ?? r10;
        int i7;
        p74[] p74VarArr2;
        int[] iArr3 = new int[p74VarArr.length];
        int[] iArr4 = new int[p74VarArr.length];
        int i8 = 0;
        while (true) {
            int length = p74VarArr.length;
            identityHashMap = this.s;
            if (i8 >= length) {
                break;
            }
            rw9 rw9Var = rw9VarArr[i8];
            iArr3[i8] = rw9Var == null ? -1 : ((Integer) identityHashMap.get(rw9Var)).intValue();
            iArr4[i8] = -1;
            p74 p74Var = p74VarArr[i8];
            if (p74Var != null) {
                r5c c = p74Var.c();
                int i9 = 0;
                while (true) {
                    yj5[] yj5VarArr2 = this.K;
                    if (i9 < yj5VarArr2.length) {
                        yj5 yj5Var2 = yj5VarArr2[i9];
                        yj5Var2.g();
                        if (yj5Var2.Z.b(c) != -1) {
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
        int length2 = p74VarArr.length;
        rw9[] rw9VarArr4 = new rw9[length2];
        int length3 = p74VarArr.length;
        rw9[] rw9VarArr5 = new rw9[length3];
        int length4 = p74VarArr.length;
        p74[] p74VarArr3 = new p74[length4];
        boolean z5 = false;
        yj5[] yj5VarArr3 = new yj5[this.K.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.K.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                rw9VarArr2 = rw9VarArr4;
                if (r7 >= p74VarArr.length) {
                    break;
                }
                rw9VarArr5[r7] = iArr3[r7] == i11 ? rw9VarArr[r7] : null;
                p74VarArr3[r7] = iArr4[r7] == i11 ? p74VarArr[r7] : null;
                rw9VarArr4 = rw9VarArr2;
                r7++;
            }
            yj5 yj5Var3 = this.K[i11];
            wz6 wz6Var = yj5Var3.s;
            int i14 = i11;
            wi5 wi5Var2 = yj5Var3.d;
            tj5[] tj5VarArr = wi5Var2.e;
            yb3 yb3Var = wi5Var2.g;
            ArrayList arrayList = yj5Var3.E;
            yj5Var3.g();
            int i15 = yj5Var3.V;
            ?? r29 = rw9VarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                uj5 uj5Var = (uj5) r29[r72];
                if (uj5Var == null || (p74VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    p74VarArr2 = p74VarArr3;
                } else {
                    i7 = r72;
                    yj5Var3.V--;
                    p74VarArr2 = p74VarArr3;
                    if (uj5Var.c != -1) {
                        yj5 yj5Var4 = uj5Var.b;
                        int i16 = uj5Var.a;
                        yj5Var4.g();
                        yj5Var4.b0.getClass();
                        int i17 = yj5Var4.b0[i16];
                        if (i17 >= 0) {
                            u0f.p(yj5Var4.e0[i17]);
                            yj5Var4.e0[i17] = z5;
                        }
                        uj5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                p74VarArr3 = p74VarArr2;
                r72 = i7 + 1;
            }
            p74[] p74VarArr4 = p74VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!yj5Var3.j0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                p74 p74Var2 = wi5Var2.s;
                boolean z8 = z;
                p74 p74Var3 = p74Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    p74 p74Var4 = p74VarArr4[i18];
                    int i19 = length4;
                    if (p74Var4 != null) {
                        boolean z9 = z8;
                        int b = yj5Var3.Z.b(p74Var4.c());
                        if (b == yj5Var3.c0) {
                            Uri b2 = tj5VarArr[wi5Var2.s.m()].b();
                            xb3 xb3Var = (xb3) yb3Var.d.get(b2);
                            if (xb3Var != null) {
                                HashMap hashMap = xb3Var.b;
                                u0f.p(hashMap.containsKey(b2));
                                wb3 wb3Var = (wb3) hashMap.get(b2);
                                wb3Var.getClass();
                                wb3Var.x = z5;
                            }
                            wi5Var2.s = p74Var4;
                            p74Var3 = p74Var4;
                        }
                        if (r29[i18] == 0) {
                            yj5Var3.V++;
                            uj5 uj5Var2 = new uj5(yj5Var3, b);
                            r29[i18] = uj5Var2;
                            zArr2[i18] = z7;
                            if (yj5Var3.b0 != null) {
                                uj5Var2.b();
                                int i20 = yj5Var3.b0[b];
                                if (!z9 && i20 >= 0) {
                                    xj5 xj5Var = yj5Var3.M[i20];
                                    z8 = (xj5Var.v() == 0 || xj5Var.J(j, z7)) ? false : true;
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
                if (yj5Var3.V != 0) {
                    Uri b3 = tj5VarArr[wi5Var2.s.m()].b();
                    xb3 xb3Var2 = (xb3) yb3Var.d.get(b3);
                    if (xb3Var2 != null) {
                        HashMap hashMap2 = xb3Var2.b;
                        u0f.p(hashMap2.containsKey(b3));
                        wb3 wb3Var2 = (wb3) hashMap2.get(b3);
                        wb3Var2.getClass();
                        wb3Var2.x = false;
                    }
                    wi5Var2.o = null;
                    yj5Var3.X = null;
                    yj5Var3.i0 = true;
                    arrayList.clear();
                    if (wz6Var.X()) {
                        if (yj5Var3.T) {
                            for (xj5 xj5Var2 : yj5Var3.M) {
                                xj5Var2.l();
                            }
                        }
                        wz6Var.v();
                    } else {
                        yj5Var3.E();
                    }
                    wi5Var = wi5Var2;
                    i4 = i10;
                    i2 = i13;
                    rw9VarArr3 = rw9VarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    yj5VarArr = yj5VarArr3;
                    yj5Var = yj5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(p74Var3, p74Var2)) {
                        wi5Var = wi5Var2;
                        i = i10;
                        i2 = i13;
                        rw9VarArr3 = rw9VarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        yj5VarArr = yj5VarArr3;
                        yj5Var = yj5Var3;
                    } else {
                        if (yj5Var3.j0) {
                            wi5Var = wi5Var2;
                            i = i10;
                            i2 = i13;
                            rw9VarArr3 = rw9VarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            yj5VarArr = yj5VarArr3;
                            yj5Var = yj5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            yi5 x = yj5Var3.x();
                            long j3 = j2;
                            no6[] b4 = wi5Var2.b(x, j);
                            wi5Var = wi5Var2;
                            List list = yj5Var3.F;
                            i = i10;
                            i2 = i13;
                            rw9VarArr3 = rw9VarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            yj5VarArr = yj5VarArr3;
                            yj5Var = yj5Var3;
                            p74 p74Var5 = p74Var3;
                            p74Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        yj5Var.i0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            yj5Var.F(j, z3);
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
                ArrayList arrayList2 = yj5Var.J;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((uj5) r8);
                    }
                }
                yj5Var.j0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < p74VarArr.length) {
                    ?? r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = rw9VarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = rw9VarArr3;
                        if (iArr[i6] == i23) {
                            u0f.p(r82 == 0);
                        }
                    }
                    i6++;
                    rw9VarArr3 = r10;
                    i3 = i23;
                }
                rw9[] rw9VarArr6 = rw9VarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    yj5VarArr[i25] = yj5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        wi5Var.m = true;
                        if (!z2) {
                            yj5[] yj5VarArr4 = this.L;
                            if (yj5VarArr4.length != 0 && yj5Var == yj5VarArr4[0]) {
                            }
                        }
                        ((SparseArray) this.w.b).clear();
                        z6 = true;
                    } else {
                        wi5Var.m = i24 < this.M;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                yj5VarArr3 = yj5VarArr;
                rw9VarArr5 = r29;
                p74VarArr3 = p74VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                rw9VarArr4 = rw9VarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            p74 p74Var22 = wi5Var2.s;
            boolean z82 = z;
            p74 p74Var32 = p74Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (yj5Var3.V != 0) {
            }
            ArrayList arrayList22 = yj5Var.J;
            arrayList22.clear();
            while (i5 < i4) {
            }
            yj5Var.j0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < p74VarArr.length) {
            }
            rw9[] rw9VarArr62 = rw9VarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            yj5VarArr3 = yj5VarArr;
            rw9VarArr5 = r29;
            p74VarArr3 = p74VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            rw9VarArr4 = rw9VarArr62;
            length4 = i212;
        }
        boolean z12 = z5;
        System.arraycopy(rw9VarArr4, z12 ? 1 : 0, rw9VarArr, z12 ? 1 : 0, length2);
        yj5[] yj5VarArr5 = (yj5[]) egc.V(i12, yj5VarArr3);
        this.L = yj5VarArr5;
        yc9 r = sq5.r(yj5VarArr5);
        AbstractList b5 = gxe.b(r, new q31((byte) 8));
        this.x.getClass();
        this.N = new or2(r, b5);
        return j;
    }

    @Override // bca
    public final boolean e() {
        return this.N.e();
    }

    @Override // bca
    public final long f() {
        return this.N.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final yj5 g(String str, int i, tj5[] tj5VarArr, np4[] np4VarArr, np4 np4Var, List list, Map map, long j) {
        boolean z;
        yj5 yj5Var = new yj5(str, i, this.G, new wi5(this.a, this.b, tj5VarArr, np4VarArr, this.c, this.d, this.w, list, this.F), map, this.r, j, np4Var, this.e, this.f, this.h, this.n, this.E ? 1 : 0, null);
        boolean z2 = yj5Var.k0;
        long j2 = this.O;
        if (z2) {
            long j3 = yj5Var.l0;
            if (j3 != Long.MIN_VALUE && (j2 == Long.MIN_VALUE || j2 > j3)) {
                z = true;
                yj5Var.l0 = j2;
                if (yj5Var.T) {
                    for (xj5 xj5Var : yj5Var.M) {
                        xj5Var.K(j2);
                    }
                }
                if (z) {
                    yj5Var.k0 = false;
                    yj5Var.c.h(yj5Var);
                }
                return yj5Var;
            }
        }
        z = false;
        yj5Var.l0 = j2;
        if (yj5Var.T) {
        }
        if (z) {
        }
        return yj5Var;
    }

    @Override // ew6
    public final long i(long j, s2a s2aVar) {
        yj5[] yj5VarArr = this.L;
        int length = yj5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            yj5 yj5Var = yj5VarArr[i];
            if (yj5Var.R == 2) {
                wi5 wi5Var = yj5Var.d;
                yb3 yb3Var = wi5Var.g;
                int d = wi5Var.s.d();
                tj5[] tj5VarArr = wi5Var.e;
                ij5 b = (d >= tj5VarArr.length || d == -1) ? null : yb3Var.b(tj5VarArr[wi5Var.s.m()].b(), true);
                if (b != null) {
                    sq5 sq5Var = b.r;
                    if (!sq5Var.isEmpty()) {
                        long j2 = b.h - yb3Var.M;
                        long j3 = j - j2;
                        int d2 = egc.d(sq5Var, Long.valueOf(j3), true);
                        long j4 = ((fj5) sq5Var.get(d2)).e;
                        return s2aVar.a(j3, j4, (!b.c || d2 == sq5Var.size() - 1) ? j4 : ((fj5) sq5Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // ew6
    public final void k() {
        for (yj5 yj5Var : this.K) {
            yj5Var.B();
            if (yj5Var.k0 && !yj5Var.U) {
                throw l18.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // ew6
    public final long l(long j) {
        yj5[] yj5VarArr = this.L;
        if (yj5VarArr.length > 0) {
            boolean F = yj5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                yj5[] yj5VarArr2 = this.L;
                if (i >= yj5VarArr2.length) {
                    break;
                }
                yj5VarArr2[i].F(j, F);
                i++;
            }
            if (F) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override // ew6
    public final void m(long j) {
        for (yj5 yj5Var : this.L) {
            if (yj5Var.T && !yj5Var.z()) {
                int length = yj5Var.M.length;
                for (int i = 0; i < length; i++) {
                    yj5Var.M[i].k(j, yj5Var.e0[i]);
                }
            }
        }
    }

    @Override // ew6
    public final long o() {
        return -9223372036854775807L;
    }

    @Override // ew6
    public final void p(dw6 dw6Var, long j) {
        String str;
        ub3 ub3Var;
        boolean z;
        Map map;
        yj5[] yj5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        sq5 sq5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.H = dw6Var;
        yb3 yb3Var = this.b;
        yb3Var.e.add(this);
        mj5 mj5Var = yb3Var.w;
        mj5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        sq5 c = yb3Var.c(0);
        c.getClass();
        sq5 c2 = yb3Var.c(2);
        c2.getClass();
        sq5 c3 = yb3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        ub3 ub3Var2 = this.a;
        boolean z4 = this.y;
        if (isEmpty) {
            str = "ID3";
            ub3Var = ub3Var2;
            z = z4;
            map = map3;
        } else {
            np4 np4Var = mj5Var.j;
            List list2 = mj5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                np4 np4Var2 = ((tj5) c.get(i6)).a.a;
                int i7 = np4Var2.B;
                String str2 = np4Var2.l;
                if (i7 > 0 || egc.w(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (egc.w(1, str2) != null) {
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
            tj5[] tj5VarArr = new tj5[i3];
            np4[] np4VarArr = new np4[i3];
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
                    tj5 tj5Var = (tj5) c.get(i11);
                    tj5VarArr[i10] = tj5Var;
                    np4VarArr[i10] = tj5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = np4VarArr[0].l;
            int v = egc.v(2, str3);
            int v2 = egc.v(1, str3);
            boolean z6 = (v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0;
            z = z4;
            yj5 g = g("main", (z5 || v2 <= 0) ? 0 : 1, tj5VarArr, np4VarArr, np4Var, list3, map3, j);
            arrayList3.add(g);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    np4[] np4VarArr2 = new np4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        np4 np4Var3 = np4VarArr[i12];
                        np4[] np4VarArr3 = np4VarArr;
                        String w = egc.w(2, np4Var3.l);
                        String d = oi7.d(w);
                        mp4 mp4Var = new mp4();
                        mp4Var.a = np4Var3.a;
                        mp4Var.b = np4Var3.b;
                        mp4Var.c = sq5.q(np4Var3.c);
                        mp4Var.r = oi7.n(np4Var3.s);
                        mp4Var.s = oi7.n(d);
                        mp4Var.k = w;
                        mp4Var.l = np4Var3.m;
                        mp4Var.i = np4Var3.i;
                        mp4Var.j = np4Var3.j;
                        mp4Var.z = np4Var3.A;
                        mp4Var.A = np4Var3.B;
                        mp4Var.a(np4Var3.F);
                        mp4Var.e = np4Var3.e;
                        mp4Var.f = np4Var3.f;
                        mp4Var.K = np4Var3.L;
                        np4VarArr2[i12] = new np4(mp4Var);
                        i12++;
                        np4VarArr = np4VarArr3;
                        map3 = map3;
                    }
                    np4[] np4VarArr4 = np4VarArr;
                    map = map3;
                    arrayList4.add(new r5c("main", np4VarArr2));
                    if (v2 > 0 && (np4Var != null || c2.isEmpty())) {
                        mp4 a = h(np4VarArr4[0], np4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new r5c("main:audio", new np4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String j2 = jl9.j(i13, "main:cc:");
                            mp4 a2 = ub3Var2.e((np4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new r5c(j2, new np4(a2)));
                        }
                    }
                    ub3Var = ub3Var2;
                } else {
                    map = map3;
                    ub3Var = ub3Var2;
                    np4[] np4VarArr5 = new np4[i3];
                    for (int i14 = 0; i14 < i3; i14++) {
                        np4VarArr5[i14] = h(np4VarArr[i14], np4Var, true);
                    }
                    arrayList4.add(new r5c("main", np4VarArr5));
                }
                mp4 mp4Var2 = new mp4();
                str = "ID3";
                mp4Var2.a = str;
                mp4Var2.s = oi7.n("application/id3");
                mp4Var2.m = "main";
                r5c r5cVar = new r5c("main:id3", new np4(mp4Var2));
                arrayList4.add(r5cVar);
                g.D((r5c[]) arrayList4.toArray(new r5c[0]), arrayList4.indexOf(r5cVar));
            } else {
                map = map3;
                str = "ID3";
                ub3Var = ub3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i15 = 0;
        while (i15 < c2.size()) {
            String str4 = ((tj5) c2.get(i15)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i16 = 0; i16 < c2.size(); i16++) {
                    if (str4.equals(((tj5) c2.get(i16)).a.c)) {
                        tj5 tj5Var2 = (tj5) c2.get(i16);
                        np4 np4Var4 = tj5Var2.a.a;
                        arrayList5.add(tj5Var2);
                        arrayList6.add(np4Var4);
                        z7 &= egc.v(1, np4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = egc.a;
                arrayList = arrayList5;
                i2 = i15;
                sq5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                yj5 g2 = g(concat, 1, (tj5[]) arrayList5.toArray(new tj5[0]), (np4[]) arrayList6.toArray(new np4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(g2);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    mp4 mp4Var3 = new mp4();
                    mp4Var3.a = str;
                    mp4Var3.s = oi7.n("application/id3");
                    mp4Var3.m = concat;
                    g2.D(new r5c[]{new r5c(concat, (np4[]) arrayList2.toArray(new np4[0])), new r5c(concat2, new np4(mp4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i15;
                sq5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i15 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = sq5Var;
            hashSet2 = hashSet;
            map = map2;
        }
        Map map4 = map;
        this.M = arrayList3.size();
        ArrayList arrayList7 = new ArrayList(c3.size());
        ArrayList arrayList8 = new ArrayList(c3.size());
        HashSet hashSet3 = new HashSet();
        int i17 = 0;
        while (i17 < c3.size()) {
            String str6 = ((tj5) c3.get(i17)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i18 = 0; i18 < c3.size(); i18++) {
                    if (str6.equals(((tj5) c3.get(i18)).a.c)) {
                        tj5 tj5Var3 = (tj5) c3.get(i18);
                        arrayList7.add(tj5Var3);
                        arrayList8.add(tj5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                np4[] np4VarArr6 = (np4[]) arrayList8.toArray(new np4[0]);
                String str7 = egc.a;
                tj5[] tj5VarArr2 = (tj5[]) arrayList7.toArray(new tj5[0]);
                qq5 qq5Var = sq5.b;
                i = i17;
                yj5 g3 = g(concat3, 3, tj5VarArr2, np4VarArr6, null, yc9.e, map4, j);
                arrayList3.add(g3);
                int length = np4VarArr6.length;
                np4[] np4VarArr7 = new np4[length];
                for (int i19 = 0; i19 < length; i19++) {
                    np4VarArr7[i19] = ub3Var.e(np4VarArr6[i19]);
                }
                g3.D(new r5c[]{new r5c(concat3, np4VarArr7)}, new int[0]);
            } else {
                i = i17;
            }
            i17 = i + 1;
        }
        yj5[] yj5VarArr2 = (yj5[]) arrayList3.toArray(new yj5[0]);
        this.K = yj5VarArr2;
        this.I = yj5VarArr2.length;
        int i20 = 0;
        while (true) {
            int i21 = this.M;
            yj5VarArr = this.K;
            if (i20 >= i21) {
                break;
            }
            yj5VarArr[i20].d.m = true;
            i20++;
        }
        for (yj5 yj5Var : yj5VarArr) {
            if (!yj5Var.U) {
                ed6 ed6Var = new ed6();
                ed6Var.a = yj5Var.g0;
                yj5Var.r(new fd6(ed6Var));
            }
        }
        this.L = this.K;
    }

    @Override // ew6
    public final s5c q() {
        s5c s5cVar = this.J;
        s5cVar.getClass();
        return s5cVar;
    }

    @Override // bca
    public final boolean r(fd6 fd6Var) {
        if (this.J != null) {
            return this.N.r(fd6Var);
        }
        for (yj5 yj5Var : this.K) {
            if (!yj5Var.U) {
                ed6 ed6Var = new ed6();
                ed6Var.a = yj5Var.g0;
                yj5Var.r(new fd6(ed6Var));
            }
        }
        return false;
    }

    @Override // bca
    public final long s() {
        return this.N.s();
    }

    @Override // bca
    public final void t(long j) {
        this.N.t(j);
    }

    @Override // ew6
    public final void d() {
    }
}
