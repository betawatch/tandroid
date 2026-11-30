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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vh5 implements bv6, ni5 {
    public final boolean E;
    public final ki8 F;
    public final hk4 G = new hk4((Object) this, (byte) 7);
    public av6 H;
    public int I;
    public l4c J;
    public ui5[] K;
    public ui5[] L;
    public int M;
    public nr2 N;
    public final long O;
    public final rb3 a;
    public final vb3 b;
    public final wbd c;
    public final m5c d;
    public final zr3 e;
    public final wr3 f;
    public final w9f h;
    public final kp n;
    public final vy6 r;
    public final IdentityHashMap s;
    public final us8 w;
    public final zh7 x;
    public final boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public vh5(rb3 rb3Var, vb3 vb3Var, wbd wbdVar, m5c m5cVar, zr3 zr3Var, wr3 wr3Var, w9f w9fVar, kp kpVar, vy6 vy6Var, zh7 zh7Var, boolean z, int i, ki8 ki8Var) {
        this.a = rb3Var;
        this.b = vb3Var;
        this.c = wbdVar;
        this.d = m5cVar;
        this.e = zr3Var;
        this.f = wr3Var;
        this.h = w9fVar;
        this.n = kpVar;
        this.r = vy6Var;
        this.x = zh7Var;
        this.y = z;
        this.E = i;
        this.F = ki8Var;
        zh7Var.getClass();
        mp5 mp5Var = op5.b;
        rb9 rb9Var = rb9.e;
        this.N = new nr2(rb9Var, rb9Var);
        this.s = new IdentityHashMap();
        this.w = new us8((byte) 22);
        this.K = new ui5[0];
        this.L = new ui5[0];
        this.O = Long.MIN_VALUE;
    }

    public static ip4 g(ip4 ip4Var, ip4 ip4Var2, boolean z) {
        ch7 ch7Var;
        int i;
        String str;
        String str2;
        op5 op5Var;
        int i2;
        int i3;
        String str3;
        int i4;
        mp5 mp5Var = op5.b;
        rb9 rb9Var = rb9.e;
        int i5 = -1;
        if (ip4Var2 != null) {
            str2 = ip4Var2.l;
            ch7Var = ip4Var2.m;
            i2 = ip4Var2.N;
            i = ip4Var2.e;
            i3 = ip4Var2.f;
            str = ip4Var2.d;
            str3 = ip4Var2.b;
            op5Var = ip4Var2.c;
        } else {
            String w = xec.w(1, ip4Var.l);
            ch7Var = ip4Var.m;
            if (z) {
                i2 = ip4Var.N;
                i = ip4Var.e;
                i3 = ip4Var.f;
                str = ip4Var.d;
                str3 = ip4Var.b;
                str2 = w;
                op5Var = ip4Var.c;
            } else {
                i = 0;
                str = null;
                str2 = w;
                op5Var = rb9Var;
                i2 = -1;
                i3 = 0;
                str3 = null;
            }
        }
        String d = lh7.d(str2);
        if (z) {
            int i6 = ip4Var.i;
            i5 = ip4Var.j;
            i4 = i6;
        } else {
            i4 = -1;
        }
        hp4 hp4Var = new hp4();
        hp4Var.a = ip4Var.a;
        hp4Var.b = str3;
        hp4Var.c = op5.q(op5Var);
        hp4Var.r = lh7.n(ip4Var.s);
        hp4Var.s = lh7.n(d);
        hp4Var.k = str2;
        hp4Var.l = ch7Var;
        hp4Var.i = i4;
        hp4Var.j = i5;
        hp4Var.M = i2;
        hp4Var.e = i;
        hp4Var.f = i3;
        hp4Var.d = str;
        return new ip4(hp4Var);
    }

    @Override // ni5
    public final void a() {
        for (ui5 ui5Var : this.K) {
            vy6 vy6Var = ui5Var.s;
            rh5 rh5Var = ui5Var.d;
            ArrayList arrayList = ui5Var.E;
            if (!arrayList.isEmpty()) {
                uh5 uh5Var = (uh5) ate.b(arrayList);
                int c = rh5Var.c(uh5Var);
                int i = uh5Var.F;
                char c2 = 1;
                if (c == 1) {
                    if (!uh5Var.h()) {
                        yye.p(i != -1);
                        ei5 b = rh5Var.g.b(uh5Var.y, false);
                        b.getClass();
                        op5 op5Var = b.r;
                        int i2 = (int) (uh5Var.s - b.k);
                        uh5Var.b0 = i2 < 0 ? 0L : ((zh5) (i2 < op5Var.size() ? ((bi5) op5Var.get(i2)).y : b.s).get(i)).c;
                    }
                } else if (c == 0) {
                    ui5Var.I.post(new sh5(ui5Var, uh5Var, c2 == true ? 1 : 0));
                } else if (c == 2 && !ui5Var.k0 && vy6Var.Z()) {
                    vy6Var.u();
                }
            }
        }
        this.H.f(this);
    }

    @Override // ni5
    public final boolean b(Uri uri, dd ddVar, boolean z) {
        int i;
        boolean z2;
        boolean z3;
        lb6 lb6Var;
        int u;
        ui5[] ui5VarArr = this.K;
        int length = ui5VarArr.length;
        int i2 = 0;
        boolean z4 = false;
        while (i2 < length) {
            ui5 ui5Var = ui5VarArr[i2];
            rh5 rh5Var = ui5Var.d;
            pi5[] pi5VarArr = rh5Var.e;
            HashMap hashMap = rh5Var.g.d;
            int length2 = pi5VarArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length2) {
                    break;
                }
                pi5 pi5Var = pi5VarArr[i3];
                ub3 ub3Var = (ub3) hashMap.get(uri);
                if (pi5Var.equals(ub3Var != null ? ub3Var.a : null)) {
                    if (z) {
                        lb6Var = null;
                    } else {
                        kb6 a = rh5Var.a(uri);
                        ui5Var.r.getClass();
                        lb6Var = w9f.u3(a, ddVar);
                    }
                    rh5Var.p = uri;
                    if (lb6Var != null) {
                        byte b = lb6Var.a;
                        th5 th5Var = rh5Var.h;
                        if (th5Var == null || !th5Var.k) {
                            th5Var = null;
                        }
                        i = i2;
                        boolean z5 = false;
                        long j = lb6Var.b;
                        if (b == 1) {
                            z2 = false;
                            if (th5Var != null) {
                                rh5Var.s.f();
                                z3 = th5Var.a(j);
                            } else {
                                ub3 ub3Var2 = (ub3) hashMap.get(uri);
                                if (ub3Var2 != null) {
                                    z3 = ub3Var2.a(j, uri, null);
                                }
                            }
                        } else {
                            if (b != 2) {
                                wtb.i(ck9.k(b, "Invalid fallback selection type: "));
                                return false;
                            }
                            int i4 = 0;
                            while (true) {
                                if (i4 >= pi5VarArr.length) {
                                    z2 = z5;
                                    i4 = -1;
                                    break;
                                }
                                pi5 pi5Var2 = pi5VarArr[i4];
                                z2 = z5;
                                ub3 ub3Var3 = (ub3) hashMap.get(uri);
                                if (pi5Var2.equals(ub3Var3 != null ? ub3Var3.a : null)) {
                                    break;
                                }
                                i4++;
                                z5 = z2;
                            }
                            if (i4 != -1 && (u = rh5Var.s.u(i4)) != -1 && rh5Var.s.p(u, j)) {
                                ub3 ub3Var4 = (ub3) hashMap.get(uri);
                                if (ub3Var4 != null ? ub3Var4.a(j, uri, null) : z2) {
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
        this.H.f(this);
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
    @Override // bv6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long c(n74[] n74VarArr, boolean[] zArr, jv9[] jv9VarArr, boolean[] zArr2, long j) {
        IdentityHashMap identityHashMap;
        jv9[] jv9VarArr2;
        int[] iArr;
        boolean z;
        ?? r9;
        rh5 rh5Var;
        int i;
        int i2;
        jv9[] jv9VarArr3;
        int i3;
        int[] iArr2;
        ui5[] ui5VarArr;
        ui5 ui5Var;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        int i6;
        boolean z4;
        ?? r10;
        int i7;
        n74[] n74VarArr2;
        int[] iArr3 = new int[n74VarArr.length];
        int[] iArr4 = new int[n74VarArr.length];
        int i8 = 0;
        while (true) {
            int length = n74VarArr.length;
            identityHashMap = this.s;
            if (i8 >= length) {
                break;
            }
            jv9 jv9Var = jv9VarArr[i8];
            iArr3[i8] = jv9Var == null ? -1 : ((Integer) identityHashMap.get(jv9Var)).intValue();
            iArr4[i8] = -1;
            n74 n74Var = n74VarArr[i8];
            if (n74Var != null) {
                k4c c = n74Var.c();
                int i9 = 0;
                while (true) {
                    ui5[] ui5VarArr2 = this.K;
                    if (i9 < ui5VarArr2.length) {
                        ui5 ui5Var2 = ui5VarArr2[i9];
                        ui5Var2.g();
                        if (ui5Var2.Z.b(c) != -1) {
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
        int length2 = n74VarArr.length;
        jv9[] jv9VarArr4 = new jv9[length2];
        int length3 = n74VarArr.length;
        jv9[] jv9VarArr5 = new jv9[length3];
        int length4 = n74VarArr.length;
        n74[] n74VarArr3 = new n74[length4];
        boolean z5 = false;
        ui5[] ui5VarArr3 = new ui5[this.K.length];
        int i10 = length3;
        int i11 = 0;
        int i12 = 0;
        boolean z6 = false;
        while (i11 < this.K.length) {
            int i13 = length2;
            ?? r7 = z5;
            while (true) {
                jv9VarArr2 = jv9VarArr4;
                if (r7 >= n74VarArr.length) {
                    break;
                }
                jv9VarArr5[r7] = iArr3[r7] == i11 ? jv9VarArr[r7] : null;
                n74VarArr3[r7] = iArr4[r7] == i11 ? n74VarArr[r7] : null;
                jv9VarArr4 = jv9VarArr2;
                r7++;
            }
            ui5 ui5Var3 = this.K[i11];
            vy6 vy6Var = ui5Var3.s;
            int i14 = i11;
            rh5 rh5Var2 = ui5Var3.d;
            pi5[] pi5VarArr = rh5Var2.e;
            vb3 vb3Var = rh5Var2.g;
            ArrayList arrayList = ui5Var3.E;
            ui5Var3.g();
            int i15 = ui5Var3.V;
            ?? r29 = jv9VarArr5;
            ?? r72 = z5;
            while (r72 < length4) {
                qi5 qi5Var = (qi5) r29[r72];
                if (qi5Var == null || (n74VarArr3[r72] != null && zArr[r72])) {
                    i7 = r72;
                    n74VarArr2 = n74VarArr3;
                } else {
                    i7 = r72;
                    ui5Var3.V--;
                    n74VarArr2 = n74VarArr3;
                    if (qi5Var.c != -1) {
                        ui5 ui5Var4 = qi5Var.b;
                        int i16 = qi5Var.a;
                        ui5Var4.g();
                        ui5Var4.b0.getClass();
                        int i17 = ui5Var4.b0[i16];
                        if (i17 >= 0) {
                            yye.p(ui5Var4.e0[i17]);
                            ui5Var4.e0[i17] = z5;
                        }
                        qi5Var.c = -1;
                    }
                    r29[i7] = 0;
                }
                n74VarArr3 = n74VarArr2;
                r72 = i7 + 1;
            }
            n74[] n74VarArr4 = n74VarArr3;
            boolean z7 = true;
            if (!z6) {
                if (!ui5Var3.j0) {
                    iArr = iArr3;
                } else if (i15 != 0) {
                    iArr = iArr3;
                }
                z = z5;
                n74 n74Var2 = rh5Var2.s;
                boolean z8 = z;
                n74 n74Var3 = n74Var2;
                r9 = z5;
                while (r9 < length4) {
                    int i18 = r9;
                    n74 n74Var4 = n74VarArr4[i18];
                    int i19 = length4;
                    if (n74Var4 != null) {
                        boolean z9 = z8;
                        int b = ui5Var3.Z.b(n74Var4.c());
                        if (b == ui5Var3.c0) {
                            Uri b2 = pi5VarArr[rh5Var2.s.m()].b();
                            ub3 ub3Var = (ub3) vb3Var.d.get(b2);
                            if (ub3Var != null) {
                                HashMap hashMap = ub3Var.b;
                                yye.p(hashMap.containsKey(b2));
                                tb3 tb3Var = (tb3) hashMap.get(b2);
                                tb3Var.getClass();
                                tb3Var.x = z5;
                            }
                            rh5Var2.s = n74Var4;
                            n74Var3 = n74Var4;
                        }
                        if (r29[i18] == 0) {
                            ui5Var3.V++;
                            qi5 qi5Var2 = new qi5(ui5Var3, b);
                            r29[i18] = qi5Var2;
                            zArr2[i18] = z7;
                            if (ui5Var3.b0 != null) {
                                qi5Var2.b();
                                int i20 = ui5Var3.b0[b];
                                if (!z9 && i20 >= 0) {
                                    ti5 ti5Var = ui5Var3.M[i20];
                                    z8 = (ti5Var.v() == 0 || ti5Var.J(j, z7)) ? false : true;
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
                if (ui5Var3.V != 0) {
                    Uri b3 = pi5VarArr[rh5Var2.s.m()].b();
                    ub3 ub3Var2 = (ub3) vb3Var.d.get(b3);
                    if (ub3Var2 != null) {
                        HashMap hashMap2 = ub3Var2.b;
                        yye.p(hashMap2.containsKey(b3));
                        tb3 tb3Var2 = (tb3) hashMap2.get(b3);
                        tb3Var2.getClass();
                        tb3Var2.x = false;
                    }
                    rh5Var2.o = null;
                    ui5Var3.X = null;
                    ui5Var3.i0 = true;
                    arrayList.clear();
                    if (vy6Var.Z()) {
                        if (ui5Var3.T) {
                            for (ti5 ti5Var2 : ui5Var3.M) {
                                ti5Var2.l();
                            }
                        }
                        vy6Var.u();
                    } else {
                        ui5Var3.E();
                    }
                    rh5Var = rh5Var2;
                    i4 = i10;
                    i2 = i13;
                    jv9VarArr3 = jv9VarArr2;
                    i3 = i14;
                    z2 = z10;
                    iArr2 = iArr4;
                    ui5VarArr = ui5VarArr3;
                    ui5Var = ui5Var3;
                } else {
                    boolean z11 = true;
                    if (arrayList.isEmpty() || Objects.equals(n74Var3, n74Var2)) {
                        rh5Var = rh5Var2;
                        i = i10;
                        i2 = i13;
                        jv9VarArr3 = jv9VarArr2;
                        i3 = i14;
                        iArr2 = iArr4;
                        ui5VarArr = ui5VarArr3;
                        ui5Var = ui5Var3;
                    } else {
                        if (ui5Var3.j0) {
                            rh5Var = rh5Var2;
                            i = i10;
                            i2 = i13;
                            jv9VarArr3 = jv9VarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            ui5VarArr = ui5VarArr3;
                            ui5Var = ui5Var3;
                        } else {
                            long j2 = j < 0 ? -j : 0L;
                            uh5 x = ui5Var3.x();
                            long j3 = j2;
                            ln6[] b4 = rh5Var2.b(x, j);
                            rh5Var = rh5Var2;
                            List list = ui5Var3.F;
                            i = i10;
                            i2 = i13;
                            jv9VarArr3 = jv9VarArr2;
                            i3 = i14;
                            iArr2 = iArr4;
                            ui5VarArr = ui5VarArr3;
                            ui5Var = ui5Var3;
                            n74 n74Var5 = n74Var3;
                            n74Var5.b(j, j3, -9223372036854775807L, list, b4);
                            z11 = true;
                        }
                        ui5Var.i0 = z11;
                        z3 = z11;
                        z2 = z3;
                        if (z2) {
                            i4 = i;
                        } else {
                            ui5Var.F(j, z3);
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
                ArrayList arrayList2 = ui5Var.J;
                arrayList2.clear();
                for (i5 = 0; i5 < i4; i5++) {
                    ?? r8 = r29[i5];
                    if (r8 != 0) {
                        arrayList2.add((qi5) r8);
                    }
                }
                ui5Var.j0 = true;
                i6 = 0;
                z4 = false;
                while (i6 < n74VarArr.length) {
                    ?? r82 = r29[i6];
                    int i23 = i3;
                    if (iArr2[i6] == i23) {
                        r82.getClass();
                        r10 = jv9VarArr3;
                        r10[i6] = r82;
                        identityHashMap.put(r82, Integer.valueOf(i23));
                        z4 = true;
                    } else {
                        r10 = jv9VarArr3;
                        if (iArr[i6] == i23) {
                            yye.p(r82 == 0);
                        }
                    }
                    i6++;
                    jv9VarArr3 = r10;
                    i3 = i23;
                }
                jv9[] jv9VarArr6 = jv9VarArr3;
                int i24 = i3;
                if (!z4) {
                    int i25 = i12;
                    ui5VarArr[i25] = ui5Var;
                    i12 = i25 + 1;
                    if (i25 == 0) {
                        rh5Var.m = true;
                        if (!z2) {
                            ui5[] ui5VarArr4 = this.L;
                            if (ui5VarArr4.length != 0 && ui5Var == ui5VarArr4[0]) {
                            }
                        }
                        ((SparseArray) this.w.b).clear();
                        z6 = true;
                    } else {
                        rh5Var.m = i24 < this.M;
                    }
                }
                i11 = i24 + 1;
                iArr4 = iArr2;
                iArr3 = iArr;
                ui5VarArr3 = ui5VarArr;
                jv9VarArr5 = r29;
                n74VarArr3 = n74VarArr4;
                length2 = i2;
                z5 = false;
                i10 = i4;
                jv9VarArr4 = jv9VarArr6;
                length4 = i21;
            }
            iArr = iArr3;
            z = true;
            n74 n74Var22 = rh5Var2.s;
            boolean z82 = z;
            n74 n74Var32 = n74Var22;
            r9 = z5;
            while (r9 < length4) {
            }
            int i212 = length4;
            boolean z102 = z82;
            if (ui5Var3.V != 0) {
            }
            ArrayList arrayList22 = ui5Var.J;
            arrayList22.clear();
            while (i5 < i4) {
            }
            ui5Var.j0 = true;
            i6 = 0;
            z4 = false;
            while (i6 < n74VarArr.length) {
            }
            jv9[] jv9VarArr62 = jv9VarArr3;
            int i242 = i3;
            if (!z4) {
            }
            i11 = i242 + 1;
            iArr4 = iArr2;
            iArr3 = iArr;
            ui5VarArr3 = ui5VarArr;
            jv9VarArr5 = r29;
            n74VarArr3 = n74VarArr4;
            length2 = i2;
            z5 = false;
            i10 = i4;
            jv9VarArr4 = jv9VarArr62;
            length4 = i212;
        }
        boolean z12 = z5;
        System.arraycopy(jv9VarArr4, z12 ? 1 : 0, jv9VarArr, z12 ? 1 : 0, length2);
        ui5[] ui5VarArr5 = (ui5[]) xec.V(i12, ui5VarArr3);
        this.L = ui5VarArr5;
        rb9 r = op5.r(ui5VarArr5);
        AbstractList b5 = lve.b(r, new q31((byte) 8));
        this.x.getClass();
        this.N = new nr2(r, b5);
        return j;
    }

    @Override // vaa
    public final boolean e() {
        return this.N.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ui5 f(String str, int i, pi5[] pi5VarArr, ip4[] ip4VarArr, ip4 ip4Var, List list, Map map, long j) {
        boolean z;
        ui5 ui5Var = new ui5(str, i, this.G, new rh5(this.a, this.b, pi5VarArr, ip4VarArr, this.c, this.d, this.w, list, this.F), map, this.r, j, ip4Var, this.e, this.f, this.h, this.n, this.E ? 1 : 0, null);
        boolean z2 = ui5Var.k0;
        long j2 = this.O;
        if (z2) {
            long j3 = ui5Var.l0;
            if (j3 != Long.MIN_VALUE && (j2 == Long.MIN_VALUE || j2 > j3)) {
                z = true;
                ui5Var.l0 = j2;
                if (ui5Var.T) {
                    for (ti5 ti5Var : ui5Var.M) {
                        ti5Var.K(j2);
                    }
                }
                if (z) {
                    ui5Var.k0 = false;
                    ui5Var.c.f(ui5Var);
                }
                return ui5Var;
            }
        }
        z = false;
        ui5Var.l0 = j2;
        if (ui5Var.T) {
        }
        if (z) {
        }
        return ui5Var;
    }

    @Override // vaa
    public final long h() {
        return this.N.h();
    }

    @Override // bv6
    public final long j(long j, l1a l1aVar) {
        ui5[] ui5VarArr = this.L;
        int length = ui5VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            ui5 ui5Var = ui5VarArr[i];
            if (ui5Var.R == 2) {
                rh5 rh5Var = ui5Var.d;
                vb3 vb3Var = rh5Var.g;
                int d = rh5Var.s.d();
                pi5[] pi5VarArr = rh5Var.e;
                ei5 b = (d >= pi5VarArr.length || d == -1) ? null : vb3Var.b(pi5VarArr[rh5Var.s.m()].b(), true);
                if (b != null) {
                    op5 op5Var = b.r;
                    if (!op5Var.isEmpty()) {
                        long j2 = b.h - vb3Var.M;
                        long j3 = j - j2;
                        int d2 = xec.d(op5Var, Long.valueOf(j3), true);
                        long j4 = ((bi5) op5Var.get(d2)).e;
                        return l1aVar.a(j3, j4, (!b.c || d2 == op5Var.size() - 1) ? j4 : ((bi5) op5Var.get(d2 + 1)).e) + j2;
                    }
                }
            } else {
                i++;
            }
        }
        return j;
    }

    @Override // bv6
    public final void l() {
        for (ui5 ui5Var : this.K) {
            ui5Var.B();
            if (ui5Var.k0 && !ui5Var.U) {
                throw e08.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // bv6
    public final long m(long j) {
        ui5[] ui5VarArr = this.L;
        if (ui5VarArr.length > 0) {
            boolean F = ui5VarArr[0].F(j, false);
            int i = 1;
            while (true) {
                ui5[] ui5VarArr2 = this.L;
                if (i >= ui5VarArr2.length) {
                    break;
                }
                ui5VarArr2[i].F(j, F);
                i++;
            }
            if (F) {
                ((SparseArray) this.w.b).clear();
            }
        }
        return j;
    }

    @Override // bv6
    public final void n(long j) {
        for (ui5 ui5Var : this.L) {
            if (ui5Var.T && !ui5Var.z()) {
                int length = ui5Var.M.length;
                for (int i = 0; i < length; i++) {
                    ui5Var.M[i].k(j, ui5Var.e0[i]);
                }
            }
        }
    }

    @Override // bv6
    public final long p() {
        return -9223372036854775807L;
    }

    @Override // bv6
    public final void q(av6 av6Var, long j) {
        String str;
        rb3 rb3Var;
        boolean z;
        Map map;
        ui5[] ui5VarArr;
        int i;
        ArrayList arrayList;
        int i2;
        op5 op5Var;
        Map map2;
        ArrayList arrayList2;
        HashSet hashSet;
        boolean z2;
        boolean z3;
        int i3;
        List list;
        this.H = av6Var;
        vb3 vb3Var = this.b;
        vb3Var.e.add(this);
        ii5 ii5Var = vb3Var.w;
        ii5Var.getClass();
        Map map3 = Collections.EMPTY_MAP;
        op5 c = vb3Var.c(0);
        c.getClass();
        op5 c2 = vb3Var.c(2);
        c2.getClass();
        op5 c3 = vb3Var.c(3);
        c3.getClass();
        boolean isEmpty = c.isEmpty();
        this.I = 0;
        ArrayList arrayList3 = new ArrayList();
        rb3 rb3Var2 = this.a;
        boolean z4 = this.y;
        if (isEmpty) {
            str = "ID3";
            rb3Var = rb3Var2;
            z = z4;
            map = map3;
        } else {
            ip4 ip4Var = ii5Var.j;
            List list2 = ii5Var.k;
            int size = c.size();
            int[] iArr = new int[size];
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < c.size(); i6++) {
                ip4 ip4Var2 = ((pi5) c.get(i6)).a.a;
                int i7 = ip4Var2.B;
                String str2 = ip4Var2.l;
                if (i7 > 0 || xec.w(2, str2) != null) {
                    iArr[i6] = 2;
                    i4++;
                    i5 = i5;
                } else if (xec.w(1, str2) != null) {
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
            pi5[] pi5VarArr = new pi5[i3];
            ip4[] ip4VarArr = new ip4[i3];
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
                    pi5 pi5Var = (pi5) c.get(i11);
                    pi5VarArr[i10] = pi5Var;
                    ip4VarArr[i10] = pi5Var.a.a;
                    i10++;
                }
                i11++;
                list2 = list;
            }
            List list3 = list2;
            String str3 = ip4VarArr[0].l;
            int v = xec.v(2, str3);
            int v2 = xec.v(1, str3);
            boolean z6 = (v2 == 1 || (v2 == 0 && c2.isEmpty())) && v <= 1 && v2 + v > 0;
            z = z4;
            ui5 f = f("main", (z5 || v2 <= 0) ? 0 : 1, pi5VarArr, ip4VarArr, ip4Var, list3, map3, j);
            arrayList3.add(f);
            if (z && z6) {
                ArrayList arrayList4 = new ArrayList();
                if (v > 0) {
                    ip4[] ip4VarArr2 = new ip4[i3];
                    int i12 = 0;
                    while (i12 < i3) {
                        ip4 ip4Var3 = ip4VarArr[i12];
                        ip4[] ip4VarArr3 = ip4VarArr;
                        String w = xec.w(2, ip4Var3.l);
                        String d = lh7.d(w);
                        hp4 hp4Var = new hp4();
                        hp4Var.a = ip4Var3.a;
                        hp4Var.b = ip4Var3.b;
                        hp4Var.c = op5.q(ip4Var3.c);
                        hp4Var.r = lh7.n(ip4Var3.s);
                        hp4Var.s = lh7.n(d);
                        hp4Var.k = w;
                        hp4Var.l = ip4Var3.m;
                        hp4Var.i = ip4Var3.i;
                        hp4Var.j = ip4Var3.j;
                        hp4Var.z = ip4Var3.A;
                        hp4Var.A = ip4Var3.B;
                        hp4Var.a(ip4Var3.F);
                        hp4Var.e = ip4Var3.e;
                        hp4Var.f = ip4Var3.f;
                        hp4Var.K = ip4Var3.L;
                        ip4VarArr2[i12] = new ip4(hp4Var);
                        i12++;
                        ip4VarArr = ip4VarArr3;
                        map3 = map3;
                    }
                    ip4[] ip4VarArr4 = ip4VarArr;
                    map = map3;
                    arrayList4.add(new k4c("main", ip4VarArr2));
                    if (v2 > 0 && (ip4Var != null || c2.isEmpty())) {
                        hp4 a = g(ip4VarArr4[0], ip4Var, false).a();
                        a.m = "main";
                        arrayList4.add(new k4c("main:audio", new ip4(a)));
                    }
                    if (list3 != null) {
                        for (int i13 = 0; i13 < list3.size(); i13++) {
                            String k = ck9.k(i13, "main:cc:");
                            hp4 a2 = rb3Var2.e((ip4) list3.get(i13)).a();
                            a2.m = "main";
                            arrayList4.add(new k4c(k, new ip4(a2)));
                        }
                    }
                    rb3Var = rb3Var2;
                } else {
                    map = map3;
                    rb3Var = rb3Var2;
                    ip4[] ip4VarArr5 = new ip4[i3];
                    for (int i14 = 0; i14 < i3; i14++) {
                        ip4VarArr5[i14] = g(ip4VarArr[i14], ip4Var, true);
                    }
                    arrayList4.add(new k4c("main", ip4VarArr5));
                }
                hp4 hp4Var2 = new hp4();
                str = "ID3";
                hp4Var2.a = str;
                hp4Var2.s = lh7.n("application/id3");
                hp4Var2.m = "main";
                k4c k4cVar = new k4c("main:id3", new ip4(hp4Var2));
                arrayList4.add(k4cVar);
                f.C((k4c[]) arrayList4.toArray(new k4c[0]), arrayList4.indexOf(k4cVar));
            } else {
                map = map3;
                str = "ID3";
                rb3Var = rb3Var2;
            }
        }
        ArrayList arrayList5 = new ArrayList(c2.size());
        ArrayList arrayList6 = new ArrayList(c2.size());
        HashSet hashSet2 = new HashSet();
        int i15 = 0;
        while (i15 < c2.size()) {
            String str4 = ((pi5) c2.get(i15)).a.c;
            str4.getClass();
            if (hashSet2.add(str4)) {
                arrayList5.clear();
                arrayList6.clear();
                boolean z7 = true;
                for (int i16 = 0; i16 < c2.size(); i16++) {
                    if (str4.equals(((pi5) c2.get(i16)).a.c)) {
                        pi5 pi5Var2 = (pi5) c2.get(i16);
                        ip4 ip4Var4 = pi5Var2.a.a;
                        arrayList5.add(pi5Var2);
                        arrayList6.add(ip4Var4);
                        z7 &= xec.v(1, ip4Var4.l) == 1;
                    }
                }
                String concat = "audio:".concat(str4);
                String str5 = xec.a;
                arrayList = arrayList5;
                i2 = i15;
                op5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
                ui5 f2 = f(concat, 1, (pi5[]) arrayList5.toArray(new pi5[0]), (ip4[]) arrayList6.toArray(new ip4[0]), null, Collections.EMPTY_LIST, map2, j);
                arrayList3.add(f2);
                if (z && z7) {
                    String concat2 = concat.concat(":id3");
                    hp4 hp4Var3 = new hp4();
                    hp4Var3.a = str;
                    hp4Var3.s = lh7.n("application/id3");
                    hp4Var3.m = concat;
                    f2.C(new k4c[]{new k4c(concat, (ip4[]) arrayList2.toArray(new ip4[0])), new k4c(concat2, new ip4(hp4Var3))}, 1);
                }
            } else {
                arrayList = arrayList5;
                i2 = i15;
                op5Var = c2;
                map2 = map;
                arrayList2 = arrayList6;
                hashSet = hashSet2;
            }
            i15 = i2 + 1;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
            c2 = op5Var;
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
            String str6 = ((pi5) c3.get(i17)).a.c;
            str6.getClass();
            if (hashSet3.add(str6)) {
                arrayList7.clear();
                arrayList8.clear();
                for (int i18 = 0; i18 < c3.size(); i18++) {
                    if (str6.equals(((pi5) c3.get(i18)).a.c)) {
                        pi5 pi5Var3 = (pi5) c3.get(i18);
                        arrayList7.add(pi5Var3);
                        arrayList8.add(pi5Var3.a.a);
                    }
                }
                String concat3 = "subtitle:".concat(str6);
                ip4[] ip4VarArr6 = (ip4[]) arrayList8.toArray(new ip4[0]);
                String str7 = xec.a;
                pi5[] pi5VarArr2 = (pi5[]) arrayList7.toArray(new pi5[0]);
                mp5 mp5Var = op5.b;
                i = i17;
                ui5 f3 = f(concat3, 3, pi5VarArr2, ip4VarArr6, null, rb9.e, map4, j);
                arrayList3.add(f3);
                int length = ip4VarArr6.length;
                ip4[] ip4VarArr7 = new ip4[length];
                for (int i19 = 0; i19 < length; i19++) {
                    ip4VarArr7[i19] = rb3Var.e(ip4VarArr6[i19]);
                }
                f3.C(new k4c[]{new k4c(concat3, ip4VarArr7)}, new int[0]);
            } else {
                i = i17;
            }
            i17 = i + 1;
        }
        ui5[] ui5VarArr2 = (ui5[]) arrayList3.toArray(new ui5[0]);
        this.K = ui5VarArr2;
        this.I = ui5VarArr2.length;
        int i20 = 0;
        while (true) {
            int i21 = this.M;
            ui5VarArr = this.K;
            if (i20 >= i21) {
                break;
            }
            ui5VarArr[i20].d.m = true;
            i20++;
        }
        for (ui5 ui5Var : ui5VarArr) {
            if (!ui5Var.U) {
                ac6 ac6Var = new ac6();
                ac6Var.a = ui5Var.g0;
                ui5Var.s(new bc6(ac6Var));
            }
        }
        this.L = this.K;
    }

    @Override // bv6
    public final l4c r() {
        l4c l4cVar = this.J;
        l4cVar.getClass();
        return l4cVar;
    }

    @Override // vaa
    public final boolean s(bc6 bc6Var) {
        if (this.J != null) {
            return this.N.s(bc6Var);
        }
        for (ui5 ui5Var : this.K) {
            if (!ui5Var.U) {
                ac6 ac6Var = new ac6();
                ac6Var.a = ui5Var.g0;
                ui5Var.s(new bc6(ac6Var));
            }
        }
        return false;
    }

    @Override // vaa
    public final long t() {
        return this.N.t();
    }

    @Override // vaa
    public final void u(long j) {
        this.N.u(j);
    }

    @Override // bv6
    public final void d() {
    }
}
