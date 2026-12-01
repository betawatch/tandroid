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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class xj5 implements cx6, pk5 {
    public final boolean E;
    public final wk8 F;
    public final uh4 G = new uh4((Object) this, (byte) 9);
    public bx6 H;
    public int I;
    public x6c J;
    public wk5[] K;
    public wk5[] L;
    public int M;
    public hs2 N;
    public final long O;
    public final oc3 a;
    public final sc3 b;
    public final m25 c;
    public final y7c d;
    public final xs3 e;
    public final us3 f;
    public final qcf h;
    public final jp n;
    public final v07 r;
    public final IdentityHashMap s;
    public final wm8 w;
    public final dk7 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public xj5(oc3 oc3Var, sc3 sc3Var, m25 m25Var, y7c y7cVar, xs3 xs3Var, us3 us3Var, qcf qcfVar, jp jpVar, v07 v07Var, dk7 dk7Var, boolean z, int i, wk8 wk8Var) {
        this.a = oc3Var;
        this.b = sc3Var;
        this.c = m25Var;
        this.d = y7cVar;
        this.e = xs3Var;
        this.f = us3Var;
        this.h = qcfVar;
        this.n = jpVar;
        this.r = v07Var;
        this.x = dk7Var;
        this.y = z;
        this.E = i;
        this.F = wk8Var;
        dk7Var.getClass();
        nr5 nr5Var = pr5.b;
        ce9 ce9Var = ce9.e;
        this.N = new hs2(ce9Var, ce9Var);
        this.s = new IdentityHashMap();
        this.w = new wm8((byte) 22);
        this.K = new wk5[0];
        this.L = new wk5[0];
        this.O = Long.MIN_VALUE;
    }

    public static kq4 i(kq4 kq4Var, kq4 kq4Var2, boolean z) {
        gj7 gj7Var;
        int i;
        String str;
        String str2;
        pr5 pr5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        nr5 nr5Var = pr5.b;
        ce9 ce9Var = ce9.e;
        int i5 = -1;
        if (kq4Var2 != null) {
            str2 = kq4Var2.l;
            gj7Var = kq4Var2.m;
            i2 = kq4Var2.N;
            i = kq4Var2.e;
            i3 = kq4Var2.f;
            str = kq4Var2.d;
            str3 = kq4Var2.b;
            pr5Var = kq4Var2.c;
        } else {
            String w = jhc.w(1, kq4Var.l);
            gj7Var = kq4Var.m;
            if (z) {
                i2 = kq4Var.N;
                i = kq4Var.e;
                i3 = kq4Var.f;
                str = kq4Var.d;
                str3 = kq4Var.b;
                str2 = w;
                pr5Var = kq4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                pr5Var = ce9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = pj7.d(str2);
        if (z) {
            int i6 = kq4Var.i;
            i5 = kq4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        jq4 jq4Var = new jq4();
        jq4Var.a = kq4Var.a;
        jq4Var.b = str3;
        jq4Var.c = pr5.q(pr5Var);
        jq4Var.r = pj7.n(kq4Var.s);
        jq4Var.s = pj7.n(d);
        jq4Var.k = str2;
        jq4Var.l = gj7Var;
        jq4Var.i = i4;
        jq4Var.j = i5;
        jq4Var.M = i2;
        jq4Var.e = i;
        jq4Var.f = i3;
        jq4Var.d = str;
        return new kq4(jq4Var);
    }

    @Override // pk5
    public final void a() {
        for (wk5 wk5Var : this.K) {
            v07 v07Var = wk5Var.s;
            tj5 tj5Var = wk5Var.d;
            ArrayList arrayList = wk5Var.E;
            if (!arrayList.isEmpty()) {
                wj5 wj5Var = (wj5) zve.b(arrayList);
                int c = tj5Var.c(wj5Var);
                int i = wj5Var.F;
                char c2 = 1;
                if (c == 1) {
                    if (!wj5Var.h()) {
                        x1f.p(i != -1);
                        gk5 b = tj5Var.g.b(wj5Var.y, false);
                        b.getClass();
                        pr5 pr5Var = b.r;
                        int i2 = (int) (wj5Var.s - b.k);
                        wj5Var.b0 = i2 < 0 ? 0L : ((bk5) (i2 < pr5Var.size() ? ((dk5) pr5Var.get(i2)).y : b.s).get(i)).c;
                    }
                } else if (c == 0) {
                    wk5Var.I.post(new uj5(wk5Var, wj5Var, c2 == true ? 1 : 0));
                } else if (c == 2 && !wk5Var.k0 && v07Var.Z()) {
                    v07Var.w();
                }
            }
        }
        this.H.z(this);
    }

    @Override // pk5
    public final boolean b(Uri uri, dd ddVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        nd6 nd6Var;
        int u;
        wk5[] wk5VarArr = this.K;
        int length = wk5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            wk5 wk5Var = wk5VarArr[i2];
            tj5 tj5Var = wk5Var.d;
            rk5[] rk5VarArr = tj5Var.e;
            HashMap hashMap = tj5Var.g.d;
            int length2 = rk5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                rk5 rk5Var = rk5VarArr[i3];
                rc3 rc3Var = (rc3) hashMap.get(uri);
                if (rk5Var.equals(rc3Var != null ? rc3Var.a : null)) {
                    if (z) {
                        nd6Var = null;
                    } else {
                        md6 a = tj5Var.a(uri);
                        wk5Var.r.getClass();
                        nd6Var = qcf.u3(a, ddVar);
                    }
                    tj5Var.p = uri;
                    if (nd6Var != null) {
                        byte b = nd6Var.a;
                        vj5 vj5Var = tj5Var.h;
                        if (vj5Var == null || !vj5Var.k) {
                            vj5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = nd6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (vj5Var != null) {
                                tj5Var.s.f();
                                z3 = vj5Var.a(j);
                            } else {
                                rc3 rc3Var2 = (rc3) hashMap.get(uri);
                                if (rc3Var2 != null) {
                                    z3 = rc3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                qmb.g(mm9.j(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= rk5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                rk5 rk5Var2 = rk5VarArr[i4];
                                z2 = z5;
                                rc3 rc3Var3 = (rc3) hashMap.get(uri);
                                if (rk5Var2.equals(rc3Var3 != null ? rc3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = tj5Var.s.u(i4)) != -1 && tj5Var.s.p(u, j)) {
                                rc3 rc3Var4 = (rc3) hashMap.get(uri);
                                if (rc3Var4 != null ? rc3Var4.a(j, uri, null) : z2) {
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
        this.H.z(this);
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
    @Override // cx6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(l84[] l84VarArr, boolean[] zArr, tx9[] tx9VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        tx9[] tx9VarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        tj5 tj5Var;
        int i;
        int i2;
        tx9[] tx9VarArr3;
        int i3;
        int[] iArr2;
        wk5[] wk5VarArr;
        wk5 wk5Var;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        ?? r10;
        int i7;
        l84[] l84VarArr2;
        int[] iArr3 = new int[l84VarArr.length];
        int[] iArr4 = new int[l84VarArr.length];
        int i8 = 0;
        while (true) {
            int length = l84VarArr.length;
            identityHashMap = this.s;
            if (i8 >= length) {
                break;
            }
            tx9 tx9Var = tx9VarArr[i8];
            iArr3[i8] = tx9Var == null ? -1 : ((Integer) identityHashMap.get(tx9Var)).intValue();
            iArr4[i8] = -1;
            l84 l84Var = l84VarArr[i8];
            if (l84Var != null) {
                w6c c = l84Var.c();
                int i9 = 0;
                while (true) {
                    wk5[] wk5VarArr2 = this.K;
                    if (i9 < wk5VarArr2.length) {
                        wk5 wk5Var2 = wk5VarArr2[i9];
                        wk5Var2.g();
                        if (wk5Var2.Z.b(c) != -1) {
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
        int length2 = l84VarArr.length;
        tx9[] tx9VarArr4 = new tx9[length2];
        int length3 = l84VarArr.length;
        tx9[] tx9VarArr5 = new tx9[length3];
        int length4 = l84VarArr.length;
        l84[] l84VarArr3 = new l84[length4];
        boolean z5 = false;
        wk5[] wk5VarArr3 = new wk5[this.K.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.K.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                tx9VarArr2 = tx9VarArr4;
                if (r7 >= l84VarArr.length) {
                    break;
                }
                tx9VarArr5[r7] = iArr3[r7] == i11 ? tx9VarArr[r7] : null;
                l84VarArr3[r7] = iArr4[r7] == i11 ? l84VarArr[r7] : null;
                tx9VarArr4 = tx9VarArr2;
                r7++;
            }
            wk5 wk5Var3 = this.K[i11];
            v07 v07Var = wk5Var3.s;
            int i14 = i11;
            tj5 tj5Var2 = wk5Var3.d;
            rk5[] rk5VarArr = tj5Var2.e;
            sc3 sc3Var = tj5Var2.g;
            ArrayList arrayList = wk5Var3.E;
            wk5Var3.g();
            int i15 = wk5Var3.V;
            ?? r29 = tx9VarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                sk5 sk5Var = (sk5) r29[r72];
                if (sk5Var == null || (l84VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    l84VarArr2 = l84VarArr3;
                } else {
                    i7 = r72;
                    wk5Var3.V--;
                    l84VarArr2 = l84VarArr3;
                    if (sk5Var.c != -1) {
                        wk5 wk5Var4 = sk5Var.b;
                        int i16 = sk5Var.a;
                        wk5Var4.g();
                        wk5Var4.b0.getClass();
                        int i17 = wk5Var4.b0[i16];
                        if (i17 >= 0) {
                            x1f.p(wk5Var4.e0[i17]);
                            wk5Var4.e0[i17] = z5;
                        }
                        sk5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                l84VarArr3 = l84VarArr2;
                r72 = i7 + 1;
            }
            l84[] l84VarArr4 = l84VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!wk5Var3.j0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                l84 l84Var2 = tj5Var2.s;
                boolean z8 = z;
                l84 l84Var3 = l84Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    l84 l84Var4 = l84VarArr4[i18];
                    int i19 = length4;
                    if (l84Var4 != null) {
                        boolean z9 = z8;
                        int b = wk5Var3.Z.b(l84Var4.c());
                        if (b == wk5Var3.c0) {
                            Uri b2 = rk5VarArr[tj5Var2.s.m()].b();
                            rc3 rc3Var = (rc3) sc3Var.d.get(b2);
                            if (rc3Var != null) {
                                HashMap hashMap = rc3Var.b;
                                x1f.p(hashMap.containsKey(b2));
                                qc3 qc3Var = (qc3) hashMap.get(b2);
                                qc3Var.getClass();
                                qc3Var.x = z5;
                            }
                            tj5Var2.s = l84Var4;
                            l84Var3 = l84Var4;
                        }
                        if (r29[i18] == 0) {
                            wk5Var3.V++;
                            sk5 sk5Var2 = new sk5(wk5Var3, b);
                            r29[i18] = sk5Var2;
                            zArr2[i18] = z7;
                            if (wk5Var3.b0 != null) {
                                sk5Var2.b();
                                int i20 = wk5Var3.b0[b];
                                if (!z9 && i20 >= 0) {
                                    vk5 vk5Var = wk5Var3.M[i20];
                                    z8 = (vk5Var.v() == 0 || vk5Var.J(j, z7)) ? false : true;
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
                if (wk5Var3.V != 0) {
                    Uri b3 = rk5VarArr[tj5Var2.s.m()].b();
                    rc3 rc3Var2 = (rc3) sc3Var.d.get(b3);
                    if (rc3Var2 != null) {
                        HashMap hashMap2 = rc3Var2.b;
                        x1f.p(hashMap2.containsKey(b3));
                        qc3 qc3Var2 = (qc3) hashMap2.get(b3);
                        qc3Var2.getClass();
                        qc3Var2.x = false;
                    }
                    tj5Var2.o = null;
                    wk5Var3.X = null;
                    wk5Var3.i0 = true;
                    arrayList.clear();
                    if (v07Var.Z()) {
                        if (wk5Var3.T) {
                            for (vk5 vk5Var2 : wk5Var3.M) {
                                vk5Var2.l();
                            }
                        }
                        v07Var.w();
                    } else {
                        wk5Var3.E();
                    }
                    tj5Var = tj5Var2;
                    i4 = i10;
                    i2 = i13;
                    tx9VarArr3 = tx9VarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    wk5VarArr = wk5VarArr3;
                    wk5Var = wk5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(l84Var3, l84Var2)) {
                        tj5Var = tj5Var2;
                        i = i10;
                        i2 = i13;
                        tx9VarArr3 = tx9VarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        wk5VarArr = wk5VarArr3;
                        wk5Var = wk5Var3;
                    } else {
                        if (wk5Var3.j0) {
                            tj5Var = tj5Var2;
                            i = i10;
                            i2 = i13;
                            tx9VarArr3 = tx9VarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            wk5VarArr = wk5VarArr3;
                            wk5Var = wk5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            wj5 x = wk5Var3.x();
                            long j3 = j2;
                            mp6[] b4 = tj5Var2.b(x, j);
                            tj5Var = tj5Var2;
                            List list = wk5Var3.F;
                            i = i10;
                            i2 = i13;
                            tx9VarArr3 = tx9VarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            wk5VarArr = wk5VarArr3;
                            wk5Var = wk5Var3;
                            l84 l84Var5 = l84Var3;
                            l84Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        wk5Var.i0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            wk5Var.F(j, z3);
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
                ArrayList arrayList2 = wk5Var.J;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((sk5) r8);
                    }
                }
                wk5Var.j0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < l84VarArr.length) {
                    ?? r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = tx9VarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = tx9VarArr3;
                        if (iArr[i6] == i23) {
                            x1f.p(r82 == 0);
                        }
                    }
                    i6++;
                    tx9VarArr3 = r10;
                    i3 = i23;
                }
                tx9[] tx9VarArr6 = tx9VarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    wk5VarArr[i25] = wk5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        tj5Var.m = true;
                        if (!z2) {
                            wk5[] wk5VarArr4 = this.L;
                            if (wk5VarArr4.length != 0 && wk5Var == wk5VarArr4[0]) {
                            }
                        }
                        ((SparseArray) this.w.b).clear();
                        z6 = true;
                    } else {
                        tj5Var.m = i24 < this.M;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                wk5VarArr3 = wk5VarArr;
                tx9VarArr5 = r29;
                l84VarArr3 = l84VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                tx9VarArr4 = tx9VarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            l84 l84Var22 = tj5Var2.s;
            boolean z82 = z;
            l84 l84Var32 = l84Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (wk5Var3.V != 0) {
            }
            ArrayList arrayList22 = wk5Var.J;
            arrayList22.clear();
            while (i5 < i4) {
            }
            wk5Var.j0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < l84VarArr.length) {
            }
            tx9[] tx9VarArr62 = tx9VarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            wk5VarArr3 = wk5VarArr;
            tx9VarArr5 = r29;
            l84VarArr3 = l84VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            tx9VarArr4 = tx9VarArr62;
            length4 = i212;
        }
        boolean z12 = z5;
        System.arraycopy(tx9VarArr4, z12 ? 1 : 0, tx9VarArr, z12 ? 1 : 0, length2);
        wk5[] wk5VarArr5 = (wk5[]) jhc.V(i12, wk5VarArr3);
        this.L = wk5VarArr5;
        ce9 r = pr5.r(wk5VarArr5);
        AbstractList b5 = lye.b(r, new b41((byte) 8));
        this.x.getClass();
        this.N = new hs2(r, b5);
        return j;
    }

    @Override // fda
    public final long e() {
        return this.N.e();
    }

    @Override // fda
    public final boolean f() {
        return this.N.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final wk5 g(String str, int i, rk5[] rk5VarArr, kq4[] kq4VarArr, kq4 kq4Var, List list, Map map, long j) {
        boolean z;
        wk5 wk5Var = new wk5(str, i, this.G, new tj5(this.a, this.b, rk5VarArr, kq4VarArr, this.c, this.d, this.w, list, this.F), map, this.r, j, kq4Var, this.e, this.f, this.h, this.n, this.E ? 1 : 0, null);
        boolean z2 = wk5Var.k0;
        long j2 = this.O;
        if (z2) {
            long j3 = wk5Var.l0;
            if (j3 != Long.MIN_VALUE && (j2 == Long.MIN_VALUE || j2 > j3)) {
                z = true;
                wk5Var.l0 = j2;
                if (wk5Var.T) {
                    for (vk5 vk5Var : wk5Var.M) {
                        vk5Var.K(j2);
                    }
                }
                if (z) {
                    wk5Var.k0 = false;
                    wk5Var.c.z(wk5Var);
                }
                return wk5Var;
            }
        }
        z = false;
        wk5Var.l0 = j2;
        if (wk5Var.T) {
        }
        if (z) {
        }
        return wk5Var;
    }

    @Override // cx6
    public final long h(long j, u3a u3aVar) {
        wk5[] wk5VarArr = this.L;
        int length = wk5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            wk5 wk5Var = wk5VarArr[i];
            if (wk5Var.R == 2) {
                tj5 tj5Var = wk5Var.d;
                sc3 sc3Var = tj5Var.g;
                int d = tj5Var.s.d();
                rk5[] rk5VarArr = tj5Var.e;
                gk5 b = (d >= rk5VarArr.length || d == -1) ? null : sc3Var.b(rk5VarArr[tj5Var.s.m()].b(), true);
                if (b != null) {
                    pr5 pr5Var = b.r;
                    if (!pr5Var.isEmpty()) {
                        long j2 = b.h - sc3Var.M;
                        long j3 = j - j2;
                        int d2 = jhc.d(pr5Var, Long.valueOf(j3), true);
                        long j4 = ((dk5) pr5Var.get(d2)).e;
                        return u3aVar.a(j3, j4, (!b.c || d2 == pr5Var.size() - 1) ? j4 : ((dk5) pr5Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // cx6
    public final void j() {
        for (wk5 wk5Var : this.K) {
            wk5Var.C();
            if (wk5Var.k0 && !wk5Var.U) {
                throw p28.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // cx6
    public final long k(long j) {
        wk5[] wk5VarArr = this.L;
        if (wk5VarArr.length > 0) {
            boolean F = wk5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                wk5[] wk5VarArr2 = this.L;
                if (i >= wk5VarArr2.length) {
                    break;
                }
                wk5VarArr2[i].F(j, F);
                i++;
            }
            if (F) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override // cx6
    public final void l(long j) {
        for (wk5 wk5Var : this.L) {
            if (wk5Var.T && !wk5Var.z()) {
                int length = wk5Var.M.length;
                for (int i = 0; i < length; i++) {
                    wk5Var.M[i].k(j, wk5Var.e0[i]);
                }
            }
        }
    }

    @Override // cx6
    public final long n() {
        return -9223372036854775807L;
    }

    @Override // cx6
    public final void o(bx6 bx6Var, long j) {
        String str;
        oc3 oc3Var;
        boolean z;
        Map map;
        wk5[] wk5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        pr5 pr5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.H = bx6Var;
        sc3 sc3Var = this.b;
        sc3Var.e.add(this);
        kk5 kk5Var = sc3Var.w;
        kk5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        pr5 c = sc3Var.c(0);
        c.getClass();
        pr5 c2 = sc3Var.c(2);
        c2.getClass();
        pr5 c3 = sc3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        oc3 oc3Var2 = this.a;
        boolean z4 = this.y;
        if (isEmpty) {
            str = "ID3";
            oc3Var = oc3Var2;
            z = z4;
            map = map3;
        } else {
            kq4 kq4Var = kk5Var.j;
            List list2 = kk5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                kq4 kq4Var2 = ((rk5) c.get(i6)).a.a;
                int i7 = kq4Var2.B;
                String str2 = kq4Var2.l;
                if (i7 > 0 || jhc.w(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (jhc.w(1, str2) != null) {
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
            rk5[] rk5VarArr = new rk5[i3];
            kq4[] kq4VarArr = new kq4[i3];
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
                    rk5 rk5Var = (rk5) c.get(i11);
                    rk5VarArr[i10] = rk5Var;
                    kq4VarArr[i10] = rk5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = kq4VarArr[0].l;
            int v = jhc.v(2, str3);
            int v2 = jhc.v(1, str3);
            boolean z6 = (v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0;
            z = z4;
            wk5 g = g("main", (z5 || v2 <= 0) ? 0 : 1, rk5VarArr, kq4VarArr, kq4Var, list3, map3, j);
            arrayList3.add(g);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    kq4[] kq4VarArr2 = new kq4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        kq4 kq4Var3 = kq4VarArr[i12];
                        kq4[] kq4VarArr3 = kq4VarArr;
                        String w = jhc.w(2, kq4Var3.l);
                        String d = pj7.d(w);
                        jq4 jq4Var = new jq4();
                        jq4Var.a = kq4Var3.a;
                        jq4Var.b = kq4Var3.b;
                        jq4Var.c = pr5.q(kq4Var3.c);
                        jq4Var.r = pj7.n(kq4Var3.s);
                        jq4Var.s = pj7.n(d);
                        jq4Var.k = w;
                        jq4Var.l = kq4Var3.m;
                        jq4Var.i = kq4Var3.i;
                        jq4Var.j = kq4Var3.j;
                        jq4Var.z = kq4Var3.A;
                        jq4Var.A = kq4Var3.B;
                        jq4Var.a(kq4Var3.F);
                        jq4Var.e = kq4Var3.e;
                        jq4Var.f = kq4Var3.f;
                        jq4Var.K = kq4Var3.L;
                        kq4VarArr2[i12] = new kq4(jq4Var);
                        i12++;
                        kq4VarArr = kq4VarArr3;
                        map3 = map3;
                    }
                    kq4[] kq4VarArr4 = kq4VarArr;
                    map = map3;
                    arrayList4.add(new w6c("main", kq4VarArr2));
                    if (v2 > 0 && (kq4Var != null || c2.isEmpty())) {
                        jq4 a = i(kq4VarArr4[0], kq4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new w6c("main:audio", new kq4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String j2 = mm9.j(i13, "main:cc:");
                            jq4 a2 = oc3Var2.e((kq4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new w6c(j2, new kq4(a2)));
                        }
                    }
                    oc3Var = oc3Var2;
                } else {
                    map = map3;
                    oc3Var = oc3Var2;
                    kq4[] kq4VarArr5 = new kq4[i3];
                    for (int i14 = 0; i14 < i3; i14++) {
                        kq4VarArr5[i14] = i(kq4VarArr[i14], kq4Var, true);
                    }
                    arrayList4.add(new w6c("main", kq4VarArr5));
                }
                jq4 jq4Var2 = new jq4();
                str = "ID3";
                jq4Var2.a = str;
                jq4Var2.s = pj7.n("application/id3");
                jq4Var2.m = "main";
                w6c w6cVar = new w6c("main:id3", new kq4(jq4Var2));
                arrayList4.add(w6cVar);
                g.D((w6c[]) arrayList4.toArray(new w6c[0]), arrayList4.indexOf(w6cVar));
            } else {
                map = map3;
                str = "ID3";
                oc3Var = oc3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i15 = 0;
        while (i15 < c2.size()) {
            String str4 = ((rk5) c2.get(i15)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i16 = 0; i16 < c2.size(); i16++) {
                    if (str4.equals(((rk5) c2.get(i16)).a.c)) {
                        rk5 rk5Var2 = (rk5) c2.get(i16);
                        kq4 kq4Var4 = rk5Var2.a.a;
                        arrayList5.add(rk5Var2);
                        arrayList6.add(kq4Var4);
                        z7 &= jhc.v(1, kq4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = jhc.a;
                arrayList = arrayList5;
                i2 = i15;
                pr5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                wk5 g2 = g(concat, 1, (rk5[]) arrayList5.toArray(new rk5[0]), (kq4[]) arrayList6.toArray(new kq4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(g2);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    jq4 jq4Var3 = new jq4();
                    jq4Var3.a = str;
                    jq4Var3.s = pj7.n("application/id3");
                    jq4Var3.m = concat;
                    g2.D(new w6c[]{new w6c(concat, (kq4[]) arrayList2.toArray(new kq4[0])), new w6c(concat2, new kq4(jq4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i15;
                pr5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i15 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = pr5Var;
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
            String str6 = ((rk5) c3.get(i17)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i18 = 0; i18 < c3.size(); i18++) {
                    if (str6.equals(((rk5) c3.get(i18)).a.c)) {
                        rk5 rk5Var3 = (rk5) c3.get(i18);
                        arrayList7.add(rk5Var3);
                        arrayList8.add(rk5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                kq4[] kq4VarArr6 = (kq4[]) arrayList8.toArray(new kq4[0]);
                String str7 = jhc.a;
                rk5[] rk5VarArr2 = (rk5[]) arrayList7.toArray(new rk5[0]);
                nr5 nr5Var = pr5.b;
                i = i17;
                wk5 g3 = g(concat3, 3, rk5VarArr2, kq4VarArr6, null, ce9.e, map4, j);
                arrayList3.add(g3);
                int length = kq4VarArr6.length;
                kq4[] kq4VarArr7 = new kq4[length];
                for (int i19 = 0; i19 < length; i19++) {
                    kq4VarArr7[i19] = oc3Var.e(kq4VarArr6[i19]);
                }
                g3.D(new w6c[]{new w6c(concat3, kq4VarArr7)}, new int[0]);
            } else {
                i = i17;
            }
            i17 = i + 1;
        }
        wk5[] wk5VarArr2 = (wk5[]) arrayList3.toArray(new wk5[0]);
        this.K = wk5VarArr2;
        this.I = wk5VarArr2.length;
        int i20 = 0;
        while (true) {
            int i21 = this.M;
            wk5VarArr = this.K;
            if (i20 >= i21) {
                break;
            }
            wk5VarArr[i20].d.m = true;
            i20++;
        }
        for (wk5 wk5Var : wk5VarArr) {
            if (!wk5Var.U) {
                ce6 ce6Var = new ce6();
                ce6Var.a = wk5Var.g0;
                wk5Var.r(new de6(ce6Var));
            }
        }
        this.L = this.K;
    }

    @Override // cx6
    public final x6c q() {
        x6c x6cVar = this.J;
        x6cVar.getClass();
        return x6cVar;
    }

    @Override // fda
    public final boolean r(de6 de6Var) {
        if (this.J != null) {
            return this.N.r(de6Var);
        }
        for (wk5 wk5Var : this.K) {
            if (!wk5Var.U) {
                ce6 ce6Var = new ce6();
                ce6Var.a = wk5Var.g0;
                wk5Var.r(new de6(ce6Var));
            }
        }
        return false;
    }

    @Override // fda
    public final long s() {
        return this.N.s();
    }

    @Override // fda
    public final void t(long j) {
        this.N.t(j);
    }

    @Override // cx6
    public final void d() {
    }
}
