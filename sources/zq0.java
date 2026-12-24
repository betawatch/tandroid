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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zq0 extends k11 implements f38 {
    public final ArrayList R1;
    public final List S1;
    public final List T1;
    public final List U1;
    public final TLRPC.Chat V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public kp0 a2;
    public int b2;
    public int c2;
    public int d2;
    public boolean e2;
    public int f2;
    public long g2;
    public int h2;
    public int i2;
    public long j2;
    public final p8 k2;
    public bm2 l2;
    public int m2;
    public yp0 n2;
    public final TL_stories.PrepaidGiveaway o2;
    public String p2;
    public boolean q2;
    public boolean r2;
    public final qq0 s2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zq0(e eVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        super(eVar, false);
        byte b = 5;
        this.R1 = new ArrayList();
        this.S1 = nq0.j() ? Arrays.asList(1, 3, 5, 7, 10, 25, 50) : Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        this.T1 = nq0.j() ? Arrays.asList(1, 3, 5, 7, 10, 25, 50) : Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        this.U1 = Arrays.asList(750, 10000, 50000);
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.Z1 = new ArrayList();
        int i = oq0.w;
        this.b2 = 2;
        this.c2 = 0;
        int i2 = ef8.w;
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
        this.s2 = new qq0(this, (byte) 0);
        this.o2 = prepaidGiveaway;
        this.t1 = 0.15f;
        this.w0 = false;
        this.x0 = false;
        this.U0 = false;
        this.v0 = 0;
        S0();
        ((ViewGroup.MarginLayoutParams) this.n1.getLayoutParams()).leftMargin = 0;
        ((ViewGroup.MarginLayoutParams) this.n1.getLayoutParams()).rightMargin = 0;
        if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
            int i4 = oq0.w;
            this.b2 = 3;
        }
        th3 th3Var = new th3();
        th3Var.n(350L);
        th3Var.o(m93.h);
        th3Var.C = false;
        th3Var.m = false;
        this.m1.setItemAnimator(th3Var);
        uo9 uo9Var = this.m1;
        int i5 = this.v0;
        uo9Var.setPadding(i5, 0, i5, cn.M(68.0f));
        this.m1.setOnScrollListener(new yq0());
        this.m1.setOnItemClickListener(new k0(this, eVar, (byte) 1));
        TLRPC.Chat N0 = pq7.v1(this.a).N0(Long.valueOf(-j));
        this.V1 = N0;
        kp0 kp0Var = this.a2;
        ArrayList arrayList = this.R1;
        uo9 uo9Var2 = this.m1;
        rq0 rq0Var = new rq0(this);
        rq0 rq0Var2 = new rq0(this);
        rq0 rq0Var3 = new rq0(this);
        kp0Var.e = arrayList;
        kp0Var.w = N0;
        kp0Var.f = uo9Var2;
        kp0Var.h = rq0Var;
        kp0Var.n = rq0Var2;
        kp0Var.s = rq0Var3;
        b1(false, false);
        p8 p8Var = new p8(getContext(), this.K0);
        this.k2 = p8Var;
        p8Var.setOnClickListener(new xq0(this, prepaidGiveaway, j, eVar));
        a1(false);
        this.b.addView(p8Var, mgf.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        nq0.l(this.a, N0, new sq0(this, b));
        j38.f(this.a).b(this, j38.D3);
    }

    @Override // k11
    public final to9 C0(uo9 uo9Var) {
        kp0 kp0Var = new kp0(this.K0);
        this.a2 = kp0Var;
        return kp0Var;
    }

    @Override // k11
    public final CharSequence F0() {
        int i = this.c2;
        int i2 = oq0.w;
        return i == 1 ? xo6.M0(2131749366, null) : xo6.a0("BoostingStartGiveaway", null, 2131753148, new Object[0]);
    }

    @Override // k11
    public final void I0(Canvas canvas, int i) {
        this.m2 = i;
    }

    public final ArrayList U0(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TL_stars.TL_starsGiveawayOption X0 = X0(j);
        if (X0 != null) {
            for (int i = 0; i < X0.winners.size(); i++) {
                TL_stars.TL_starsGiveawayWinnersOption tL_starsGiveawayWinnersOption = X0.winners.get(i);
                if (!arrayList.contains(Integer.valueOf(tL_starsGiveawayWinnersOption.users))) {
                    arrayList.add(Integer.valueOf(tL_starsGiveawayWinnersOption.users));
                    arrayList2.add(Long.valueOf(tL_starsGiveawayWinnersOption.per_user_stars));
                }
            }
        }
        return arrayList2;
    }

    public final int V0() {
        int i = this.b2;
        int i2 = oq0.w;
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
        int i2 = oq0.w;
        if (i == 2) {
            V0 = ((Integer) this.S1.get(this.h2)).intValue();
            h = nq0.h();
        } else {
            TL_stars.TL_starsGiveawayOption X0 = X0(this.j2);
            if (X0 != null) {
                return X0.yearly_boosts;
            }
            V0 = V0();
            h = nq0.h();
        }
        return h * V0;
    }

    public final TL_stars.TL_starsGiveawayOption X0(long j) {
        ArrayList s = ygb.v(this.a, false).s();
        if (s == null) {
            return null;
        }
        for (int i = 0; i < s.size(); i++) {
            TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) s.get(i);
            if (tL_starsGiveawayOption != null && tL_starsGiveawayOption.stars == j) {
                return tL_starsGiveawayOption;
            }
        }
        return null;
    }

    public final List Y0() {
        int i = this.b2;
        int i2 = oq0.w;
        if (i == 2) {
            return this.S1;
        }
        ArrayList arrayList = new ArrayList();
        TL_stars.TL_starsGiveawayOption X0 = X0(this.j2);
        if (X0 != null) {
            for (int i3 = 0; i3 < X0.winners.size(); i3++) {
                TL_stars.TL_starsGiveawayWinnersOption tL_starsGiveawayWinnersOption = X0.winners.get(i3);
                if (!arrayList.contains(Integer.valueOf(tL_starsGiveawayWinnersOption.users))) {
                    arrayList.add(Integer.valueOf(tL_starsGiveawayWinnersOption.users));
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
        p8 p8Var = this.k2;
        if (Z0) {
            TL_stories.PrepaidGiveaway prepaidGiveaway = this.o2;
            if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                p8Var.a(prepaidGiveaway.quantity, z);
                return;
            } else {
                p8Var.a(nq0.h() * prepaidGiveaway.quantity, z);
                return;
            }
        }
        int i = this.c2;
        int i2 = oq0.w;
        if (i == 0) {
            p8Var.a(W0(), z);
            return;
        }
        ArrayList arrayList = this.X1;
        int h = nq0.h() * arrayList.size();
        boolean z2 = arrayList.size() > 0;
        p8Var.e = true;
        f81 f81Var = p8Var.a;
        f81Var.k();
        f81Var.setShowZero(true);
        f81Var.setEnabled(z2);
        f81Var.c(h, z);
        f81Var.i(xo6.M0(2131749366, null), z, true);
        n9c.h(l8c.b5, p8Var.c, p8Var.b);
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
        kp0 kp0Var;
        ?? r103;
        int i2;
        int i3;
        long longValue;
        ArrayList arrayList = this.R1;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        int i4 = this.b2;
        int i5 = oq0.w;
        boolean z4 = i4 == 3;
        jp0 jp0Var = new jp0(0, false);
        jp0Var.g = z4;
        arrayList.add(jp0Var);
        boolean Z0 = Z0();
        ArrayList arrayList3 = this.X1;
        TL_stories.PrepaidGiveaway prepaidGiveaway = this.o2;
        if (Z0) {
            jp0 jp0Var2 = new jp0(14, false);
            jp0Var2.f = prepaidGiveaway;
            arrayList.add(jp0Var2);
        } else {
            int size = arrayList3.size();
            jp0 jp0Var3 = new jp0(2, this.b2 == 2);
            jp0Var3.l = (byte) 2;
            jp0Var3.i = size;
            jp0Var3.f = null;
            arrayList.add(jp0Var3);
            int size2 = arrayList3.size();
            jp0 jp0Var4 = new jp0(2, this.b2 == 3);
            jp0Var4.l = (byte) 3;
            jp0Var4.i = size2;
            jp0Var4.f = null;
            arrayList.add(jp0Var4);
        }
        arrayList.add(new jp0(4, false));
        TLRPC.Chat chat = this.V1;
        boolean V = hh2.V(chat);
        int i6 = this.b2;
        ArrayList arrayList4 = this.Y1;
        ArrayList arrayList5 = this.W1;
        if (i6 == 3) {
            if (!Z0()) {
                String M0 = xo6.M0(2131753155, null);
                int W0 = W0();
                jp0 jp0Var5 = new jp0(13, false);
                jp0Var5.c = M0;
                jp0Var5.i = W0;
                arrayList.add(jp0Var5);
                ArrayList s = ygb.v(this.a, false).s();
                ArrayList arrayList6 = new ArrayList();
                if (s != null) {
                    for (int i7 = 0; i7 < s.size(); i7++) {
                        TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = (TL_stars.TL_starsGiveawayOption) s.get(i7);
                        if (tL_starsGiveawayOption != null && !arrayList6.contains(Long.valueOf(tL_starsGiveawayOption.stars))) {
                            arrayList6.add(Long.valueOf(tL_starsGiveawayOption.stars));
                        }
                    }
                }
                int i8 = 0;
                for (int i9 = 0; i9 < arrayList6.size(); i9 = i2 + 1) {
                    TL_stars.TL_starsGiveawayOption X0 = X0(((Long) arrayList6.get(i9)).longValue());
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
                            arrayList.add(jp0.d(X0, i11, longValue, this.j2 == X0.stars, true));
                            i8 = i3;
                        }
                    }
                    i2 = i9;
                }
                if (!this.e2 && i8 < arrayList6.size()) {
                    arrayList.add(new jp0(18, false));
                }
                if (i8 <= 0) {
                    arrayList.add(jp0.d(null, 0, 1L, false, true));
                    arrayList.add(jp0.d(null, 1, 1L, false, true));
                    arrayList.add(jp0.d(null, 2, 1L, false, false));
                }
                jp0Var5.i = W0();
                arrayList.add(jp0.c(xo6.M0(2131753154, null), false));
                List Y0 = Y0();
                int i13 = this.i2;
                if (i13 < 0 || i13 >= Y0.size()) {
                    this.i2 = 0;
                }
                if (Y0.size() > 1) {
                    arrayList.add(jp0.f(xo6.M0(2131753150, null)));
                    List Y02 = Y0();
                    int i14 = this.i2;
                    jp0 jp0Var6 = new jp0(5, false);
                    jp0Var6.k = Y02;
                    jp0Var6.i = i14;
                    arrayList.add(jp0Var6);
                    arrayList.add(jp0.c(xo6.M0(2131753149, null), false));
                }
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                this.j2 = ((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars;
            }
            arrayList.add(jp0.f(xo6.M0(2131753513, null)));
            if (!Z0()) {
                arrayList.add(jp0.b(W0(), chat, false));
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                arrayList.add(jp0.b(prepaidGiveaway.quantity, chat, false));
            } else {
                arrayList.add(jp0.b(nq0.h() * prepaidGiveaway.quantity, chat, false));
            }
            int size3 = arrayList5.size();
            int i15 = 0;
            while (i15 < size3) {
                Object obj = arrayList5.get(i15);
                i15++;
                TLObject tLObject = (TLObject) obj;
                if (tLObject instanceof TLRPC.Chat) {
                    arrayList.add(jp0.b(W0(), (TLRPC.Chat) tLObject, true));
                }
                if (tLObject instanceof TLRPC.InputPeer) {
                    int W02 = W0();
                    jp0 jp0Var7 = new jp0(9, false);
                    jp0Var7.d = (TLRPC.InputPeer) tLObject;
                    jp0Var7.e = null;
                    jp0Var7.g = true;
                    jp0Var7.i = W02;
                    arrayList.add(jp0Var7);
                }
            }
            if (arrayList5.size() < nq0.g()) {
                r103 = 0;
                arrayList.add(new jp0(8, false));
            } else {
                r103 = 0;
            }
            arrayList.add(jp0.c(xo6.M0(2131753508, null), r103));
            arrayList.add(jp0.f(xo6.M0(2131753491, null)));
            int i16 = ef8.w;
            arrayList.add(jp0.e(r103, this.d2, arrayList4, true));
            arrayList.add(jp0.e(1, this.d2, arrayList4, r103));
            arrayList.add(jp0.c(xo6.M0(V ? 2131753506 : 2131753505, null), r103));
        } else {
            String str2 = null;
            if (this.c2 == 0) {
                if (!Z0()) {
                    String M02 = xo6.M0(2131753278, null);
                    int W03 = W0();
                    jp0 jp0Var8 = new jp0(13, false);
                    jp0Var8.c = M02;
                    jp0Var8.i = W03;
                    arrayList.add(jp0Var8);
                    int i17 = this.h2;
                    jp0 jp0Var9 = new jp0(5, false);
                    jp0Var9.k = this.S1;
                    jp0Var9.i = i17;
                    arrayList.add(jp0Var9);
                    str2 = null;
                    arrayList.add(jp0.c(xo6.M0(2131753507, null), false));
                }
                arrayList.add(jp0.f(xo6.M0(2131753513, str2)));
                if (!Z0()) {
                    arrayList.add(jp0.b(W0(), chat, false));
                } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                    arrayList.add(jp0.b(prepaidGiveaway.quantity, chat, false));
                } else {
                    arrayList.add(jp0.b(nq0.h() * prepaidGiveaway.quantity, chat, false));
                }
                int size4 = arrayList5.size();
                int i18 = 0;
                while (i18 < size4) {
                    Object obj2 = arrayList5.get(i18);
                    i18++;
                    TLObject tLObject2 = (TLObject) obj2;
                    if (tLObject2 instanceof TLRPC.Chat) {
                        arrayList.add(jp0.b(W0(), (TLRPC.Chat) tLObject2, true));
                    }
                    if (tLObject2 instanceof TLRPC.InputPeer) {
                        int W04 = W0();
                        jp0 jp0Var10 = new jp0(9, false);
                        jp0Var10.d = (TLRPC.InputPeer) tLObject2;
                        jp0Var10.e = null;
                        jp0Var10.g = true;
                        jp0Var10.i = W04;
                        arrayList.add(jp0Var10);
                    }
                }
                if (arrayList5.size() < nq0.g()) {
                    r10 = 0;
                    arrayList.add(new jp0(8, false));
                } else {
                    r10 = 0;
                }
                arrayList.add(jp0.c(xo6.M0(2131753508, null), r10));
                arrayList.add(jp0.f(xo6.M0(2131753491, null)));
                int i19 = ef8.w;
                arrayList.add(jp0.e(r10, this.d2, arrayList4, true));
                arrayList.add(jp0.e(1, this.d2, arrayList4, r10));
                str2 = null;
                arrayList.add(jp0.c(xo6.M0(V ? 2131753506 : 2131753505, null), r10));
            }
            if (!Z0()) {
                arrayList.add(jp0.f(xo6.M0(2131753492, str2)));
                int i20 = this.c2;
                int i21 = oq0.w;
                ArrayList c = nq0.c(i20 == 0 ? V0() : arrayList3.size(), this.Z1);
                int i22 = 0;
                while (i22 < c.size()) {
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) c.get(i22);
                    int i23 = tL_premiumGiftCodeOption.months;
                    int i24 = this.c2;
                    int i25 = oq0.w;
                    int V0 = i24 == 0 ? V0() : arrayList3.size();
                    long j2 = tL_premiumGiftCodeOption.amount;
                    int i26 = this.f2;
                    String str3 = tL_premiumGiftCodeOption.currency;
                    boolean z5 = i22 != c.size() + (-1);
                    ArrayList arrayList7 = c;
                    int i27 = i22;
                    jp0 jp0Var11 = new jp0(12, i23 == i26);
                    jp0Var11.i = i23;
                    jp0Var11.j = V0;
                    jp0Var11.h = j2;
                    jp0Var11.g = z5;
                    jp0Var11.c = str3;
                    jp0Var11.m = tL_premiumGiftCodeOption;
                    arrayList.add(jp0Var11);
                    i22 = i27 + 1;
                    c = arrayList7;
                }
            }
            if (!Z0()) {
                b = 3;
                arrayList.add(jp0.c(cn.R2(xo6.M0(2131753142, null), l8c.Rc, 0, new qq0(this, b), this.K0), true));
                i = this.b2;
                int i28 = oq0.w;
                if (i != b || this.c2 == 0) {
                    String M03 = xo6.M0(2131753439, null);
                    boolean z6 = this.q2;
                    int i29 = y0c.P;
                    jp0 jp0Var12 = new jp0(15, z6);
                    jp0Var12.c = M03;
                    jp0Var12.g = z6;
                    jp0Var12.l = (byte) 1;
                    arrayList.add(jp0Var12);
                    if (this.q2) {
                        z3 = false;
                        str = null;
                        arrayList.add(jp0.c(xo6.M0(this.b2 == 3 ? 2131753192 : 2131753440, null), false));
                    } else {
                        int V02 = Z0() ? prepaidGiveaway.quantity : V0();
                        z3 = false;
                        jp0 jp0Var13 = new jp0(16, false);
                        jp0Var13.i = V02;
                        arrayList.add(jp0Var13);
                        String G = xo6.G(this.f2, "BoldMonths", new Object[0]);
                        int i30 = this.b2;
                        String str4 = this.p2;
                        if (i30 == 3) {
                            boolean isEmpty = str4.isEmpty();
                            long j3 = this.j2;
                            if (isEmpty) {
                                arrayList.add(jp0.c(cn.W2(xo6.G((int) j3, "BoostingStarsGiveawayAdditionPrizeCountHint", new Object[0])), false));
                            } else {
                                arrayList.add(jp0.c(cn.W2(xo6.G((int) j3, "BoostingStarsGiveawayAdditionPrizeCountNameHint", Integer.valueOf(V02), this.p2)), false));
                            }
                        } else if (str4.isEmpty()) {
                            arrayList.add(jp0.c(cn.W2(xo6.G(V02, "BoostingGiveawayAdditionPrizeCountHint", G)), false));
                        } else {
                            arrayList.add(jp0.c(cn.W2(xo6.G(V02, "BoostingGiveawayAdditionPrizeCountNameHint", this.p2, G)), false));
                        }
                        str = null;
                    }
                    arrayList.add(jp0.f(xo6.M0(2131753493, str)));
                    long j4 = this.g2;
                    jp0 jp0Var14 = new jp0(10, z3);
                    jp0Var14.h = j4;
                    arrayList.add(jp0Var14);
                    if (this.b2 != 3) {
                        if (Z0()) {
                            r102 = 0;
                            arrayList.add(jp0.c(xo6.G(prepaidGiveaway.quantity, V ? "BoostingStarsChooseRandom" : "BoostingStarsChooseRandomGroup", xo6.G((int) this.j2, "BoostingStarsChooseRandomStars", new Object[0])), false));
                        } else {
                            r102 = 0;
                            arrayList.add(jp0.c(xo6.G(V0(), V ? "BoostingStarsChooseRandom" : "BoostingStarsChooseRandomGroup", xo6.G((int) this.j2, "BoostingStarsChooseRandomStars", new Object[0])), false));
                        }
                    } else {
                        r102 = 0;
                        r102 = 0;
                        if (Z0()) {
                            arrayList.add(jp0.c(xo6.G(prepaidGiveaway.quantity, V ? "BoostingChooseRandom" : "BoostingChooseRandomGroup", new Object[0]), false));
                        } else {
                            arrayList.add(jp0.c(xo6.G(V0(), V ? "BoostingChooseRandom" : "BoostingChooseRandomGroup", new Object[0]), false));
                        }
                    }
                    String M04 = xo6.M0(2131753323, null);
                    jp0 jp0Var15 = new jp0(15, this.r2);
                    jp0Var15.c = M04;
                    jp0Var15.g = r102;
                    jp0Var15.l = r102;
                    arrayList.add(jp0Var15);
                    if (Z0()) {
                        arrayList.add(jp0.c(xo6.M0(2131753322, null), r102));
                    } else {
                        arrayList.add(jp0.c(cn.R2(xo6.M0(2131753322, null).concat(this.b2 != 3 ? "\n\n".concat(xo6.M0(2131753142, null)) : ""), l8c.Rc, 0, new qq0(this, (byte) 4), this.K0), true));
                    }
                }
                kp0Var = this.a2;
                if (kp0Var == null && z2) {
                    if (z) {
                        kp0Var.E(arrayList2, arrayList);
                        return;
                    } else {
                        kp0Var.f();
                        return;
                    }
                }
            }
        }
        b = 3;
        i = this.b2;
        int i282 = oq0.w;
        if (i != b) {
        }
        String M032 = xo6.M0(2131753439, null);
        boolean z62 = this.q2;
        int i292 = y0c.P;
        jp0 jp0Var122 = new jp0(15, z62);
        jp0Var122.c = M032;
        jp0Var122.g = z62;
        jp0Var122.l = (byte) 1;
        arrayList.add(jp0Var122);
        if (this.q2) {
        }
        arrayList.add(jp0.f(xo6.M0(2131753493, str)));
        long j42 = this.g2;
        jp0 jp0Var142 = new jp0(10, z3);
        jp0Var142.h = j42;
        arrayList.add(jp0Var142);
        if (this.b2 != 3) {
        }
        String M042 = xo6.M0(2131753323, null);
        jp0 jp0Var152 = new jp0(15, this.r2);
        jp0Var152.c = M042;
        jp0Var152.g = r102;
        jp0Var152.l = r102;
        arrayList.add(jp0Var152);
        if (Z0()) {
        }
        kp0Var = this.a2;
        if (kp0Var == null) {
        }
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        uo9 uo9Var;
        if (i == j38.D3 && (uo9Var = this.m1) != null && uo9Var.K) {
            b1(true, true);
        }
    }

    @Override // i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        yp0 yp0Var = this.n2;
        if (yp0Var != null) {
            yp0Var.run();
        }
        j38.f(this.a).n(this, j38.D3);
    }
}
