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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zk5 implements gy6, rl5 {
    public final boolean E;
    public final vm8 F;
    public final yi4 G = new yi4((Object) this, (byte) 9);
    public fy6 H;
    public int I;
    public g9c J;
    public yl5[] K;
    public yl5[] L;
    public int M;
    public at2 N;
    public final long O;
    public final hd3 a;
    public final ld3 b;
    public final p35 c;
    public final hac d;
    public final st3 e;
    public final pt3 f;
    public final fff h;
    public final xp n;
    public final z17 r;
    public final IdentityHashMap s;
    public final mc9 w;
    public final il7 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public zk5(hd3 hd3Var, ld3 ld3Var, p35 p35Var, hac hacVar, st3 st3Var, pt3 pt3Var, fff fffVar, xp xpVar, z17 z17Var, il7 il7Var, boolean z, int i, vm8 vm8Var) {
        this.a = hd3Var;
        this.b = ld3Var;
        this.c = p35Var;
        this.d = hacVar;
        this.e = st3Var;
        this.f = pt3Var;
        this.h = fffVar;
        this.n = xpVar;
        this.r = z17Var;
        this.x = il7Var;
        this.y = z;
        this.E = i;
        this.F = vm8Var;
        il7Var.getClass();
        ps5 ps5Var = rs5.b;
        yf9 yf9Var = yf9.e;
        this.N = new at2(yf9Var, yf9Var);
        this.s = new IdentityHashMap();
        this.w = new mc9();
        this.K = new yl5[0];
        this.L = new yl5[0];
        this.O = Long.MIN_VALUE;
    }

    public static mr4 i(mr4 mr4Var, mr4 mr4Var2, boolean z) {
        lk7 lk7Var;
        int i;
        String str;
        String str2;
        rs5 rs5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        ps5 ps5Var = rs5.b;
        yf9 yf9Var = yf9.e;
        int i5 = -1;
        if (mr4Var2 != null) {
            str2 = mr4Var2.l;
            lk7Var = mr4Var2.m;
            i2 = mr4Var2.N;
            i = mr4Var2.e;
            i3 = mr4Var2.f;
            str = mr4Var2.d;
            str3 = mr4Var2.b;
            rs5Var = mr4Var2.c;
        } else {
            String w = wjc.w(1, mr4Var.l);
            lk7Var = mr4Var.m;
            if (z) {
                i2 = mr4Var.N;
                i = mr4Var.e;
                i3 = mr4Var.f;
                str = mr4Var.d;
                str3 = mr4Var.b;
                str2 = w;
                rs5Var = mr4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                rs5Var = yf9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = uk7.d(str2);
        if (z) {
            int i6 = mr4Var.i;
            i5 = mr4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        lr4 lr4Var = new lr4();
        lr4Var.a = mr4Var.a;
        lr4Var.b = str3;
        lr4Var.c = rs5.q(rs5Var);
        lr4Var.r = uk7.n(mr4Var.s);
        lr4Var.s = uk7.n(d);
        lr4Var.k = str2;
        lr4Var.l = lk7Var;
        lr4Var.i = i4;
        lr4Var.j = i5;
        lr4Var.M = i2;
        lr4Var.e = i;
        lr4Var.f = i3;
        lr4Var.d = str;
        return new mr4(lr4Var);
    }

    @Override // rl5
    public final void a() {
        for (yl5 yl5Var : this.K) {
            z17 z17Var = yl5Var.s;
            wk5 wk5Var = yl5Var.d;
            ArrayList arrayList = yl5Var.E;
            if (!arrayList.isEmpty()) {
                yk5 yk5Var = (yk5) oye.b(arrayList);
                int c = wk5Var.c(yk5Var);
                int i = yk5Var.F;
                if (c == 1) {
                    if (!yk5Var.h()) {
                        q4f.p(i != -1);
                        il5 b = wk5Var.g.b(yk5Var.y, false);
                        b.getClass();
                        rs5 rs5Var = b.r;
                        int i2 = (int) (yk5Var.s - b.k);
                        yk5Var.b0 = i2 < 0 ? 0L : ((dl5) (i2 < rs5Var.size() ? ((fl5) rs5Var.get(i2)).y : b.s).get(i)).c;
                    }
                } else if (c == 0) {
                    yl5Var.I.post(new oh5(yl5Var, yk5Var, (byte) 3));
                } else if (c == 2 && !yl5Var.k0 && z17Var.Z()) {
                    z17Var.w();
                }
            }
        }
        this.H.g(this);
    }

    @Override // rl5
    public final boolean b(Uri uri, md mdVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        se6 se6Var;
        int u;
        yl5[] yl5VarArr = this.K;
        int length = yl5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            yl5 yl5Var = yl5VarArr[i2];
            wk5 wk5Var = yl5Var.d;
            tl5[] tl5VarArr = wk5Var.e;
            HashMap hashMap = wk5Var.g.d;
            int length2 = tl5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                tl5 tl5Var = tl5VarArr[i3];
                kd3 kd3Var = (kd3) hashMap.get(uri);
                if (tl5Var.equals(kd3Var != null ? kd3Var.a : null)) {
                    if (z) {
                        se6Var = null;
                    } else {
                        re6 a = wk5Var.a(uri);
                        yl5Var.r.getClass();
                        se6Var = fff.u3(a, mdVar);
                    }
                    wk5Var.p = uri;
                    if (se6Var != null) {
                        byte b = se6Var.a;
                        xk5 xk5Var = wk5Var.h;
                        if (xk5Var == null || !xk5Var.k) {
                            xk5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = se6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (xk5Var != null) {
                                wk5Var.s.f();
                                z3 = xk5Var.a(j);
                            } else {
                                kd3 kd3Var2 = (kd3) hashMap.get(uri);
                                if (kd3Var2 != null) {
                                    z3 = kd3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                xob.c(io9.j(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= tl5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                tl5 tl5Var2 = tl5VarArr[i4];
                                z2 = z5;
                                kd3 kd3Var3 = (kd3) hashMap.get(uri);
                                if (tl5Var2.equals(kd3Var3 != null ? kd3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = wk5Var.s.u(i4)) != -1 && wk5Var.s.p(u, j)) {
                                kd3 kd3Var4 = (kd3) hashMap.get(uri);
                                if (kd3Var4 != null ? kd3Var4.a(j, uri, null) : z2) {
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
        this.H.g(this);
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
    @Override // gy6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(f94[] f94VarArr, boolean[] zArr, rz9[] rz9VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        rz9[] rz9VarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        wk5 wk5Var;
        int i;
        int i2;
        rz9[] rz9VarArr3;
        int i3;
        int[] iArr2;
        yl5[] yl5VarArr;
        yl5 yl5Var;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        ?? r10;
        int i7;
        f94[] f94VarArr2;
        int[] iArr3 = new int[f94VarArr.length];
        int[] iArr4 = new int[f94VarArr.length];
        int i8 = 0;
        while (true) {
            int length = f94VarArr.length;
            identityHashMap = this.s;
            if (i8 >= length) {
                break;
            }
            rz9 rz9Var = rz9VarArr[i8];
            iArr3[i8] = rz9Var == null ? -1 : ((Integer) identityHashMap.get(rz9Var)).intValue();
            iArr4[i8] = -1;
            f94 f94Var = f94VarArr[i8];
            if (f94Var != null) {
                f9c c = f94Var.c();
                int i9 = 0;
                while (true) {
                    yl5[] yl5VarArr2 = this.K;
                    if (i9 < yl5VarArr2.length) {
                        yl5 yl5Var2 = yl5VarArr2[i9];
                        yl5Var2.g();
                        if (yl5Var2.Z.b(c) != -1) {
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
        int length2 = f94VarArr.length;
        rz9[] rz9VarArr4 = new rz9[length2];
        int length3 = f94VarArr.length;
        rz9[] rz9VarArr5 = new rz9[length3];
        int length4 = f94VarArr.length;
        f94[] f94VarArr3 = new f94[length4];
        boolean z5 = false;
        yl5[] yl5VarArr3 = new yl5[this.K.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.K.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                rz9VarArr2 = rz9VarArr4;
                if (r7 >= f94VarArr.length) {
                    break;
                }
                rz9VarArr5[r7] = iArr3[r7] == i11 ? rz9VarArr[r7] : null;
                f94VarArr3[r7] = iArr4[r7] == i11 ? f94VarArr[r7] : null;
                rz9VarArr4 = rz9VarArr2;
                r7++;
            }
            yl5 yl5Var3 = this.K[i11];
            z17 z17Var = yl5Var3.s;
            int i14 = i11;
            wk5 wk5Var2 = yl5Var3.d;
            tl5[] tl5VarArr = wk5Var2.e;
            ld3 ld3Var = wk5Var2.g;
            ArrayList arrayList = yl5Var3.E;
            yl5Var3.g();
            int i15 = yl5Var3.V;
            ?? r29 = rz9VarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                ul5 ul5Var = (ul5) r29[r72];
                if (ul5Var == null || (f94VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    f94VarArr2 = f94VarArr3;
                } else {
                    i7 = r72;
                    yl5Var3.V--;
                    f94VarArr2 = f94VarArr3;
                    if (ul5Var.c != -1) {
                        yl5 yl5Var4 = ul5Var.b;
                        int i16 = ul5Var.a;
                        yl5Var4.g();
                        yl5Var4.b0.getClass();
                        int i17 = yl5Var4.b0[i16];
                        if (i17 >= 0) {
                            q4f.p(yl5Var4.e0[i17]);
                            yl5Var4.e0[i17] = z5;
                        }
                        ul5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                f94VarArr3 = f94VarArr2;
                r72 = i7 + 1;
            }
            f94[] f94VarArr4 = f94VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!yl5Var3.j0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                f94 f94Var2 = wk5Var2.s;
                boolean z8 = z;
                f94 f94Var3 = f94Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    f94 f94Var4 = f94VarArr4[i18];
                    int i19 = length4;
                    if (f94Var4 != null) {
                        boolean z9 = z8;
                        int b = yl5Var3.Z.b(f94Var4.c());
                        if (b == yl5Var3.c0) {
                            Uri b2 = tl5VarArr[wk5Var2.s.m()].b();
                            kd3 kd3Var = (kd3) ld3Var.d.get(b2);
                            if (kd3Var != null) {
                                HashMap hashMap = kd3Var.b;
                                q4f.p(hashMap.containsKey(b2));
                                jd3 jd3Var = (jd3) hashMap.get(b2);
                                jd3Var.getClass();
                                jd3Var.x = z5;
                            }
                            wk5Var2.s = f94Var4;
                            f94Var3 = f94Var4;
                        }
                        if (r29[i18] == 0) {
                            yl5Var3.V++;
                            ul5 ul5Var2 = new ul5(yl5Var3, b);
                            r29[i18] = ul5Var2;
                            zArr2[i18] = z7;
                            if (yl5Var3.b0 != null) {
                                ul5Var2.b();
                                int i20 = yl5Var3.b0[b];
                                if (!z9 && i20 >= 0) {
                                    xl5 xl5Var = yl5Var3.M[i20];
                                    z8 = (xl5Var.v() == 0 || xl5Var.J(j, z7)) ? false : true;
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
                if (yl5Var3.V != 0) {
                    Uri b3 = tl5VarArr[wk5Var2.s.m()].b();
                    kd3 kd3Var2 = (kd3) ld3Var.d.get(b3);
                    if (kd3Var2 != null) {
                        HashMap hashMap2 = kd3Var2.b;
                        q4f.p(hashMap2.containsKey(b3));
                        jd3 jd3Var2 = (jd3) hashMap2.get(b3);
                        jd3Var2.getClass();
                        jd3Var2.x = false;
                    }
                    wk5Var2.o = null;
                    yl5Var3.X = null;
                    yl5Var3.i0 = true;
                    arrayList.clear();
                    if (z17Var.Z()) {
                        if (yl5Var3.T) {
                            for (xl5 xl5Var2 : yl5Var3.M) {
                                xl5Var2.l();
                            }
                        }
                        z17Var.w();
                    } else {
                        yl5Var3.E();
                    }
                    wk5Var = wk5Var2;
                    i4 = i10;
                    i2 = i13;
                    rz9VarArr3 = rz9VarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    yl5VarArr = yl5VarArr3;
                    yl5Var = yl5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(f94Var3, f94Var2)) {
                        wk5Var = wk5Var2;
                        i = i10;
                        i2 = i13;
                        rz9VarArr3 = rz9VarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        yl5VarArr = yl5VarArr3;
                        yl5Var = yl5Var3;
                    } else {
                        if (yl5Var3.j0) {
                            wk5Var = wk5Var2;
                            i = i10;
                            i2 = i13;
                            rz9VarArr3 = rz9VarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            yl5VarArr = yl5VarArr3;
                            yl5Var = yl5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            yk5 x = yl5Var3.x();
                            long j3 = j2;
                            rq6[] b4 = wk5Var2.b(x, j);
                            wk5Var = wk5Var2;
                            List list = yl5Var3.F;
                            i = i10;
                            i2 = i13;
                            rz9VarArr3 = rz9VarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            yl5VarArr = yl5VarArr3;
                            yl5Var = yl5Var3;
                            f94 f94Var5 = f94Var3;
                            f94Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        yl5Var.i0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            yl5Var.F(j, z3);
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
                ArrayList arrayList2 = yl5Var.J;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((ul5) r8);
                    }
                }
                yl5Var.j0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < f94VarArr.length) {
                    ?? r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = rz9VarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = rz9VarArr3;
                        if (iArr[i6] == i23) {
                            q4f.p(r82 == 0);
                        }
                    }
                    i6++;
                    rz9VarArr3 = r10;
                    i3 = i23;
                }
                rz9[] rz9VarArr6 = rz9VarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    yl5VarArr[i25] = yl5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        wk5Var.m = true;
                        if (!z2) {
                            yl5[] yl5VarArr4 = this.L;
                            if (yl5VarArr4.length != 0 && yl5Var == yl5VarArr4[0]) {
                            }
                        }
                        ((SparseArray) this.w.b).clear();
                        z6 = true;
                    } else {
                        wk5Var.m = i24 < this.M;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                yl5VarArr3 = yl5VarArr;
                rz9VarArr5 = r29;
                f94VarArr3 = f94VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                rz9VarArr4 = rz9VarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            f94 f94Var22 = wk5Var2.s;
            boolean z82 = z;
            f94 f94Var32 = f94Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (yl5Var3.V != 0) {
            }
            ArrayList arrayList22 = yl5Var.J;
            arrayList22.clear();
            while (i5 < i4) {
            }
            yl5Var.j0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < f94VarArr.length) {
            }
            rz9[] rz9VarArr62 = rz9VarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            yl5VarArr3 = yl5VarArr;
            rz9VarArr5 = r29;
            f94VarArr3 = f94VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            rz9VarArr4 = rz9VarArr62;
            length4 = i212;
        }
        boolean z12 = z5;
        System.arraycopy(rz9VarArr4, z12 ? 1 : 0, rz9VarArr, z12 ? 1 : 0, length2);
        yl5[] yl5VarArr5 = (yl5[]) wjc.V(i12, yl5VarArr3);
        this.L = yl5VarArr5;
        yf9 r = rs5.r(yl5VarArr5);
        AbstractList b5 = a1f.b(r, new o41((byte) 8));
        this.x.getClass();
        this.N = new at2(r, b5);
        return j;
    }

    @Override // cfa
    public final long e() {
        return this.N.e();
    }

    @Override // cfa
    public final boolean f() {
        return this.N.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final yl5 g(String str, int i, tl5[] tl5VarArr, mr4[] mr4VarArr, mr4 mr4Var, List list, Map map, long j) {
        boolean z;
        yl5 yl5Var = new yl5(str, i, this.G, new wk5(this.a, this.b, tl5VarArr, mr4VarArr, this.c, this.d, this.w, list, this.F), map, this.r, j, mr4Var, this.e, this.f, this.h, this.n, this.E ? 1 : 0, null);
        boolean z2 = yl5Var.k0;
        long j2 = this.O;
        if (z2) {
            long j3 = yl5Var.l0;
            if (j3 != Long.MIN_VALUE && (j2 == Long.MIN_VALUE || j2 > j3)) {
                z = true;
                yl5Var.l0 = j2;
                if (yl5Var.T) {
                    for (xl5 xl5Var : yl5Var.M) {
                        xl5Var.K(j2);
                    }
                }
                if (z) {
                    yl5Var.k0 = false;
                    yl5Var.c.g(yl5Var);
                }
                return yl5Var;
            }
        }
        z = false;
        yl5Var.l0 = j2;
        if (yl5Var.T) {
        }
        if (z) {
        }
        return yl5Var;
    }

    @Override // gy6
    public final long h(long j, t5a t5aVar) {
        yl5[] yl5VarArr = this.L;
        int length = yl5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            yl5 yl5Var = yl5VarArr[i];
            if (yl5Var.R == 2) {
                wk5 wk5Var = yl5Var.d;
                ld3 ld3Var = wk5Var.g;
                int d = wk5Var.s.d();
                tl5[] tl5VarArr = wk5Var.e;
                il5 b = (d >= tl5VarArr.length || d == -1) ? null : ld3Var.b(tl5VarArr[wk5Var.s.m()].b(), true);
                if (b != null) {
                    rs5 rs5Var = b.r;
                    if (!rs5Var.isEmpty()) {
                        long j2 = b.h - ld3Var.M;
                        long j3 = j - j2;
                        int d2 = wjc.d(rs5Var, Long.valueOf(j3), true);
                        long j4 = ((fl5) rs5Var.get(d2)).e;
                        return t5aVar.a(j3, j4, (!b.c || d2 == rs5Var.size() - 1) ? j4 : ((fl5) rs5Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // gy6
    public final void j() {
        for (yl5 yl5Var : this.K) {
            yl5Var.C();
            if (yl5Var.k0 && !yl5Var.U) {
                throw o48.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // gy6
    public final long k(long j) {
        yl5[] yl5VarArr = this.L;
        if (yl5VarArr.length > 0) {
            boolean F = yl5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                yl5[] yl5VarArr2 = this.L;
                if (i >= yl5VarArr2.length) {
                    break;
                }
                yl5VarArr2[i].F(j, F);
                i++;
            }
            if (F) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override // gy6
    public final void l(long j) {
        for (yl5 yl5Var : this.L) {
            if (yl5Var.T && !yl5Var.z()) {
                int length = yl5Var.M.length;
                for (int i = 0; i < length; i++) {
                    yl5Var.M[i].k(j, yl5Var.e0[i]);
                }
            }
        }
    }

    @Override // gy6
    public final long n() {
        return -9223372036854775807L;
    }

    @Override // gy6
    public final void o(fy6 fy6Var, long j) {
        String str;
        hd3 hd3Var;
        boolean z;
        Map map;
        yl5[] yl5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        rs5 rs5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.H = fy6Var;
        ld3 ld3Var = this.b;
        ld3Var.e.add(this);
        ml5 ml5Var = ld3Var.w;
        ml5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        rs5 c = ld3Var.c(0);
        c.getClass();
        rs5 c2 = ld3Var.c(2);
        c2.getClass();
        rs5 c3 = ld3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        hd3 hd3Var2 = this.a;
        boolean z4 = this.y;
        if (isEmpty) {
            str = "ID3";
            hd3Var = hd3Var2;
            z = z4;
            map = map3;
        } else {
            mr4 mr4Var = ml5Var.j;
            List list2 = ml5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                mr4 mr4Var2 = ((tl5) c.get(i6)).a.a;
                int i7 = mr4Var2.B;
                String str2 = mr4Var2.l;
                if (i7 > 0 || wjc.w(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (wjc.w(1, str2) != null) {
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
            tl5[] tl5VarArr = new tl5[i3];
            mr4[] mr4VarArr = new mr4[i3];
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
                    tl5 tl5Var = (tl5) c.get(i11);
                    tl5VarArr[i10] = tl5Var;
                    mr4VarArr[i10] = tl5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = mr4VarArr[0].l;
            int v = wjc.v(2, str3);
            int v2 = wjc.v(1, str3);
            boolean z6 = (v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0;
            z = z4;
            yl5 g = g("main", (z5 || v2 <= 0) ? 0 : 1, tl5VarArr, mr4VarArr, mr4Var, list3, map3, j);
            arrayList3.add(g);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    mr4[] mr4VarArr2 = new mr4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        mr4 mr4Var3 = mr4VarArr[i12];
                        mr4[] mr4VarArr3 = mr4VarArr;
                        String w = wjc.w(2, mr4Var3.l);
                        String d = uk7.d(w);
                        lr4 lr4Var = new lr4();
                        lr4Var.a = mr4Var3.a;
                        lr4Var.b = mr4Var3.b;
                        lr4Var.c = rs5.q(mr4Var3.c);
                        lr4Var.r = uk7.n(mr4Var3.s);
                        lr4Var.s = uk7.n(d);
                        lr4Var.k = w;
                        lr4Var.l = mr4Var3.m;
                        lr4Var.i = mr4Var3.i;
                        lr4Var.j = mr4Var3.j;
                        lr4Var.z = mr4Var3.A;
                        lr4Var.A = mr4Var3.B;
                        lr4Var.a(mr4Var3.F);
                        lr4Var.e = mr4Var3.e;
                        lr4Var.f = mr4Var3.f;
                        lr4Var.K = mr4Var3.L;
                        mr4VarArr2[i12] = new mr4(lr4Var);
                        i12++;
                        mr4VarArr = mr4VarArr3;
                        map3 = map3;
                    }
                    mr4[] mr4VarArr4 = mr4VarArr;
                    map = map3;
                    arrayList4.add(new f9c("main", mr4VarArr2));
                    if (v2 > 0 && (mr4Var != null || c2.isEmpty())) {
                        lr4 a = i(mr4VarArr4[0], mr4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new f9c("main:audio", new mr4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String j2 = io9.j(i13, "main:cc:");
                            lr4 a2 = hd3Var2.e((mr4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new f9c(j2, new mr4(a2)));
                        }
                    }
                    hd3Var = hd3Var2;
                } else {
                    map = map3;
                    hd3Var = hd3Var2;
                    mr4[] mr4VarArr5 = new mr4[i3];
                    for (int i14 = 0; i14 < i3; i14++) {
                        mr4VarArr5[i14] = i(mr4VarArr[i14], mr4Var, true);
                    }
                    arrayList4.add(new f9c("main", mr4VarArr5));
                }
                lr4 lr4Var2 = new lr4();
                str = "ID3";
                lr4Var2.a = str;
                lr4Var2.s = uk7.n("application/id3");
                lr4Var2.m = "main";
                f9c f9cVar = new f9c("main:id3", new mr4(lr4Var2));
                arrayList4.add(f9cVar);
                g.D((f9c[]) arrayList4.toArray(new f9c[0]), arrayList4.indexOf(f9cVar));
            } else {
                map = map3;
                str = "ID3";
                hd3Var = hd3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i15 = 0;
        while (i15 < c2.size()) {
            String str4 = ((tl5) c2.get(i15)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i16 = 0; i16 < c2.size(); i16++) {
                    if (str4.equals(((tl5) c2.get(i16)).a.c)) {
                        tl5 tl5Var2 = (tl5) c2.get(i16);
                        mr4 mr4Var4 = tl5Var2.a.a;
                        arrayList5.add(tl5Var2);
                        arrayList6.add(mr4Var4);
                        z7 &= wjc.v(1, mr4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = wjc.a;
                arrayList = arrayList5;
                i2 = i15;
                rs5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                yl5 g2 = g(concat, 1, (tl5[]) arrayList5.toArray(new tl5[0]), (mr4[]) arrayList6.toArray(new mr4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(g2);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    lr4 lr4Var3 = new lr4();
                    lr4Var3.a = str;
                    lr4Var3.s = uk7.n("application/id3");
                    lr4Var3.m = concat;
                    g2.D(new f9c[]{new f9c(concat, (mr4[]) arrayList2.toArray(new mr4[0])), new f9c(concat2, new mr4(lr4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i15;
                rs5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i15 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = rs5Var;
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
            String str6 = ((tl5) c3.get(i17)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i18 = 0; i18 < c3.size(); i18++) {
                    if (str6.equals(((tl5) c3.get(i18)).a.c)) {
                        tl5 tl5Var3 = (tl5) c3.get(i18);
                        arrayList7.add(tl5Var3);
                        arrayList8.add(tl5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                mr4[] mr4VarArr6 = (mr4[]) arrayList8.toArray(new mr4[0]);
                String str7 = wjc.a;
                tl5[] tl5VarArr2 = (tl5[]) arrayList7.toArray(new tl5[0]);
                ps5 ps5Var = rs5.b;
                i = i17;
                yl5 g3 = g(concat3, 3, tl5VarArr2, mr4VarArr6, null, yf9.e, map4, j);
                arrayList3.add(g3);
                int length = mr4VarArr6.length;
                mr4[] mr4VarArr7 = new mr4[length];
                for (int i19 = 0; i19 < length; i19++) {
                    mr4VarArr7[i19] = hd3Var.e(mr4VarArr6[i19]);
                }
                g3.D(new f9c[]{new f9c(concat3, mr4VarArr7)}, new int[0]);
            } else {
                i = i17;
            }
            i17 = i + 1;
        }
        yl5[] yl5VarArr2 = (yl5[]) arrayList3.toArray(new yl5[0]);
        this.K = yl5VarArr2;
        this.I = yl5VarArr2.length;
        int i20 = 0;
        while (true) {
            int i21 = this.M;
            yl5VarArr = this.K;
            if (i20 >= i21) {
                break;
            }
            yl5VarArr[i20].d.m = true;
            i20++;
        }
        for (yl5 yl5Var : yl5VarArr) {
            if (!yl5Var.U) {
                hf6 hf6Var = new hf6();
                hf6Var.a = yl5Var.g0;
                yl5Var.r(new if6(hf6Var));
            }
        }
        this.L = this.K;
    }

    @Override // gy6
    public final g9c q() {
        g9c g9cVar = this.J;
        g9cVar.getClass();
        return g9cVar;
    }

    @Override // cfa
    public final boolean r(if6 if6Var) {
        if (this.J != null) {
            return this.N.r(if6Var);
        }
        for (yl5 yl5Var : this.K) {
            if (!yl5Var.U) {
                hf6 hf6Var = new hf6();
                hf6Var.a = yl5Var.g0;
                yl5Var.r(new if6(hf6Var));
            }
        }
        return false;
    }

    @Override // cfa
    public final long s() {
        return this.N.s();
    }

    @Override // cfa
    public final void t(long j) {
        this.N.t(j);
    }

    @Override // gy6
    public final void d() {
    }
}
