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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class wj5 implements bx6, ok5 {
    public final boolean E;
    public final yk8 F;
    public final th4 G = new th4((Object) this, (byte) 9);
    public ax6 H;
    public int I;
    public z6c J;
    public vk5[] K;
    public vk5[] L;
    public int M;
    public hs2 N;
    public final long O;
    public final oc3 a;
    public final sc3 b;
    public final l25 c;
    public final a8c d;
    public final ws3 e;
    public final ts3 f;
    public final rcf h;
    public final jp n;
    public final u07 r;
    public final IdentityHashMap s;
    public final xm8 w;
    public final dk7 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public wj5(oc3 oc3Var, sc3 sc3Var, l25 l25Var, a8c a8cVar, ws3 ws3Var, ts3 ts3Var, rcf rcfVar, jp jpVar, u07 u07Var, dk7 dk7Var, boolean z, int i, yk8 yk8Var) {
        this.a = oc3Var;
        this.b = sc3Var;
        this.c = l25Var;
        this.d = a8cVar;
        this.e = ws3Var;
        this.f = ts3Var;
        this.h = rcfVar;
        this.n = jpVar;
        this.r = u07Var;
        this.x = dk7Var;
        this.y = z;
        this.E = i;
        this.F = yk8Var;
        dk7Var.getClass();
        mr5 mr5Var = or5.b;
        de9 de9Var = de9.e;
        this.N = new hs2(de9Var, de9Var);
        this.s = new IdentityHashMap();
        this.w = new xm8((byte) 22);
        this.K = new vk5[0];
        this.L = new vk5[0];
        this.O = Long.MIN_VALUE;
    }

    public static jq4 i(jq4 jq4Var, jq4 jq4Var2, boolean z) {
        gj7 gj7Var;
        int i;
        String str;
        String str2;
        or5 or5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        mr5 mr5Var = or5.b;
        de9 de9Var = de9.e;
        int i5 = -1;
        if (jq4Var2 != null) {
            str2 = jq4Var2.l;
            gj7Var = jq4Var2.m;
            i2 = jq4Var2.N;
            i = jq4Var2.e;
            i3 = jq4Var2.f;
            str = jq4Var2.d;
            str3 = jq4Var2.b;
            or5Var = jq4Var2.c;
        } else {
            String w = mhc.w(1, jq4Var.l);
            gj7Var = jq4Var.m;
            if (z) {
                i2 = jq4Var.N;
                i = jq4Var.e;
                i3 = jq4Var.f;
                str = jq4Var.d;
                str3 = jq4Var.b;
                str2 = w;
                or5Var = jq4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                or5Var = de9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = pj7.d(str2);
        if (z) {
            int i6 = jq4Var.i;
            i5 = jq4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        iq4 iq4Var = new iq4();
        iq4Var.a = jq4Var.a;
        iq4Var.b = str3;
        iq4Var.c = or5.q(or5Var);
        iq4Var.r = pj7.n(jq4Var.s);
        iq4Var.s = pj7.n(d);
        iq4Var.k = str2;
        iq4Var.l = gj7Var;
        iq4Var.i = i4;
        iq4Var.j = i5;
        iq4Var.M = i2;
        iq4Var.e = i;
        iq4Var.f = i3;
        iq4Var.d = str;
        return new jq4(iq4Var);
    }

    @Override // ok5
    public final void a() {
        for (vk5 vk5Var : this.K) {
            u07 u07Var = vk5Var.s;
            sj5 sj5Var = vk5Var.d;
            ArrayList arrayList = vk5Var.E;
            if (!arrayList.isEmpty()) {
                vj5 vj5Var = (vj5) awe.b(arrayList);
                int c = sj5Var.c(vj5Var);
                int i = vj5Var.F;
                char c2 = 1;
                if (c == 1) {
                    if (!vj5Var.h()) {
                        y1f.p(i != -1);
                        fk5 b = sj5Var.g.b(vj5Var.y, false);
                        b.getClass();
                        or5 or5Var = b.r;
                        int i2 = (int) (vj5Var.s - b.k);
                        vj5Var.b0 = i2 < 0 ? 0L : ((ak5) (i2 < or5Var.size() ? ((ck5) or5Var.get(i2)).y : b.s).get(i)).c;
                    }
                } else if (c == 0) {
                    vk5Var.I.post(new tj5(vk5Var, vj5Var, c2 == true ? 1 : 0));
                } else if (c == 2 && !vk5Var.k0 && u07Var.Z()) {
                    u07Var.w();
                }
            }
        }
        this.H.z(this);
    }

    @Override // ok5
    public final boolean b(Uri uri, dd ddVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        md6 md6Var;
        int u;
        vk5[] vk5VarArr = this.K;
        int length = vk5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            vk5 vk5Var = vk5VarArr[i2];
            sj5 sj5Var = vk5Var.d;
            qk5[] qk5VarArr = sj5Var.e;
            HashMap hashMap = sj5Var.g.d;
            int length2 = qk5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                qk5 qk5Var = qk5VarArr[i3];
                rc3 rc3Var = (rc3) hashMap.get(uri);
                if (qk5Var.equals(rc3Var != null ? rc3Var.a : null)) {
                    if (z) {
                        md6Var = null;
                    } else {
                        ld6 a = sj5Var.a(uri);
                        vk5Var.r.getClass();
                        md6Var = rcf.u3(a, ddVar);
                    }
                    sj5Var.p = uri;
                    if (md6Var != null) {
                        byte b = md6Var.a;
                        uj5 uj5Var = sj5Var.h;
                        if (uj5Var == null || !uj5Var.k) {
                            uj5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = md6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (uj5Var != null) {
                                sj5Var.s.f();
                                z3 = uj5Var.a(j);
                            } else {
                                rc3 rc3Var2 = (rc3) hashMap.get(uri);
                                if (rc3Var2 != null) {
                                    z3 = rc3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                rmb.g(nm9.j(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= qk5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                qk5 qk5Var2 = qk5VarArr[i4];
                                z2 = z5;
                                rc3 rc3Var3 = (rc3) hashMap.get(uri);
                                if (qk5Var2.equals(rc3Var3 != null ? rc3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = sj5Var.s.u(i4)) != -1 && sj5Var.s.p(u, j)) {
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
    @Override // bx6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(k84[] k84VarArr, boolean[] zArr, ux9[] ux9VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        ux9[] ux9VarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        sj5 sj5Var;
        int i;
        int i2;
        ux9[] ux9VarArr3;
        int i3;
        int[] iArr2;
        vk5[] vk5VarArr;
        vk5 vk5Var;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        ?? r10;
        int i7;
        k84[] k84VarArr2;
        int[] iArr3 = new int[k84VarArr.length];
        int[] iArr4 = new int[k84VarArr.length];
        int i8 = 0;
        while (true) {
            int length = k84VarArr.length;
            identityHashMap = this.s;
            if (i8 >= length) {
                break;
            }
            ux9 ux9Var = ux9VarArr[i8];
            iArr3[i8] = ux9Var == null ? -1 : ((Integer) identityHashMap.get(ux9Var)).intValue();
            iArr4[i8] = -1;
            k84 k84Var = k84VarArr[i8];
            if (k84Var != null) {
                y6c c = k84Var.c();
                int i9 = 0;
                while (true) {
                    vk5[] vk5VarArr2 = this.K;
                    if (i9 < vk5VarArr2.length) {
                        vk5 vk5Var2 = vk5VarArr2[i9];
                        vk5Var2.g();
                        if (vk5Var2.Z.b(c) != -1) {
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
        int length2 = k84VarArr.length;
        ux9[] ux9VarArr4 = new ux9[length2];
        int length3 = k84VarArr.length;
        ux9[] ux9VarArr5 = new ux9[length3];
        int length4 = k84VarArr.length;
        k84[] k84VarArr3 = new k84[length4];
        boolean z5 = false;
        vk5[] vk5VarArr3 = new vk5[this.K.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.K.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                ux9VarArr2 = ux9VarArr4;
                if (r7 >= k84VarArr.length) {
                    break;
                }
                ux9VarArr5[r7] = iArr3[r7] == i11 ? ux9VarArr[r7] : null;
                k84VarArr3[r7] = iArr4[r7] == i11 ? k84VarArr[r7] : null;
                ux9VarArr4 = ux9VarArr2;
                r7++;
            }
            vk5 vk5Var3 = this.K[i11];
            u07 u07Var = vk5Var3.s;
            int i14 = i11;
            sj5 sj5Var2 = vk5Var3.d;
            qk5[] qk5VarArr = sj5Var2.e;
            sc3 sc3Var = sj5Var2.g;
            ArrayList arrayList = vk5Var3.E;
            vk5Var3.g();
            int i15 = vk5Var3.V;
            ?? r29 = ux9VarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                rk5 rk5Var = (rk5) r29[r72];
                if (rk5Var == null || (k84VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    k84VarArr2 = k84VarArr3;
                } else {
                    i7 = r72;
                    vk5Var3.V--;
                    k84VarArr2 = k84VarArr3;
                    if (rk5Var.c != -1) {
                        vk5 vk5Var4 = rk5Var.b;
                        int i16 = rk5Var.a;
                        vk5Var4.g();
                        vk5Var4.b0.getClass();
                        int i17 = vk5Var4.b0[i16];
                        if (i17 >= 0) {
                            y1f.p(vk5Var4.e0[i17]);
                            vk5Var4.e0[i17] = z5;
                        }
                        rk5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                k84VarArr3 = k84VarArr2;
                r72 = i7 + 1;
            }
            k84[] k84VarArr4 = k84VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!vk5Var3.j0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                k84 k84Var2 = sj5Var2.s;
                boolean z8 = z;
                k84 k84Var3 = k84Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    k84 k84Var4 = k84VarArr4[i18];
                    int i19 = length4;
                    if (k84Var4 != null) {
                        boolean z9 = z8;
                        int b = vk5Var3.Z.b(k84Var4.c());
                        if (b == vk5Var3.c0) {
                            Uri b2 = qk5VarArr[sj5Var2.s.m()].b();
                            rc3 rc3Var = (rc3) sc3Var.d.get(b2);
                            if (rc3Var != null) {
                                HashMap hashMap = rc3Var.b;
                                y1f.p(hashMap.containsKey(b2));
                                qc3 qc3Var = (qc3) hashMap.get(b2);
                                qc3Var.getClass();
                                qc3Var.x = z5;
                            }
                            sj5Var2.s = k84Var4;
                            k84Var3 = k84Var4;
                        }
                        if (r29[i18] == 0) {
                            vk5Var3.V++;
                            rk5 rk5Var2 = new rk5(vk5Var3, b);
                            r29[i18] = rk5Var2;
                            zArr2[i18] = z7;
                            if (vk5Var3.b0 != null) {
                                rk5Var2.b();
                                int i20 = vk5Var3.b0[b];
                                if (!z9 && i20 >= 0) {
                                    uk5 uk5Var = vk5Var3.M[i20];
                                    z8 = (uk5Var.v() == 0 || uk5Var.J(j, z7)) ? false : true;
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
                if (vk5Var3.V != 0) {
                    Uri b3 = qk5VarArr[sj5Var2.s.m()].b();
                    rc3 rc3Var2 = (rc3) sc3Var.d.get(b3);
                    if (rc3Var2 != null) {
                        HashMap hashMap2 = rc3Var2.b;
                        y1f.p(hashMap2.containsKey(b3));
                        qc3 qc3Var2 = (qc3) hashMap2.get(b3);
                        qc3Var2.getClass();
                        qc3Var2.x = false;
                    }
                    sj5Var2.o = null;
                    vk5Var3.X = null;
                    vk5Var3.i0 = true;
                    arrayList.clear();
                    if (u07Var.Z()) {
                        if (vk5Var3.T) {
                            for (uk5 uk5Var2 : vk5Var3.M) {
                                uk5Var2.l();
                            }
                        }
                        u07Var.w();
                    } else {
                        vk5Var3.E();
                    }
                    sj5Var = sj5Var2;
                    i4 = i10;
                    i2 = i13;
                    ux9VarArr3 = ux9VarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    vk5VarArr = vk5VarArr3;
                    vk5Var = vk5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(k84Var3, k84Var2)) {
                        sj5Var = sj5Var2;
                        i = i10;
                        i2 = i13;
                        ux9VarArr3 = ux9VarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        vk5VarArr = vk5VarArr3;
                        vk5Var = vk5Var3;
                    } else {
                        if (vk5Var3.j0) {
                            sj5Var = sj5Var2;
                            i = i10;
                            i2 = i13;
                            ux9VarArr3 = ux9VarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            vk5VarArr = vk5VarArr3;
                            vk5Var = vk5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            vj5 x = vk5Var3.x();
                            long j3 = j2;
                            lp6[] b4 = sj5Var2.b(x, j);
                            sj5Var = sj5Var2;
                            List list = vk5Var3.F;
                            i = i10;
                            i2 = i13;
                            ux9VarArr3 = ux9VarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            vk5VarArr = vk5VarArr3;
                            vk5Var = vk5Var3;
                            k84 k84Var5 = k84Var3;
                            k84Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        vk5Var.i0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            vk5Var.F(j, z3);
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
                ArrayList arrayList2 = vk5Var.J;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((rk5) r8);
                    }
                }
                vk5Var.j0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < k84VarArr.length) {
                    ?? r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = ux9VarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = ux9VarArr3;
                        if (iArr[i6] == i23) {
                            y1f.p(r82 == 0);
                        }
                    }
                    i6++;
                    ux9VarArr3 = r10;
                    i3 = i23;
                }
                ux9[] ux9VarArr6 = ux9VarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    vk5VarArr[i25] = vk5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        sj5Var.m = true;
                        if (!z2) {
                            vk5[] vk5VarArr4 = this.L;
                            if (vk5VarArr4.length != 0 && vk5Var == vk5VarArr4[0]) {
                            }
                        }
                        ((SparseArray) this.w.b).clear();
                        z6 = true;
                    } else {
                        sj5Var.m = i24 < this.M;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                vk5VarArr3 = vk5VarArr;
                ux9VarArr5 = r29;
                k84VarArr3 = k84VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                ux9VarArr4 = ux9VarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            k84 k84Var22 = sj5Var2.s;
            boolean z82 = z;
            k84 k84Var32 = k84Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (vk5Var3.V != 0) {
            }
            ArrayList arrayList22 = vk5Var.J;
            arrayList22.clear();
            while (i5 < i4) {
            }
            vk5Var.j0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < k84VarArr.length) {
            }
            ux9[] ux9VarArr62 = ux9VarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            vk5VarArr3 = vk5VarArr;
            ux9VarArr5 = r29;
            k84VarArr3 = k84VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            ux9VarArr4 = ux9VarArr62;
            length4 = i212;
        }
        boolean z12 = z5;
        System.arraycopy(ux9VarArr4, z12 ? 1 : 0, ux9VarArr, z12 ? 1 : 0, length2);
        vk5[] vk5VarArr5 = (vk5[]) mhc.V(i12, vk5VarArr3);
        this.L = vk5VarArr5;
        de9 r = or5.r(vk5VarArr5);
        AbstractList b5 = mye.b(r, new b41((byte) 8));
        this.x.getClass();
        this.N = new hs2(r, b5);
        return j;
    }

    @Override // gda
    public final long e() {
        return this.N.e();
    }

    @Override // gda
    public final boolean f() {
        return this.N.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vk5 g(String str, int i, qk5[] qk5VarArr, jq4[] jq4VarArr, jq4 jq4Var, List list, Map map, long j) {
        boolean z;
        vk5 vk5Var = new vk5(str, i, this.G, new sj5(this.a, this.b, qk5VarArr, jq4VarArr, this.c, this.d, this.w, list, this.F), map, this.r, j, jq4Var, this.e, this.f, this.h, this.n, this.E ? 1 : 0, null);
        boolean z2 = vk5Var.k0;
        long j2 = this.O;
        if (z2) {
            long j3 = vk5Var.l0;
            if (j3 != Long.MIN_VALUE && (j2 == Long.MIN_VALUE || j2 > j3)) {
                z = true;
                vk5Var.l0 = j2;
                if (vk5Var.T) {
                    for (uk5 uk5Var : vk5Var.M) {
                        uk5Var.K(j2);
                    }
                }
                if (z) {
                    vk5Var.k0 = false;
                    vk5Var.c.z(vk5Var);
                }
                return vk5Var;
            }
        }
        z = false;
        vk5Var.l0 = j2;
        if (vk5Var.T) {
        }
        if (z) {
        }
        return vk5Var;
    }

    @Override // bx6
    public final long h(long j, v3a v3aVar) {
        vk5[] vk5VarArr = this.L;
        int length = vk5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            vk5 vk5Var = vk5VarArr[i];
            if (vk5Var.R == 2) {
                sj5 sj5Var = vk5Var.d;
                sc3 sc3Var = sj5Var.g;
                int d = sj5Var.s.d();
                qk5[] qk5VarArr = sj5Var.e;
                fk5 b = (d >= qk5VarArr.length || d == -1) ? null : sc3Var.b(qk5VarArr[sj5Var.s.m()].b(), true);
                if (b != null) {
                    or5 or5Var = b.r;
                    if (!or5Var.isEmpty()) {
                        long j2 = b.h - sc3Var.M;
                        long j3 = j - j2;
                        int d2 = mhc.d(or5Var, Long.valueOf(j3), true);
                        long j4 = ((ck5) or5Var.get(d2)).e;
                        return v3aVar.a(j3, j4, (!b.c || d2 == or5Var.size() - 1) ? j4 : ((ck5) or5Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // bx6
    public final void j() {
        for (vk5 vk5Var : this.K) {
            vk5Var.C();
            if (vk5Var.k0 && !vk5Var.U) {
                throw q28.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // bx6
    public final long k(long j) {
        vk5[] vk5VarArr = this.L;
        if (vk5VarArr.length > 0) {
            boolean F = vk5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                vk5[] vk5VarArr2 = this.L;
                if (i >= vk5VarArr2.length) {
                    break;
                }
                vk5VarArr2[i].F(j, F);
                i++;
            }
            if (F) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override // bx6
    public final void l(long j) {
        for (vk5 vk5Var : this.L) {
            if (vk5Var.T && !vk5Var.z()) {
                int length = vk5Var.M.length;
                for (int i = 0; i < length; i++) {
                    vk5Var.M[i].k(j, vk5Var.e0[i]);
                }
            }
        }
    }

    @Override // bx6
    public final long n() {
        return -9223372036854775807L;
    }

    @Override // bx6
    public final void o(ax6 ax6Var, long j) {
        String str;
        oc3 oc3Var;
        boolean z;
        Map map;
        vk5[] vk5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        or5 or5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.H = ax6Var;
        sc3 sc3Var = this.b;
        sc3Var.e.add(this);
        jk5 jk5Var = sc3Var.w;
        jk5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        or5 c = sc3Var.c(0);
        c.getClass();
        or5 c2 = sc3Var.c(2);
        c2.getClass();
        or5 c3 = sc3Var.c(3);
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
            jq4 jq4Var = jk5Var.j;
            List list2 = jk5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                jq4 jq4Var2 = ((qk5) c.get(i6)).a.a;
                int i7 = jq4Var2.B;
                String str2 = jq4Var2.l;
                if (i7 > 0 || mhc.w(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (mhc.w(1, str2) != null) {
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
            qk5[] qk5VarArr = new qk5[i3];
            jq4[] jq4VarArr = new jq4[i3];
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
                    qk5 qk5Var = (qk5) c.get(i11);
                    qk5VarArr[i10] = qk5Var;
                    jq4VarArr[i10] = qk5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = jq4VarArr[0].l;
            int v = mhc.v(2, str3);
            int v2 = mhc.v(1, str3);
            boolean z6 = (v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0;
            z = z4;
            vk5 g = g("main", (z5 || v2 <= 0) ? 0 : 1, qk5VarArr, jq4VarArr, jq4Var, list3, map3, j);
            arrayList3.add(g);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    jq4[] jq4VarArr2 = new jq4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        jq4 jq4Var3 = jq4VarArr[i12];
                        jq4[] jq4VarArr3 = jq4VarArr;
                        String w = mhc.w(2, jq4Var3.l);
                        String d = pj7.d(w);
                        iq4 iq4Var = new iq4();
                        iq4Var.a = jq4Var3.a;
                        iq4Var.b = jq4Var3.b;
                        iq4Var.c = or5.q(jq4Var3.c);
                        iq4Var.r = pj7.n(jq4Var3.s);
                        iq4Var.s = pj7.n(d);
                        iq4Var.k = w;
                        iq4Var.l = jq4Var3.m;
                        iq4Var.i = jq4Var3.i;
                        iq4Var.j = jq4Var3.j;
                        iq4Var.z = jq4Var3.A;
                        iq4Var.A = jq4Var3.B;
                        iq4Var.a(jq4Var3.F);
                        iq4Var.e = jq4Var3.e;
                        iq4Var.f = jq4Var3.f;
                        iq4Var.K = jq4Var3.L;
                        jq4VarArr2[i12] = new jq4(iq4Var);
                        i12++;
                        jq4VarArr = jq4VarArr3;
                        map3 = map3;
                    }
                    jq4[] jq4VarArr4 = jq4VarArr;
                    map = map3;
                    arrayList4.add(new y6c("main", jq4VarArr2));
                    if (v2 > 0 && (jq4Var != null || c2.isEmpty())) {
                        iq4 a = i(jq4VarArr4[0], jq4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new y6c("main:audio", new jq4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String j2 = nm9.j(i13, "main:cc:");
                            iq4 a2 = oc3Var2.e((jq4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new y6c(j2, new jq4(a2)));
                        }
                    }
                    oc3Var = oc3Var2;
                } else {
                    map = map3;
                    oc3Var = oc3Var2;
                    jq4[] jq4VarArr5 = new jq4[i3];
                    for (int i14 = 0; i14 < i3; i14++) {
                        jq4VarArr5[i14] = i(jq4VarArr[i14], jq4Var, true);
                    }
                    arrayList4.add(new y6c("main", jq4VarArr5));
                }
                iq4 iq4Var2 = new iq4();
                str = "ID3";
                iq4Var2.a = str;
                iq4Var2.s = pj7.n("application/id3");
                iq4Var2.m = "main";
                y6c y6cVar = new y6c("main:id3", new jq4(iq4Var2));
                arrayList4.add(y6cVar);
                g.D((y6c[]) arrayList4.toArray(new y6c[0]), arrayList4.indexOf(y6cVar));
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
            String str4 = ((qk5) c2.get(i15)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i16 = 0; i16 < c2.size(); i16++) {
                    if (str4.equals(((qk5) c2.get(i16)).a.c)) {
                        qk5 qk5Var2 = (qk5) c2.get(i16);
                        jq4 jq4Var4 = qk5Var2.a.a;
                        arrayList5.add(qk5Var2);
                        arrayList6.add(jq4Var4);
                        z7 &= mhc.v(1, jq4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = mhc.a;
                arrayList = arrayList5;
                i2 = i15;
                or5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                vk5 g2 = g(concat, 1, (qk5[]) arrayList5.toArray(new qk5[0]), (jq4[]) arrayList6.toArray(new jq4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(g2);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    iq4 iq4Var3 = new iq4();
                    iq4Var3.a = str;
                    iq4Var3.s = pj7.n("application/id3");
                    iq4Var3.m = concat;
                    g2.D(new y6c[]{new y6c(concat, (jq4[]) arrayList2.toArray(new jq4[0])), new y6c(concat2, new jq4(iq4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i15;
                or5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i15 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = or5Var;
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
            String str6 = ((qk5) c3.get(i17)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i18 = 0; i18 < c3.size(); i18++) {
                    if (str6.equals(((qk5) c3.get(i18)).a.c)) {
                        qk5 qk5Var3 = (qk5) c3.get(i18);
                        arrayList7.add(qk5Var3);
                        arrayList8.add(qk5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                jq4[] jq4VarArr6 = (jq4[]) arrayList8.toArray(new jq4[0]);
                String str7 = mhc.a;
                qk5[] qk5VarArr2 = (qk5[]) arrayList7.toArray(new qk5[0]);
                mr5 mr5Var = or5.b;
                i = i17;
                vk5 g3 = g(concat3, 3, qk5VarArr2, jq4VarArr6, null, de9.e, map4, j);
                arrayList3.add(g3);
                int length = jq4VarArr6.length;
                jq4[] jq4VarArr7 = new jq4[length];
                for (int i19 = 0; i19 < length; i19++) {
                    jq4VarArr7[i19] = oc3Var.e(jq4VarArr6[i19]);
                }
                g3.D(new y6c[]{new y6c(concat3, jq4VarArr7)}, new int[0]);
            } else {
                i = i17;
            }
            i17 = i + 1;
        }
        vk5[] vk5VarArr2 = (vk5[]) arrayList3.toArray(new vk5[0]);
        this.K = vk5VarArr2;
        this.I = vk5VarArr2.length;
        int i20 = 0;
        while (true) {
            int i21 = this.M;
            vk5VarArr = this.K;
            if (i20 >= i21) {
                break;
            }
            vk5VarArr[i20].d.m = true;
            i20++;
        }
        for (vk5 vk5Var : vk5VarArr) {
            if (!vk5Var.U) {
                be6 be6Var = new be6();
                be6Var.a = vk5Var.g0;
                vk5Var.r(new ce6(be6Var));
            }
        }
        this.L = this.K;
    }

    @Override // bx6
    public final z6c q() {
        z6c z6cVar = this.J;
        z6cVar.getClass();
        return z6cVar;
    }

    @Override // gda
    public final boolean r(ce6 ce6Var) {
        if (this.J != null) {
            return this.N.r(ce6Var);
        }
        for (vk5 vk5Var : this.K) {
            if (!vk5Var.U) {
                be6 be6Var = new be6();
                be6Var.a = vk5Var.g0;
                vk5Var.r(new ce6(be6Var));
            }
        }
        return false;
    }

    @Override // gda
    public final long s() {
        return this.N.s();
    }

    @Override // gda
    public final void t(long j) {
        this.N.t(j);
    }

    @Override // bx6
    public final void d() {
    }
}
