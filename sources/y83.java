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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class y83 implements f07, kha {
    public static final Pattern T = Pattern.compile("CC([1-4])=(.+)");
    public static final Pattern U = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
    public final kq F;
    public final mu3 G;
    public e07 H;
    public ut2 K;
    public u83 L;
    public int M;
    public List N;
    public boolean P;
    public long Q;
    public final long R;
    public boolean S;
    public final int a;
    public final vj2 b;
    public final fdc c;
    public final pu3 d;
    public final cif e;
    public final cia f;
    public final long h;
    public final mh6 n;
    public final y37 r;
    public final ecc s;
    public final x83[] w;
    public final kn7 x;
    public final dp8 y;
    public boolean O = true;
    public gk2[] I = new gk2[0];
    public g84[] J = new g84[0];
    public final IdentityHashMap E = new IdentityHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public y83(int i, u83 u83Var, cia ciaVar, int i2, vj2 vj2Var, fdc fdcVar, pu3 pu3Var, mu3 mu3Var, cif cifVar, kq kqVar, long j, mh6 mh6Var, y37 y37Var, kn7 kn7Var, bw9 bw9Var, fp8 fp8Var) {
        int i3;
        int[][] iArr;
        boolean[] zArr;
        is4[][] is4VarArr;
        is4[] is4VarArr2;
        oh3 i4;
        Integer num;
        vj2 vj2Var2 = vj2Var;
        pu3 pu3Var2 = pu3Var;
        this.a = i;
        this.L = u83Var;
        this.f = ciaVar;
        this.M = i2;
        this.b = vj2Var2;
        this.c = fdcVar;
        this.d = pu3Var2;
        this.G = mu3Var;
        this.e = cifVar;
        this.F = kqVar;
        this.h = j;
        this.n = mh6Var;
        this.r = y37Var;
        this.x = kn7Var;
        boolean z = true;
        this.y = new dp8(u83Var, bw9Var, y37Var);
        int i5 = 0;
        kn7Var.getClass();
        zu5 zu5Var = bv5.b;
        li9 li9Var = li9.e;
        this.K = new ut2(li9Var, li9Var);
        of8 b = u83Var.b(i2);
        List list = b.d;
        this.N = list;
        List list2 = b.c;
        int size = list2.size();
        HashMap hashMap = new HashMap(i4f.a(size));
        ArrayList arrayList = new ArrayList(size);
        SparseArray sparseArray = new SparseArray(size);
        for (int i6 = 0; i6 < size; i6++) {
            hashMap.put(Long.valueOf(((ia) list2.get(i6)).a), Integer.valueOf(i6));
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Integer.valueOf(i6));
            arrayList.add(arrayList2);
            sparseArray.put(i6, arrayList2);
        }
        int i7 = 0;
        while (i7 < size) {
            ia iaVar = (ia) list2.get(i7);
            List list3 = iaVar.e;
            List list4 = iaVar.f;
            boolean z2 = z;
            oh3 i8 = i("http://dashif.org/guidelines/trickmode", list3);
            i8 = i8 == null ? i("http://dashif.org/guidelines/trickmode", list4) : i8;
            int intValue = (i8 == null || (num = (Integer) hashMap.get(Long.valueOf(Long.parseLong(i8.b)))) == null || !b(iaVar, (ia) list2.get(num.intValue()))) ? i7 : num.intValue();
            if (intValue == i7 && (i4 = i("urn:mpeg:dash:adaptation-set-switching:2016", list4)) != null) {
                String str = i4.b;
                String str2 = smc.a;
                String[] split = str.split(",", -1);
                int length = split.length;
                for (int i9 = i5; i9 < length; i9++) {
                    Integer num2 = (Integer) hashMap.get(Long.valueOf(Long.parseLong(split[i9])));
                    if (num2 != null && b(iaVar, (ia) list2.get(num2.intValue()))) {
                        intValue = Math.min(intValue, num2.intValue());
                    }
                }
            }
            if (intValue != i7) {
                List list5 = (List) sparseArray.get(i7);
                List list6 = (List) sparseArray.get(intValue);
                list6.addAll(list5);
                sparseArray.put(i7, list6);
                arrayList.remove(list5);
            }
            i7++;
            z = z2;
            i5 = 0;
        }
        boolean z3 = z;
        int size2 = arrayList.size();
        int[][] iArr2 = new int[size2][];
        for (int i10 = 0; i10 < size2; i10++) {
            int[] e = j1f.e((Collection) arrayList.get(i10));
            iArr2[i10] = e;
            Arrays.sort(e);
        }
        boolean[] zArr2 = new boolean[size2];
        is4[][] is4VarArr3 = new is4[size2][];
        int i11 = 0;
        int i12 = 0;
        while (i11 < size2) {
            int[] iArr3 = iArr2[i11];
            int length2 = iArr3.length;
            int i13 = 0;
            while (true) {
                if (i13 >= length2) {
                    iArr = iArr2;
                    break;
                }
                List list7 = ((ia) list2.get(iArr3[i13])).c;
                iArr = iArr2;
                for (int i14 = 0; i14 < list7.size(); i14++) {
                    if (!((yk9) list7.get(i14)).d.isEmpty()) {
                        zArr2[i11] = z3;
                        i12++;
                        break;
                    }
                }
                i13++;
                iArr2 = iArr;
            }
            int[] iArr4 = iArr[i11];
            int length3 = iArr4.length;
            int i15 = 0;
            while (true) {
                if (i15 >= length3) {
                    zArr = zArr2;
                    is4VarArr = is4VarArr3;
                    is4VarArr2 = new is4[0];
                    break;
                }
                int i16 = iArr4[i15];
                ia iaVar2 = (ia) list2.get(i16);
                List list8 = ((ia) list2.get(i16)).d;
                int[] iArr5 = iArr4;
                int i17 = 0;
                while (i17 < list8.size()) {
                    oh3 oh3Var = (oh3) list8.get(i17);
                    zArr = zArr2;
                    is4VarArr = is4VarArr3;
                    if ("urn:scte:dash:cc:cea-608:2015".equals(oh3Var.a)) {
                        hs4 hs4Var = new hs4();
                        hs4Var.s = wm7.n("application/cea-608");
                        hs4Var.a = g37.p(new StringBuilder(), iaVar2.a, ":cea608");
                        is4VarArr2 = o(oh3Var, T, new is4(hs4Var));
                        break;
                    }
                    if ("urn:scte:dash:cc:cea-708:2015".equals(oh3Var.a)) {
                        hs4 hs4Var2 = new hs4();
                        hs4Var2.s = wm7.n("application/cea-708");
                        hs4Var2.a = g37.p(new StringBuilder(), iaVar2.a, ":cea708");
                        is4VarArr2 = o(oh3Var, U, new is4(hs4Var2));
                        break;
                    }
                    i17++;
                    is4VarArr3 = is4VarArr;
                    zArr2 = zArr;
                }
                i15++;
                iArr4 = iArr5;
            }
            is4VarArr[i11] = is4VarArr2;
            i12 += is4VarArr2.length;
            i11++;
            is4VarArr3 = is4VarArr;
            iArr2 = iArr;
            zArr2 = zArr;
        }
        int[][] iArr6 = iArr2;
        boolean[] zArr3 = zArr2;
        is4[][] is4VarArr4 = is4VarArr3;
        int size3 = list.size() + i12 + size2;
        dcc[] dccVarArr = new dcc[size3];
        x83[] x83VarArr = new x83[size3];
        int i18 = 0;
        int i19 = 0;
        while (i19 < size2) {
            int[] iArr7 = iArr6[i19];
            ArrayList arrayList3 = new ArrayList();
            for (int i20 : iArr7) {
                arrayList3.addAll(((ia) list2.get(i20)).c);
            }
            int size4 = arrayList3.size();
            is4[] is4VarArr5 = new is4[size4];
            int i21 = 0;
            while (i21 < size4) {
                int i22 = size2;
                is4 is4Var = ((yk9) arrayList3.get(i21)).a;
                int i23 = i18;
                hs4 a = is4Var.a();
                a.W = pu3Var2.o(is4Var);
                is4VarArr5[i21] = new is4(a);
                i21++;
                size2 = i22;
                i18 = i23;
            }
            int i24 = size2;
            int i25 = i18;
            ia iaVar3 = (ia) list2.get(iArr7[0]);
            long j2 = iaVar3.a;
            String l = j2 != -1 ? Long.toString(j2) : ss9.j(i19, "unset:");
            int i26 = i25 + 1;
            if (zArr3[i19]) {
                i3 = i25 + 2;
            } else {
                i3 = i26;
                i26 = -1;
            }
            int i27 = is4VarArr4[i19].length != 0 ? i3 : -1;
            l(vj2Var2, is4VarArr5);
            List list9 = list2;
            dccVarArr[i25] = new dcc(l, is4VarArr5);
            int i28 = i25;
            x83VarArr[i28] = new x83(iaVar3.b, 0, iArr7, i25, i26, i27, is4VarArr4[i19].length, -1, null);
            int i29 = -1;
            if (i26 != -1) {
                String o = jo4.o(l, ":emsg");
                hs4 hs4Var3 = new hs4();
                hs4Var3.a = o;
                hs4Var3.s = wm7.n("application/x-emsg");
                hs4Var3.m = l;
                is4[] is4VarArr6 = new is4[z3];
                is4VarArr6[0] = new is4(hs4Var3);
                dccVarArr[i26] = new dcc(o, is4VarArr6);
                x83 x83Var = new x83(5, 1, iArr7, i28, -1, -1, -1, -1, null);
                i28 = i28;
                x83VarArr[i26] = x83Var;
                i29 = -1;
            }
            if (i27 != i29) {
                is4[] is4VarArr7 = is4VarArr4[i19];
                l(vj2Var2, is4VarArr7);
                int i30 = 0;
                while (i30 < is4VarArr7.length) {
                    is4 is4Var2 = is4VarArr7[i30];
                    is4[] is4VarArr8 = is4VarArr4[i19];
                    hs4 a2 = is4Var2.a();
                    a2.m = l;
                    int i31 = i28;
                    is4VarArr8[i30] = new is4(a2);
                    x83VarArr[i27] = new x83(3, 1, iArr7, i31, -1, -1, -1, -1, is4Var2);
                    dccVarArr[i27] = new dcc(l + ":cc:" + i30, is4VarArr4[i19][i30]);
                    i27++;
                    i30++;
                    i28 = i31;
                }
                i3 += is4VarArr7.length;
            }
            i18 = i3;
            i19++;
            size2 = i24;
            vj2Var2 = vj2Var;
            pu3Var2 = pu3Var;
            list2 = list9;
            z3 = true;
        }
        int i32 = 0;
        while (i32 < list.size()) {
            h84 h84Var = (h84) list.get(i32);
            hs4 hs4Var4 = new hs4();
            hs4Var4.a = h84Var.a();
            hs4Var4.s = wm7.n("application/x-emsg");
            dccVarArr[i18] = new dcc(h84Var.a() + ":" + i32, new is4(hs4Var4));
            x83VarArr[i18] = new x83(5, 2, new int[0], -1, -1, -1, -1, i32, null);
            i32++;
            i18++;
        }
        Pair create = Pair.create(new ecc(dccVarArr), x83VarArr);
        this.s = (ecc) create.first;
        this.w = (x83[]) create.second;
        this.R = Long.MIN_VALUE;
    }

    public static boolean b(ia iaVar, ia iaVar2) {
        int i = iaVar.b;
        List list = iaVar.c;
        int i2 = iaVar2.b;
        List list2 = iaVar2.c;
        if (i == i2) {
            if (list.isEmpty() || list2.isEmpty()) {
                return true;
            }
            is4 is4Var = ((yk9) list.get(0)).a;
            is4 is4Var2 = ((yk9) list2.get(0)).a;
            int i3 = is4Var.f & (-16385);
            int i4 = is4Var2.f & (-16385);
            if (Objects.equals(is4Var.d, is4Var2.d) && i3 == i4) {
                return true;
            }
        }
        return false;
    }

    public static oh3 i(String str, List list) {
        for (int i = 0; i < list.size(); i++) {
            oh3 oh3Var = (oh3) list.get(i);
            if (str.equals(oh3Var.a)) {
                return oh3Var;
            }
        }
        return null;
    }

    public static void l(vj2 vj2Var, is4[] is4VarArr) {
        for (int i = 0; i < is4VarArr.length; i++) {
            is4 is4Var = is4VarArr[i];
            w41 w41Var = (w41) vj2Var.c;
            if (w41Var.b && ((ytf) w41Var.c).g(is4Var)) {
                hs4 a = is4Var.a();
                String str = is4Var.l;
                a.s = wm7.n("application/x-media3-cues");
                a.T = ((ytf) w41Var.c).y(is4Var);
                StringBuilder sb = new StringBuilder();
                sb.append(is4Var.t);
                sb.append(str != null ? " ".concat(str) : "");
                a.k = sb.toString();
                a.x = Long.MAX_VALUE;
                is4Var = new is4(a);
            }
            is4VarArr[i] = is4Var;
        }
    }

    public static is4[] o(oh3 oh3Var, Pattern pattern, is4 is4Var) {
        String str = oh3Var.b;
        if (str == null) {
            return new is4[]{is4Var};
        }
        String str2 = smc.a;
        String[] split = str.split(";", -1);
        is4[] is4VarArr = new is4[split.length];
        for (int i = 0; i < split.length; i++) {
            Matcher matcher = pattern.matcher(split[i]);
            if (!matcher.matches()) {
                return new is4[]{is4Var};
            }
            int parseInt = Integer.parseInt(matcher.group(1));
            hs4 a = is4Var.a();
            a.a = is4Var.a + ":" + parseInt;
            a.S = parseInt;
            a.d = matcher.group(2);
            is4VarArr[i] = new is4(a);
        }
        return is4VarArr;
    }

    @Override // kha
    public final void c(lha lhaVar) {
        this.H.c(this);
    }

    @Override // lha
    public final boolean d() {
        return this.K.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0278 A[LOOP:10: B:137:0x0276->B:138:0x0278, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x028b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r29v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r29v2 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v8 */
    @Override // f07
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long e(da4[] da4VarArr, boolean[] zArr, a2a[] a2aVarArr, boolean[] zArr2, long j) {
        int i;
        boolean z;
        int[] iArr;
        int[] iArr2;
        int i2;
        int i3;
        int i4;
        dcc dccVar;
        int i5;
        cp8 cp8Var;
        int[] iArr3;
        long j2;
        ?? r13;
        boolean z2;
        boolean z3;
        da4[] da4VarArr2 = da4VarArr;
        int[] iArr4 = new int[da4VarArr2.length];
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i = -1;
            if (i7 >= da4VarArr2.length) {
                break;
            }
            da4 da4Var = da4VarArr2[i7];
            if (da4Var != null) {
                iArr4[i7] = this.s.b(da4Var.c());
            } else {
                iArr4[i7] = -1;
            }
            i7++;
        }
        for (int i8 = 0; i8 < da4VarArr2.length; i8++) {
            if (da4VarArr2[i8] == null || !zArr[i8]) {
                ?? r4 = a2aVarArr[i8];
                if (r4 instanceof gk2) {
                    ((gk2) r4).F(this);
                } else if (r4 instanceof fk2) {
                    fk2 fk2Var = (fk2) r4;
                    boolean[] zArr3 = fk2Var.e.d;
                    int i9 = fk2Var.c;
                    o7f.p(zArr3[i9]);
                    zArr3[i9] = false;
                }
                a2aVarArr[i8] = null;
            }
        }
        int i10 = 0;
        while (true) {
            z = true;
            if (i10 >= da4VarArr2.length) {
                break;
            }
            ?? r42 = a2aVarArr[i10];
            if ((r42 instanceof a64) || (r42 instanceof fk2)) {
                int j3 = j(iArr4, i10);
                if (j3 == -1) {
                    z3 = a2aVarArr[i10] instanceof a64;
                } else {
                    ?? r10 = a2aVarArr[i10];
                    z3 = (r10 instanceof fk2) && ((fk2) r10).a == a2aVarArr[j3];
                }
                if (!z3) {
                    ?? r43 = a2aVarArr[i10];
                    if (r43 instanceof fk2) {
                        fk2 fk2Var2 = (fk2) r43;
                        boolean[] zArr4 = fk2Var2.e.d;
                        int i11 = fk2Var2.c;
                        o7f.p(zArr4[i11]);
                        zArr4[i11] = false;
                    }
                    a2aVarArr[i10] = null;
                }
            }
            i10++;
        }
        int i12 = 0;
        while (i12 < da4VarArr2.length) {
            da4 da4Var2 = da4VarArr2[i12];
            if (da4Var2 == null) {
                iArr2 = iArr4;
                i2 = i6;
                i3 = i12;
            } else {
                ?? r12 = a2aVarArr[i12];
                if (r12 == null) {
                    zArr2[i12] = z;
                    x83 x83Var = this.w[iArr4[i12]];
                    byte b = x83Var.c;
                    if (b == 0) {
                        int i13 = x83Var.f;
                        ?? r29 = i13 != i ? z ? 1 : 0 : i6;
                        if (r29 != 0) {
                            dccVar = this.s.a(i13);
                            i4 = z ? 1 : 0;
                        } else {
                            i4 = i6;
                            dccVar = null;
                        }
                        yu5 p = bv5.p();
                        int i14 = i6;
                        if (x83Var.g != i) {
                            int i15 = i14;
                            z = z;
                            while (i15 < x83Var.h) {
                                x83[] x83VarArr = this.w;
                                boolean z4 = z == true ? 1 : 0;
                                is4 is4Var = x83VarArr[x83Var.g + i15].i;
                                if (is4Var != null) {
                                    p.c(is4Var);
                                }
                                i15++;
                                z = z4 ? 1 : 0;
                            }
                        }
                        int i16 = z;
                        li9 f = p.f();
                        int i17 = i4 + f.d;
                        int i18 = i12;
                        is4[] is4VarArr = new is4[i17];
                        int[] iArr5 = new int[i17];
                        if (r29 != 0) {
                            is4VarArr[i14] = dccVar.d[i14];
                            iArr5[i14] = 5;
                            i5 = i16;
                        } else {
                            i5 = i14;
                        }
                        yu5 p2 = bv5.p();
                        for (int i19 = i14; i19 < f.d; i19++) {
                            is4 is4Var2 = (is4) f.get(i19);
                            is4VarArr[i5] = is4Var2;
                            iArr5[i5] = 3;
                            p2.c(is4Var2);
                            i5++;
                        }
                        li9 f2 = p2.f();
                        if (!this.L.d || r29 == 0) {
                            cp8Var = null;
                        } else {
                            dp8 dp8Var = this.y;
                            cp8Var = new cp8(dp8Var, dp8Var.a);
                        }
                        u83 u83Var = this.L;
                        int i20 = this.M;
                        int[] iArr6 = x83Var.a;
                        long d = u83Var.d(i20);
                        List list = u83Var.b(i20).c;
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
                                e93 b2 = ((yk9) list2.get(i22)).b();
                                if (b2 != null && b2.Z1(d) != 0) {
                                    j2 = b2.c(b2.A0(j, d));
                                    break;
                                }
                            }
                            i21++;
                            iArr4 = iArr3;
                        }
                        long j4 = j2;
                        if (this.O) {
                            u83 u83Var2 = this.L;
                            int i23 = this.M;
                            int[] iArr7 = x83Var.a;
                            List list3 = u83Var2.b(i23).c;
                            yu5 p3 = bv5.p();
                            int length = iArr7.length;
                            for (int i24 = i14; i24 < length; i24++) {
                                p3.d(((ia) list3.get(iArr7[i24])).c);
                            }
                            li9 f3 = p3.f();
                            for (int i25 = i14; i25 < da4Var2.length(); i25++) {
                                is4 is4Var3 = ((yk9) f3.get(da4Var2.j(i25))).a;
                                if (!wm7.a(is4Var3.t, is4Var3.l)) {
                                    r13 = i16;
                                    break;
                                }
                            }
                        }
                        r13 = i14;
                        vj2 vj2Var = this.b;
                        mh6 mh6Var = this.n;
                        u83 u83Var3 = this.L;
                        cia ciaVar = this.f;
                        int i26 = this.M;
                        int[] iArr8 = x83Var.a;
                        int i27 = x83Var.b;
                        long j5 = this.h;
                        fdc fdcVar = this.c;
                        ca3 createDataSource = ((aa3) vj2Var.b).createDataSource();
                        if (fdcVar != null) {
                            createDataSource.addTransferListener(fdcVar);
                        }
                        i3 = i18;
                        cp8 cp8Var2 = cp8Var;
                        iArr2 = iArr3;
                        gk2 gk2Var = new gk2(x83Var.b, iArr5, is4VarArr, new kd3((w41) vj2Var.c, mh6Var, u83Var3, ciaVar, i26, iArr8, da4Var2, i27, createDataSource, j5, r29, f2, cp8Var), this, this.r, j, this.d, this.G, this.e, this.F, r13, j4, null);
                        long j6 = this.R;
                        if (gk2Var.S) {
                            long j7 = gk2Var.R;
                            if (j7 != Long.MIN_VALUE && (j6 == Long.MIN_VALUE || j6 > j7)) {
                                z2 = true;
                                gk2Var.R = j6;
                                gk2Var.y.K(j6);
                                for (y1a y1aVar : gk2Var.E) {
                                    y1aVar.K(j6);
                                }
                                i2 = 0;
                                if (z2) {
                                    gk2Var.S = false;
                                    gk2Var.f.c(gk2Var);
                                }
                                synchronized (this) {
                                    this.E.put(gk2Var, cp8Var2);
                                }
                                a2aVarArr[i3] = gk2Var;
                            }
                        }
                        z2 = false;
                        gk2Var.R = j6;
                        gk2Var.y.K(j6);
                        while (r9 < r6) {
                        }
                        i2 = 0;
                        if (z2) {
                        }
                        synchronized (this) {
                        }
                    } else {
                        iArr2 = iArr4;
                        i2 = i6;
                        i3 = i12;
                        if (b == 2) {
                            a2aVarArr[i3] = new g84((h84) this.N.get(x83Var.d), da4Var2.c().d[i2], this.L.d);
                        }
                    }
                } else {
                    iArr2 = iArr4;
                    i2 = i6;
                    i3 = i12;
                    if (r12 instanceof gk2) {
                        ((gk2) r12).e.i = da4Var2;
                    }
                }
            }
            i12 = i3 + 1;
            da4VarArr2 = da4VarArr;
            i6 = i2;
            iArr4 = iArr2;
            i = -1;
            z = true;
        }
        int[] iArr9 = iArr4;
        ?? r1 = i6;
        int i28 = r1;
        while (i28 < da4VarArr.length) {
            if (a2aVarArr[i28] != null || da4VarArr[i28] == null) {
                iArr = iArr9;
            } else {
                iArr = iArr9;
                x83 x83Var2 = this.w[iArr[i28]];
                if (x83Var2.c != 1) {
                    continue;
                } else {
                    int j8 = j(iArr, i28);
                    if (j8 != -1) {
                        gk2 gk2Var2 = (gk2) a2aVarArr[j8];
                        int i29 = x83Var2.b;
                        boolean[] zArr5 = gk2Var2.d;
                        y1a[] y1aVarArr = gk2Var2.E;
                        for (int i30 = r1; i30 < y1aVarArr.length; i30++) {
                            if (gk2Var2.b[i30] == i29) {
                                o7f.p(!zArr5[i30]);
                                zArr5[i30] = true;
                                y1aVarArr[i30].J(j, true);
                                a2aVarArr[i28] = new fk2(gk2Var2, gk2Var2, y1aVarArr[i30], i30);
                            }
                        }
                        vrb.a();
                        return 0L;
                    }
                    a2aVarArr[i28] = new a64();
                }
            }
            i28++;
            iArr9 = iArr;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length2 = a2aVarArr.length;
        for (int i31 = r1; i31 < length2; i31++) {
            ?? r9 = a2aVarArr[i31];
            if (r9 instanceof gk2) {
                gk2 gk2Var3 = (gk2) r9;
                if (this.P) {
                    gk2Var3.P = true;
                }
                arrayList.add(gk2Var3);
            } else if (r9 instanceof g84) {
                arrayList2.add((g84) r9);
            }
        }
        gk2[] gk2VarArr = new gk2[arrayList.size()];
        this.I = gk2VarArr;
        arrayList.toArray(gk2VarArr);
        g84[] g84VarArr = new g84[arrayList2.size()];
        this.J = g84VarArr;
        arrayList2.toArray(g84VarArr);
        kn7 kn7Var = this.x;
        AbstractList b3 = c4f.b(arrayList, new y41((byte) 4));
        kn7Var.getClass();
        this.K = new ut2(arrayList, b3);
        if (this.O) {
            this.O = r1;
            this.Q = j;
            if (!this.P) {
                gk2[] gk2VarArr2 = this.I;
                int length3 = gk2VarArr2.length;
                int i32 = r1;
                while (true) {
                    if (i32 >= length3) {
                        break;
                    }
                    if (gk2VarArr2[i32].C()) {
                        this.S = true;
                        gk2[] gk2VarArr3 = this.I;
                        int length4 = gk2VarArr3.length;
                        for (int i33 = r1; i33 < length4; i33++) {
                            gk2VarArr3[i33].Q = true;
                        }
                    } else {
                        i32++;
                    }
                }
            }
        }
        return j;
    }

    @Override // f07
    public final void f() {
        this.P = true;
    }

    @Override // lha
    public final long g() {
        return this.K.g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
    
        if (r3 < (((r9.P1() + r7) + r10) - 1)) goto L18;
     */
    @Override // f07
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long h(long j, b8a b8aVar) {
        long j2;
        long j3 = j;
        gk2[] gk2VarArr = this.I;
        int length = gk2VarArr.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            gk2 gk2Var = gk2VarArr[i2];
            if (gk2Var.a == 2) {
                id3[] id3VarArr = gk2Var.e.h;
                int length2 = id3VarArr.length;
                while (i < length2) {
                    id3 id3Var = id3VarArr[i];
                    e93 e93Var = id3Var.d;
                    long j4 = id3Var.f;
                    e93 e93Var2 = id3Var.d;
                    if (e93Var != null) {
                        long c = id3Var.c();
                        if (c != 0) {
                            e93Var2.getClass();
                            long A0 = e93Var2.A0(j3, id3Var.e) + j4;
                            long e = id3Var.e(A0);
                            if (e < j3) {
                                if (c != -1) {
                                    e93Var2.getClass();
                                }
                                j2 = id3Var.e(A0 + 1);
                                return b8aVar.a(j3, e, j2);
                            }
                            j2 = e;
                            return b8aVar.a(j3, e, j2);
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

    public final int j(int[] iArr, int i) {
        int i2 = iArr[i];
        if (i2 != -1) {
            x83[] x83VarArr = this.w;
            int i3 = x83VarArr[i2].e;
            for (int i4 = 0; i4 < iArr.length; i4++) {
                int i5 = iArr[i4];
                if (i5 == i3 && x83VarArr[i5].c == 0) {
                    return i4;
                }
            }
        }
        return -1;
    }

    @Override // f07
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
    @Override // f07
    public final long m(long j) {
        int i;
        zh0 zh0Var;
        boolean J;
        int i2;
        boolean z;
        zh0 zh0Var2;
        gk2[] gk2VarArr = this.I;
        int length = gk2VarArr.length;
        boolean z2 = false;
        int i3 = 0;
        while (i3 < length) {
            gk2 gk2Var = gk2VarArr[i3];
            y1a[] y1aVarArr = gk2Var.E;
            y1a y1aVar = gk2Var.y;
            y37 y37Var = gk2Var.r;
            ?? r14 = gk2Var.w;
            gk2Var.K = j;
            gk2Var.N = z2;
            gk2Var.O = z2;
            if (gk2Var.B()) {
                gk2Var.J = j;
                z = z2;
                i = i3;
            } else {
                ?? r15 = z2;
                while (true) {
                    if (r15 >= r14.size()) {
                        i = i3;
                        break;
                    }
                    zh0Var = (zh0) r14.get(r15);
                    long j2 = zh0Var.h;
                    i = i3;
                    if (j2 == j && zh0Var.w == -9223372036854775807L) {
                        break;
                    }
                    if (j2 > j) {
                        break;
                    }
                    r15++;
                    i3 = i;
                }
                zh0Var = null;
                if (zh0Var != null) {
                    J = y1aVar.I(zh0Var.e(0));
                } else {
                    long g = gk2Var.g();
                    J = y1aVar.J(j, g == Long.MIN_VALUE || j < g);
                }
                if (!J || (zh0Var2 = gk2Var.M) == null) {
                    i2 = 0;
                } else {
                    i2 = 0;
                    if (zh0Var2.e(0) <= y1aVar.v()) {
                        J = false;
                    }
                }
                if (J) {
                    gk2Var.L = gk2Var.E(y1aVar.v(), i2);
                    for (y1a y1aVar2 : y1aVarArr) {
                        y1aVar2.J(j, true);
                    }
                } else {
                    gk2Var.J = j;
                    gk2Var.S = false;
                    r14.clear();
                    gk2Var.L = 0;
                    if (y37Var.Y()) {
                        y1aVar.l();
                        for (y1a y1aVar3 : y1aVarArr) {
                            y1aVar3.l();
                        }
                        y37Var.s();
                    } else {
                        y37Var.d = null;
                        z = false;
                        y1aVar.G(false);
                        for (y1a y1aVar4 : gk2Var.E) {
                            y1aVar4.G(false);
                        }
                    }
                }
                z = false;
            }
            i3 = i + 1;
            z2 = z;
        }
        g84[] g84VarArr = this.J;
        int length2 = g84VarArr.length;
        for (?? r5 = z2; r5 < length2; r5++) {
            g84 g84Var = g84VarArr[r5];
            int b = smc.b(g84Var.c, j, true);
            g84Var.h = b;
            g84Var.n = (g84Var.d && b == g84Var.c.length) ? j : -9223372036854775807L;
        }
        return j;
    }

    @Override // f07
    public final void n(long j) {
        for (gk2 gk2Var : this.I) {
            y1a y1aVar = gk2Var.y;
            if (!gk2Var.B()) {
                int i = y1aVar.q;
                y1aVar.k(j, true);
                int i2 = y1aVar.q;
                if (i2 > i) {
                    long r = y1aVar.r();
                    int i3 = 0;
                    while (true) {
                        y1a[] y1aVarArr = gk2Var.E;
                        if (i3 >= y1aVarArr.length) {
                            break;
                        }
                        y1aVarArr[i3].k(r, gk2Var.d[i3]);
                        i3++;
                    }
                }
                int min = Math.min(gk2Var.E(i2, 0), gk2Var.L);
                if (min > 0) {
                    smc.Y(0, min, gk2Var.w);
                    gk2Var.L -= min;
                }
            }
        }
    }

    @Override // f07
    public final long p() {
        if (!this.S) {
            return -9223372036854775807L;
        }
        boolean z = false;
        for (gk2 gk2Var : this.I) {
            gk2Var.getClass();
            try {
                boolean z2 = gk2Var.O;
                gk2Var.O = false;
                z |= z2;
            } catch (Throwable th) {
                gk2Var.O = false;
                throw th;
            }
        }
        gk2[] gk2VarArr = this.I;
        int length = gk2VarArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                this.S = false;
                for (gk2 gk2Var2 : this.I) {
                    gk2Var2.Q = false;
                }
            } else {
                if (gk2VarArr[i].C()) {
                    break;
                }
                i++;
            }
        }
        if (z) {
            return this.Q;
        }
        return -9223372036854775807L;
    }

    @Override // f07
    public final void q(e07 e07Var, long j) {
        this.H = e07Var;
        e07Var.a(this);
    }

    @Override // f07
    public final ecc s() {
        return this.s;
    }

    @Override // lha
    public final boolean u(sh6 sh6Var) {
        return this.K.u(sh6Var);
    }

    @Override // lha
    public final long v() {
        return this.K.v();
    }

    @Override // lha
    public final void w(long j) {
        int i;
        gk2[] gk2VarArr = this.I;
        int length = gk2VarArr.length;
        int i2 = 0;
        while (i2 < length) {
            gk2 gk2Var = gk2VarArr[i2];
            if (!gk2Var.r.Y()) {
                long d = this.L.d(this.M);
                y1a y1aVar = gk2Var.y;
                o7f.p(!gk2Var.r.Y());
                if (!gk2Var.B() && d != -9223372036854775807L && !gk2Var.w.isEmpty()) {
                    zh0 y = gk2Var.y();
                    long j2 = y.x;
                    if (j2 == -9223372036854775807L) {
                        j2 = y.n;
                    }
                    if (j2 > d) {
                        long s = y1aVar.s();
                        if (s > d) {
                            y1aVar.m(Math.max(d, y1aVar.t() + 1));
                            y1a[] y1aVarArr = gk2Var.E;
                            int length2 = y1aVarArr.length;
                            int i3 = 0;
                            while (i3 < length2) {
                                y1a y1aVar2 = y1aVarArr[i3];
                                y1aVar2.m(Math.max(d, y1aVar2.t() + 1));
                                i3++;
                                i2 = i2;
                            }
                            i = i2;
                            gk2Var.h.A(d, gk2Var.a, s);
                            i2 = i + 1;
                        }
                    }
                }
            }
            i = i2;
            i2 = i + 1;
        }
        this.K.w(j);
    }
}
