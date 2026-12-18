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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zp0 extends k01 implements r18 {
    public final ArrayList R1;
    public final List S1;
    public final List T1;
    public final List U1;
    public final TLRPC.Chat V1;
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
    public final p8 k2;
    public o97 l2;
    public int m2;
    public yo0 n2;
    public final TL_stories.PrepaidGiveaway o2;
    public String p2;
    public boolean q2;
    public boolean r2;
    public final qp0 s2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zp0(e eVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        super(eVar, false);
        byte b = 5;
        this.R1 = new ArrayList();
        this.S1 = np0.j() ? Arrays.asList(1, 3, 5, 7, 10, 25, 50) : Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        this.T1 = np0.j() ? Arrays.asList(1, 3, 5, 7, 10, 25, 50) : Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        this.U1 = Arrays.asList(750, 10000, 50000);
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.Z1 = new ArrayList();
        int i = op0.w;
        this.b2 = 2;
        this.c2 = 0;
        int i2 = pd8.w;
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
        this.s2 = new qp0(this, (byte) 0);
        this.o2 = prepaidGiveaway;
        this.t1 = 0.15f;
        this.w0 = false;
        this.x0 = false;
        this.U0 = false;
        this.v0 = 0;
        R0();
        ((ViewGroup.MarginLayoutParams) this.n1.getLayoutParams()).leftMargin = 0;
        ((ViewGroup.MarginLayoutParams) this.n1.getLayoutParams()).rightMargin = 0;
        if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
            int i4 = op0.w;
            this.b2 = 3;
        }
        pg3 pg3Var = new pg3();
        pg3Var.n(350L);
        pg3Var.o(i83.h);
        pg3Var.C = false;
        pg3Var.m = false;
        this.m1.setItemAnimator(pg3Var);
        bn9 bn9Var = this.m1;
        int i5 = this.v0;
        bn9Var.setPadding(i5, 0, i5, cm.M(68.0f));
        this.m1.setOnScrollListener(new yp0());
        this.m1.setOnItemClickListener(new k0(this, eVar, (byte) 1));
        TLRPC.Chat M0 = ep7.s1(this.a).M0(Long.valueOf(-j));
        this.V1 = M0;
        ko0 ko0Var = this.a2;
        ArrayList arrayList = this.R1;
        bn9 bn9Var2 = this.m1;
        rp0 rp0Var = new rp0(this);
        rp0 rp0Var2 = new rp0(this);
        rp0 rp0Var3 = new rp0(this);
        ko0Var.e = arrayList;
        ko0Var.w = M0;
        ko0Var.f = bn9Var2;
        ko0Var.h = rp0Var;
        ko0Var.n = rp0Var2;
        ko0Var.s = rp0Var3;
        a1(false, false);
        p8 p8Var = new p8(getContext(), this.K0);
        this.k2 = p8Var;
        p8Var.setOnClickListener(new xp0(this, prepaidGiveaway, j, eVar));
        Z0(false);
        this.b.addView(p8Var, zdf.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        np0.l(this.a, M0, new sp0(this, b));
        v18.f(this.a).b(this, v18.A3);
    }

    @Override // k01
    public final an9 B0(bn9 bn9Var) {
        ko0 ko0Var = new ko0(this.K0);
        this.a2 = ko0Var;
        return ko0Var;
    }

    @Override // k01
    public final CharSequence E0() {
        int i = this.c2;
        int i2 = op0.w;
        return i == 1 ? on6.M0(2131749412, null) : on6.a0("BoostingStartGiveaway", null, 2131753180, new Object[0]);
    }

    @Override // k01
    public final void H0(Canvas canvas, int i) {
        this.m2 = i;
    }

    public final ArrayList T0(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TL_stars.TL_starsGiveawayOption W0 = W0(j);
        if (W0 != null) {
            for (int i = 0; i < W0.winners.size(); i++) {
                TL_stars.TL_starsGiveawayWinnersOption tL_starsGiveawayWinnersOption = W0.winners.get(i);
                if (!arrayList.contains(Integer.valueOf(tL_starsGiveawayWinnersOption.users))) {
                    arrayList.add(Integer.valueOf(tL_starsGiveawayWinnersOption.users));
                    arrayList2.add(Long.valueOf(tL_starsGiveawayWinnersOption.per_user_stars));
                }
            }
        }
        return arrayList2;
    }

    public final int U0() {
        int i = this.b2;
        int i2 = op0.w;
        if (i == 2) {
            return ((Integer) this.S1.get(this.h2)).intValue();
        }
        List X0 = X0();
        int i3 = this.i2;
        if (i3 < 0 || i3 >= X0.size()) {
            this.i2 = 0;
        }
        if (this.i2 >= X0.size()) {
            return 0;
        }
        return ((Integer) X0.get(this.i2)).intValue();
    }

    public final int V0() {
        int U0;
        int h;
        int i = this.b2;
        int i2 = op0.w;
        if (i == 2) {
            U0 = ((Integer) this.S1.get(this.h2)).intValue();
            h = np0.h();
        } else {
            TL_stars.TL_starsGiveawayOption W0 = W0(this.j2);
            if (W0 != null) {
                return W0.yearly_boosts;
            }
            U0 = U0();
            h = np0.h();
        }
        return h * U0;
    }

    public final TL_stars.TL_starsGiveawayOption W0(long j) {
        ArrayList s = afb.v(this.a, false).s();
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

    public final List X0() {
        int i = this.b2;
        int i2 = op0.w;
        if (i == 2) {
            return this.S1;
        }
        ArrayList arrayList = new ArrayList();
        TL_stars.TL_starsGiveawayOption W0 = W0(this.j2);
        if (W0 != null) {
            for (int i3 = 0; i3 < W0.winners.size(); i3++) {
                TL_stars.TL_starsGiveawayWinnersOption tL_starsGiveawayWinnersOption = W0.winners.get(i3);
                if (!arrayList.contains(Integer.valueOf(tL_starsGiveawayWinnersOption.users))) {
                    arrayList.add(Integer.valueOf(tL_starsGiveawayWinnersOption.users));
                }
            }
        }
        return arrayList;
    }

    public final boolean Y0() {
        return this.o2 != null;
    }

    public final void Z0(boolean z) {
        boolean Y0 = Y0();
        p8 p8Var = this.k2;
        if (Y0) {
            TL_stories.PrepaidGiveaway prepaidGiveaway = this.o2;
            if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                p8Var.a(prepaidGiveaway.quantity, z);
                return;
            } else {
                p8Var.a(np0.h() * prepaidGiveaway.quantity, z);
                return;
            }
        }
        int i = this.c2;
        int i2 = op0.w;
        if (i == 0) {
            p8Var.a(V0(), z);
            return;
        }
        ArrayList arrayList = this.X1;
        int h = np0.h() * arrayList.size();
        boolean z2 = arrayList.size() > 0;
        p8Var.e = true;
        f71 f71Var = p8Var.a;
        f71Var.k();
        f71Var.setShowZero(true);
        f71Var.setEnabled(z2);
        f71Var.c(h, z);
        f71Var.i(on6.M0(2131749412, null), z, true);
        m7c.h(j6c.b5, p8Var.c, p8Var.b);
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
    public final void a1(boolean z, boolean z2) {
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
        int i5 = op0.w;
        boolean z4 = i4 == 3;
        jo0 jo0Var = new jo0(0, false);
        jo0Var.g = z4;
        arrayList.add(jo0Var);
        boolean Y0 = Y0();
        ArrayList arrayList3 = this.X1;
        TL_stories.PrepaidGiveaway prepaidGiveaway = this.o2;
        if (Y0) {
            jo0 jo0Var2 = new jo0(14, false);
            jo0Var2.f = prepaidGiveaway;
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
        TLRPC.Chat chat = this.V1;
        boolean V = dg2.V(chat);
        int i6 = this.b2;
        ArrayList arrayList4 = this.Y1;
        ArrayList arrayList5 = this.W1;
        if (i6 == 3) {
            if (!Y0()) {
                String M0 = on6.M0(2131753187, null);
                int V0 = V0();
                jo0 jo0Var5 = new jo0(13, false);
                jo0Var5.c = M0;
                jo0Var5.i = V0;
                arrayList.add(jo0Var5);
                ArrayList s = afb.v(this.a, false).s();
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
                    TL_stars.TL_starsGiveawayOption W0 = W0(((Long) arrayList6.get(i9)).longValue());
                    if (!W0.missingStorePrice) {
                        if (this.j2 == 0 && W0.isDefault) {
                            this.j2 = W0.stars;
                        }
                        if (!W0.extended || this.e2) {
                            int i10 = i8 + 1;
                            int i11 = this.e2 ? i9 : i9 + 2;
                            long j = W0.stars;
                            ArrayList T0 = T0(j);
                            if (T0.isEmpty()) {
                                float f = j;
                                i2 = i9;
                                i3 = i10;
                                ArrayList T02 = T0(this.j2);
                                int i12 = this.i2;
                                if (i12 < 0 || i12 >= T02.size()) {
                                    this.i2 = 0;
                                }
                                longValue = Math.round(f / (this.i2 >= T02.size() ? 1L : ((Long) T02.get(this.i2)).longValue()));
                            } else {
                                i2 = i9;
                                i3 = i10;
                                longValue = ((Long) T0.get(Utilities.j(this.i2, T0.size() - 1, 0))).longValue();
                            }
                            arrayList.add(jo0.d(W0, i11, longValue, this.j2 == W0.stars, true));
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
                jo0Var5.i = V0();
                arrayList.add(jo0.c(on6.M0(2131753186, null), false));
                List X0 = X0();
                int i13 = this.i2;
                if (i13 < 0 || i13 >= X0.size()) {
                    this.i2 = 0;
                }
                if (X0.size() > 1) {
                    arrayList.add(jo0.f(on6.M0(2131753182, null)));
                    List X02 = X0();
                    int i14 = this.i2;
                    jo0 jo0Var6 = new jo0(5, false);
                    jo0Var6.k = X02;
                    jo0Var6.i = i14;
                    arrayList.add(jo0Var6);
                    arrayList.add(jo0.c(on6.M0(2131753181, null), false));
                }
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                this.j2 = ((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars;
            }
            arrayList.add(jo0.f(on6.M0(2131753545, null)));
            if (!Y0()) {
                arrayList.add(jo0.b(V0(), chat, false));
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                arrayList.add(jo0.b(prepaidGiveaway.quantity, chat, false));
            } else {
                arrayList.add(jo0.b(np0.h() * prepaidGiveaway.quantity, chat, false));
            }
            int size3 = arrayList5.size();
            int i15 = 0;
            while (i15 < size3) {
                Object obj = arrayList5.get(i15);
                i15++;
                TLObject tLObject = (TLObject) obj;
                if (tLObject instanceof TLRPC.Chat) {
                    arrayList.add(jo0.b(V0(), (TLRPC.Chat) tLObject, true));
                }
                if (tLObject instanceof TLRPC.InputPeer) {
                    int V02 = V0();
                    jo0 jo0Var7 = new jo0(9, false);
                    jo0Var7.d = (TLRPC.InputPeer) tLObject;
                    jo0Var7.e = null;
                    jo0Var7.g = true;
                    jo0Var7.i = V02;
                    arrayList.add(jo0Var7);
                }
            }
            if (arrayList5.size() < np0.g()) {
                r103 = 0;
                arrayList.add(new jo0(8, false));
            } else {
                r103 = 0;
            }
            arrayList.add(jo0.c(on6.M0(2131753540, null), r103));
            arrayList.add(jo0.f(on6.M0(2131753523, null)));
            int i16 = pd8.w;
            arrayList.add(jo0.e(r103, this.d2, arrayList4, true));
            arrayList.add(jo0.e(1, this.d2, arrayList4, r103));
            arrayList.add(jo0.c(on6.M0(V ? 2131753538 : 2131753537, null), r103));
        } else {
            String str2 = null;
            if (this.c2 == 0) {
                if (!Y0()) {
                    String M02 = on6.M0(2131753310, null);
                    int V03 = V0();
                    jo0 jo0Var8 = new jo0(13, false);
                    jo0Var8.c = M02;
                    jo0Var8.i = V03;
                    arrayList.add(jo0Var8);
                    int i17 = this.h2;
                    jo0 jo0Var9 = new jo0(5, false);
                    jo0Var9.k = this.S1;
                    jo0Var9.i = i17;
                    arrayList.add(jo0Var9);
                    str2 = null;
                    arrayList.add(jo0.c(on6.M0(2131753539, null), false));
                }
                arrayList.add(jo0.f(on6.M0(2131753545, str2)));
                if (!Y0()) {
                    arrayList.add(jo0.b(V0(), chat, false));
                } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                    arrayList.add(jo0.b(prepaidGiveaway.quantity, chat, false));
                } else {
                    arrayList.add(jo0.b(np0.h() * prepaidGiveaway.quantity, chat, false));
                }
                int size4 = arrayList5.size();
                int i18 = 0;
                while (i18 < size4) {
                    Object obj2 = arrayList5.get(i18);
                    i18++;
                    TLObject tLObject2 = (TLObject) obj2;
                    if (tLObject2 instanceof TLRPC.Chat) {
                        arrayList.add(jo0.b(V0(), (TLRPC.Chat) tLObject2, true));
                    }
                    if (tLObject2 instanceof TLRPC.InputPeer) {
                        int V04 = V0();
                        jo0 jo0Var10 = new jo0(9, false);
                        jo0Var10.d = (TLRPC.InputPeer) tLObject2;
                        jo0Var10.e = null;
                        jo0Var10.g = true;
                        jo0Var10.i = V04;
                        arrayList.add(jo0Var10);
                    }
                }
                if (arrayList5.size() < np0.g()) {
                    r10 = 0;
                    arrayList.add(new jo0(8, false));
                } else {
                    r10 = 0;
                }
                arrayList.add(jo0.c(on6.M0(2131753540, null), r10));
                arrayList.add(jo0.f(on6.M0(2131753523, null)));
                int i19 = pd8.w;
                arrayList.add(jo0.e(r10, this.d2, arrayList4, true));
                arrayList.add(jo0.e(1, this.d2, arrayList4, r10));
                str2 = null;
                arrayList.add(jo0.c(on6.M0(V ? 2131753538 : 2131753537, null), r10));
            }
            if (!Y0()) {
                arrayList.add(jo0.f(on6.M0(2131753524, str2)));
                int i20 = this.c2;
                int i21 = op0.w;
                ArrayList c = np0.c(i20 == 0 ? U0() : arrayList3.size(), this.Z1);
                int i22 = 0;
                while (i22 < c.size()) {
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) c.get(i22);
                    int i23 = tL_premiumGiftCodeOption.months;
                    int i24 = this.c2;
                    int i25 = op0.w;
                    int U0 = i24 == 0 ? U0() : arrayList3.size();
                    long j2 = tL_premiumGiftCodeOption.amount;
                    int i26 = this.f2;
                    String str3 = tL_premiumGiftCodeOption.currency;
                    boolean z5 = i22 != c.size() + (-1);
                    ArrayList arrayList7 = c;
                    int i27 = i22;
                    jo0 jo0Var11 = new jo0(12, i23 == i26);
                    jo0Var11.i = i23;
                    jo0Var11.j = U0;
                    jo0Var11.h = j2;
                    jo0Var11.g = z5;
                    jo0Var11.c = str3;
                    jo0Var11.m = tL_premiumGiftCodeOption;
                    arrayList.add(jo0Var11);
                    i22 = i27 + 1;
                    c = arrayList7;
                }
            }
            if (!Y0()) {
                b = 3;
                arrayList.add(jo0.c(cm.Q2(on6.M0(2131753174, null), j6c.Rc, 0, new qp0(this, b), this.K0), true));
                i = this.b2;
                int i28 = op0.w;
                if (i != b || this.c2 == 0) {
                    String M03 = on6.M0(2131753471, null);
                    boolean z6 = this.q2;
                    int i29 = wyb.P;
                    jo0 jo0Var12 = new jo0(15, z6);
                    jo0Var12.c = M03;
                    jo0Var12.g = z6;
                    jo0Var12.l = (byte) 1;
                    arrayList.add(jo0Var12);
                    if (this.q2) {
                        z3 = false;
                        str = null;
                        arrayList.add(jo0.c(on6.M0(this.b2 == 3 ? 2131753224 : 2131753472, null), false));
                    } else {
                        int U02 = Y0() ? prepaidGiveaway.quantity : U0();
                        z3 = false;
                        jo0 jo0Var13 = new jo0(16, false);
                        jo0Var13.i = U02;
                        arrayList.add(jo0Var13);
                        String G = on6.G(this.f2, "BoldMonths", new Object[0]);
                        int i30 = this.b2;
                        String str4 = this.p2;
                        if (i30 == 3) {
                            boolean isEmpty = str4.isEmpty();
                            long j3 = this.j2;
                            if (isEmpty) {
                                arrayList.add(jo0.c(cm.V2(on6.G((int) j3, "BoostingStarsGiveawayAdditionPrizeCountHint", new Object[0])), false));
                            } else {
                                arrayList.add(jo0.c(cm.V2(on6.G((int) j3, "BoostingStarsGiveawayAdditionPrizeCountNameHint", Integer.valueOf(U02), this.p2)), false));
                            }
                        } else if (str4.isEmpty()) {
                            arrayList.add(jo0.c(cm.V2(on6.G(U02, "BoostingGiveawayAdditionPrizeCountHint", G)), false));
                        } else {
                            arrayList.add(jo0.c(cm.V2(on6.G(U02, "BoostingGiveawayAdditionPrizeCountNameHint", this.p2, G)), false));
                        }
                        str = null;
                    }
                    arrayList.add(jo0.f(on6.M0(2131753525, str)));
                    long j4 = this.g2;
                    jo0 jo0Var14 = new jo0(10, z3);
                    jo0Var14.h = j4;
                    arrayList.add(jo0Var14);
                    if (this.b2 != 3) {
                        if (Y0()) {
                            r102 = 0;
                            arrayList.add(jo0.c(on6.G(prepaidGiveaway.quantity, V ? "BoostingStarsChooseRandom" : "BoostingStarsChooseRandomGroup", on6.G((int) this.j2, "BoostingStarsChooseRandomStars", new Object[0])), false));
                        } else {
                            r102 = 0;
                            arrayList.add(jo0.c(on6.G(U0(), V ? "BoostingStarsChooseRandom" : "BoostingStarsChooseRandomGroup", on6.G((int) this.j2, "BoostingStarsChooseRandomStars", new Object[0])), false));
                        }
                    } else {
                        r102 = 0;
                        r102 = 0;
                        if (Y0()) {
                            arrayList.add(jo0.c(on6.G(prepaidGiveaway.quantity, V ? "BoostingChooseRandom" : "BoostingChooseRandomGroup", new Object[0]), false));
                        } else {
                            arrayList.add(jo0.c(on6.G(U0(), V ? "BoostingChooseRandom" : "BoostingChooseRandomGroup", new Object[0]), false));
                        }
                    }
                    String M04 = on6.M0(2131753355, null);
                    jo0 jo0Var15 = new jo0(15, this.r2);
                    jo0Var15.c = M04;
                    jo0Var15.g = r102;
                    jo0Var15.l = r102;
                    arrayList.add(jo0Var15);
                    if (Y0()) {
                        arrayList.add(jo0.c(on6.M0(2131753354, null), r102));
                    } else {
                        arrayList.add(jo0.c(cm.Q2(on6.M0(2131753354, null).concat(this.b2 != 3 ? "\n\n".concat(on6.M0(2131753174, null)) : ""), j6c.Rc, 0, new qp0(this, (byte) 4), this.K0), true));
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
        int i282 = op0.w;
        if (i != b) {
        }
        String M032 = on6.M0(2131753471, null);
        boolean z62 = this.q2;
        int i292 = wyb.P;
        jo0 jo0Var122 = new jo0(15, z62);
        jo0Var122.c = M032;
        jo0Var122.g = z62;
        jo0Var122.l = (byte) 1;
        arrayList.add(jo0Var122);
        if (this.q2) {
        }
        arrayList.add(jo0.f(on6.M0(2131753525, str)));
        long j42 = this.g2;
        jo0 jo0Var142 = new jo0(10, z3);
        jo0Var142.h = j42;
        arrayList.add(jo0Var142);
        if (this.b2 != 3) {
        }
        String M042 = on6.M0(2131753355, null);
        jo0 jo0Var152 = new jo0(15, this.r2);
        jo0Var152.c = M042;
        jo0Var152.g = r102;
        jo0Var152.l = r102;
        arrayList.add(jo0Var152);
        if (Y0()) {
        }
        ko0Var = this.a2;
        if (ko0Var == null) {
        }
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bn9 bn9Var;
        if (i == v18.A3 && (bn9Var = this.m1) != null && bn9Var.K) {
            a1(true, true);
        }
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        yo0 yo0Var = this.n2;
        if (yo0Var != null) {
            yo0Var.run();
        }
        v18.f(this.a).n(this, v18.A3);
    }
}
