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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vq0 extends e11 implements a38 {
    public final ArrayList R1;
    public final List S1;
    public final List T1;
    public final List U1;
    public final TLRPC.Chat V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public gp0 a2;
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
    public sl2 l2;
    public int m2;
    public up0 n2;
    public final TL_stories.PrepaidGiveaway o2;
    public String p2;
    public boolean q2;
    public boolean r2;
    public final mq0 s2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vq0(e eVar, long j, TL_stories.PrepaidGiveaway prepaidGiveaway) {
        super(eVar, false);
        byte b = 5;
        this.R1 = new ArrayList();
        this.S1 = jq0.j() ? Arrays.asList(1, 3, 5, 7, 10, 25, 50) : Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        this.T1 = jq0.j() ? Arrays.asList(1, 3, 5, 7, 10, 25, 50) : Arrays.asList(1, 3, 5, 7, 10, 25, 50, 100);
        this.U1 = Arrays.asList(750, 10000, 50000);
        this.W1 = new ArrayList();
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.Z1 = new ArrayList();
        int i = kq0.w;
        this.b2 = 2;
        this.c2 = 0;
        int i2 = ze8.w;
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
        this.s2 = new mq0(this, (byte) 0);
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
            int i4 = kq0.w;
            this.b2 = 3;
        }
        lh3 lh3Var = new lh3();
        lh3Var.n(350L);
        lh3Var.o(d93.h);
        lh3Var.C = false;
        lh3Var.m = false;
        this.m1.setItemAnimator(lh3Var);
        oo9 oo9Var = this.m1;
        int i5 = this.v0;
        oo9Var.setPadding(i5, 0, i5, an.M(68.0f));
        this.m1.setOnScrollListener(new uq0());
        this.m1.setOnItemClickListener(new k0(this, eVar, (byte) 1));
        TLRPC.Chat O0 = kq7.w1(this.a).O0(Long.valueOf(-j));
        this.V1 = O0;
        gp0 gp0Var = this.a2;
        ArrayList arrayList = this.R1;
        oo9 oo9Var2 = this.m1;
        nq0 nq0Var = new nq0(this);
        nq0 nq0Var2 = new nq0(this);
        nq0 nq0Var3 = new nq0(this);
        gp0Var.e = arrayList;
        gp0Var.w = O0;
        gp0Var.f = oo9Var2;
        gp0Var.h = nq0Var;
        gp0Var.n = nq0Var2;
        gp0Var.s = nq0Var3;
        b1(false, false);
        p8 p8Var = new p8(getContext(), this.K0);
        this.k2 = p8Var;
        p8Var.setOnClickListener(new tq0(this, prepaidGiveaway, j, eVar));
        a1(false);
        this.b.addView(p8Var, tzg.d(-1, 68.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        jq0.l(this.a, O0, new oq0(this, b));
        e38.f(this.a).b(this, e38.D3);
    }

    @Override // e11
    public final no9 C0(oo9 oo9Var) {
        gp0 gp0Var = new gp0(this.K0);
        this.a2 = gp0Var;
        return gp0Var;
    }

    @Override // e11
    public final CharSequence F0() {
        int i = this.c2;
        int i2 = kq0.w;
        return i == 1 ? qo6.M0(2131749369, null) : qo6.a0("BoostingStartGiveaway", null, 2131753148, new Object[0]);
    }

    @Override // e11
    public final void I0(Canvas canvas, int i) {
        this.m2 = i;
    }

    public final ArrayList U0(long j) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TL_stars.TL_starsGiveawayOption X0 = X0(j);
        if (X0 != null) {
            for (int i = 0; i < X0.winners.size(); i++) {
                h9c h9cVar = X0.winners.get(i);
                if (!arrayList.contains(Integer.valueOf(h9cVar.users))) {
                    arrayList.add(Integer.valueOf(h9cVar.users));
                    arrayList2.add(Long.valueOf(h9cVar.per_user_stars));
                }
            }
        }
        return arrayList2;
    }

    public final int V0() {
        int i = this.b2;
        int i2 = kq0.w;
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
        int i2 = kq0.w;
        if (i == 2) {
            V0 = ((Integer) this.S1.get(this.h2)).intValue();
            h = jq0.h();
        } else {
            TL_stars.TL_starsGiveawayOption X0 = X0(this.j2);
            if (X0 != null) {
                return X0.yearly_boosts;
            }
            V0 = V0();
            h = jq0.h();
        }
        return h * V0;
    }

    public final TL_stars.TL_starsGiveawayOption X0(long j) {
        ArrayList s = sgb.v(this.a, false).s();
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
        int i2 = kq0.w;
        if (i == 2) {
            return this.S1;
        }
        ArrayList arrayList = new ArrayList();
        TL_stars.TL_starsGiveawayOption X0 = X0(this.j2);
        if (X0 != null) {
            for (int i3 = 0; i3 < X0.winners.size(); i3++) {
                h9c h9cVar = X0.winners.get(i3);
                if (!arrayList.contains(Integer.valueOf(h9cVar.users))) {
                    arrayList.add(Integer.valueOf(h9cVar.users));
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
                p8Var.a(jq0.h() * prepaidGiveaway.quantity, z);
                return;
            }
        }
        int i = this.c2;
        int i2 = kq0.w;
        if (i == 0) {
            p8Var.a(W0(), z);
            return;
        }
        ArrayList arrayList = this.X1;
        int h = jq0.h() * arrayList.size();
        boolean z2 = arrayList.size() > 0;
        p8Var.e = true;
        z71 z71Var = p8Var.a;
        z71Var.k();
        z71Var.setShowZero(true);
        z71Var.setEnabled(z2);
        z71Var.c(h, z);
        z71Var.i(qo6.M0(2131749369, null), z, true);
        qsd.h(ord.b5, p8Var.c, p8Var.b);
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
        gp0 gp0Var;
        ?? r103;
        int i2;
        int i3;
        long longValue;
        ArrayList arrayList = this.R1;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        int i4 = this.b2;
        int i5 = kq0.w;
        boolean z4 = i4 == 3;
        fp0 fp0Var = new fp0(0, false);
        fp0Var.g = z4;
        arrayList.add(fp0Var);
        boolean Z0 = Z0();
        ArrayList arrayList3 = this.X1;
        TL_stories.PrepaidGiveaway prepaidGiveaway = this.o2;
        if (Z0) {
            fp0 fp0Var2 = new fp0(14, false);
            fp0Var2.f = prepaidGiveaway;
            arrayList.add(fp0Var2);
        } else {
            int size = arrayList3.size();
            fp0 fp0Var3 = new fp0(2, this.b2 == 2);
            fp0Var3.l = (byte) 2;
            fp0Var3.i = size;
            fp0Var3.f = null;
            arrayList.add(fp0Var3);
            int size2 = arrayList3.size();
            fp0 fp0Var4 = new fp0(2, this.b2 == 3);
            fp0Var4.l = (byte) 3;
            fp0Var4.i = size2;
            fp0Var4.f = null;
            arrayList.add(fp0Var4);
        }
        arrayList.add(new fp0(4, false));
        TLRPC.Chat chat = this.V1;
        boolean V = yg2.V(chat);
        int i6 = this.b2;
        ArrayList arrayList4 = this.Y1;
        ArrayList arrayList5 = this.W1;
        if (i6 == 3) {
            if (!Z0()) {
                String M0 = qo6.M0(2131753155, null);
                int W0 = W0();
                fp0 fp0Var5 = new fp0(13, false);
                fp0Var5.c = M0;
                fp0Var5.i = W0;
                arrayList.add(fp0Var5);
                ArrayList s = sgb.v(this.a, false).s();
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
                            arrayList.add(fp0.d(X0, i11, longValue, this.j2 == X0.stars, true));
                            i8 = i3;
                        }
                    }
                    i2 = i9;
                }
                if (!this.e2 && i8 < arrayList6.size()) {
                    arrayList.add(new fp0(18, false));
                }
                if (i8 <= 0) {
                    arrayList.add(fp0.d(null, 0, 1L, false, true));
                    arrayList.add(fp0.d(null, 1, 1L, false, true));
                    arrayList.add(fp0.d(null, 2, 1L, false, false));
                }
                fp0Var5.i = W0();
                arrayList.add(fp0.c(qo6.M0(2131753154, null), false));
                List Y0 = Y0();
                int i13 = this.i2;
                if (i13 < 0 || i13 >= Y0.size()) {
                    this.i2 = 0;
                }
                if (Y0.size() > 1) {
                    arrayList.add(fp0.f(qo6.M0(2131753150, null)));
                    List Y02 = Y0();
                    int i14 = this.i2;
                    fp0 fp0Var6 = new fp0(5, false);
                    fp0Var6.k = Y02;
                    fp0Var6.i = i14;
                    arrayList.add(fp0Var6);
                    arrayList.add(fp0.c(qo6.M0(2131753149, null), false));
                }
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                this.j2 = ((TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway).stars;
            }
            arrayList.add(fp0.f(qo6.M0(2131753513, null)));
            if (!Z0()) {
                arrayList.add(fp0.b(W0(), chat, false));
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                arrayList.add(fp0.b(prepaidGiveaway.quantity, chat, false));
            } else {
                arrayList.add(fp0.b(jq0.h() * prepaidGiveaway.quantity, chat, false));
            }
            int size3 = arrayList5.size();
            int i15 = 0;
            while (i15 < size3) {
                Object obj = arrayList5.get(i15);
                i15++;
                TLObject tLObject = (TLObject) obj;
                if (tLObject instanceof TLRPC.Chat) {
                    arrayList.add(fp0.b(W0(), (TLRPC.Chat) tLObject, true));
                }
                if (tLObject instanceof TLRPC.InputPeer) {
                    int W02 = W0();
                    fp0 fp0Var7 = new fp0(9, false);
                    fp0Var7.d = (TLRPC.InputPeer) tLObject;
                    fp0Var7.e = null;
                    fp0Var7.g = true;
                    fp0Var7.i = W02;
                    arrayList.add(fp0Var7);
                }
            }
            if (arrayList5.size() < jq0.g()) {
                r103 = 0;
                arrayList.add(new fp0(8, false));
            } else {
                r103 = 0;
            }
            arrayList.add(fp0.c(qo6.M0(2131753508, null), r103));
            arrayList.add(fp0.f(qo6.M0(2131753491, null)));
            int i16 = ze8.w;
            arrayList.add(fp0.e(r103, this.d2, arrayList4, true));
            arrayList.add(fp0.e(1, this.d2, arrayList4, r103));
            arrayList.add(fp0.c(qo6.M0(V ? 2131753506 : 2131753505, null), r103));
        } else {
            String str2 = null;
            if (this.c2 == 0) {
                if (!Z0()) {
                    String M02 = qo6.M0(2131753278, null);
                    int W03 = W0();
                    fp0 fp0Var8 = new fp0(13, false);
                    fp0Var8.c = M02;
                    fp0Var8.i = W03;
                    arrayList.add(fp0Var8);
                    int i17 = this.h2;
                    fp0 fp0Var9 = new fp0(5, false);
                    fp0Var9.k = this.S1;
                    fp0Var9.i = i17;
                    arrayList.add(fp0Var9);
                    str2 = null;
                    arrayList.add(fp0.c(qo6.M0(2131753507, null), false));
                }
                arrayList.add(fp0.f(qo6.M0(2131753513, str2)));
                if (!Z0()) {
                    arrayList.add(fp0.b(W0(), chat, false));
                } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                    arrayList.add(fp0.b(prepaidGiveaway.quantity, chat, false));
                } else {
                    arrayList.add(fp0.b(jq0.h() * prepaidGiveaway.quantity, chat, false));
                }
                int size4 = arrayList5.size();
                int i18 = 0;
                while (i18 < size4) {
                    Object obj2 = arrayList5.get(i18);
                    i18++;
                    TLObject tLObject2 = (TLObject) obj2;
                    if (tLObject2 instanceof TLRPC.Chat) {
                        arrayList.add(fp0.b(W0(), (TLRPC.Chat) tLObject2, true));
                    }
                    if (tLObject2 instanceof TLRPC.InputPeer) {
                        int W04 = W0();
                        fp0 fp0Var10 = new fp0(9, false);
                        fp0Var10.d = (TLRPC.InputPeer) tLObject2;
                        fp0Var10.e = null;
                        fp0Var10.g = true;
                        fp0Var10.i = W04;
                        arrayList.add(fp0Var10);
                    }
                }
                if (arrayList5.size() < jq0.g()) {
                    r10 = 0;
                    arrayList.add(new fp0(8, false));
                } else {
                    r10 = 0;
                }
                arrayList.add(fp0.c(qo6.M0(2131753508, null), r10));
                arrayList.add(fp0.f(qo6.M0(2131753491, null)));
                int i19 = ze8.w;
                arrayList.add(fp0.e(r10, this.d2, arrayList4, true));
                arrayList.add(fp0.e(1, this.d2, arrayList4, r10));
                str2 = null;
                arrayList.add(fp0.c(qo6.M0(V ? 2131753506 : 2131753505, null), r10));
            }
            if (!Z0()) {
                arrayList.add(fp0.f(qo6.M0(2131753492, str2)));
                int i20 = this.c2;
                int i21 = kq0.w;
                ArrayList c = jq0.c(i20 == 0 ? V0() : arrayList3.size(), this.Z1);
                int i22 = 0;
                while (i22 < c.size()) {
                    TLRPC.TL_premiumGiftCodeOption tL_premiumGiftCodeOption = (TLRPC.TL_premiumGiftCodeOption) c.get(i22);
                    int i23 = tL_premiumGiftCodeOption.months;
                    int i24 = this.c2;
                    int i25 = kq0.w;
                    int V0 = i24 == 0 ? V0() : arrayList3.size();
                    long j2 = tL_premiumGiftCodeOption.amount;
                    int i26 = this.f2;
                    String str3 = tL_premiumGiftCodeOption.currency;
                    boolean z5 = i22 != c.size() + (-1);
                    ArrayList arrayList7 = c;
                    int i27 = i22;
                    fp0 fp0Var11 = new fp0(12, i23 == i26);
                    fp0Var11.i = i23;
                    fp0Var11.j = V0;
                    fp0Var11.h = j2;
                    fp0Var11.g = z5;
                    fp0Var11.c = str3;
                    fp0Var11.m = tL_premiumGiftCodeOption;
                    arrayList.add(fp0Var11);
                    i22 = i27 + 1;
                    c = arrayList7;
                }
            }
            if (!Z0()) {
                b = 3;
                arrayList.add(fp0.c(an.S2(qo6.M0(2131753142, null), ord.Rc, 0, new mq0(this, b), this.K0), true));
                i = this.b2;
                int i28 = kq0.w;
                if (i != b || this.c2 == 0) {
                    String M03 = qo6.M0(2131753439, null);
                    boolean z6 = this.q2;
                    int i29 = r0c.P;
                    fp0 fp0Var12 = new fp0(15, z6);
                    fp0Var12.c = M03;
                    fp0Var12.g = z6;
                    fp0Var12.l = (byte) 1;
                    arrayList.add(fp0Var12);
                    if (this.q2) {
                        z3 = false;
                        str = null;
                        arrayList.add(fp0.c(qo6.M0(this.b2 == 3 ? 2131753192 : 2131753440, null), false));
                    } else {
                        int V02 = Z0() ? prepaidGiveaway.quantity : V0();
                        z3 = false;
                        fp0 fp0Var13 = new fp0(16, false);
                        fp0Var13.i = V02;
                        arrayList.add(fp0Var13);
                        String G = qo6.G(this.f2, "BoldMonths", new Object[0]);
                        int i30 = this.b2;
                        String str4 = this.p2;
                        if (i30 == 3) {
                            boolean isEmpty = str4.isEmpty();
                            long j3 = this.j2;
                            if (isEmpty) {
                                arrayList.add(fp0.c(an.X2(qo6.G((int) j3, "BoostingStarsGiveawayAdditionPrizeCountHint", new Object[0])), false));
                            } else {
                                arrayList.add(fp0.c(an.X2(qo6.G((int) j3, "BoostingStarsGiveawayAdditionPrizeCountNameHint", Integer.valueOf(V02), this.p2)), false));
                            }
                        } else if (str4.isEmpty()) {
                            arrayList.add(fp0.c(an.X2(qo6.G(V02, "BoostingGiveawayAdditionPrizeCountHint", G)), false));
                        } else {
                            arrayList.add(fp0.c(an.X2(qo6.G(V02, "BoostingGiveawayAdditionPrizeCountNameHint", this.p2, G)), false));
                        }
                        str = null;
                    }
                    arrayList.add(fp0.f(qo6.M0(2131753493, str)));
                    long j4 = this.g2;
                    fp0 fp0Var14 = new fp0(10, z3);
                    fp0Var14.h = j4;
                    arrayList.add(fp0Var14);
                    if (this.b2 != 3) {
                        if (Z0()) {
                            r102 = 0;
                            arrayList.add(fp0.c(qo6.G(prepaidGiveaway.quantity, V ? "BoostingStarsChooseRandom" : "BoostingStarsChooseRandomGroup", qo6.G((int) this.j2, "BoostingStarsChooseRandomStars", new Object[0])), false));
                        } else {
                            r102 = 0;
                            arrayList.add(fp0.c(qo6.G(V0(), V ? "BoostingStarsChooseRandom" : "BoostingStarsChooseRandomGroup", qo6.G((int) this.j2, "BoostingStarsChooseRandomStars", new Object[0])), false));
                        }
                    } else {
                        r102 = 0;
                        r102 = 0;
                        if (Z0()) {
                            arrayList.add(fp0.c(qo6.G(prepaidGiveaway.quantity, V ? "BoostingChooseRandom" : "BoostingChooseRandomGroup", new Object[0]), false));
                        } else {
                            arrayList.add(fp0.c(qo6.G(V0(), V ? "BoostingChooseRandom" : "BoostingChooseRandomGroup", new Object[0]), false));
                        }
                    }
                    String M04 = qo6.M0(2131753323, null);
                    fp0 fp0Var15 = new fp0(15, this.r2);
                    fp0Var15.c = M04;
                    fp0Var15.g = r102;
                    fp0Var15.l = r102;
                    arrayList.add(fp0Var15);
                    if (Z0()) {
                        arrayList.add(fp0.c(qo6.M0(2131753322, null), r102));
                    } else {
                        arrayList.add(fp0.c(an.S2(qo6.M0(2131753322, null).concat(this.b2 != 3 ? "\n\n".concat(qo6.M0(2131753142, null)) : ""), ord.Rc, 0, new mq0(this, (byte) 4), this.K0), true));
                    }
                }
                gp0Var = this.a2;
                if (gp0Var == null && z2) {
                    if (z) {
                        gp0Var.E(arrayList2, arrayList);
                        return;
                    } else {
                        gp0Var.f();
                        return;
                    }
                }
            }
        }
        b = 3;
        i = this.b2;
        int i282 = kq0.w;
        if (i != b) {
        }
        String M032 = qo6.M0(2131753439, null);
        boolean z62 = this.q2;
        int i292 = r0c.P;
        fp0 fp0Var122 = new fp0(15, z62);
        fp0Var122.c = M032;
        fp0Var122.g = z62;
        fp0Var122.l = (byte) 1;
        arrayList.add(fp0Var122);
        if (this.q2) {
        }
        arrayList.add(fp0.f(qo6.M0(2131753493, str)));
        long j42 = this.g2;
        fp0 fp0Var142 = new fp0(10, z3);
        fp0Var142.h = j42;
        arrayList.add(fp0Var142);
        if (this.b2 != 3) {
        }
        String M042 = qo6.M0(2131753323, null);
        fp0 fp0Var152 = new fp0(15, this.r2);
        fp0Var152.c = M042;
        fp0Var152.g = r102;
        fp0Var152.l = r102;
        arrayList.add(fp0Var152);
        if (Z0()) {
        }
        gp0Var = this.a2;
        if (gp0Var == null) {
        }
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        oo9 oo9Var;
        if (i == e38.D3 && (oo9Var = this.m1) != null && oo9Var.K) {
            b1(true, true);
        }
    }

    @Override // d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        up0 up0Var = this.n2;
        if (up0Var != null) {
            up0Var.run();
        }
        e38.f(this.a).n(this, e38.D3);
    }
}
