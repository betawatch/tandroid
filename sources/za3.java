// default package

import android.util.Pair;
import android.util.SparseArray;
import j$.util.Objects;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class za3 implements o67, rpa {
    public static final Pattern W = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern X = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final jr I;
    public final by3 J;
    public n67 K;
    public tv2 N;
    public va3 O;
    public int P;
    public List Q;
    public boolean S;
    public long T;
    public long U;
    public boolean V;
    public final int a;
    public final rl2 b;
    public final k5e c;
    public final ey3 d;
    public final jgg e;
    public final jqa f;
    public final long h;
    public final qn6 n;
    public final s63 r;
    public final j4e s;
    public final ya3[] w;
    public final yn2 x;
    public final cw8 y;
    public boolean R = true;
    public dm2[] L = new dm2[0];
    public bc4[] M = new bc4[0];
    public final IdentityHashMap H = new IdentityHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public za3(int i, va3 va3Var, jqa jqaVar, int i2, rl2 rl2Var, k5e k5eVar, ey3 ey3Var, by3 by3Var, jgg jggVar, jr jrVar, long j, qn6 qn6Var, s63 s63Var, yn2 yn2Var, vv6 vv6Var, ew8 ew8Var) {
        int i3;
        int[][] iArr;
        boolean[] zArr;
        bx4[][] bx4VarArr;
        bx4[] bx4VarArr2;
        zk3 b;
        Integer num;
        rl2 rl2Var2 = rl2Var;
        ey3 ey3Var2 = ey3Var;
        this.a = i;
        this.O = va3Var;
        this.f = jqaVar;
        this.P = i2;
        this.b = rl2Var2;
        this.c = k5eVar;
        this.d = ey3Var2;
        this.J = by3Var;
        this.e = jggVar;
        this.I = jrVar;
        this.h = j;
        this.n = qn6Var;
        this.r = s63Var;
        this.x = yn2Var;
        boolean z = true;
        this.y = new cw8(va3Var, vv6Var, s63Var);
        int i4 = 0;
        yn2Var.getClass();
        uv4 uv4Var = r06.b;
        up9 up9Var = up9.e;
        this.N = new tv2(up9Var, up9Var);
        mm8 b2 = va3Var.b(i2);
        List list = b2.d;
        this.Q = list;
        List list2 = b2.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(dzg.a(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i5 = 0; i5 < size; i5++) {
            hashMap.put(Long.valueOf(((ia) list2.get(i5)).a), Integer.valueOf(i5));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i5));
            arrayList.add(arrayList2);
            sparseArray.put(i5, arrayList2);
        }
        int i6 = 0;
        while (i6 < size) {
            ia iaVar = (ia) list2.get(i6);
            List list3 = iaVar.e;
            List list4 = iaVar.f;
            boolean z2 = z;
            zk3 b3 = b("http://dashif.org/guidelines/trickmode", list3);
            b3 = b3 == null ? b("http://dashif.org/guidelines/trickmode", list4) : b3;
            int intValue = (b3 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(b3.b)))) == null || !a(iaVar, (ia) list2.get(num.intValue()))) ? i6 : num.intValue();
            if (intValue == i6 && (b = b("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = b.b;
                String str2 = ufe.a;
                String[] split = str.split(",", -1);
                int length = split.length;
                for (int i7 = i4; i7 < length; i7++) {
                    Integer num2 = (Integer) hashMap.get(Long.valueOf(Long.parseLong(split[i7])));
                    if (num2 != null && a(iaVar, (ia) list2.get(num2.intValue()))) {
                        intValue = Math.min(intValue, num2.intValue());
                    }
                }
            }
            if (intValue != i6) {
                List list5 = (List) sparseArray.get(i6);
                List list6 = (List) sparseArray.get(intValue);
                list6.addAll(list5);
                sparseArray.put(i6, list6);
                arrayList.remove(list5);
            }
            i6++;
            z = z2;
            i4 = 0;
        }
        boolean z3 = z;
        int size2 = arrayList.size();
        int[][] iArr2 = new int[size2][];
        for (int i8 = 0; i8 < size2; i8++) {
            int[] f = lwg.f((Collection) arrayList.get(i8));
            iArr2[i8] = f;
            Arrays.sort(f);
        }
        boolean[] zArr2 = new boolean[size2];
        bx4[][] bx4VarArr3 = new bx4[size2][];
        int i9 = 0;
        int i10 = 0;
        while (i9 < size2) {
            int[] iArr3 = iArr2[i9];
            int length2 = iArr3.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length2) {
                    iArr = iArr2;
                    break;
                }
                List list7 = ((ia) list2.get(iArr3[i11])).c;
                iArr = iArr2;
                for (int i12 = 0; i12 < list7.size(); i12++) {
                    if (!((hs9) list7.get(i12)).d.isEmpty()) {
                        zArr2[i9] = z3;
                        i10++;
                        break;
                    }
                }
                i11++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr[i9];
            int length3 = iArr4.length;
            int i13 = 0;
            while (true) {
                if (i13 >= length3) {
                    zArr = zArr2;
                    bx4VarArr = bx4VarArr3;
                    bx4VarArr2 = new bx4[0];
                    break;
                }
                int i14 = iArr4[i13];
                ia iaVar2 = (ia) list2.get(i14);
                List list8 = ((ia) list2.get(i14)).d;
                int[] iArr5 = iArr4;
                int i15 = 0;
                while (i15 < list8.size()) {
                    zk3 zk3Var = (zk3) list8.get(i15);
                    zArr = zArr2;
                    bx4VarArr = bx4VarArr3;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(zk3Var.a)) {
                        ax4 ax4Var = new ax4();
                        ax4Var.s = ht7.n("application/cea-608");
                        ax4Var.a = cz6.q(new StringBuilder(), iaVar2.a, ":cea608");
                        bx4VarArr2 = n(zk3Var, W, new bx4(ax4Var));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(zk3Var.a)) {
                        ax4 ax4Var2 = new ax4();
                        ax4Var2.s = ht7.n("application/cea-708");
                        ax4Var2.a = cz6.q(new StringBuilder(), iaVar2.a, ":cea708");
                        bx4VarArr2 = n(zk3Var, X, new bx4(ax4Var2));
                        break;
                    }
                    i15++;
                    bx4VarArr3 = bx4VarArr;
                    zArr2 = zArr;
                }
                i13++;
                iArr4 = iArr5;
            }
            bx4VarArr[i9] = bx4VarArr2;
            i10 += bx4VarArr2.length;
            i9++;
            bx4VarArr3 = bx4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        bx4[][] bx4VarArr4 = bx4VarArr3;
        int size3 = list.size() + i10 + size2;
        i4e[] i4eVarArr = new i4e[size3];
        ya3[] ya3VarArr = new ya3[size3];
        int i16 = 0;
        int i17 = 0;
        while (i17 < size2) {
            int[] iArr7 = iArr6[i17];
            ArrayList arrayList3 = new ArrayList();
            for (int i18 : iArr7) {
                arrayList3.addAll(((ia) list2.get(i18)).c);
            }
            int size4 = arrayList3.size();
            bx4[] bx4VarArr5 = new bx4[size4];
            int i19 = 0;
            while (i19 < size4) {
                int i20 = size2;
                bx4 bx4Var = ((hs9) arrayList3.get(i19)).a;
                int i21 = i16;
                ax4 a = bx4Var.a();
                a.W = ey3Var2.B0(bx4Var);
                bx4VarArr5[i19] = new bx4(a);
                i19++;
                size2 = i20;
                i16 = i21;
            }
            int i22 = size2;
            int i23 = i16;
            ia iaVar3 = (ia) list2.get(iArr7[0]);
            long j2 = iaVar3.a;
            String l = j2 != -1 ? Long.toString(j2) : uwb.i(i17, "unset:");
            int i24 = i23 + 1;
            if (zArr3[i17]) {
                i3 = i23 + 2;
            } else {
                i3 = i24;
                i24 = -1;
            }
            int i25 = bx4VarArr4[i17].length != 0 ? i3 : -1;
            j(rl2Var2, bx4VarArr5);
            List list9 = list2;
            i4eVarArr[i23] = new i4e(l, bx4VarArr5);
            int i26 = i23;
            ya3VarArr[i26] = new ya3(iaVar3.b, 0, iArr7, i23, i24, i25, bx4VarArr4[i17].length, -1, null);
            int i27 = -1;
            if (i24 != -1) {
                String q = jl4.q(l, ":emsg");
                ax4 ax4Var3 = new ax4();
                ax4Var3.a = q;
                ax4Var3.s = ht7.n("application/x-emsg");
                ax4Var3.m = l;
                bx4[] bx4VarArr6 = new bx4[z3];
                bx4VarArr6[0] = new bx4(ax4Var3);
                i4eVarArr[i24] = new i4e(q, bx4VarArr6);
                ya3 ya3Var = new ya3(5, 1, iArr7, i26, -1, -1, -1, -1, null);
                i26 = i26;
                ya3VarArr[i24] = ya3Var;
                i27 = -1;
            }
            if (i25 != i27) {
                bx4[] bx4VarArr7 = bx4VarArr4[i17];
                j(rl2Var2, bx4VarArr7);
                int i28 = 0;
                while (i28 < bx4VarArr7.length) {
                    bx4 bx4Var2 = bx4VarArr7[i28];
                    bx4[] bx4VarArr8 = bx4VarArr4[i17];
                    ax4 a2 = bx4Var2.a();
                    a2.m = l;
                    int i29 = i26;
                    bx4VarArr8[i28] = new bx4(a2);
                    ya3VarArr[i25] = new ya3(3, 1, iArr7, i29, -1, -1, -1, -1, bx4Var2);
                    i4eVarArr[i25] = new i4e(l + ":cc:" + i28, bx4VarArr4[i17][i28]);
                    i25++;
                    i28++;
                    i26 = i29;
                }
                i3 += bx4VarArr7.length;
            }
            i16 = i3;
            i17++;
            size2 = i22;
            rl2Var2 = rl2Var;
            ey3Var2 = ey3Var;
            list2 = list9;
            z3 = true;
        }
        int i30 = 0;
        while (i30 < list.size()) {
            cc4 cc4Var = (cc4) list.get(i30);
            ax4 ax4Var4 = new ax4();
            ax4Var4.a = cc4Var.a();
            ax4Var4.s = ht7.n("application/x-emsg");
            i4eVarArr[i16] = new i4e(cc4Var.a() + ":" + i30, new bx4(ax4Var4));
            ya3VarArr[i16] = new ya3(5, 2, new int[0], -1, -1, -1, -1, i30, null);
            i30++;
            i16++;
        }
        Pair create = Pair.create(new j4e(i4eVarArr), ya3VarArr);
        this.s = (j4e) create.first;
        this.w = (ya3[]) create.second;
        this.U = Long.MIN_VALUE;
    }

    public static boolean a(ia iaVar, ia iaVar2) {
        int i = iaVar.b;
        List list = iaVar.c;
        int i2 = iaVar2.b;
        List list2 = iaVar2.c;
        if (i == i2) {
            if (list.isEmpty() || list2.isEmpty()) {
                return true;
            }
            bx4 bx4Var = ((hs9) list.get(0)).a;
            bx4 bx4Var2 = ((hs9) list2.get(0)).a;
            int i3 = bx4Var.f & (-16385);
            int i4 = bx4Var2.f & (-16385);
            if (Objects.equals(bx4Var.d, bx4Var2.d) && i3 == i4) {
                return true;
            }
        }
        return false;
    }

    public static zk3 b(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            zk3 zk3Var = (zk3) list.get(i);
            if (str.equals(zk3Var.a)) {
                return zk3Var;
            }
        }
        return null;
    }

    public static void j(rl2 rl2Var, bx4[] bx4VarArr) {
        for (int i = 0; i < bx4VarArr.length; i++) {
            bx4 bx4Var = bx4VarArr[i];
            g61 g61Var = (g61) rl2Var.c;
            if (g61Var.b && ((nch) g61Var.c).t(bx4Var)) {
                ax4 a = bx4Var.a();
                String str = bx4Var.l;
                a.s = ht7.n("application/x-media3-cues");
                a.T = ((nch) g61Var.c).U0(bx4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(bx4Var.t);
                sb.append(str != null ? " ".concat(str) : "");
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                bx4Var = new bx4(a);
            }
            bx4VarArr[i] = bx4Var;
        }
    }

    public static bx4[] n(zk3 zk3Var, Pattern pattern, bx4 bx4Var) {
        String str = zk3Var.b;
        if (str == null) {
            return new bx4[]{bx4Var};
        }
        String str2 = ufe.a;
        String[] split = str.split(";", -1);
        bx4[] bx4VarArr = new bx4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new bx4[]{bx4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            ax4 a = bx4Var.a();
            a.a = bx4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            bx4VarArr[i] = new bx4(a);
        }
        return bx4VarArr;
    }

    @Override // o67
    public final long c(long j) {
        this.U = j;
        for (dm2 dm2Var : this.L) {
            dm2Var.E(j);
        }
        return j;
    }

    @Override // rpa
    public final void c0(spa spaVar) {
        this.K.c0(this);
    }

    public final int d(int[] iArr, int i) {
        int i2 = iArr[i];
        if (i2 != -1) {
            ya3[] ya3VarArr = this.w;
            int i3 = ya3VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && ya3VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r29v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r29v2 */
    /* JADX WARN: Type inference failed for: r3v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // o67
    public final long e(fe4[] fe4VarArr, boolean[] zArr, v9a[] v9aVarArr, boolean[] zArr2, long j) {
        int i;
        boolean z;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        int i4;
        i4e i4eVar;
        int i5;
        bw8 bw8Var;
        int[] iArr3;
        long j2;
        ?? r13;
        boolean z2;
        fe4[] fe4VarArr2 = fe4VarArr;
        int[] iArr4 = new int[fe4VarArr2.length];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = -1;
            if (i7 >= fe4VarArr2.length) {
                break;
            }
            fe4 fe4Var = fe4VarArr2[i7];
            if (fe4Var != null) {
                iArr4[i7] = this.s.b(fe4Var.c());
            } else {
                iArr4[i7] = -1;
            }
            i7++;
        }
        for (int i8 = 0; i8 < fe4VarArr2.length; i8++) {
            if (fe4VarArr2[i8] == null || !zArr[i8]) {
                ?? r4 = v9aVarArr[i8];
                if (r4 instanceof dm2) {
                    ((dm2) r4).D(this);
                } else if (r4 instanceof cm2) {
                    cm2 cm2Var = (cm2) r4;
                    boolean[] zArr3 = cm2Var.e.d;
                    int i9 = cm2Var.c;
                    v2h.q(zArr3[i9]);
                    zArr3[i9] = false;
                }
                v9aVarArr[i8] = null;
            }
        }
        int i10 = 0;
        while (true) {
            z = true;
            if (i10 >= fe4VarArr2.length) {
                break;
            }
            ?? r42 = v9aVarArr[i10];
            if ((r42 instanceof t94) || (r42 instanceof cm2)) {
                int d = d(iArr4, i10);
                if (d == -1) {
                    z2 = v9aVarArr[i10] instanceof t94;
                } else {
                    ?? r10 = v9aVarArr[i10];
                    z2 = (r10 instanceof cm2) && ((cm2) r10).a == v9aVarArr[d];
                }
                if (!z2) {
                    ?? r43 = v9aVarArr[i10];
                    if (r43 instanceof cm2) {
                        cm2 cm2Var2 = (cm2) r43;
                        boolean[] zArr4 = cm2Var2.e.d;
                        int i11 = cm2Var2.c;
                        v2h.q(zArr4[i11]);
                        zArr4[i11] = false;
                    }
                    v9aVarArr[i10] = null;
                }
            }
            i10++;
        }
        int i12 = 0;
        while (i12 < fe4VarArr2.length) {
            fe4 fe4Var2 = fe4VarArr2[i12];
            if (fe4Var2 == null) {
                iArr2 = iArr4;
                i2 = i12;
                i3 = i6;
            } else {
                ?? r12 = v9aVarArr[i12];
                if (r12 == null) {
                    zArr2[i12] = z;
                    ya3 ya3Var = this.w[iArr4[i12]];
                    byte b = ya3Var.c;
                    if (b == 0) {
                        int i13 = ya3Var.f;
                        ?? r29 = i13 != i ? z ? 1 : 0 : i6;
                        if (r29 != 0) {
                            i4eVar = this.s.a(i13);
                            i4 = z ? 1 : 0;
                        } else {
                            i4 = i6;
                            i4eVar = null;
                        }
                        p06 p = r06.p();
                        int i14 = i6;
                        if (ya3Var.g != i) {
                            int i15 = i14;
                            z = z;
                            while (i15 < ya3Var.h) {
                                ya3[] ya3VarArr = this.w;
                                boolean z3 = z == true ? 1 : 0;
                                bx4 bx4Var = ya3VarArr[ya3Var.g + i15].i;
                                if (bx4Var != null) {
                                    p.c(bx4Var);
                                }
                                i15++;
                                z = z3 ? 1 : 0;
                            }
                        }
                        int i16 = z;
                        up9 g = p.g();
                        int i17 = i4 + g.d;
                        int i18 = i12;
                        bx4[] bx4VarArr = new bx4[i17];
                        int[] iArr5 = new int[i17];
                        if (r29 != 0) {
                            bx4VarArr[i14] = i4eVar.d[i14];
                            iArr5[i14] = 5;
                            i5 = i16;
                        } else {
                            i5 = i14;
                        }
                        p06 p2 = r06.p();
                        for (int i19 = i14; i19 < g.d; i19++) {
                            bx4 bx4Var2 = (bx4) g.get(i19);
                            bx4VarArr[i5] = bx4Var2;
                            iArr5[i5] = 3;
                            p2.c(bx4Var2);
                            i5++;
                        }
                        up9 g2 = p2.g();
                        if (!this.O.d || r29 == 0) {
                            bw8Var = null;
                        } else {
                            cw8 cw8Var = this.y;
                            bw8Var = new bw8(cw8Var, cw8Var.a);
                        }
                        va3 va3Var = this.O;
                        int i20 = this.P;
                        int[] iArr6 = ya3Var.a;
                        long d2 = va3Var.d(i20);
                        List list = va3Var.b(i20).c;
                        int i21 = i14;
                        while (true) {
                            if (i21 >= iArr6.length) {
                                iArr3 = iArr4;
                                j2 = -9223372036854775807L;
                                break;
                            }
                            List list2 = ((ia) list.get(iArr6[i21])).c;
                            iArr3 = iArr4;
                            for (int i22 = i14; i22 < list2.size(); i22++) {
                                fb3 b2 = ((hs9) list2.get(i22)).b();
                                if (b2 != null && b2.Z1(d2) != 0) {
                                    j2 = b2.f(b2.B0(j, d2));
                                    break;
                                }
                            }
                            i21++;
                            iArr4 = iArr3;
                        }
                        long j3 = j2;
                        if (this.R) {
                            va3 va3Var2 = this.O;
                            int i23 = this.P;
                            int[] iArr7 = ya3Var.a;
                            List list3 = va3Var2.b(i23).c;
                            p06 p3 = r06.p();
                            int length = iArr7.length;
                            for (int i24 = i14; i24 < length; i24++) {
                                p3.d(((ia) list3.get(iArr7[i24])).c);
                            }
                            up9 g3 = p3.g();
                            for (int i25 = i14; i25 < fe4Var2.length(); i25++) {
                                bx4 bx4Var3 = ((hs9) g3.get(fe4Var2.j(i25))).a;
                                if (!ht7.a(bx4Var3.t, bx4Var3.l)) {
                                    r13 = i16;
                                    break;
                                }
                            }
                        }
                        r13 = i14;
                        rl2 rl2Var = this.b;
                        qn6 qn6Var = this.n;
                        va3 va3Var3 = this.O;
                        jqa jqaVar = this.f;
                        int i26 = this.P;
                        int[] iArr8 = ya3Var.a;
                        int i27 = ya3Var.b;
                        long j4 = this.h;
                        k5e k5eVar = this.c;
                        dc3 createDataSource = ((bc3) rl2Var.b).createDataSource();
                        if (k5eVar != null) {
                            createDataSource.addTransferListener(k5eVar);
                        }
                        i2 = i18;
                        bw8 bw8Var2 = bw8Var;
                        iArr2 = iArr3;
                        dm2 dm2Var = new dm2(ya3Var.b, iArr5, bx4VarArr, new uf3((g61) rl2Var.c, qn6Var, va3Var3, jqaVar, i26, iArr8, fe4Var2, i27, createDataSource, j4, r29, g2, bw8Var), this, this.r, j, this.d, this.J, this.e, this.I, r13, j3, null);
                        dm2Var.E(this.U);
                        synchronized (this) {
                            this.H.put(dm2Var, bw8Var2);
                        }
                        v9aVarArr[i2] = dm2Var;
                    } else {
                        iArr2 = iArr4;
                        i2 = i12;
                        if (b == 2) {
                            i3 = 0;
                            v9aVarArr[i2] = new bc4((cc4) this.Q.get(ya3Var.d), fe4Var2.c().d[0], this.O.d);
                        }
                    }
                    i3 = 0;
                } else {
                    iArr2 = iArr4;
                    i2 = i12;
                    i3 = i6;
                    if (r12 instanceof dm2) {
                        ((dm2) r12).e.i = fe4Var2;
                    }
                }
            }
            i6 = i3;
            iArr4 = iArr2;
            i = -1;
            z = true;
            i12 = i2 + 1;
            fe4VarArr2 = fe4VarArr;
        }
        int[] iArr9 = iArr4;
        ?? r3 = i6;
        while (i6 < fe4VarArr.length) {
            if (v9aVarArr[i6] != null || fe4VarArr[i6] == null) {
                iArr = iArr9;
            } else {
                iArr = iArr9;
                ya3 ya3Var2 = this.w[iArr[i6]];
                if (ya3Var2.c != 1) {
                    continue;
                } else {
                    int d3 = d(iArr, i6);
                    if (d3 != -1) {
                        dm2 dm2Var2 = (dm2) v9aVarArr[d3];
                        int i28 = ya3Var2.b;
                        boolean[] zArr5 = dm2Var2.d;
                        t9a[] t9aVarArr = dm2Var2.H;
                        for (int i29 = r3 == true ? 1 : 0; i29 < t9aVarArr.length; i29++) {
                            if (dm2Var2.b[i29] == i28) {
                                v2h.q(!zArr5[i29]);
                                zArr5[i29] = true;
                                t9aVarArr[i29].J(j, true);
                                v9aVarArr[i6] = new cm2(dm2Var2, dm2Var2, t9aVarArr[i29], i29);
                            }
                        }
                        ujd.a();
                        return 0L;
                    }
                    v9aVarArr[i6] = new t94();
                }
            }
            i6++;
            iArr9 = iArr;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length2 = v9aVarArr.length;
        for (int i30 = r3 == true ? 1 : 0; i30 < length2; i30++) {
            ?? r9 = v9aVarArr[i30];
            if (r9 instanceof dm2) {
                dm2 dm2Var3 = (dm2) r9;
                if (this.S) {
                    dm2Var3.S = true;
                }
                arrayList.add(dm2Var3);
            } else if (r9 instanceof bc4) {
                arrayList2.add((bc4) r9);
            }
        }
        dm2[] dm2VarArr = new dm2[arrayList.size()];
        this.L = dm2VarArr;
        arrayList.toArray(dm2VarArr);
        bc4[] bc4VarArr = new bc4[arrayList2.size()];
        this.M = bc4VarArr;
        arrayList2.toArray(bc4VarArr);
        yn2 yn2Var = this.x;
        AbstractList b3 = wyg.b(arrayList, new i61((byte) 4));
        yn2Var.getClass();
        this.N = new tv2(arrayList, b3);
        if (this.R) {
            this.R = r3;
            this.T = j;
            if (!this.S) {
                dm2[] dm2VarArr2 = this.L;
                int length3 = dm2VarArr2.length;
                int i31 = r3 == true ? 1 : 0;
                while (true) {
                    if (i31 >= length3) {
                        break;
                    }
                    if (dm2VarArr2[i31].A()) {
                        this.V = true;
                        dm2[] dm2VarArr3 = this.L;
                        int length4 = dm2VarArr3.length;
                        for (int i32 = r3 == true ? 1 : 0; i32 < length4; i32++) {
                            dm2VarArr3[i32].T = true;
                        }
                    } else {
                        i31++;
                    }
                }
            }
        }
        return j;
    }

    @Override // spa
    public final boolean f() {
        return this.N.f();
    }

    @Override // o67
    public final void g() {
        this.S = true;
    }

    @Override // spa
    public final long h() {
        return this.N.h();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
    
        if (r3 < (((r9.R1() + r7) + r10) - 1)) goto L18;
     */
    @Override // o67
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long i(long j, cga cgaVar) {
        long j2;
        long j3 = j;
        dm2[] dm2VarArr = this.L;
        int length = dm2VarArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            dm2 dm2Var = dm2VarArr[i2];
            if (dm2Var.a == 2) {
                sf3[] sf3VarArr = dm2Var.e.h;
                int length2 = sf3VarArr.length;
                while (i < length2) {
                    sf3 sf3Var = sf3VarArr[i];
                    fb3 fb3Var = sf3Var.d;
                    long j4 = sf3Var.f;
                    fb3 fb3Var2 = sf3Var.d;
                    if (fb3Var != null) {
                        long c = sf3Var.c();
                        if (c != 0) {
                            fb3Var2.getClass();
                            long B0 = fb3Var2.B0(j3, sf3Var.e) + j4;
                            long e = sf3Var.e(B0);
                            if (e < j3) {
                                if (c != -1) {
                                    fb3Var2.getClass();
                                }
                                j2 = sf3Var.e(B0 + 1);
                                return cgaVar.a(j3, e, j2);
                            }
                            j2 = e;
                            return cgaVar.a(j3, e, j2);
                        }
                    }
                    i++;
                    j3 = j;
                }
            } else {
                i2++;
                j3 = j;
            }
        }
        return j;
    }

    @Override // o67
    public final void k() {
        this.n.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3, types: [int] */
    /* JADX WARN: Type inference failed for: r5v2, types: [int] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26 */
    @Override // o67
    public final long l(long j) {
        int i;
        ij0 ij0Var;
        boolean J;
        int i2;
        boolean z;
        ij0 ij0Var2;
        dm2[] dm2VarArr = this.L;
        int length = dm2VarArr.length;
        boolean z2 = false;
        int i3 = 0;
        while (i3 < length) {
            dm2 dm2Var = dm2VarArr[i3];
            t9a[] t9aVarArr = dm2Var.H;
            t9a t9aVar = dm2Var.y;
            fa7 fa7Var = dm2Var.r;
            ?? r14 = dm2Var.w;
            dm2Var.N = j;
            dm2Var.Q = z2;
            dm2Var.R = z2;
            if (dm2Var.z()) {
                dm2Var.M = j;
                z = z2;
                i = i3;
            } else {
                ?? r15 = z2;
                while (true) {
                    if (r15 >= r14.size()) {
                        i = i3;
                        break;
                    }
                    ij0Var = (ij0) r14.get(r15);
                    long j2 = ij0Var.h;
                    i = i3;
                    if (j2 == j && ij0Var.w == -9223372036854775807L) {
                        break;
                    }
                    if (j2 > j) {
                        break;
                    }
                    r15++;
                    i3 = i;
                }
                ij0Var = null;
                if (ij0Var != null) {
                    J = t9aVar.I(ij0Var.d(0));
                } else {
                    long h = dm2Var.h();
                    J = t9aVar.J(j, h == Long.MIN_VALUE || j < h);
                }
                if (!J || (ij0Var2 = dm2Var.P) == null) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    if (ij0Var2.d(0) <= t9aVar.v()) {
                        J = false;
                    }
                }
                if (J) {
                    dm2Var.O = dm2Var.C(t9aVar.v(), i2);
                    for (t9a t9aVar2 : t9aVarArr) {
                        t9aVar2.J(j, true);
                    }
                } else {
                    dm2Var.M = j;
                    dm2Var.V = false;
                    r14.clear();
                    dm2Var.O = 0;
                    if (fa7Var.b0()) {
                        t9aVar.l();
                        for (t9a t9aVar3 : t9aVarArr) {
                            t9aVar3.l();
                        }
                        fa7Var.r();
                    } else {
                        fa7Var.d = null;
                        z = false;
                        t9aVar.G(false);
                        for (t9a t9aVar4 : dm2Var.H) {
                            t9aVar4.G(false);
                        }
                    }
                }
                z = false;
            }
            i3 = i + 1;
            z2 = z;
        }
        bc4[] bc4VarArr = this.M;
        int length2 = bc4VarArr.length;
        for (?? r5 = z2; r5 < length2; r5++) {
            bc4 bc4Var = bc4VarArr[r5];
            int b = ufe.b(bc4Var.c, j, true);
            bc4Var.h = b;
            bc4Var.n = (bc4Var.d && b == bc4Var.c.length) ? j : -9223372036854775807L;
        }
        return j;
    }

    @Override // o67
    public final void m(long j) {
        for (dm2 dm2Var : this.L) {
            t9a t9aVar = dm2Var.y;
            if (!dm2Var.z()) {
                int i = t9aVar.q;
                t9aVar.k(j, true);
                int i2 = t9aVar.q;
                if (i2 > i) {
                    long r = t9aVar.r();
                    int i3 = 0;
                    while (true) {
                        t9a[] t9aVarArr = dm2Var.H;
                        if (i3 >= t9aVarArr.length) {
                            break;
                        }
                        t9aVarArr[i3].k(r, dm2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(dm2Var.C(i2, 0), dm2Var.O);
                if (min > 0) {
                    ufe.d0(0, min, dm2Var.w);
                    dm2Var.O -= min;
                }
            }
        }
    }

    @Override // o67
    public final long o() {
        if (!this.V) {
            return -9223372036854775807L;
        }
        boolean z = false;
        for (dm2 dm2Var : this.L) {
            dm2Var.getClass();
            try {
                boolean z2 = dm2Var.R;
                dm2Var.R = false;
                z |= z2;
            } catch (Throwable th) {
                dm2Var.R = false;
                throw th;
            }
        }
        dm2[] dm2VarArr = this.L;
        int length = dm2VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                this.V = false;
                for (dm2 dm2Var2 : this.L) {
                    dm2Var2.T = false;
                }
            } else {
                if (dm2VarArr[i].A()) {
                    break;
                }
                i++;
            }
        }
        if (z) {
            return this.T;
        }
        return -9223372036854775807L;
    }

    @Override // o67
    public final void q(n67 n67Var, long j) {
        this.K = n67Var;
        n67Var.w(this);
    }

    @Override // o67
    public final j4e r() {
        return this.s;
    }

    @Override // spa
    public final boolean s(wn6 wn6Var) {
        return this.N.s(wn6Var);
    }

    @Override // spa
    public final long t() {
        return this.N.t();
    }

    @Override // spa
    public final void v(long j) {
        int i;
        dm2[] dm2VarArr = this.L;
        int length = dm2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            dm2 dm2Var = dm2VarArr[i2];
            if (!dm2Var.r.b0()) {
                long d = this.O.d(this.P);
                t9a t9aVar = dm2Var.y;
                v2h.q(!dm2Var.r.b0());
                if (!dm2Var.z() && d != -9223372036854775807L && !dm2Var.w.isEmpty()) {
                    ij0 x = dm2Var.x();
                    long j2 = x.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = x.n;
                    }
                    if (j2 > d) {
                        long s = t9aVar.s();
                        if (s > d) {
                            t9aVar.m(Math.max(d, t9aVar.t() + 1));
                            t9a[] t9aVarArr = dm2Var.H;
                            int length2 = t9aVarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                t9a t9aVar2 = t9aVarArr[i3];
                                t9aVar2.m(Math.max(d, t9aVar2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            dm2Var.h.C(d, dm2Var.a, s);
                            i2 = i + 1;
                        }
                    }
                }
            }
            i = i2;
            i2 = i + 1;
        }
        this.N.v(j);
    }
}
