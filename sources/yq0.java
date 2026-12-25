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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yq0 extends j11 implements r28 {
    public final ArrayList R1;
    public final List S1;
    public final List T1;
    public final List U1;
    public final TLRPC.Chat V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public jp0 a2;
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
    public zl2 l2;
    public int m2;
    public xp0 n2;
    public final TL_stories.PrepaidGiveaway o2;
    public String p2;
    public boolean q2;
    public boolean r2;
    public final pq0 s2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq0(e eVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        super(eVar, false);
        byte b = 5;
        this.R1 = new ArrayList();
        this.S1 = mq0.j() ? Arrays.asList(1, 3, 5, 7, 10, 25, 50) : Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        this.T1 = mq0.j() ? Arrays.asList(1, 3, 5, 7, 10, 25, 50) : Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        this.U1 = Arrays.asList(750, 10000, 50000);
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.Z1 = new ArrayList();
        int i = nq0.w;
        this.b2 = 2;
        this.c2 = 0;
        int i2 = ee8.w;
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
        this.s2 = new pq0(this, (byte) 0);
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
            int i4 = nq0.w;
            this.b2 = 3;
        }
        rh3 rh3Var = new rh3();
        rh3Var.n(350L);
        rh3Var.o(k93.h);
        rh3Var.C = false;
        rh3Var.m = false;
        this.m1.setItemAnimator(rh3Var);
        un9 un9Var = this.m1;
        int i5 = this.v0;
        un9Var.setPadding(i5, 0, i5, cn.M(68.0f));
        this.m1.setOnScrollListener(new xq0());
        this.m1.setOnItemClickListener(new k0(this, eVar, (byte) 1));
        TLRPC.Chat O0 = cq7.w1(this.a).O0(Long.valueOf(-j));
        this.V1 = O0;
        jp0 jp0Var = this.a2;
        ArrayList arrayList = this.R1;
        un9 un9Var2 = this.m1;
        qq0 qq0Var = new qq0(this);
        qq0 qq0Var2 = new qq0(this);
        qq0 qq0Var3 = new qq0(this);
        jp0Var.e = arrayList;
        jp0Var.w = O0;
        jp0Var.f = un9Var2;
        jp0Var.h = qq0Var;
        jp0Var.n = qq0Var2;
        jp0Var.s = qq0Var3;
        b1(false, false);
        p8 p8Var = new p8(getContext(), this.K0);
        this.k2 = p8Var;
        p8Var.setOnClickListener(new wq0(this, prepaidGiveaway, j, eVar));
        a1(false);
        this.b.addView(p8Var, eff.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        mq0.l(this.a, O0, new rq0(this, b));
        v28.f(this.a).b(this, v28.D3);
    }

    @Override // j11
    public final tn9 C0(un9 un9Var) {
        jp0 jp0Var = new jp0(this.K0);
        this.a2 = jp0Var;
        return jp0Var;
    }

    @Override // j11
    public final CharSequence F0() {
        int i = this.c2;
        int i2 = nq0.w;
        return i == 1 ? uo6.M0(2131749369, null) : uo6.a0("BoostingStartGiveaway", null, 2131753148, new Object[0]);
    }

    @Override // j11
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
        int i2 = nq0.w;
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
        int i2 = nq0.w;
        if (i == 2) {
            V0 = ((Integer) this.S1.get(this.h2)).intValue();
            h = mq0.h();
        } else {
            TL_stars.TL_starsGiveawayOption X0 = X0(this.j2);
            if (X0 != null) {
                return X0.yearly_boosts;
            }
            V0 = V0();
            h = mq0.h();
        }
        return h * V0;
    }

    public final TL_stars.TL_starsGiveawayOption X0(long j) {
        ArrayList s = zfb.v(this.a, false).s();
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
        int i2 = nq0.w;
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
                p8Var.a(mq0.h() * prepaidGiveaway.quantity, z);
                return;
            }
        }
        int i = this.c2;
        int i2 = nq0.w;
        if (i == 0) {
            p8Var.a(W0(), z);
            return;
        }
        ArrayList arrayList = this.X1;
        int h = mq0.h() * arrayList.size();
        boolean z2 = arrayList.size() > 0;
        p8Var.e = true;
        d81 d81Var = p8Var.a;
        d81Var.k();
        d81Var.setShowZero(true);
        d81Var.setEnabled(z2);
        d81Var.c(h, z);
        d81Var.i(uo6.M0(2131749369, null), z, true);
        f8c.h(d7c.b5, p8Var.c, p8Var.b);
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
        jp0 jp0Var;
        ?? r103;
        int i2;
        int i3;
        long longValue;
        ArrayList arrayList = this.R1;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        int i4 = this.b2;
        int i5 = nq0.w;
        boolean z4 = i4 == 3;
        ip0 ip0Var = new ip0(0, false);
        ip0Var.g = z4;
        arrayList.add(ip0Var);
        boolean Z0 = Z0();
        ArrayList arrayList3 = this.X1;
        TL_stories.PrepaidGiveaway prepaidGiveaway = this.o2;
        if (Z0) {
            ip0 ip0Var2 = new ip0(14, false);
            ip0Var2.f = prepaidGiveaway;
            arrayList.add(ip0Var2);
        } else {
            int size = arrayList3.size();
            ip0 ip0Var3 = new ip0(2, this.b2 == 2);
            ip0Var3.l = (byte) 2;
            ip0Var3.i = size;
            ip0Var3.f = null;
            arrayList.add(ip0Var3);
            int size2 = arrayList3.size();
            ip0 ip0Var4 = new ip0(2, this.b2 == 3);
            ip0Var4.l = (byte) 3;
            ip0Var4.i = size2;
            ip0Var4.f = null;
            arrayList.add(ip0Var4);
        }
        arrayList.add(new ip0(4, false));
        TLRPC.Chat chat = this.V1;
        boolean V = fh2.V(chat);
        int i6 = this.b2;
        ArrayList arrayList4 = this.Y1;
        ArrayList arrayList5 = this.W1;
        if (i6 == 3) {
            if (!Z0()) {
                String M0 = uo6.M0(2131753155, null);
                int W0 = W0();
                ip0 ip0Var5 = new ip0(13, false);
                ip0Var5.c = M0;
                ip0Var5.i = W0;
                arrayList.add(ip0Var5);
                ArrayList s = zfb.v(this.a, false).s();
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
                            arrayList.add(ip0.d(X0, i11, longValue, this.j2 == X0.stars, true));
                            i8 = i3;
                        }
                    }
                    i2 = i9;
                }
                if (!this.e2 && i8 < arrayList6.size()) {
                    arrayList.add(new ip0(18, false));
                }
                if (i8 <= 0) {
                    arrayList.add(ip0.d(null, 0, 1L, false, true));
                    arrayList.add(ip0.d(null, 1, 1L, false, true));
                    arrayList.add(ip0.d(null, 2, 1L, false, false));
                }
                ip0Var5.i = W0();
                arrayList.add(ip0.c(uo6.M0(2131753154, null), false));
                List Y0 = Y0();
                int i13 = this.i2;
                if (i13 < 0 || i13 >= Y0.size()) {
                    this.i2 = 0;
                }
                if (Y0.size() > 1) {
                    arrayList.add(ip0.f(uo6.M0(2131753150, null)));
                    List Y02 = Y0();
                    int i14 = this.i2;
                    ip0 ip0Var6 = new ip0(5, false);
                    ip0Var6.k = Y02;
                    ip0Var6.i = i14;
                    arrayList.add(ip0Var6);
                    arrayList.add(ip0.c(uo6.M0(2131753149, null), false));
                }
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                this.j2 = ((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars;
            }
            arrayList.add(ip0.f(uo6.M0(2131753513, null)));
            if (!Z0()) {
                arrayList.add(ip0.b(W0(), chat, false));
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                arrayList.add(ip0.b(prepaidGiveaway.quantity, chat, false));
            } else {
                arrayList.add(ip0.b(mq0.h() * prepaidGiveaway.quantity, chat, false));
            }
            int size3 = arrayList5.size();
            int i15 = 0;
            while (i15 < size3) {
                Object obj = arrayList5.get(i15);
                i15++;
                TLObject tLObject = (TLObject) obj;
                if (tLObject instanceof TLRPC.Chat) {
                    arrayList.add(ip0.b(W0(), (TLRPC.Chat) tLObject, true));
                }
                if (tLObject instanceof TLRPC.InputPeer) {
                    int W02 = W0();
                    ip0 ip0Var7 = new ip0(9, false);
                    ip0Var7.d = (TLRPC.InputPeer) tLObject;
                    ip0Var7.e = null;
                    ip0Var7.g = true;
                    ip0Var7.i = W02;
                    arrayList.add(ip0Var7);
                }
            }
            if (arrayList5.size() < mq0.g()) {
                r103 = 0;
                arrayList.add(new ip0(8, false));
            } else {
                r103 = 0;
            }
            arrayList.add(ip0.c(uo6.M0(2131753508, null), r103));
            arrayList.add(ip0.f(uo6.M0(2131753491, null)));
            int i16 = ee8.w;
            arrayList.add(ip0.e(r103, this.d2, arrayList4, true));
            arrayList.add(ip0.e(1, this.d2, arrayList4, r103));
            arrayList.add(ip0.c(uo6.M0(V ? 2131753506 : 2131753505, null), r103));
        } else {
            String str2 = null;
            if (this.c2 == 0) {
                if (!Z0()) {
                    String M02 = uo6.M0(2131753278, null);
                    int W03 = W0();
                    ip0 ip0Var8 = new ip0(13, false);
                    ip0Var8.c = M02;
                    ip0Var8.i = W03;
                    arrayList.add(ip0Var8);
                    int i17 = this.h2;
                    ip0 ip0Var9 = new ip0(5, false);
                    ip0Var9.k = this.S1;
                    ip0Var9.i = i17;
                    arrayList.add(ip0Var9);
                    str2 = null;
                    arrayList.add(ip0.c(uo6.M0(2131753507, null), false));
                }
                arrayList.add(ip0.f(uo6.M0(2131753513, str2)));
                if (!Z0()) {
                    arrayList.add(ip0.b(W0(), chat, false));
                } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                    arrayList.add(ip0.b(prepaidGiveaway.quantity, chat, false));
                } else {
                    arrayList.add(ip0.b(mq0.h() * prepaidGiveaway.quantity, chat, false));
                }
                int size4 = arrayList5.size();
                int i18 = 0;
                while (i18 < size4) {
                    Object obj2 = arrayList5.get(i18);
                    i18++;
                    TLObject tLObject2 = (TLObject) obj2;
                    if (tLObject2 instanceof TLRPC.Chat) {
                        arrayList.add(ip0.b(W0(), (TLRPC.Chat) tLObject2, true));
                    }
                    if (tLObject2 instanceof TLRPC.InputPeer) {
                        int W04 = W0();
                        ip0 ip0Var10 = new ip0(9, false);
                        ip0Var10.d = (TLRPC.InputPeer) tLObject2;
                        ip0Var10.e = null;
                        ip0Var10.g = true;
                        ip0Var10.i = W04;
                        arrayList.add(ip0Var10);
                    }
                }
                if (arrayList5.size() < mq0.g()) {
                    r10 = 0;
                    arrayList.add(new ip0(8, false));
                } else {
                    r10 = 0;
                }
                arrayList.add(ip0.c(uo6.M0(2131753508, null), r10));
                arrayList.add(ip0.f(uo6.M0(2131753491, null)));
                int i19 = ee8.w;
                arrayList.add(ip0.e(r10, this.d2, arrayList4, true));
                arrayList.add(ip0.e(1, this.d2, arrayList4, r10));
                str2 = null;
                arrayList.add(ip0.c(uo6.M0(V ? 2131753506 : 2131753505, null), r10));
            }
            if (!Z0()) {
                arrayList.add(ip0.f(uo6.M0(2131753492, str2)));
                int i20 = this.c2;
                int i21 = nq0.w;
                ArrayList c = mq0.c(i20 == 0 ? V0() : arrayList3.size(), this.Z1);
                int i22 = 0;
                while (i22 < c.size()) {
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) c.get(i22);
                    int i23 = tL_premiumGiftCodeOption.months;
                    int i24 = this.c2;
                    int i25 = nq0.w;
                    int V0 = i24 == 0 ? V0() : arrayList3.size();
                    long j2 = tL_premiumGiftCodeOption.amount;
                    int i26 = this.f2;
                    String str3 = tL_premiumGiftCodeOption.currency;
                    boolean z5 = i22 != c.size() + (-1);
                    ArrayList arrayList7 = c;
                    int i27 = i22;
                    ip0 ip0Var11 = new ip0(12, i23 == i26);
                    ip0Var11.i = i23;
                    ip0Var11.j = V0;
                    ip0Var11.h = j2;
                    ip0Var11.g = z5;
                    ip0Var11.c = str3;
                    ip0Var11.m = tL_premiumGiftCodeOption;
                    arrayList.add(ip0Var11);
                    i22 = i27 + 1;
                    c = arrayList7;
                }
            }
            if (!Z0()) {
                b = 3;
                arrayList.add(ip0.c(cn.R2(uo6.M0(2131753142, null), d7c.Rc, 0, new pq0(this, b), this.K0), true));
                i = this.b2;
                int i28 = nq0.w;
                if (i != b || this.c2 == 0) {
                    String M03 = uo6.M0(2131753439, null);
                    boolean z6 = this.q2;
                    int i29 = rzb.P;
                    ip0 ip0Var12 = new ip0(15, z6);
                    ip0Var12.c = M03;
                    ip0Var12.g = z6;
                    ip0Var12.l = (byte) 1;
                    arrayList.add(ip0Var12);
                    if (this.q2) {
                        z3 = false;
                        str = null;
                        arrayList.add(ip0.c(uo6.M0(this.b2 == 3 ? 2131753192 : 2131753440, null), false));
                    } else {
                        int V02 = Z0() ? prepaidGiveaway.quantity : V0();
                        z3 = false;
                        ip0 ip0Var13 = new ip0(16, false);
                        ip0Var13.i = V02;
                        arrayList.add(ip0Var13);
                        String G = uo6.G(this.f2, "BoldMonths", new Object[0]);
                        int i30 = this.b2;
                        String str4 = this.p2;
                        if (i30 == 3) {
                            boolean isEmpty = str4.isEmpty();
                            long j3 = this.j2;
                            if (isEmpty) {
                                arrayList.add(ip0.c(cn.W2(uo6.G((int) j3, "BoostingStarsGiveawayAdditionPrizeCountHint", new Object[0])), false));
                            } else {
                                arrayList.add(ip0.c(cn.W2(uo6.G((int) j3, "BoostingStarsGiveawayAdditionPrizeCountNameHint", Integer.valueOf(V02), this.p2)), false));
                            }
                        } else if (str4.isEmpty()) {
                            arrayList.add(ip0.c(cn.W2(uo6.G(V02, "BoostingGiveawayAdditionPrizeCountHint", G)), false));
                        } else {
                            arrayList.add(ip0.c(cn.W2(uo6.G(V02, "BoostingGiveawayAdditionPrizeCountNameHint", this.p2, G)), false));
                        }
                        str = null;
                    }
                    arrayList.add(ip0.f(uo6.M0(2131753493, str)));
                    long j4 = this.g2;
                    ip0 ip0Var14 = new ip0(10, z3);
                    ip0Var14.h = j4;
                    arrayList.add(ip0Var14);
                    if (this.b2 != 3) {
                        if (Z0()) {
                            r102 = 0;
                            arrayList.add(ip0.c(uo6.G(prepaidGiveaway.quantity, V ? "BoostingStarsChooseRandom" : "BoostingStarsChooseRandomGroup", uo6.G((int) this.j2, "BoostingStarsChooseRandomStars", new Object[0])), false));
                        } else {
                            r102 = 0;
                            arrayList.add(ip0.c(uo6.G(V0(), V ? "BoostingStarsChooseRandom" : "BoostingStarsChooseRandomGroup", uo6.G((int) this.j2, "BoostingStarsChooseRandomStars", new Object[0])), false));
                        }
                    } else {
                        r102 = 0;
                        r102 = 0;
                        if (Z0()) {
                            arrayList.add(ip0.c(uo6.G(prepaidGiveaway.quantity, V ? "BoostingChooseRandom" : "BoostingChooseRandomGroup", new Object[0]), false));
                        } else {
                            arrayList.add(ip0.c(uo6.G(V0(), V ? "BoostingChooseRandom" : "BoostingChooseRandomGroup", new Object[0]), false));
                        }
                    }
                    String M04 = uo6.M0(2131753323, null);
                    ip0 ip0Var15 = new ip0(15, this.r2);
                    ip0Var15.c = M04;
                    ip0Var15.g = r102;
                    ip0Var15.l = r102;
                    arrayList.add(ip0Var15);
                    if (Z0()) {
                        arrayList.add(ip0.c(uo6.M0(2131753322, null), r102));
                    } else {
                        arrayList.add(ip0.c(cn.R2(uo6.M0(2131753322, null).concat(this.b2 != 3 ? "\n\n".concat(uo6.M0(2131753142, null)) : ""), d7c.Rc, 0, new pq0(this, (byte) 4), this.K0), true));
                    }
                }
                jp0Var = this.a2;
                if (jp0Var == null && z2) {
                    if (z) {
                        jp0Var.E(arrayList2, arrayList);
                        return;
                    } else {
                        jp0Var.f();
                        return;
                    }
                }
            }
        }
        b = 3;
        i = this.b2;
        int i282 = nq0.w;
        if (i != b) {
        }
        String M032 = uo6.M0(2131753439, null);
        boolean z62 = this.q2;
        int i292 = rzb.P;
        ip0 ip0Var122 = new ip0(15, z62);
        ip0Var122.c = M032;
        ip0Var122.g = z62;
        ip0Var122.l = (byte) 1;
        arrayList.add(ip0Var122);
        if (this.q2) {
        }
        arrayList.add(ip0.f(uo6.M0(2131753493, str)));
        long j42 = this.g2;
        ip0 ip0Var142 = new ip0(10, z3);
        ip0Var142.h = j42;
        arrayList.add(ip0Var142);
        if (this.b2 != 3) {
        }
        String M042 = uo6.M0(2131753323, null);
        ip0 ip0Var152 = new ip0(15, this.r2);
        ip0Var152.c = M042;
        ip0Var152.g = r102;
        ip0Var152.l = r102;
        arrayList.add(ip0Var152);
        if (Z0()) {
        }
        jp0Var = this.a2;
        if (jp0Var == null) {
        }
    }

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        un9 un9Var;
        if (i == v28.D3 && (un9Var = this.m1) != null && un9Var.K) {
            b1(true, true);
        }
    }

    @Override // h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        xp0 xp0Var = this.n2;
        if (xp0Var != null) {
            xp0Var.run();
        }
        v28.f(this.a).n(this, v28.D3);
    }
}
