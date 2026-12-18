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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class y57 {
    public final yx6 a;
    public final Object b;
    public final o9a[] c;
    public boolean d;
    public boolean e;
    public boolean f;
    public z57 g;
    public final boolean[] h;
    public final boolean[] i;
    public final qi0[] j;
    public final fi3 k;
    public final fc7 l;
    public y57 m;
    public okc n;
    public sw6 o;
    public long p;

    public y57(qi0[] qi0VarArr, long j, fi3 fi3Var, re3 re3Var, fc7 fc7Var, z57 z57Var, sw6 sw6Var) {
        this.j = qi0VarArr;
        this.p = j;
        this.k = fi3Var;
        this.l = fc7Var;
        sb7 sb7Var = z57Var.a;
        Object obj = sb7Var.a;
        this.b = obj;
        this.g = z57Var;
        this.n = okc.d;
        this.o = sw6Var;
        this.c = new o9a[qi0VarArr.length];
        this.h = new boolean[qi0VarArr.length];
        this.i = new boolean[qi0VarArr.length];
        long j2 = z57Var.b;
        fc7Var.getClass();
        int i = fw8.n;
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        sb7 a = sb7Var.a(pair.second);
        ec7 ec7Var = (ec7) fc7Var.e.get(obj2);
        ec7Var.getClass();
        fc7Var.h.add(ec7Var);
        dc7 dc7Var = (dc7) fc7Var.g.get(ec7Var);
        if (dc7Var != null) {
            dc7Var.a.f(dc7Var.b);
        }
        ec7Var.c.add(a);
        yx6 c = ec7Var.a.c(a, re3Var, j2);
        fc7Var.d.put(c, ec7Var);
        fc7Var.c();
        this.a = c;
    }

    public final long a(sw6 sw6Var, long j, boolean z, boolean[] zArr) {
        boolean[] zArr2;
        qi0[] qi0VarArr;
        boolean[] zArr3;
        o9a[] o9aVarArr;
        id4[] id4VarArr = (id4[]) sw6Var.d;
        int i = 0;
        while (true) {
            int i2 = sw6Var.b;
            zArr2 = this.i;
            boolean z2 = true;
            if (i >= i2) {
                break;
            }
            if (z || !sw6Var.q(this.o, i)) {
                z2 = false;
            }
            zArr2[i] = z2;
            i++;
        }
        int i3 = 0;
        while (true) {
            qi0VarArr = this.j;
            int length = qi0VarArr.length;
            zArr3 = zArr2;
            o9aVarArr = this.c;
            if (i3 >= length) {
                break;
            }
            if (qi0VarArr[i3].b == -2) {
                o9aVarArr[i3] = null;
            }
            i3++;
            zArr2 = zArr3;
        }
        b();
        this.o = sw6Var;
        c();
        long e = this.a.e(id4VarArr, zArr3, o9aVarArr, zArr, j);
        for (int i4 = 0; i4 < qi0VarArr.length; i4++) {
            if (qi0VarArr[i4].b == -2 && this.o.r(i4)) {
                o9aVarArr[i4] = new t84();
            }
        }
        this.f = false;
        for (int i5 = 0; i5 < o9aVarArr.length; i5++) {
            if (o9aVarArr[i5] != null) {
                nif.q(sw6Var.r(i5));
                if (qi0VarArr[i5].b != -2) {
                    this.f = true;
                }
            } else {
                nif.q(id4VarArr[i5] == null);
            }
        }
        return e;
    }

    public final void b() {
        if (this.m != null) {
            return;
        }
        int i = 0;
        while (true) {
            sw6 sw6Var = this.o;
            if (i >= sw6Var.b) {
                return;
            }
            boolean r = sw6Var.r(i);
            id4 id4Var = ((id4[]) this.o.d)[i];
            if (r && id4Var != null) {
                id4Var.l();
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
            sw6 sw6Var = this.o;
            if (i >= sw6Var.b) {
                return;
            }
            boolean r = sw6Var.r(i);
            id4 id4Var = ((id4[]) this.o.d)[i];
            if (r && id4Var != null) {
                id4Var.enable();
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

    public final void f(float f, uac uacVar, boolean z) {
        this.e = true;
        this.n = this.a.t();
        sw6 j = j(f, uacVar, z);
        z57 z57Var = this.g;
        long j2 = z57Var.b;
        long j3 = z57Var.e;
        if (j3 != -9223372036854775807L && j2 >= j3) {
            j2 = Math.max(0L, j3 - 1);
        }
        long a = a(j, j2, false, new boolean[this.j.length]);
        long j4 = this.p;
        z57 z57Var2 = this.g;
        this.p = (z57Var2.b - a) + j4;
        this.g = z57Var2.b(a, z57Var2.c);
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
        fc7 fc7Var = this.l;
        yx6 yx6Var = this.a;
        try {
            IdentityHashMap identityHashMap = fc7Var.d;
            ec7 ec7Var = (ec7) identityHashMap.remove(yx6Var);
            ec7Var.getClass();
            ec7Var.a.o(yx6Var);
            ec7Var.c.remove(yx6Var.a);
            if (!identityHashMap.isEmpty()) {
                fc7Var.c();
            }
            fc7Var.d(ec7Var);
        } catch (RuntimeException e) {
            v0e.e("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    public final sw6 j(float f, uac uacVar, boolean z) {
        int i;
        ai3 ai3Var;
        int i2;
        boolean z2;
        int[] iArr;
        Context context;
        String str;
        ai3 ai3Var2;
        int i3;
        hd4[] hd4VarArr;
        String str2;
        int[] iArr2;
        okc[] okcVarArr;
        int[][][] iArr3;
        int i4;
        int i5;
        int[] iArr4;
        hp9 hp9Var;
        int i6;
        int[] iArr5;
        long[][] jArr;
        String str3;
        Pair l;
        CaptioningManager captioningManager;
        Locale locale;
        Pair l2;
        int i7;
        boolean z3;
        Context context2;
        int[] iArr6;
        fi3 fi3Var = this.k;
        qi0[] qi0VarArr = this.j;
        okc okcVar = this.n;
        fi3Var.getClass();
        int i8 = 1;
        int[] iArr7 = new int[qi0VarArr.length + 1];
        int length = qi0VarArr.length + 1;
        nkc[][] nkcVarArr = new nkc[length][];
        int[][][] iArr8 = new int[qi0VarArr.length + 1][][];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = okcVar.a;
            nkcVarArr[i9] = new nkc[i10];
            iArr8[i9] = new int[i10][];
        }
        int length2 = qi0VarArr.length;
        int[] iArr9 = new int[length2];
        for (int i11 = 0; i11 < length2; i11++) {
            iArr9[i11] = qi0VarArr[i11].H();
        }
        int i12 = 0;
        while (i12 < okcVar.a) {
            nkc a = okcVar.a(i12);
            int i13 = a.c == 5 ? i8 : 0;
            int length3 = qi0VarArr.length;
            int i14 = i8;
            int i15 = 0;
            int i16 = 0;
            while (i16 < qi0VarArr.length) {
                qi0 qi0Var = qi0VarArr[i16];
                okc okcVar2 = okcVar;
                int[] iArr10 = iArr7;
                int i17 = i8;
                int i18 = 0;
                for (int i19 = 0; i19 < a.a; i19++) {
                    i18 = Math.max(i18, qi0Var.G(a.d[i19]) & 7);
                }
                int i20 = iArr10[i16] == 0 ? i17 : 0;
                if (i18 > i15 || (i18 == i15 && i13 != 0 && i14 == 0 && i20 != 0)) {
                    i15 = i18;
                    i14 = i20;
                    length3 = i16;
                }
                i16++;
                okcVar = okcVar2;
                iArr7 = iArr10;
                i8 = i17;
            }
            okc okcVar3 = okcVar;
            int[] iArr11 = iArr7;
            int i21 = i8;
            if (length3 == qi0VarArr.length) {
                iArr6 = new int[a.a];
            } else {
                qi0 qi0Var2 = qi0VarArr[length3];
                int[] iArr12 = new int[a.a];
                for (int i22 = 0; i22 < a.a; i22++) {
                    iArr12[i22] = qi0Var2.G(a.d[i22]);
                }
                iArr6 = iArr12;
            }
            int i23 = iArr11[length3];
            nkcVarArr[length3][i23] = a;
            iArr8[length3][i23] = iArr6;
            iArr11[length3] = i23 + 1;
            i12++;
            okcVar = okcVar3;
            iArr7 = iArr11;
            i8 = i21;
        }
        int[] iArr13 = iArr7;
        int i24 = i8;
        okc[] okcVarArr2 = new okc[qi0VarArr.length];
        String[] strArr = new String[qi0VarArr.length];
        int[] iArr14 = new int[qi0VarArr.length];
        for (int i25 = 0; i25 < qi0VarArr.length; i25++) {
            int i26 = iArr13[i25];
            okcVarArr2[i25] = new okc((nkc[]) ovc.Z(i26, nkcVarArr[i25]));
            iArr8[i25] = (int[][]) ovc.Z(i26, iArr8[i25]);
            strArr[i25] = qi0VarArr[i25].i();
            iArr14[i25] = qi0VarArr[i25].b;
        }
        int[] iArr15 = iArr14;
        u25 u25Var = new u25(iArr15, okcVarArr2, iArr9, iArr8, new okc((nkc[]) ovc.Z(iArr13[qi0VarArr.length], nkcVarArr[qi0VarArr.length])));
        fi3Var.h = Thread.currentThread();
        Boolean bool = fi3Var.k;
        if (bool == null && (context2 = fi3Var.d) != null) {
            bool = Boolean.valueOf(ovc.T(context2));
            fi3Var.k = bool;
        }
        if (fi3Var.g.A0 && Build.VERSION.SDK_INT >= 32 && fi3Var.i == null) {
            fi3Var.i = new b6b(fi3Var.d, new og2(fi3Var, (byte) 29), bool);
        }
        int i27 = u25Var.a;
        hd4[] hd4VarArr2 = new hd4[i27];
        fi3.c(u25Var, fi3Var.g, hd4VarArr2);
        fi3.a(u25Var, fi3Var.g, hd4VarArr2);
        fi3.b(u25Var, fi3Var.g, hd4VarArr2);
        ai3 ai3Var3 = fi3Var.g;
        Context context3 = fi3Var.d;
        int i28 = u25Var.a;
        Pair e = fi3.e(hd4VarArr2, i24);
        if (e == null) {
            int i29 = 0;
            while (true) {
                if (i29 >= i28) {
                    i7 = 2;
                    z3 = false;
                    break;
                }
                if (2 == iArr15[i29] && okcVarArr2[i29].a > 0) {
                    i7 = 2;
                    z3 = true;
                    break;
                }
                i29++;
            }
            i = i28;
            ai3Var = ai3Var3;
            i2 = i7;
            context = context3;
            vg vgVar = new vg((Object) fi3Var, (Object) ai3Var, z3, (Object) iArr9, (byte) 3);
            z2 = 7;
            iArr = iArr9;
            e = fi3.l(1, u25Var, iArr8, vgVar, new a43((byte) 7));
            if (e != null) {
                hd4VarArr2[((Integer) e.second).intValue()] = (hd4) e.first;
            }
        } else {
            i = i28;
            ai3Var = ai3Var3;
            i2 = 2;
            z2 = 7;
            iArr = iArr9;
            context = context3;
        }
        if (e == null) {
            str = null;
        } else {
            hd4 hd4Var = (hd4) e.first;
            str = hd4Var.a.d[hd4Var.b[0]].d;
        }
        Pair e2 = fi3.e(hd4VarArr2, i2);
        Pair e3 = fi3.e(hd4VarArr2, 4);
        if (e2 == null && e3 == null) {
            if (ai3Var.w.a == i2) {
                int i30 = i;
                ai3Var2 = ai3Var;
                i3 = i30;
                hd4VarArr = hd4VarArr2;
                str2 = str;
                l2 = null;
            } else {
                Point A = (!ai3Var.k || context == null) ? null : ovc.A(context);
                hd4VarArr = hd4VarArr2;
                int i31 = i;
                ai3Var2 = ai3Var;
                i3 = i31;
                str2 = str;
                l2 = fi3.l(i2, u25Var, iArr8, new ou((Object) ai3Var2, (Object) str, (Object) iArr, (Object) A, (byte) 11), new a43((byte) 6));
            }
            Pair l3 = ((ai3Var2.E || l2 == null) && ai3Var2.w.a != i2) ? fi3.l(4, u25Var, iArr8, new vh3(ai3Var2), new a43((byte) 5)) : null;
            if (l3 != null) {
                hd4VarArr[((Integer) l3.second).intValue()] = (hd4) l3.first;
            } else if (l2 != null) {
                hd4VarArr[((Integer) l2.second).intValue()] = (hd4) l2.first;
            }
        } else {
            int i32 = i;
            ai3Var2 = ai3Var;
            i3 = i32;
            hd4VarArr = hd4VarArr2;
            str2 = str;
        }
        if (fi3.e(hd4VarArr, 3) == null) {
            if (ai3Var2.w.a == 2) {
                l = null;
            } else {
                if (!ai3Var2.B || context == null || (captioningManager = (CaptioningManager) context.getSystemService("captioning")) == null || !captioningManager.isEnabled() || (locale = captioningManager.getLocale()) == null) {
                    str3 = null;
                } else {
                    String str4 = ovc.a;
                    str3 = locale.toLanguageTag();
                }
                l = fi3.l(3, u25Var, iArr8, new by2((Object) ai3Var2, (Object) str2, (Object) str3, (byte) 5), new a43((byte) 8));
            }
            if (l != null) {
                hd4VarArr[((Integer) l.second).intValue()] = (hd4) l.first;
            }
        }
        int c = le9.c(0, 0, 0, 0);
        if (ai3Var2.w.a == 2) {
            iArr2 = iArr15;
            okcVarArr = okcVarArr2;
            iArr3 = iArr8;
        } else {
            int i33 = g06.c;
            f06 f06Var = new f06(4);
            int i34 = 0;
            while (i34 < i27) {
                hd4 hd4Var2 = hd4VarArr[i34];
                if (hd4Var2 != null) {
                    nkc nkcVar = hd4Var2.a;
                    if (!ai3Var2.E0.get(i34)) {
                        i5 = i34;
                        if (!ai3Var2.I.contains(Integer.valueOf(nkcVar.c))) {
                            f06Var.f(nkcVar.b);
                            int i35 = 0;
                            while (true) {
                                int[] iArr16 = hd4Var2.b;
                                iArr4 = iArr15;
                                if (i35 < iArr16.length) {
                                    String str5 = nkcVar.d[iArr16[i35]].n;
                                    if (str5 != null) {
                                        f06Var.c(str5);
                                    }
                                    i35++;
                                    iArr15 = iArr4;
                                }
                            }
                            i34 = i5 + 1;
                            iArr15 = iArr4;
                        }
                        iArr4 = iArr15;
                        i34 = i5 + 1;
                        iArr15 = iArr4;
                    }
                }
                i5 = i34;
                iArr4 = iArr15;
                i34 = i5 + 1;
                iArr15 = iArr4;
            }
            iArr2 = iArr15;
            g06 h = f06Var.h();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i36 = 0;
            while (i36 < i3) {
                if (iArr2[i36] != 5) {
                    i4 = i36;
                } else {
                    okc okcVar4 = okcVarArr2[i36];
                    i4 = i36;
                    int i37 = 0;
                    while (i37 < okcVar4.a) {
                        nkc a2 = okcVar4.a(i37);
                        arrayList.add(a2);
                        okc[] okcVarArr3 = okcVarArr2;
                        int[] iArr17 = (int[]) iArr8[i4][i37].clone();
                        okc okcVar5 = okcVar4;
                        int[][][] iArr18 = iArr8;
                        for (int i38 = 0; i38 < iArr17.length; i38++) {
                            String str6 = a2.d[i38].n;
                            if (str6 != null && !h.contains(str6)) {
                                iArr17[i38] = c;
                            }
                        }
                        arrayList2.add(iArr17);
                        i37++;
                        okcVar4 = okcVar5;
                        okcVarArr2 = okcVarArr3;
                        iArr8 = iArr18;
                    }
                }
                i36 = i4 + 1;
                okcVarArr2 = okcVarArr2;
                iArr8 = iArr8;
            }
            okcVarArr = okcVarArr2;
            iArr3 = iArr8;
            int size = arrayList.size();
            nkc[] nkcVarArr2 = new nkc[size];
            nif.q(arrayList.size() == size);
            arrayList.toArray(nkcVarArr2);
            okc okcVar6 = new okc(nkcVarArr2);
            int size2 = arrayList2.size();
            int[][] iArr19 = new int[size2][];
            nif.q(arrayList2.size() == size2);
            arrayList2.toArray(iArr19);
            for (int i39 = 0; i39 < i3; i39++) {
                if (iArr2[i39] == 5) {
                    hd4 k = fi3.k(okcVar6, iArr19, ai3Var2);
                    hd4VarArr[i39] = k;
                    if (k == null) {
                        break;
                    }
                    Arrays.fill(iArr19[okcVar6.b(k.a)], c);
                }
            }
        }
        for (int i40 = 0; i40 < i3; i40++) {
            int i41 = iArr2[i40];
            if (i41 != 2 && i41 != 1 && i41 != 3 && i41 != 4 && i41 != 5 && hd4VarArr[i40] == null) {
                hd4VarArr[i40] = fi3.k(okcVarArr[i40], iArr3[i40], ai3Var2);
            }
        }
        fi3.c(u25Var, fi3Var.g, hd4VarArr);
        fi3.a(u25Var, fi3Var.g, hd4VarArr);
        fi3.b(u25Var, fi3Var.g, hd4VarArr);
        c5g c5gVar = fi3Var.e;
        ve3 ve3Var = fi3Var.b;
        ve3Var.getClass();
        c5gVar.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (hd4 hd4Var3 : hd4VarArr) {
            if (hd4Var3 == null || hd4Var3.b.length <= 1) {
                arrayList3.add(null);
            } else {
                sz5 p = uz5.p();
                p.c(new pa(0L, 0L));
                arrayList3.add(p);
            }
        }
        int length4 = hd4VarArr.length;
        long[][] jArr2 = new long[length4][];
        for (int i42 = 0; i42 < hd4VarArr.length; i42++) {
            hd4 hd4Var4 = hd4VarArr[i42];
            if (hd4Var4 == null) {
                jArr2[i42] = new long[0];
            } else {
                int[] iArr20 = hd4Var4.b;
                jArr2[i42] = new long[iArr20.length];
                for (int i43 = 0; i43 < iArr20.length; i43++) {
                    long j = hd4Var4.a.d[iArr20[i43]].k;
                    long[] jArr3 = jArr2[i42];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr3[i43] = j;
                }
                Arrays.sort(jArr2[i42]);
            }
        }
        int[] iArr21 = new int[length4];
        long[] jArr4 = new long[length4];
        for (int i44 = 0; i44 < length4; i44++) {
            long[] jArr5 = jArr2[i44];
            jArr4[i44] = jArr5.length == 0 ? 0L : jArr5[0];
        }
        qa.v(arrayList3, jArr4);
        sje.b(2, "expectedValuesPerKey");
        TreeMap treeMap = new TreeMap(jx7.b);
        ov7 ov7Var = new ov7();
        sje.b(2, "expectedValuesPerKey");
        pv7 pv7Var = new pv7(treeMap);
        pv7Var.h = ov7Var;
        int i45 = 0;
        while (i45 < length4) {
            long[] jArr6 = jArr2[i45];
            if (jArr6.length <= 1) {
                i6 = length4;
                iArr5 = iArr21;
                jArr = jArr2;
            } else {
                int length5 = jArr6.length;
                double[] dArr = new double[length5];
                i6 = length4;
                int i46 = 0;
                while (true) {
                    long[] jArr7 = jArr2[i45];
                    iArr5 = iArr21;
                    double d = 0.0d;
                    jArr = jArr2;
                    if (i46 >= jArr7.length) {
                        break;
                    }
                    long j2 = jArr7[i46];
                    if (j2 != -1) {
                        d = Math.log(j2);
                    }
                    dArr[i46] = d;
                    i46++;
                    iArr21 = iArr5;
                    jArr2 = jArr;
                }
                int i47 = length5 - 1;
                double d2 = dArr[i47] - dArr[0];
                int i48 = 0;
                while (i48 < i47) {
                    double d3 = dArr[i48];
                    int i49 = i48 + 1;
                    pv7Var.n(Double.valueOf(d2 == 0.0d ? 1.0d : (((d3 + dArr[i49]) * 0.5d) - dArr[0]) / d2), Integer.valueOf(i45));
                    i48 = i49;
                }
            }
            i45++;
            length4 = i6;
            iArr21 = iArr5;
            jArr2 = jArr;
        }
        int[] iArr22 = iArr21;
        long[][] jArr8 = jArr2;
        Collection collection = pv7Var.c;
        if (collection == null) {
            collection = new q3(pv7Var, (byte) 1);
            pv7Var.c = collection;
        }
        uz5 q = uz5.q(collection);
        for (int i50 = 0; i50 < q.size(); i50++) {
            int intValue = ((Integer) q.get(i50)).intValue();
            int i51 = iArr22[intValue] + 1;
            iArr22[intValue] = i51;
            jArr4[intValue] = jArr8[intValue][i51];
            qa.v(arrayList3, jArr4);
        }
        for (int i52 = 0; i52 < hd4VarArr.length; i52++) {
            if (arrayList3.get(i52) != null) {
                jArr4[i52] = jArr4[i52] << 1;
            }
        }
        qa.v(arrayList3, jArr4);
        sz5 p2 = uz5.p();
        for (int i53 = 0; i53 < arrayList3.size(); i53++) {
            sz5 sz5Var = (sz5) arrayList3.get(i53);
            p2.c(sz5Var == null ? hp9.e : sz5Var.g());
        }
        hp9 g = p2.g();
        id4[] id4VarArr = new id4[hd4VarArr.length];
        for (int i54 = 0; i54 < hd4VarArr.length; i54++) {
            hd4 hd4Var5 = hd4VarArr[i54];
            if (hd4Var5 != null) {
                int[] iArr23 = hd4Var5.b;
                if (iArr23.length != 0) {
                    int length6 = iArr23.length;
                    nkc nkcVar2 = hd4Var5.a;
                    id4VarArr[i54] = length6 == 1 ? new sr4(0, nkcVar2, new int[]{iArr23[0]}) : new qa(nkcVar2, iArr23, ve3Var, (uz5) g.get(i54));
                }
            }
        }
        oq9[] oq9VarArr = new oq9[i27];
        for (int i55 = 0; i55 < i27; i55++) {
            oq9VarArr[i55] = (fi3Var.g.E0.get(i55) || fi3Var.g.I.contains(Integer.valueOf(((int[]) u25Var.b)[i55])) || (((int[]) u25Var.b)[i55] != -2 && id4VarArr[i55] == null)) ? null : oq9.c;
        }
        fi3Var.g.getClass();
        ai3 ai3Var4 = fi3Var.g;
        if (ai3Var4.w.a != 0) {
            int i56 = 0;
            int i57 = 0;
            int i58 = -1;
            while (true) {
                if (i56 < u25Var.a) {
                    int i59 = ((int[]) u25Var.b)[i56];
                    id4 id4Var = id4VarArr[i56];
                    if (i59 != 1) {
                        if (id4Var != null) {
                            break;
                        }
                    } else if (id4Var != null && id4Var.length() == 1) {
                        if (fi3.j(ai3Var4, iArr3[i56][((okc[]) u25Var.c)[i56].b(id4Var.c())][id4Var.j(0)], id4Var.n())) {
                            i57++;
                            i58 = i56;
                        }
                    }
                    i56++;
                } else if (i57 == 1) {
                    int i60 = ai3Var4.w.b ? 1 : 2;
                    oq9 oq9Var = oq9VarArr[i58];
                    oq9VarArr[i58] = new oq9(i60, oq9Var != null && oq9Var.b);
                }
            }
        }
        Pair create = Pair.create(oq9VarArr, id4VarArr);
        id4[] id4VarArr2 = (id4[]) create.second;
        int length7 = id4VarArr2.length;
        List[] listArr = new List[length7];
        for (int i61 = 0; i61 < id4VarArr2.length; i61++) {
            id4 id4Var2 = id4VarArr2[i61];
            if (id4Var2 != null) {
                hp9Var = uz5.u(id4Var2);
            } else {
                xu4 xu4Var = uz5.b;
                hp9Var = hp9.e;
            }
            listArr[i61] = hp9Var;
        }
        sz5 sz5Var2 = new sz5(4);
        int i62 = 0;
        while (true) {
            int i63 = u25Var.a;
            okc[] okcVarArr4 = (okc[]) u25Var.c;
            if (i62 >= i63) {
                break;
            }
            okc okcVar7 = okcVarArr4[i62];
            int i64 = 0;
            while (i64 < okcVar7.a) {
                nkc a3 = okcVar7.a(i64);
                int i65 = okcVarArr4[i62].a(i64).a;
                int[] iArr24 = new int[i65];
                int i66 = 0;
                int i67 = 0;
                while (i67 < i65) {
                    List[] listArr2 = listArr;
                    if ((((int[][][]) u25Var.e)[i62][i64][i67] & 7) == 4) {
                        iArr24[i66] = i67;
                        i66++;
                    }
                    i67++;
                    listArr = listArr2;
                }
                List[] listArr3 = listArr;
                int[] copyOf = Arrays.copyOf(iArr24, i66);
                int i68 = 16;
                int i69 = i62;
                String str7 = null;
                int i70 = 0;
                boolean z4 = false;
                int i71 = 0;
                while (i70 < copyOf.length) {
                    int[] iArr25 = copyOf;
                    String str8 = okcVarArr4[i69].a(i64).d[copyOf[i70]].t;
                    int i72 = i71 + 1;
                    if (i71 == 0) {
                        str7 = str8;
                    } else {
                        z4 |= !Objects.equals(str7, str8);
                    }
                    i68 = Math.min(i68, ((int[][][]) u25Var.e)[i69][i64][i70] & 24);
                    i70++;
                    i71 = i72;
                    copyOf = iArr25;
                }
                if (z4) {
                    i68 = Math.min(i68, ((int[]) u25Var.d)[i69]);
                }
                boolean z5 = i68 != 0;
                int i73 = a3.a;
                int[] iArr26 = new int[i73];
                boolean[] zArr = new boolean[i73];
                int i74 = 0;
                while (i74 < a3.a) {
                    iArr26[i74] = ((int[][][]) u25Var.e)[i69][i64][i74] & 7;
                    int i75 = 0;
                    boolean z6 = false;
                    while (i75 < length7) {
                        List list = listArr3[i75];
                        int i76 = length7;
                        okc okcVar8 = okcVar7;
                        int i77 = 0;
                        while (true) {
                            if (i77 < list.size()) {
                                id4 id4Var3 = (id4) list.get(i77);
                                int i78 = i77;
                                if (id4Var3.c().equals(a3) && id4Var3.u(i74) != -1) {
                                    z6 = true;
                                    break;
                                }
                                i77 = i78 + 1;
                            }
                        }
                        i75++;
                        length7 = i76;
                        okcVar7 = okcVar8;
                    }
                    zArr[i74] = z6;
                    i74++;
                    okcVar7 = okcVar7;
                }
                sz5Var2.c(new xkc(a3, z5, iArr26, zArr));
                i64++;
                listArr = listArr3;
                i62 = i69;
                length7 = length7;
                okcVar7 = okcVar7;
            }
            i62++;
        }
        okc okcVar9 = (okc) u25Var.f;
        for (int i79 = 0; i79 < okcVar9.a; i79++) {
            nkc a4 = okcVar9.a(i79);
            int[] iArr27 = new int[a4.a];
            Arrays.fill(iArr27, 0);
            sz5Var2.c(new xkc(a4, false, iArr27, new boolean[a4.a]));
        }
        sw6 sw6Var = new sw6((oq9[]) create.first, (id4[]) create.second, new ykc(sz5Var2.g()), u25Var);
        for (int i80 = 0; i80 < sw6Var.b; i80++) {
            boolean r = sw6Var.r(i80);
            id4[] id4VarArr3 = (id4[]) sw6Var.d;
            if (r) {
                nif.q(id4VarArr3[i80] != null || this.j[i80].b == -2);
            } else {
                nif.q(id4VarArr3[i80] == null);
            }
        }
        for (id4 id4Var4 : (id4[]) sw6Var.d) {
            if (id4Var4 != null) {
                id4Var4.q(f);
                id4Var4.h(z);
            }
        }
        return sw6Var;
    }
}
