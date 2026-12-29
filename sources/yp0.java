// default package

import android.graphics.Canvas;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yp0 extends d01 implements ax7 {
    public final ArrayList R1;
    public final List S1;
    public final List T1;
    public final List U1;
    public final bxb V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public ko0 a2;
    public int b2;
    public int c2;
    public int d2;
    public boolean e2;
    public int f2;
    public long g2;
    public int h2;
    public int i2;
    public long j2;
    public final n8 k2;
    public gj2 l2;
    public int m2;
    public yo0 n2;
    public final ymc o2;
    public String p2;
    public boolean q2;
    public boolean r2;
    public final pp0 s2;

    public yp0(e eVar, long j, ymc ymcVar) {
        super(eVar, false);
        this.R1 = new ArrayList();
        this.S1 = mp0.j() ? Arrays.asList(1, 3, 5, 7, 10, 25, 50) : Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        this.T1 = mp0.j() ? Arrays.asList(1, 3, 5, 7, 10, 25, 50) : Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        this.U1 = Arrays.asList(750, 10000, 50000);
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.Z1 = new ArrayList();
        int i = np0.w;
        this.b2 = 2;
        this.c2 = 0;
        int i2 = x88.w;
        this.d2 = 0;
        this.f2 = 12;
        long time = new Date().getTime() + 259200000;
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(time);
        calendar.set(14, 0);
        calendar.set(13, 0);
        int i3 = calendar.get(12);
        while (i3 % 5 != 0) {
            i3++;
        }
        calendar.set(12, i3);
        this.g2 = calendar.getTimeInMillis();
        this.h2 = 2;
        this.i2 = 2;
        this.p2 = "";
        this.r2 = true;
        this.s2 = new pp0(this, (byte) 0);
        this.o2 = ymcVar;
        this.t1 = 0.15f;
        this.w0 = false;
        this.x0 = false;
        this.U0 = false;
        this.v0 = 0;
        S0();
        ((ViewGroup.MarginLayoutParams) this.n1.getLayoutParams()).leftMargin = 0;
        ((ViewGroup.MarginLayoutParams) this.n1.getLayoutParams()).rightMargin = 0;
        if (ymcVar instanceof anc) {
            int i4 = np0.w;
            this.b2 = 3;
        }
        re3 re3Var = new re3();
        re3Var.n(350L);
        re3Var.o(i63.h);
        re3Var.C = false;
        re3Var.m = false;
        this.m1.setItemAnimator(re3Var);
        ch9 ch9Var = this.m1;
        int i5 = this.v0;
        ch9Var.setPadding(i5, 0, i5, nm.M(68.0f));
        this.m1.setOnScrollListener(new xp0());
        this.m1.setOnItemClickListener(new k0(this, eVar, (byte) 1));
        bxb O0 = mk7.w1(this.a).O0(Long.valueOf(-j));
        this.V1 = O0;
        ko0 ko0Var = this.a2;
        ArrayList arrayList = this.R1;
        ch9 ch9Var2 = this.m1;
        qp0 qp0Var = new qp0(this);
        qp0 qp0Var2 = new qp0(this);
        qp0 qp0Var3 = new qp0(this);
        ko0Var.e = arrayList;
        ko0Var.w = O0;
        ko0Var.f = ch9Var2;
        ko0Var.h = qp0Var;
        ko0Var.n = qp0Var2;
        ko0Var.s = qp0Var3;
        b1(false, false);
        n8 n8Var = new n8(getContext(), this.K0);
        this.k2 = n8Var;
        n8Var.setOnClickListener(new wp0(this, ymcVar, j, eVar));
        a1(false);
        this.b.addView(n8Var, euh.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        mp0.l(this.a, O0, new rp0(this, (byte) 0));
        ex7.f(this.a).b(this, ex7.D3);
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        ko0 ko0Var = new ko0(this.K0);
        this.a2 = ko0Var;
        return ko0Var;
    }

    @Override // d01
    public final CharSequence F0() {
        int i = this.c2;
        int i2 = np0.w;
        return i == 1 ? fj6.M0(2131749369, null) : fj6.a0("BoostingStartGiveaway", null, 2131753148, new Object[0]);
    }

    @Override // d01
    public final void I0(Canvas canvas, int i) {
        this.m2 = i;
    }

    public final ArrayList U0(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        etc X0 = X0(j);
        if (X0 != null) {
            for (int i = 0; i < X0.winners.size(); i++) {
                ftc ftcVar = X0.winners.get(i);
                if (!arrayList.contains(Integer.valueOf(ftcVar.users))) {
                    arrayList.add(Integer.valueOf(ftcVar.users));
                    arrayList2.add(Long.valueOf(ftcVar.per_user_stars));
                }
            }
        }
        return arrayList2;
    }

    public final int V0() {
        int i = this.b2;
        int i2 = np0.w;
        if (i == 2) {
            return ((Integer) this.S1.get(this.h2)).intValue();
        }
        List Y0 = Y0();
        int i3 = this.i2;
        if (i3 < 0 || i3 >= Y0.size()) {
            this.i2 = 0;
        }
        if (this.i2 >= Y0.size()) {
            return 0;
        }
        return ((Integer) Y0.get(this.i2)).intValue();
    }

    public final int W0() {
        int V0;
        int h;
        int i = this.b2;
        int i2 = np0.w;
        if (i == 2) {
            V0 = ((Integer) this.S1.get(this.h2)).intValue();
            h = mp0.h();
        } else {
            etc X0 = X0(this.j2);
            if (X0 != null) {
                return X0.yearly_boosts;
            }
            V0 = V0();
            h = mp0.h();
        }
        return h * V0;
    }

    public final etc X0(long j) {
        ArrayList s = h7b.v(this.a, false).s();
        if (s == null) {
            return null;
        }
        for (int i = 0; i < s.size(); i++) {
            etc etcVar = (etc) s.get(i);
            if (etcVar != null && etcVar.stars == j) {
                return etcVar;
            }
        }
        return null;
    }

    public final List Y0() {
        int i = this.b2;
        int i2 = np0.w;
        if (i == 2) {
            return this.S1;
        }
        ArrayList arrayList = new ArrayList();
        etc X0 = X0(this.j2);
        if (X0 != null) {
            for (int i3 = 0; i3 < X0.winners.size(); i3++) {
                ftc ftcVar = X0.winners.get(i3);
                if (!arrayList.contains(Integer.valueOf(ftcVar.users))) {
                    arrayList.add(Integer.valueOf(ftcVar.users));
                }
            }
        }
        return arrayList;
    }

    public final boolean Z0() {
        return this.o2 != null;
    }

    public final void a1(boolean z) {
        boolean Z0 = Z0();
        n8 n8Var = this.k2;
        if (Z0) {
            ymc ymcVar = this.o2;
            if (ymcVar instanceof anc) {
                n8Var.a(ymcVar.quantity, z);
                return;
            } else {
                n8Var.a(mp0.h() * ymcVar.quantity, z);
                return;
            }
        }
        int i = this.c2;
        int i2 = np0.w;
        if (i == 0) {
            n8Var.a(W0(), z);
            return;
        }
        ArrayList arrayList = this.X1;
        int h = mp0.h() * arrayList.size();
        boolean z2 = arrayList.size() > 0;
        n8Var.e = true;
        w61 w61Var = n8Var.a;
        w61Var.k();
        w61Var.setShowZero(true);
        w61Var.setEnabled(z2);
        w61Var.c(h, z);
        w61Var.i(fj6.M0(2131749369, null), z, true);
        ane.h(yle.b5, n8Var.c, n8Var.b);
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x06ae  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x05c6  */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b1(boolean z, boolean z2) {
        byte b;
        ?? r10;
        int i;
        boolean z3;
        String str;
        ?? r102;
        ko0 ko0Var;
        ?? r103;
        int i2;
        int i3;
        long longValue;
        ArrayList arrayList = this.R1;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        int i4 = this.b2;
        int i5 = np0.w;
        boolean z4 = i4 == 3;
        jo0 jo0Var = new jo0(0, false);
        jo0Var.g = z4;
        arrayList.add(jo0Var);
        boolean Z0 = Z0();
        ArrayList arrayList3 = this.X1;
        ymc ymcVar = this.o2;
        if (Z0) {
            jo0 jo0Var2 = new jo0(14, false);
            jo0Var2.f = ymcVar;
            arrayList.add(jo0Var2);
        } else {
            int size = arrayList3.size();
            jo0 jo0Var3 = new jo0(2, this.b2 == 2);
            jo0Var3.l = (byte) 2;
            jo0Var3.i = size;
            jo0Var3.f = null;
            arrayList.add(jo0Var3);
            int size2 = arrayList3.size();
            jo0 jo0Var4 = new jo0(2, this.b2 == 3);
            jo0Var4.l = (byte) 3;
            jo0Var4.i = size2;
            jo0Var4.f = null;
            arrayList.add(jo0Var4);
        }
        arrayList.add(new jo0(4, false));
        bxb bxbVar = this.V1;
        boolean V = qe2.V(bxbVar);
        int i6 = this.b2;
        ArrayList arrayList4 = this.Y1;
        ArrayList arrayList5 = this.W1;
        if (i6 == 3) {
            if (!Z0()) {
                String M0 = fj6.M0(2131753155, null);
                int W0 = W0();
                jo0 jo0Var5 = new jo0(13, false);
                jo0Var5.c = M0;
                jo0Var5.i = W0;
                arrayList.add(jo0Var5);
                ArrayList s = h7b.v(this.a, false).s();
                ArrayList arrayList6 = new ArrayList();
                if (s != null) {
                    for (int i7 = 0; i7 < s.size(); i7++) {
                        etc etcVar = (etc) s.get(i7);
                        if (etcVar != null && !arrayList6.contains(Long.valueOf(etcVar.stars))) {
                            arrayList6.add(Long.valueOf(etcVar.stars));
                        }
                    }
                }
                int i8 = 0;
                for (int i9 = 0; i9 < arrayList6.size(); i9 = i2 + 1) {
                    etc X0 = X0(((Long) arrayList6.get(i9)).longValue());
                    if (!X0.missingStorePrice) {
                        if (this.j2 == 0 && X0.isDefault) {
                            this.j2 = X0.stars;
                        }
                        if (!X0.extended || this.e2) {
                            int i10 = i8 + 1;
                            int i11 = this.e2 ? i9 : i9 + 2;
                            long j = X0.stars;
                            ArrayList U0 = U0(j);
                            if (U0.isEmpty()) {
                                float f = j;
                                i2 = i9;
                                i3 = i10;
                                ArrayList U02 = U0(this.j2);
                                int i12 = this.i2;
                                if (i12 < 0 || i12 >= U02.size()) {
                                    this.i2 = 0;
                                }
                                longValue = Math.round(f / (this.i2 >= U02.size() ? 1L : ((Long) U02.get(this.i2)).longValue()));
                            } else {
                                i2 = i9;
                                i3 = i10;
                                longValue = ((Long) U0.get(Utilities.j(this.i2, U0.size() - 1, 0))).longValue();
                            }
                            arrayList.add(jo0.d(X0, i11, longValue, this.j2 == X0.stars, true));
                            i8 = i3;
                        }
                    }
                    i2 = i9;
                }
                if (!this.e2 && i8 < arrayList6.size()) {
                    arrayList.add(new jo0(18, false));
                }
                if (i8 <= 0) {
                    arrayList.add(jo0.d(null, 0, 1L, false, true));
                    arrayList.add(jo0.d(null, 1, 1L, false, true));
                    arrayList.add(jo0.d(null, 2, 1L, false, false));
                }
                jo0Var5.i = W0();
                arrayList.add(jo0.c(fj6.M0(2131753154, null), false));
                List Y0 = Y0();
                int i13 = this.i2;
                if (i13 < 0 || i13 >= Y0.size()) {
                    this.i2 = 0;
                }
                if (Y0.size() > 1) {
                    arrayList.add(jo0.f(fj6.M0(2131753150, null)));
                    List Y02 = Y0();
                    int i14 = this.i2;
                    jo0 jo0Var6 = new jo0(5, false);
                    jo0Var6.k = Y02;
                    jo0Var6.i = i14;
                    arrayList.add(jo0Var6);
                    arrayList.add(jo0.c(fj6.M0(2131753149, null), false));
                }
            } else if (ymcVar instanceof anc) {
                this.j2 = ((anc) ymcVar).stars;
            }
            arrayList.add(jo0.f(fj6.M0(2131753513, null)));
            if (!Z0()) {
                arrayList.add(jo0.b(W0(), bxbVar, false));
            } else if (ymcVar instanceof anc) {
                arrayList.add(jo0.b(ymcVar.quantity, bxbVar, false));
            } else {
                arrayList.add(jo0.b(mp0.h() * ymcVar.quantity, bxbVar, false));
            }
            int size3 = arrayList5.size();
            int i15 = 0;
            while (i15 < size3) {
                Object obj = arrayList5.get(i15);
                i15++;
                TLObject tLObject = (TLObject) obj;
                if (tLObject instanceof bxb) {
                    arrayList.add(jo0.b(W0(), (bxb) tLObject, true));
                }
                if (tLObject instanceof g8c) {
                    int W02 = W0();
                    jo0 jo0Var7 = new jo0(9, false);
                    jo0Var7.d = (g8c) tLObject;
                    jo0Var7.e = null;
                    jo0Var7.g = true;
                    jo0Var7.i = W02;
                    arrayList.add(jo0Var7);
                }
            }
            if (arrayList5.size() < mp0.g()) {
                r103 = 0;
                arrayList.add(new jo0(8, false));
            } else {
                r103 = 0;
            }
            arrayList.add(jo0.c(fj6.M0(2131753508, null), r103));
            arrayList.add(jo0.f(fj6.M0(2131753491, null)));
            int i16 = x88.w;
            arrayList.add(jo0.e(r103, this.d2, arrayList4, true));
            arrayList.add(jo0.e(1, this.d2, arrayList4, r103));
            arrayList.add(jo0.c(fj6.M0(V ? 2131753506 : 2131753505, null), r103));
        } else {
            String str2 = null;
            if (this.c2 == 0) {
                if (!Z0()) {
                    String M02 = fj6.M0(2131753278, null);
                    int W03 = W0();
                    jo0 jo0Var8 = new jo0(13, false);
                    jo0Var8.c = M02;
                    jo0Var8.i = W03;
                    arrayList.add(jo0Var8);
                    int i17 = this.h2;
                    jo0 jo0Var9 = new jo0(5, false);
                    jo0Var9.k = this.S1;
                    jo0Var9.i = i17;
                    arrayList.add(jo0Var9);
                    str2 = null;
                    arrayList.add(jo0.c(fj6.M0(2131753507, null), false));
                }
                arrayList.add(jo0.f(fj6.M0(2131753513, str2)));
                if (!Z0()) {
                    arrayList.add(jo0.b(W0(), bxbVar, false));
                } else if (ymcVar instanceof anc) {
                    arrayList.add(jo0.b(ymcVar.quantity, bxbVar, false));
                } else {
                    arrayList.add(jo0.b(mp0.h() * ymcVar.quantity, bxbVar, false));
                }
                int size4 = arrayList5.size();
                int i18 = 0;
                while (i18 < size4) {
                    Object obj2 = arrayList5.get(i18);
                    i18++;
                    TLObject tLObject2 = (TLObject) obj2;
                    if (tLObject2 instanceof bxb) {
                        arrayList.add(jo0.b(W0(), (bxb) tLObject2, true));
                    }
                    if (tLObject2 instanceof g8c) {
                        int W04 = W0();
                        jo0 jo0Var10 = new jo0(9, false);
                        jo0Var10.d = (g8c) tLObject2;
                        jo0Var10.e = null;
                        jo0Var10.g = true;
                        jo0Var10.i = W04;
                        arrayList.add(jo0Var10);
                    }
                }
                if (arrayList5.size() < mp0.g()) {
                    r10 = 0;
                    arrayList.add(new jo0(8, false));
                } else {
                    r10 = 0;
                }
                arrayList.add(jo0.c(fj6.M0(2131753508, null), r10));
                arrayList.add(jo0.f(fj6.M0(2131753491, null)));
                int i19 = x88.w;
                arrayList.add(jo0.e(r10, this.d2, arrayList4, true));
                arrayList.add(jo0.e(1, this.d2, arrayList4, r10));
                str2 = null;
                arrayList.add(jo0.c(fj6.M0(V ? 2131753506 : 2131753505, null), r10));
            }
            if (!Z0()) {
                arrayList.add(jo0.f(fj6.M0(2131753492, str2)));
                int i20 = this.c2;
                int i21 = np0.w;
                ArrayList c = mp0.c(i20 == 0 ? V0() : arrayList3.size(), this.Z1);
                int i22 = 0;
                while (i22 < c.size()) {
                    umc umcVar = (umc) c.get(i22);
                    int i23 = umcVar.months;
                    int i24 = this.c2;
                    int i25 = np0.w;
                    int V0 = i24 == 0 ? V0() : arrayList3.size();
                    long j2 = umcVar.amount;
                    int i26 = this.f2;
                    String str3 = umcVar.currency;
                    boolean z5 = i22 != c.size() + (-1);
                    ArrayList arrayList7 = c;
                    int i27 = i22;
                    jo0 jo0Var11 = new jo0(12, i23 == i26);
                    jo0Var11.i = i23;
                    jo0Var11.j = V0;
                    jo0Var11.h = j2;
                    jo0Var11.g = z5;
                    jo0Var11.c = str3;
                    jo0Var11.m = umcVar;
                    arrayList.add(jo0Var11);
                    i22 = i27 + 1;
                    c = arrayList7;
                }
            }
            if (!Z0()) {
                b = 3;
                arrayList.add(jo0.c(nm.S2(fj6.M0(2131753142, null), yle.Rc, 0, new pp0(this, b), this.K0), true));
                i = this.b2;
                int i28 = np0.w;
                if (i != b || this.c2 == 0) {
                    String M03 = fj6.M0(2131753439, null);
                    boolean z6 = this.q2;
                    int i29 = brb.P;
                    jo0 jo0Var12 = new jo0(15, z6);
                    jo0Var12.c = M03;
                    jo0Var12.g = z6;
                    jo0Var12.l = (byte) 1;
                    arrayList.add(jo0Var12);
                    if (this.q2) {
                        z3 = false;
                        str = null;
                        arrayList.add(jo0.c(fj6.M0(this.b2 == 3 ? 2131753192 : 2131753440, null), false));
                    } else {
                        int V02 = Z0() ? ymcVar.quantity : V0();
                        z3 = false;
                        jo0 jo0Var13 = new jo0(16, false);
                        jo0Var13.i = V02;
                        arrayList.add(jo0Var13);
                        String G = fj6.G(this.f2, "BoldMonths", new Object[0]);
                        int i30 = this.b2;
                        String str4 = this.p2;
                        if (i30 == 3) {
                            boolean isEmpty = str4.isEmpty();
                            long j3 = this.j2;
                            if (isEmpty) {
                                arrayList.add(jo0.c(nm.X2(fj6.G((int) j3, "BoostingStarsGiveawayAdditionPrizeCountHint", new Object[0])), false));
                            } else {
                                arrayList.add(jo0.c(nm.X2(fj6.G((int) j3, "BoostingStarsGiveawayAdditionPrizeCountNameHint", Integer.valueOf(V02), this.p2)), false));
                            }
                        } else if (str4.isEmpty()) {
                            arrayList.add(jo0.c(nm.X2(fj6.G(V02, "BoostingGiveawayAdditionPrizeCountHint", G)), false));
                        } else {
                            arrayList.add(jo0.c(nm.X2(fj6.G(V02, "BoostingGiveawayAdditionPrizeCountNameHint", this.p2, G)), false));
                        }
                        str = null;
                    }
                    arrayList.add(jo0.f(fj6.M0(2131753493, str)));
                    long j4 = this.g2;
                    jo0 jo0Var14 = new jo0(10, z3);
                    jo0Var14.h = j4;
                    arrayList.add(jo0Var14);
                    if (this.b2 != 3) {
                        if (Z0()) {
                            r102 = 0;
                            arrayList.add(jo0.c(fj6.G(ymcVar.quantity, V ? "BoostingStarsChooseRandom" : "BoostingStarsChooseRandomGroup", fj6.G((int) this.j2, "BoostingStarsChooseRandomStars", new Object[0])), false));
                        } else {
                            r102 = 0;
                            arrayList.add(jo0.c(fj6.G(V0(), V ? "BoostingStarsChooseRandom" : "BoostingStarsChooseRandomGroup", fj6.G((int) this.j2, "BoostingStarsChooseRandomStars", new Object[0])), false));
                        }
                    } else {
                        r102 = 0;
                        r102 = 0;
                        if (Z0()) {
                            arrayList.add(jo0.c(fj6.G(ymcVar.quantity, V ? "BoostingChooseRandom" : "BoostingChooseRandomGroup", new Object[0]), false));
                        } else {
                            arrayList.add(jo0.c(fj6.G(V0(), V ? "BoostingChooseRandom" : "BoostingChooseRandomGroup", new Object[0]), false));
                        }
                    }
                    String M04 = fj6.M0(2131753323, null);
                    jo0 jo0Var15 = new jo0(15, this.r2);
                    jo0Var15.c = M04;
                    jo0Var15.g = r102;
                    jo0Var15.l = r102;
                    arrayList.add(jo0Var15);
                    if (Z0()) {
                        arrayList.add(jo0.c(fj6.M0(2131753322, null), r102));
                    } else {
                        arrayList.add(jo0.c(nm.S2(fj6.M0(2131753322, null).concat(this.b2 != 3 ? "\n\n".concat(fj6.M0(2131753142, null)) : ""), yle.Rc, 0, new pp0(this, (byte) 4), this.K0), true));
                    }
                }
                ko0Var = this.a2;
                if (ko0Var == null && z2) {
                    if (z) {
                        ko0Var.E(arrayList2, arrayList);
                        return;
                    } else {
                        ko0Var.f();
                        return;
                    }
                }
            }
        }
        b = 3;
        i = this.b2;
        int i282 = np0.w;
        if (i != b) {
        }
        String M032 = fj6.M0(2131753439, null);
        boolean z62 = this.q2;
        int i292 = brb.P;
        jo0 jo0Var122 = new jo0(15, z62);
        jo0Var122.c = M032;
        jo0Var122.g = z62;
        jo0Var122.l = (byte) 1;
        arrayList.add(jo0Var122);
        if (this.q2) {
        }
        arrayList.add(jo0.f(fj6.M0(2131753493, str)));
        long j42 = this.g2;
        jo0 jo0Var142 = new jo0(10, z3);
        jo0Var142.h = j42;
        arrayList.add(jo0Var142);
        if (this.b2 != 3) {
        }
        String M042 = fj6.M0(2131753323, null);
        jo0 jo0Var152 = new jo0(15, this.r2);
        jo0Var152.c = M042;
        jo0Var152.g = r102;
        jo0Var152.l = r102;
        arrayList.add(jo0Var152);
        if (Z0()) {
        }
        ko0Var = this.a2;
        if (ko0Var == null) {
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ch9 ch9Var;
        if (i == ex7.D3 && (ch9Var = this.m1) != null && ch9Var.K) {
            b1(true, true);
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        yo0 yo0Var = this.n2;
        if (yo0Var != null) {
            yo0Var.run();
        }
        ex7.f(this.a).n(this, ex7.D3);
    }
}
