// default package

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.util.Pair;
import android.view.accessibility.CaptioningManager;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class v67 {
    public final uy6 a;
    public final Object b;
    public final caa[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public w67 g;
    public final boolean[] h;
    public final boolean[] i;
    public final qj0[] j;
    public final ij3 k;
    public final dd7 l;
    public v67 m;
    public ilc n;
    public rlc o;
    public long p;

    public v67(qj0[] qj0VarArr, long j, ij3 ij3Var, z63 z63Var, dd7 dd7Var, w67 w67Var, rlc rlcVar) {
        this.j = qj0VarArr;
        this.p = j;
        this.k = ij3Var;
        this.l = dd7Var;
        qc7 qc7Var = w67Var.a;
        Object obj = qc7Var.a;
        this.b = obj;
        this.g = w67Var;
        this.n = ilc.d;
        this.o = rlcVar;
        this.c = new caa[qj0VarArr.length];
        this.h = new boolean[qj0VarArr.length];
        this.i = new boolean[qj0VarArr.length];
        long j2 = w67Var.b;
        dd7Var.getClass();
        int i = sw8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        qc7 a = qc7Var.a(pair.second);
        cd7 cd7Var = (cd7) dd7Var.e.get(obj2);
        cd7Var.getClass();
        dd7Var.h.add(cd7Var);
        bd7 bd7Var = (bd7) dd7Var.g.get(cd7Var);
        if (bd7Var != null) {
            bd7Var.a.f(bd7Var.b);
        }
        cd7Var.c.add(a);
        uy6 c = cd7Var.a.c(a, z63Var, j2);
        dd7Var.d.put(c, cd7Var);
        dd7Var.c();
        this.a = c;
    }

    public final long a(rlc rlcVar, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        qj0[] qj0VarArr;
        boolean[] zArr3;
        caa[] caaVarArr;
        le4[] le4VarArr = (le4[]) rlcVar.d;
        int i = 0;
        while (true) {
            int i2 = rlcVar.b;
            zArr2 = this.i;
            boolean z2 = true;
            if (i >= i2) {
                break;
            }
            if (z || !rlcVar.p(this.o, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        int i3 = 0;
        while (true) {
            qj0VarArr = this.j;
            int length = qj0VarArr.length;
            zArr3 = zArr2;
            caaVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (qj0VarArr[i3].b == -2) {
                caaVarArr[i3] = null;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = rlcVar;
        c();
        long d = this.a.d(le4VarArr, zArr3, caaVarArr, zArr, j);
        for (int i4 = 0; i4 < qj0VarArr.length; i4++) {
            if (qj0VarArr[i4].b == -2 && this.o.q(i4)) {
                caaVarArr[i4] = new y94();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < caaVarArr.length; i5++) {
            if (caaVarArr[i5] != null) {
                tjf.q(rlcVar.q(i5));
                if (qj0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                tjf.q(le4VarArr[i5] == null);
            }
        }
        return d;
    }

    public final void b() {
        if (this.m != null) {
            return;
        }
        int i = 0;
        while (true) {
            rlc rlcVar = this.o;
            if (i >= rlcVar.b) {
                return;
            }
            boolean q = rlcVar.q(i);
            le4 le4Var = ((le4[]) this.o.d)[i];
            if (q && le4Var != null) {
                le4Var.l();
            }
            i++;
        }
    }

    public final void c() {
        if (this.m != null) {
            return;
        }
        int i = 0;
        while (true) {
            rlc rlcVar = this.o;
            if (i >= rlcVar.b) {
                return;
            }
            boolean q = rlcVar.q(i);
            le4 le4Var = ((le4[]) this.o.d)[i];
            if (q && le4Var != null) {
                le4Var.enable();
            }
            i++;
        }
    }

    public final long d() {
        if (!this.e) {
            return this.g.b;
        }
        long v = this.f ? this.a.v() : Long.MIN_VALUE;
        return v == Long.MIN_VALUE ? this.g.e : v;
    }

    public final long e() {
        return this.g.b + this.p;
    }

    public final void f(float f, lbc lbcVar, boolean z) {
        this.e = true;
        this.n = this.a.s();
        rlc j = j(f, lbcVar, z);
        w67 w67Var = this.g;
        long j2 = w67Var.b;
        long j3 = w67Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        w67 w67Var2 = this.g;
        this.p = (w67Var2.b - a) + j4;
        this.g = w67Var2.b(a, w67Var2.c);
    }

    public final boolean g() {
        if (this.e) {
            return !this.f || this.a.v() == Long.MIN_VALUE;
        }
        return false;
    }

    public final boolean h() {
        if (this.e) {
            return g() || d() - this.g.b >= -9223372036854775807L;
        }
        return false;
    }

    public final void i() {
        b();
        dd7 dd7Var = this.l;
        uy6 uy6Var = this.a;
        try {
            IdentityHashMap identityHashMap = dd7Var.d;
            cd7 cd7Var = (cd7) identityHashMap.remove(uy6Var);
            cd7Var.getClass();
            cd7Var.a.o(uy6Var);
            cd7Var.c.remove(uy6Var.a);
            if (!identityHashMap.isEmpty()) {
                dd7Var.c();
            }
            dd7Var.d(cd7Var);
        } catch (RuntimeException e) {
            b2e.e("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final rlc j(float f, lbc lbcVar, boolean z) {
        int i;
        int[] iArr;
        Context context;
        String str;
        dj3 dj3Var;
        ke4[] ke4VarArr;
        int i2;
        String str2;
        int i3;
        int[] iArr2;
        ilc[] ilcVarArr;
        int[][][] iArr3;
        int[] iArr4;
        int i4;
        zp9 zp9Var;
        int i5;
        int[] iArr5;
        long[][] jArr;
        String str3;
        Pair l;
        CaptioningManager captioningManager;
        Locale locale;
        Pair l2;
        int i6;
        boolean z2;
        Context context2;
        int[] iArr6;
        ij3 ij3Var = this.k;
        qj0[] qj0VarArr = this.j;
        ilc ilcVar = this.n;
        ij3Var.getClass();
        int i7 = 1;
        int[] iArr7 = new int[qj0VarArr.length + 1];
        int length = qj0VarArr.length + 1;
        hlc[][] hlcVarArr = new hlc[length][];
        int[][][] iArr8 = new int[qj0VarArr.length + 1][][];
        for (int i8 = 0; i8 < length; i8++) {
            int i9 = ilcVar.a;
            hlcVarArr[i8] = new hlc[i9];
            iArr8[i8] = new int[i9][];
        }
        int length2 = qj0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i10 = 0; i10 < length2; i10++) {
            iArr9[i10] = qj0VarArr[i10].H();
        }
        int i11 = 0;
        while (i11 < ilcVar.a) {
            hlc a = ilcVar.a(i11);
            int i12 = a.c == 5 ? i7 : 0;
            int length3 = qj0VarArr.length;
            int i13 = i7;
            int i14 = 0;
            int i15 = 0;
            while (i15 < qj0VarArr.length) {
                qj0 qj0Var = qj0VarArr[i15];
                ilc ilcVar2 = ilcVar;
                int[] iArr10 = iArr7;
                int i16 = i7;
                int i17 = 0;
                for (int i18 = 0; i18 < a.a; i18++) {
                    i17 = Math.max(i17, qj0Var.G(a.d[i18]) & 7);
                }
                int i19 = iArr10[i15] == 0 ? i16 : 0;
                if (i17 > i14 || (i17 == i14 && i12 != 0 && i13 == 0 && i19 != 0)) {
                    i14 = i17;
                    i13 = i19;
                    length3 = i15;
                }
                i15++;
                ilcVar = ilcVar2;
                iArr7 = iArr10;
                i7 = i16;
            }
            ilc ilcVar3 = ilcVar;
            int[] iArr11 = iArr7;
            int i20 = i7;
            if (length3 == qj0VarArr.length) {
                iArr6 = new int[a.a];
            } else {
                qj0 qj0Var2 = qj0VarArr[length3];
                int[] iArr12 = new int[a.a];
                for (int i21 = 0; i21 < a.a; i21++) {
                    iArr12[i21] = qj0Var2.G(a.d[i21]);
                }
                iArr6 = iArr12;
            }
            int i22 = iArr11[length3];
            hlcVarArr[length3][i22] = a;
            iArr8[length3][i22] = iArr6;
            iArr11[length3] = i22 + 1;
            i11++;
            ilcVar = ilcVar3;
            iArr7 = iArr11;
            i7 = i20;
        }
        int[] iArr13 = iArr7;
        int i23 = i7;
        char c = 7;
        ilc[] ilcVarArr2 = new ilc[qj0VarArr.length];
        String[] strArr = new String[qj0VarArr.length];
        int[] iArr14 = new int[qj0VarArr.length];
        for (int i24 = 0; i24 < qj0VarArr.length; i24++) {
            int i25 = iArr13[i24];
            ilcVarArr2[i24] = new ilc((hlc[]) swc.Z(i25, hlcVarArr[i24]));
            iArr8[i24] = (int[][]) swc.Z(i25, iArr8[i24]);
            strArr[i24] = qj0VarArr[i24].i();
            iArr14[i24] = qj0VarArr[i24].b;
        }
        int[] iArr15 = iArr14;
        w35 w35Var = new w35(iArr15, ilcVarArr2, iArr9, iArr8, new ilc((hlc[]) swc.Z(iArr13[qj0VarArr.length], hlcVarArr[qj0VarArr.length])));
        ij3Var.h = Thread.currentThread();
        Boolean bool = ij3Var.k;
        if (bool == null && (context2 = ij3Var.d) != null) {
            bool = Boolean.valueOf(swc.T(context2));
            ij3Var.k = bool;
        }
        if (ij3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && ij3Var.i == null) {
            ij3Var.i = new y6b(ij3Var.d, new hg3(ij3Var, (byte) 2), bool);
        }
        int i26 = w35Var.a;
        ke4[] ke4VarArr2 = new ke4[i26];
        ij3.c(w35Var, ij3Var.g, ke4VarArr2);
        ij3.a(w35Var, ij3Var.g, ke4VarArr2);
        ij3.b(w35Var, ij3Var.g, ke4VarArr2);
        dj3 dj3Var2 = ij3Var.g;
        Context context3 = ij3Var.d;
        int i27 = w35Var.a;
        Pair e = ij3.e(ke4VarArr2, i23);
        if (e == null) {
            int i28 = 0;
            while (true) {
                if (i28 >= i27) {
                    i6 = i27;
                    z2 = false;
                    break;
                }
                if (2 == iArr15[i28] && ilcVarArr2[i28].a > 0) {
                    i6 = i27;
                    z2 = true;
                    break;
                }
                i28++;
            }
            i = i6;
            iArr = iArr9;
            context = context3;
            Pair l3 = ij3.l(1, w35Var, iArr8, new vh((Object) ij3Var, (Object) dj3Var2, z2, (Object) iArr, (byte) 3), new b53((byte) 7));
            if (l3 != null) {
                ke4VarArr2[((Integer) l3.second).intValue()] = (ke4) l3.first;
            }
            e = l3;
            c = 7;
        } else {
            i = i27;
            iArr = iArr9;
            context = context3;
        }
        if (e == null) {
            str = null;
        } else {
            ke4 ke4Var = (ke4) e.first;
            str = ke4Var.a.d[ke4Var.b[0]].d;
        }
        Pair e2 = ij3.e(ke4VarArr2, 2);
        Pair e3 = ij3.e(ke4VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (dj3Var2.w.a == 2) {
                dj3Var = dj3Var2;
                ke4VarArr = ke4VarArr2;
                i2 = i26;
                str2 = str;
                l2 = null;
            } else {
                Point A = (!dj3Var2.k || context == null) ? null : swc.A(context);
                i2 = i26;
                dj3Var = dj3Var2;
                ke4VarArr = ke4VarArr2;
                str2 = str;
                l2 = ij3.l(2, w35Var, iArr8, new ov((Object) dj3Var, (Object) str, (Object) iArr, (Object) A, (byte) 11), new b53((byte) 6));
            }
            Pair l4 = ((dj3Var.E || l2 == null) && dj3Var.w.a != 2) ? ij3.l(4, w35Var, iArr8, new yi3(dj3Var), new b53((byte) 5)) : null;
            if (l4 != null) {
                ke4VarArr[((Integer) l4.second).intValue()] = (ke4) l4.first;
            } else if (l2 != null) {
                ke4VarArr[((Integer) l2.second).intValue()] = (ke4) l2.first;
            }
        } else {
            dj3Var = dj3Var2;
            ke4VarArr = ke4VarArr2;
            i2 = i26;
            str2 = str;
        }
        if (ij3.e(ke4VarArr, 3) == null) {
            if (dj3Var.w.a == 2) {
                l = null;
            } else {
                if (!dj3Var.B || context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    str3 = null;
                } else {
                    String str4 = swc.a;
                    str3 = locale.toLanguageTag();
                }
                l = ij3.l(3, w35Var, iArr8, new cz2((Object) dj3Var, (Object) str2, (Object) str3, (byte) 5), new b53((byte) 8));
            }
            if (l != null) {
                ke4VarArr[((Integer) l.second).intValue()] = (ke4) l.first;
            }
        }
        int b = hd9.b(0, 0, 0, 0);
        if (dj3Var.w.a == 2) {
            iArr2 = iArr15;
            ilcVarArr = ilcVarArr2;
            iArr3 = iArr8;
            i3 = i;
        } else {
            int i29 = j16.c;
            i16 i16Var = new i16(4);
            int i30 = 0;
            while (i30 < i2) {
                ke4 ke4Var2 = ke4VarArr[i30];
                if (ke4Var2 != null) {
                    hlc hlcVar = ke4Var2.a;
                    if (!dj3Var.E0.get(i30) && !dj3Var.I.contains(Integer.valueOf(hlcVar.c))) {
                        i16Var.f(hlcVar.b);
                        int i31 = 0;
                        while (true) {
                            int[] iArr16 = ke4Var2.b;
                            i4 = i30;
                            if (i31 < iArr16.length) {
                                String str5 = hlcVar.d[iArr16[i31]].n;
                                if (str5 != null) {
                                    i16Var.c(str5);
                                }
                                i31++;
                                i30 = i4;
                            }
                        }
                        i30 = i4 + 1;
                    }
                }
                i4 = i30;
                i30 = i4 + 1;
            }
            j16 h = i16Var.h();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            i3 = i;
            int i32 = 0;
            while (i32 < i3) {
                int i33 = i32;
                if (iArr15[i32] != 5) {
                    iArr4 = iArr15;
                } else {
                    ilc ilcVar4 = ilcVarArr2[i33];
                    iArr4 = iArr15;
                    int i34 = 0;
                    while (i34 < ilcVar4.a) {
                        hlc a2 = ilcVar4.a(i34);
                        arrayList.add(a2);
                        ilc ilcVar5 = ilcVar4;
                        int[] iArr17 = (int[]) iArr8[i33][i34].clone();
                        ilc[] ilcVarArr3 = ilcVarArr2;
                        int[][][] iArr18 = iArr8;
                        for (int i35 = 0; i35 < iArr17.length; i35++) {
                            String str6 = a2.d[i35].n;
                            if (str6 != null && !h.contains(str6)) {
                                iArr17[i35] = b;
                            }
                        }
                        arrayList2.add(iArr17);
                        i34++;
                        ilcVarArr2 = ilcVarArr3;
                        ilcVar4 = ilcVar5;
                        iArr8 = iArr18;
                    }
                }
                i32 = i33 + 1;
                iArr15 = iArr4;
                ilcVarArr2 = ilcVarArr2;
                iArr8 = iArr8;
            }
            iArr2 = iArr15;
            ilcVarArr = ilcVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            hlc[] hlcVarArr2 = new hlc[size];
            tjf.q(arrayList.size() == size);
            arrayList.toArray(hlcVarArr2);
            ilc ilcVar6 = new ilc(hlcVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2][];
            tjf.q(arrayList2.size() == size2);
            arrayList2.toArray(iArr19);
            for (int i36 = 0; i36 < i3; i36++) {
                if (iArr2[i36] == 5) {
                    ke4 k = ij3.k(ilcVar6, iArr19, dj3Var);
                    ke4VarArr[i36] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[ilcVar6.b(k.a)], b);
                }
            }
        }
        for (int i37 = 0; i37 < i3; i37++) {
            int i38 = iArr2[i37];
            if (i38 != 2 && i38 != 1 && i38 != 3 && i38 != 4 && i38 != 5 && ke4VarArr[i37] == null) {
                ke4VarArr[i37] = ij3.k(ilcVarArr[i37], iArr3[i37], dj3Var);
            }
        }
        ij3.c(w35Var, ij3Var.g, ke4VarArr);
        ij3.a(w35Var, ij3Var.g, ke4VarArr);
        ij3.b(w35Var, ij3Var.g, ke4VarArr);
        f6g f6gVar = ij3Var.e;
        wf3 wf3Var = ij3Var.b;
        wf3Var.getClass();
        f6gVar.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (ke4 ke4Var3 : ke4VarArr) {
            if (ke4Var3 == null || ke4Var3.b.length <= 1) {
                arrayList3.add(null);
            } else {
                v06 p = x06.p();
                p.c(new pa(0L, 0L));
                arrayList3.add(p);
            }
        }
        int length4 = ke4VarArr.length;
        long[][] jArr2 = new long[length4][];
        for (int i39 = 0; i39 < ke4VarArr.length; i39++) {
            ke4 ke4Var4 = ke4VarArr[i39];
            if (ke4Var4 == null) {
                jArr2[i39] = new long[0];
            } else {
                int[] iArr20 = ke4Var4.b;
                jArr2[i39] = new long[iArr20.length];
                for (int i40 = 0; i40 < iArr20.length; i40++) {
                    long j = ke4Var4.a.d[iArr20[i40]].k;
                    long[] jArr3 = jArr2[i39];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr3[i40] = j;
                }
                Arrays.sort(jArr2[i39]);
            }
        }
        int[] iArr21 = new int[length4];
        long[] jArr4 = new long[length4];
        for (int i41 = 0; i41 < length4; i41++) {
            long[] jArr5 = jArr2[i41];
            jArr4[i41] = jArr5.length == 0 ? 0L : jArr5[0];
        }
        qa.v(arrayList3, jArr4);
        fle.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(gy7.b);
        lw7 lw7Var = new lw7();
        fle.b(2, "expectedValuesPerKey");
        mw7 mw7Var = new mw7(treeMap);
        mw7Var.h = lw7Var;
        int i42 = 0;
        while (i42 < length4) {
            long[] jArr6 = jArr2[i42];
            if (jArr6.length <= 1) {
                i5 = length4;
                iArr5 = iArr21;
                jArr = jArr2;
            } else {
                int length5 = jArr6.length;
                double[] dArr = new double[length5];
                i5 = length4;
                int i43 = 0;
                while (true) {
                    long[] jArr7 = jArr2[i42];
                    iArr5 = iArr21;
                    double d = 0.0d;
                    jArr = jArr2;
                    if (i43 >= jArr7.length) {
                        break;
                    }
                    long j2 = jArr7[i43];
                    if (j2 != -1) {
                        d = Math.log(j2);
                    }
                    dArr[i43] = d;
                    i43++;
                    iArr21 = iArr5;
                    jArr2 = jArr;
                }
                int i44 = length5 - 1;
                double d2 = dArr[i44] - dArr[0];
                int i45 = 0;
                while (i45 < i44) {
                    double d3 = dArr[i45];
                    i45++;
                    mw7Var.n(Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i45]) * 0.5d) - dArr[0]) / d2), Integer.valueOf(i42));
                    d2 = d2;
                }
            }
            i42++;
            length4 = i5;
            iArr21 = iArr5;
            jArr2 = jArr;
        }
        int[] iArr22 = iArr21;
        long[][] jArr8 = jArr2;
        Collection collection = mw7Var.c;
        if (collection == null) {
            collection = new q3(mw7Var, (byte) 1);
            mw7Var.c = collection;
        }
        x06 q = x06.q(collection);
        for (int i46 = 0; i46 < q.size(); i46++) {
            int intValue = ((Integer) q.get(i46)).intValue();
            int i47 = iArr22[intValue] + 1;
            iArr22[intValue] = i47;
            jArr4[intValue] = jArr8[intValue][i47];
            qa.v(arrayList3, jArr4);
        }
        for (int i48 = 0; i48 < ke4VarArr.length; i48++) {
            if (arrayList3.get(i48) != null) {
                jArr4[i48] = jArr4[i48] << 1;
            }
        }
        qa.v(arrayList3, jArr4);
        v06 p2 = x06.p();
        for (int i49 = 0; i49 < arrayList3.size(); i49++) {
            v06 v06Var = (v06) arrayList3.get(i49);
            p2.c(v06Var == null ? zp9.e : v06Var.g());
        }
        zp9 g = p2.g();
        le4[] le4VarArr = new le4[ke4VarArr.length];
        for (int i50 = 0; i50 < ke4VarArr.length; i50++) {
            ke4 ke4Var5 = ke4VarArr[i50];
            if (ke4Var5 != null) {
                int[] iArr23 = ke4Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    hlc hlcVar2 = ke4Var5.a;
                    le4VarArr[i50] = length6 == 1 ? new ws4(0, hlcVar2, new int[]{iArr23[0]}) : new qa(hlcVar2, iArr23, wf3Var, (x06) g.get(i50));
                }
            }
        }
        gr9[] gr9VarArr = new gr9[i2];
        for (int i51 = 0; i51 < i2; i51++) {
            gr9VarArr[i51] = (ij3Var.g.E0.get(i51) || ij3Var.g.I.contains(Integer.valueOf(((int[]) w35Var.b)[i51])) || (((int[]) w35Var.b)[i51] != -2 && le4VarArr[i51] == null)) ? null : gr9.c;
        }
        ij3Var.g.getClass();
        dj3 dj3Var3 = ij3Var.g;
        if (dj3Var3.w.a != 0) {
            int i52 = 0;
            int i53 = 0;
            int i54 = -1;
            while (true) {
                if (i52 < w35Var.a) {
                    int i55 = ((int[]) w35Var.b)[i52];
                    le4 le4Var = le4VarArr[i52];
                    if (i55 != 1) {
                        if (le4Var != null) {
                            break;
                        }
                    } else if (le4Var != null && le4Var.length() == 1) {
                        if (ij3.j(dj3Var3, iArr3[i52][((ilc[]) w35Var.c)[i52].b(le4Var.c())][le4Var.j(0)], le4Var.n())) {
                            i53++;
                            i54 = i52;
                        }
                    }
                    i52++;
                } else if (i53 == 1) {
                    int i56 = dj3Var3.w.b ? 1 : 2;
                    gr9 gr9Var = gr9VarArr[i54];
                    gr9VarArr[i54] = new gr9(i56, gr9Var != null && gr9Var.b);
                }
            }
        }
        Pair create = Pair.create(gr9VarArr, le4VarArr);
        le4[] le4VarArr2 = (le4[]) create.second;
        int length7 = le4VarArr2.length;
        List[] listArr = new List[length7];
        for (int i57 = 0; i57 < le4VarArr2.length; i57++) {
            le4 le4Var2 = le4VarArr2[i57];
            if (le4Var2 != null) {
                zp9Var = x06.u(le4Var2);
            } else {
                zv4 zv4Var = x06.b;
                zp9Var = zp9.e;
            }
            listArr[i57] = zp9Var;
        }
        v06 v06Var2 = new v06(4);
        int i58 = 0;
        while (true) {
            int i59 = w35Var.a;
            ilc[] ilcVarArr4 = (ilc[]) w35Var.c;
            if (i58 >= i59) {
                break;
            }
            ilc ilcVar7 = ilcVarArr4[i58];
            int i60 = 0;
            while (i60 < ilcVar7.a) {
                hlc a3 = ilcVar7.a(i60);
                int i61 = ilcVarArr4[i58].a(i60).a;
                int[] iArr24 = new int[i61];
                int i62 = 0;
                int i63 = 0;
                while (i63 < i61) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) w35Var.e)[i58][i60][i63] & 7) == 4) {
                        iArr24[i62] = i63;
                        i62++;
                    }
                    i63++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] copyOf = Arrays.copyOf(iArr24, i62);
                int i64 = 16;
                int i65 = i58;
                int i66 = 0;
                String str7 = null;
                boolean z3 = false;
                int i67 = 0;
                while (i66 < copyOf.length) {
                    int[] iArr25 = copyOf;
                    String str8 = ilcVarArr4[i65].a(i60).d[copyOf[i66]].t;
                    int i68 = i67 + 1;
                    if (i67 == 0) {
                        str7 = str8;
                    } else {
                        z3 |= !Objects.equals(str7, str8);
                    }
                    i64 = Math.min(i64, ((int[][][]) w35Var.e)[i65][i60][i66] & 24);
                    i66++;
                    i67 = i68;
                    copyOf = iArr25;
                }
                if (z3) {
                    i64 = Math.min(i64, ((int[]) w35Var.d)[i65]);
                }
                boolean z4 = i64 != 0;
                int i69 = a3.a;
                int[] iArr26 = new int[i69];
                boolean[] zArr = new boolean[i69];
                int i70 = 0;
                while (i70 < a3.a) {
                    iArr26[i70] = ((int[][][]) w35Var.e)[i65][i60][i70] & 7;
                    int i71 = 0;
                    boolean z5 = false;
                    while (i71 < length7) {
                        List list = listArr3[i71];
                        int i72 = length7;
                        ilc ilcVar8 = ilcVar7;
                        int i73 = 0;
                        while (true) {
                            if (i73 < list.size()) {
                                le4 le4Var3 = (le4) list.get(i73);
                                int i74 = i73;
                                if (le4Var3.c().equals(a3) && le4Var3.u(i70) != -1) {
                                    z5 = true;
                                    break;
                                }
                                i73 = i74 + 1;
                            }
                        }
                        i71++;
                        length7 = i72;
                        ilcVar7 = ilcVar8;
                    }
                    zArr[i70] = z5;
                    i70++;
                    ilcVar7 = ilcVar7;
                }
                v06Var2.c(new slc(a3, z4, iArr26, zArr));
                i60++;
                listArr = listArr3;
                i58 = i65;
                length7 = length7;
                ilcVar7 = ilcVar7;
            }
            i58++;
        }
        ilc ilcVar9 = (ilc) w35Var.f;
        for (int i75 = 0; i75 < ilcVar9.a; i75++) {
            hlc a4 = ilcVar9.a(i75);
            int[] iArr27 = new int[a4.a];
            Arrays.fill(iArr27, 0);
            v06Var2.c(new slc(a4, false, iArr27, new boolean[a4.a]));
        }
        rlc rlcVar = new rlc((gr9[]) create.first, (le4[]) create.second, new tlc(v06Var2.g()), w35Var);
        for (int i76 = 0; i76 < rlcVar.b; i76++) {
            boolean q2 = rlcVar.q(i76);
            le4[] le4VarArr3 = (le4[]) rlcVar.d;
            if (q2) {
                tjf.q(le4VarArr3[i76] != null || this.j[i76].b == -2);
            } else {
                tjf.q(le4VarArr3[i76] == null);
            }
        }
        for (le4 le4Var4 : (le4[]) rlcVar.d) {
            if (le4Var4 != null) {
                le4Var4.q(f);
                le4Var4.h(z);
            }
        }
        return rlcVar;
    }
}
