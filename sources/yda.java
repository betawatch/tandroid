// default package

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class yda extends wz0 implements nv7, d05 {
    public final boolean O1;
    public final int P1;
    public final long Q1;
    public final boolean R1;
    public final boolean S1;
    public final TL_stars.StarGift T1;
    public a05 U1;
    public final h25 V1;
    public final String W1;
    public final Runnable X1;
    public final sda Y1;
    public final LinearLayout Z1;
    public final long a2;
    public final vb2 b2;
    public final TLRPC.MessageAction c2;
    public final ab7 d2;
    public final LinearLayout e2;
    public final o61 f2;
    public final FrameLayout g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final tda k2;
    public rjc l2;
    public int m2;
    public final ip2[] n2;
    public boolean o2;
    public final i55 p2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x05cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yda(Context context, int i, final TL_stars.StarGift starGift, final h25 h25Var, long j, Runnable runnable, final boolean z, final boolean z2) {
        super(context, null, true, false, 2, null);
        float f;
        long j2;
        Integer num;
        Integer num2;
        int u0;
        int i2;
        boolean z3;
        int i3;
        TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium;
        int i4;
        this.i2 = false;
        this.j2 = false;
        this.m2 = -2;
        this.n2 = new ip2[1];
        this.o2 = false;
        boolean z4 = j == dlc.h(i).e();
        this.O1 = z4;
        this.L0 = (byte) 4;
        G();
        this.y1 = bm.M(4.0f);
        this.z1 = bm.M(-10.0f);
        if (z4) {
            this.h2 = true;
        }
        this.P1 = i;
        this.Q1 = j;
        this.T1 = starGift;
        if (starGift == null || !starGift.auction) {
            f = 4.0f;
        } else {
            f = 4.0f;
            this.U1 = e05.c(i).l(starGift.id, this);
        }
        this.V1 = h25Var;
        this.X1 = runnable;
        this.R1 = z;
        this.S1 = z2;
        if (z) {
            this.i2 = true;
        } else if (z2) {
            this.i2 = false;
        }
        this.q1 = 0.2f;
        if (j >= 0) {
            j2 = 0;
            this.W1 = rlc.l(lj7.s1(i).X1(Long.valueOf(j)));
        } else {
            j2 = 0;
            TLRPC.Chat M0 = lj7.s1(i).M0(Long.valueOf(-j));
            this.W1 = M0 == null ? "" : M0.title;
        }
        vb2 vb2Var = new vb2(this.H0, context, false);
        this.b2 = vb2Var;
        vb2Var.setDelegate(new rda());
        sda sdaVar = new sda(this, context);
        this.Y1 = sdaVar;
        Drawable d = jv8.d(null, i, j, cyb.I.o());
        sdaVar.P(d);
        i55 i55Var = new i55();
        if (d instanceof ColorDrawable) {
            num = Integer.valueOf(((ColorDrawable) d).getColor());
        } else {
            if (d instanceof xn7) {
                xn7 xn7Var = (xn7) d;
                if (xn7Var.s < 0) {
                    num = -16777216;
                } else {
                    int[] iArr = xn7Var.a;
                    if (iArr != null && iArr.length > 0) {
                        num = Integer.valueOf(iArr[0]);
                    }
                }
            }
            num = null;
        }
        if (num != null) {
            u0 = num.intValue();
            num2 = num;
        } else {
            num2 = num;
            u0 = cyb.u0(cyb.b5, this.H0);
        }
        i55Var.a(u0);
        this.p2 = num2 == null ? i55Var : null;
        rm0 rm0Var = new rm0(i55Var, i55Var, i55Var);
        yxb yxbVar = this.H0;
        int i5 = cyb.b5;
        rm0Var.q(new km0(i5, yxbVar));
        rm0Var.s(bm.M(20.0f));
        rm0Var.r(bm.M(f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Z1 = linearLayout;
        linearLayout.setOrientation(1);
        if (starGift == null) {
            boolean z5 = z4;
            i2 = 6;
            if (h25Var != null) {
                if (h25Var.b != null) {
                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = new TLRPC.TL_messageActionGiftCode();
                    tL_messageActionGiftCode.unclaimed = true;
                    tL_messageActionGiftCode.via_giveaway = false;
                    tL_messageActionGiftCode.months = h25Var.d();
                    tL_messageActionGiftCode.flags |= 4;
                    tL_messageActionGiftCode.currency = h25Var.a();
                    long e = h25Var.e();
                    tL_messageActionGiftCode.amount = e;
                    z3 = z5;
                    if (h25Var.h != null) {
                        i3 = i5;
                        tL_messageActionGiftCode.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftCode.currency) - 6) * e);
                    } else {
                        i3 = i5;
                    }
                    tL_messageActionGiftCode.flags |= 16;
                    tL_messageActionGiftCode.message = new TLRPC.TL_textWithEntities();
                    this.c2 = tL_messageActionGiftCode;
                    tL_messageActionGiftPremium = tL_messageActionGiftCode;
                } else {
                    z3 = z5;
                    i3 = i5;
                    if (h25Var.a != null) {
                        TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium2 = new TLRPC.TL_messageActionGiftPremium();
                        tL_messageActionGiftPremium2.months = h25Var.d();
                        tL_messageActionGiftPremium2.currency = h25Var.a();
                        long e2 = h25Var.e();
                        tL_messageActionGiftPremium2.amount = e2;
                        if (h25Var.h != null) {
                            tL_messageActionGiftPremium2.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftPremium2.currency) - 6) * e2);
                        }
                        tL_messageActionGiftPremium2.flags |= 2;
                        tL_messageActionGiftPremium2.message = new TLRPC.TL_textWithEntities();
                        this.c2 = tL_messageActionGiftPremium2;
                        tL_messageActionGiftPremium = tL_messageActionGiftPremium2;
                    }
                }
            }
            km4.j("SendGiftSheet with no star gift and no premium tier");
            throw null;
        }
        i2 = 6;
        TLRPC.TL_messageActionStarGift tL_messageActionStarGift = new TLRPC.TL_messageActionStarGift();
        tL_messageActionStarGift.gift = starGift;
        tL_messageActionStarGift.flags |= 2;
        tL_messageActionStarGift.message = new TLRPC.TL_textWithEntities();
        tL_messageActionStarGift.convert_stars = starGift.convert_stars;
        tL_messageActionStarGift.forceIn = true;
        this.c2 = tL_messageActionStarGift;
        z3 = z4;
        i3 = i5;
        tL_messageActionGiftPremium = tL_messageActionStarGift;
        if (tL_messageActionGiftPremium instanceof TLRPC.TL_messageActionStarGift) {
            TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) tL_messageActionGiftPremium;
            boolean z6 = this.i2;
            tL_messageActionStarGift2.can_upgrade = z6 || (z3 && starGift != null && starGift.can_upgrade);
            tL_messageActionStarGift2.upgrade_stars = (z3 || !z6) ? j2 : starGift.upgrade_stars;
            tL_messageActionStarGift2.convert_stars = z6 ? j2 : starGift.convert_stars;
        }
        TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
        tL_messageService.id = 1;
        tL_messageService.dialog_id = j;
        tL_messageService.from_id = lj7.s1(i).y1(dlc.h(i).e());
        tL_messageService.peer_id = lj7.s1(i).y1(j);
        tL_messageService.action = tL_messageActionGiftPremium;
        long M1 = starGift != null ? lj7.s1(i).M1(j) : j2;
        this.a2 = M1;
        ab7 ab7Var = new ab7(i, tL_messageService, false, false);
        this.d2 = ab7Var;
        byte b = 1;
        vb2Var.e0(ab7Var, true);
        linearLayout.addView(vb2Var, h3f.t(-1, -1, rv7.D1, 0, M1 > j2 ? 0 : 8, 0, 8));
        sdaVar.addView(linearLayout, h3f.e(-1, -1, rv7.D1));
        tda tdaVar = new tda(this, context, (mwa) this.b, hi6.M0(starGift != null ? 2131750069 : 2131750068, null), lj7.s1(i).n4.N1.f(), this.H0, rm0Var, i);
        this.k2 = tdaVar;
        lw3 lw3Var = tdaVar.b;
        lw3Var.getEditText().addTextChangedListener(new aj());
        lw3Var.U = true;
        tdaVar.setShowLimitWhenNear(50);
        this.G1 = lw3Var;
        tdaVar.setShowLimitOnFocus(true);
        tdaVar.setDivider(false);
        xf3 xf3Var = new xf3(tdaVar, (byte) 20);
        lw3Var.getEditText().setImeOptions(i2);
        lw3Var.getEditText().setOnEditorActionListener(new cz1(xf3Var, b));
        int i6 = this.s0;
        tdaVar.setPadding(i6, 0, i6, 0);
        uda udaVar = new uda();
        udaVar.C = false;
        udaVar.m = false;
        udaVar.n(350L);
        udaVar.o(f73.h);
        udaVar.D = (byte) 40;
        this.j1.setItemAnimator(udaVar);
        this.l2.O(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e2 = linearLayout2;
        linearLayout2.setOrientation(1);
        int i7 = i3;
        ColorDrawable colorDrawable = new ColorDrawable(cyb.u0(i7, this.H0));
        int i8 = this.s0;
        linearLayout2.setBackground(new InsetDrawable((Drawable) colorDrawable, i8, 0, i8, 0));
        int i9 = this.s0;
        linearLayout2.setPadding(i9, 0, i9, 0);
        this.b.addView(linearLayout2, h3f.e(-1, -2, 87));
        View view = new View(context);
        ezb.h(cyb.E5, this.H0, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(h3f.z(-1.0f), h3f.z(1.0f / bm.p));
        layoutParams.gravity = 55;
        linearLayout2.addView(view, layoutParams);
        float i10 = Utilities.i(starGift == null ? 0.0f : starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(6.0f);
        int i11 = cyb.U6;
        Drawable Y = cyb.Y(M, cyb.u0(i11, this.H0));
        azb M2 = ezb.M(i11);
        yxb yxbVar2 = this.H0;
        frameLayout.setBackground(Y);
        ezb.j(frameLayout, Y, M2, null, yxbVar2);
        if (starGift != null) {
            if (starGift.auction) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.g2 = frameLayout2;
                frameLayout2.addView(frameLayout, h3f.k(10.0f, 14.0f, 10.0f, 14.0f, -1, 30));
                ezb.h(i7, this.H0, frameLayout2);
                TextView textView = new TextView(context);
                textView.setTextSize(1, 13.0f);
                textView.setGravity(19);
                textView.setTypeface(bm.o());
                int i12 = cyb.A6;
                ezb.X(textView, i12, this.H0);
                if (starGift != null) {
                    textView.setText(hi6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                TextView l = ct8.l(frameLayout, textView, h3f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l.setTextSize(1, 13.0f);
                l.setGravity(21);
                l.setTypeface(bm.o());
                ezb.X(l, i12, this.H0);
                if (starGift != null) {
                    l.setText(hi6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                frameLayout.addView(l, h3f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View vdaVar = new vda(context, starGift, i10);
                int M3 = bm.M(6.0f);
                int i13 = cyb.xi;
                Drawable Y2 = cyb.Y(M3, cyb.u0(i13, this.H0));
                azb M4 = ezb.M(i13);
                yxb yxbVar3 = this.H0;
                vdaVar.setBackground(Y2);
                ezb.j(vdaVar, Y2, M4, null, yxbVar3);
                frameLayout.addView(vdaVar, h3f.e(-1, -1, rv7.D1));
                wda wdaVar = new wda(context, i10);
                wdaVar.setWillNotDraw(false);
                frameLayout.addView(wdaVar, h3f.e(-1, -1, rv7.D1));
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 13.0f);
                textView2.setGravity(19);
                textView2.setTypeface(bm.o());
                textView2.setTextColor(-1);
                if (starGift != null) {
                    textView2.setText(hi6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                wdaVar.addView(textView2, h3f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 13.0f);
                textView3.setGravity(21);
                textView3.setTypeface(bm.o());
                textView3.setTextColor(-1);
                if (starGift != null) {
                    textView3.setText(hi6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                wdaVar.addView(textView3, h3f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                o61 o61Var = new o61(this.H0, context, true);
                this.f2 = o61Var;
                o61Var.f();
                W0(false);
                linearLayout2.addView(o61Var, h3f.t(-1, 48, rv7.D1, 10, 10, 10, 10));
                o61Var.setOnClickListener(new k00(this, j, context, runnable, starGift, (byte) 3));
                ys ysVar = this.i1;
                this.F1 = true;
                ysVar.j1(true);
                this.l2.O(false);
                this.i1.g1(this.l2.E.size(), bm.M(200.0f));
                dg9 dg9Var = this.j1;
                int i14 = this.s0;
                dg9Var.setPadding(i14, 0, i14, bm.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
                this.j1.i(new xda(this));
                this.j1.setOnItemClickListener(new rf9() { // from class: qda
                    @Override // rf9
                    public final void c(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        yda ydaVar = yda.this;
                        TL_stars.StarGift starGift3 = ydaVar.T1;
                        boolean z7 = ydaVar.O1;
                        vb2 vb2Var2 = ydaVar.b2;
                        TLRPC.MessageAction messageAction = ydaVar.c2;
                        ab7 ab7Var2 = ydaVar.d2;
                        rjc rjcVar = ydaVar.l2;
                        if (!ydaVar.F1) {
                            i15--;
                        }
                        gic G = rjcVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !ydaVar.h2;
                                ydaVar.h2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                ab7Var2.e6();
                                vb2Var2.e0(ab7Var2, true);
                                ydaVar.l2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -ydaVar.m2;
                                    ydaVar.m2 = i17;
                                    bm.D3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = ydaVar.i2;
                                ydaVar.i2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                ab7Var2.e6();
                                vb2Var2.e0(ab7Var2, true);
                                ydaVar.l2.O(true);
                                ydaVar.W0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = ydaVar.j2;
                                ydaVar.j2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                h25 h25Var2 = h25Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = h25Var2.a();
                                        long e3 = h25Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (h25Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = h25Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = h25Var2.a();
                                        long e4 = h25Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (h25Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = h25Var2.g();
                                    }
                                }
                                ab7Var2.e6();
                                vb2Var2.e0(ab7Var2, true);
                                ydaVar.l2.O(true);
                                ydaVar.W0(true);
                            }
                        }
                    }
                });
                this.k1.setTitle(E0());
            }
            if (starGift.limited) {
                i4 = 0;
                frameLayout.setVisibility(i4);
                linearLayout2.addView(frameLayout, h3f.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
                this.g2 = null;
                TextView textView4 = new TextView(context);
                textView4.setTextSize(1, 13.0f);
                textView4.setGravity(19);
                textView4.setTypeface(bm.o());
                int i122 = cyb.A6;
                ezb.X(textView4, i122, this.H0);
                if (starGift != null) {
                }
                TextView l2 = ct8.l(frameLayout, textView4, h3f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l2.setTextSize(1, 13.0f);
                l2.setGravity(21);
                l2.setTypeface(bm.o());
                ezb.X(l2, i122, this.H0);
                if (starGift != null) {
                }
                frameLayout.addView(l2, h3f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View vdaVar2 = new vda(context, starGift, i10);
                int M32 = bm.M(6.0f);
                int i132 = cyb.xi;
                Drawable Y22 = cyb.Y(M32, cyb.u0(i132, this.H0));
                azb M42 = ezb.M(i132);
                yxb yxbVar32 = this.H0;
                vdaVar2.setBackground(Y22);
                ezb.j(vdaVar2, Y22, M42, null, yxbVar32);
                frameLayout.addView(vdaVar2, h3f.e(-1, -1, rv7.D1));
                wda wdaVar2 = new wda(context, i10);
                wdaVar2.setWillNotDraw(false);
                frameLayout.addView(wdaVar2, h3f.e(-1, -1, rv7.D1));
                TextView textView22 = new TextView(context);
                textView22.setTextSize(1, 13.0f);
                textView22.setGravity(19);
                textView22.setTypeface(bm.o());
                textView22.setTextColor(-1);
                if (starGift != null) {
                }
                wdaVar2.addView(textView22, h3f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 13.0f);
                textView32.setGravity(21);
                textView32.setTypeface(bm.o());
                textView32.setTextColor(-1);
                if (starGift != null) {
                }
                wdaVar2.addView(textView32, h3f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                o61 o61Var2 = new o61(this.H0, context, true);
                this.f2 = o61Var2;
                o61Var2.f();
                W0(false);
                linearLayout2.addView(o61Var2, h3f.t(-1, 48, rv7.D1, 10, 10, 10, 10));
                o61Var2.setOnClickListener(new k00(this, j, context, runnable, starGift, (byte) 3));
                ys ysVar2 = this.i1;
                this.F1 = true;
                ysVar2.j1(true);
                this.l2.O(false);
                this.i1.g1(this.l2.E.size(), bm.M(200.0f));
                dg9 dg9Var2 = this.j1;
                int i142 = this.s0;
                dg9Var2.setPadding(i142, 0, i142, bm.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
                this.j1.i(new xda(this));
                this.j1.setOnItemClickListener(new rf9() { // from class: qda
                    @Override // rf9
                    public final void c(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        yda ydaVar = yda.this;
                        TL_stars.StarGift starGift3 = ydaVar.T1;
                        boolean z7 = ydaVar.O1;
                        vb2 vb2Var2 = ydaVar.b2;
                        TLRPC.MessageAction messageAction = ydaVar.c2;
                        ab7 ab7Var2 = ydaVar.d2;
                        rjc rjcVar = ydaVar.l2;
                        if (!ydaVar.F1) {
                            i15--;
                        }
                        gic G = rjcVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !ydaVar.h2;
                                ydaVar.h2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                ab7Var2.e6();
                                vb2Var2.e0(ab7Var2, true);
                                ydaVar.l2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -ydaVar.m2;
                                    ydaVar.m2 = i17;
                                    bm.D3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = ydaVar.i2;
                                ydaVar.i2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                ab7Var2.e6();
                                vb2Var2.e0(ab7Var2, true);
                                ydaVar.l2.O(true);
                                ydaVar.W0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = ydaVar.j2;
                                ydaVar.j2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                h25 h25Var2 = h25Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = h25Var2.a();
                                        long e3 = h25Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (h25Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = h25Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = h25Var2.a();
                                        long e4 = h25Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (h25Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = h25Var2.g();
                                    }
                                }
                                ab7Var2.e6();
                                vb2Var2.e0(ab7Var2, true);
                                ydaVar.l2.O(true);
                                ydaVar.W0(true);
                            }
                        }
                    }
                });
                this.k1.setTitle(E0());
            }
        }
        i4 = 8;
        frameLayout.setVisibility(i4);
        linearLayout2.addView(frameLayout, h3f.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
        this.g2 = null;
        TextView textView42 = new TextView(context);
        textView42.setTextSize(1, 13.0f);
        textView42.setGravity(19);
        textView42.setTypeface(bm.o());
        int i1222 = cyb.A6;
        ezb.X(textView42, i1222, this.H0);
        if (starGift != null) {
        }
        TextView l22 = ct8.l(frameLayout, textView42, h3f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l22.setTextSize(1, 13.0f);
        l22.setGravity(21);
        l22.setTypeface(bm.o());
        ezb.X(l22, i1222, this.H0);
        if (starGift != null) {
        }
        frameLayout.addView(l22, h3f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View vdaVar22 = new vda(context, starGift, i10);
        int M322 = bm.M(6.0f);
        int i1322 = cyb.xi;
        Drawable Y222 = cyb.Y(M322, cyb.u0(i1322, this.H0));
        azb M422 = ezb.M(i1322);
        yxb yxbVar322 = this.H0;
        vdaVar22.setBackground(Y222);
        ezb.j(vdaVar22, Y222, M422, null, yxbVar322);
        frameLayout.addView(vdaVar22, h3f.e(-1, -1, rv7.D1));
        wda wdaVar22 = new wda(context, i10);
        wdaVar22.setWillNotDraw(false);
        frameLayout.addView(wdaVar22, h3f.e(-1, -1, rv7.D1));
        TextView textView222 = new TextView(context);
        textView222.setTextSize(1, 13.0f);
        textView222.setGravity(19);
        textView222.setTypeface(bm.o());
        textView222.setTextColor(-1);
        if (starGift != null) {
        }
        wdaVar22.addView(textView222, h3f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView322 = new TextView(context);
        textView322.setTextSize(1, 13.0f);
        textView322.setGravity(21);
        textView322.setTypeface(bm.o());
        textView322.setTextColor(-1);
        if (starGift != null) {
        }
        wdaVar22.addView(textView322, h3f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        o61 o61Var22 = new o61(this.H0, context, true);
        this.f2 = o61Var22;
        o61Var22.f();
        W0(false);
        linearLayout2.addView(o61Var22, h3f.t(-1, 48, rv7.D1, 10, 10, 10, 10));
        o61Var22.setOnClickListener(new k00(this, j, context, runnable, starGift, (byte) 3));
        ys ysVar22 = this.i1;
        this.F1 = true;
        ysVar22.j1(true);
        this.l2.O(false);
        this.i1.g1(this.l2.E.size(), bm.M(200.0f));
        dg9 dg9Var22 = this.j1;
        int i1422 = this.s0;
        dg9Var22.setPadding(i1422, 0, i1422, bm.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
        this.j1.i(new xda(this));
        this.j1.setOnItemClickListener(new rf9() { // from class: qda
            @Override // rf9
            public final void c(int i15, View view2) {
                TL_stars.StarGift starGift2;
                yda ydaVar = yda.this;
                TL_stars.StarGift starGift3 = ydaVar.T1;
                boolean z7 = ydaVar.O1;
                vb2 vb2Var2 = ydaVar.b2;
                TLRPC.MessageAction messageAction = ydaVar.c2;
                ab7 ab7Var2 = ydaVar.d2;
                rjc rjcVar = ydaVar.l2;
                if (!ydaVar.F1) {
                    i15--;
                }
                gic G = rjcVar.G(i15);
                if (G != null) {
                    int i16 = G.d;
                    if (i16 == 1) {
                        boolean z8 = !ydaVar.h2;
                        ydaVar.h2 = z8;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                        }
                        ab7Var2.e6();
                        vb2Var2.e0(ab7Var2, true);
                        ydaVar.l2.O(true);
                        return;
                    }
                    if (i16 == 2) {
                        if (z || z2) {
                            int i17 = -ydaVar.m2;
                            ydaVar.m2 = i17;
                            bm.D3(i17, view2, null);
                            return;
                        }
                        boolean z9 = ydaVar.i2;
                        ydaVar.i2 = !z9;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                            tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                            tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                            tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                        }
                        ab7Var2.e6();
                        vb2Var2.e0(ab7Var2, true);
                        ydaVar.l2.O(true);
                        ydaVar.W0(true);
                        return;
                    }
                    if (i16 == 3) {
                        boolean z10 = ydaVar.j2;
                        ydaVar.j2 = !z10;
                        boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                        h25 h25Var2 = h25Var;
                        if (z11) {
                            TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                            if (z10) {
                                tL_messageActionGiftPremium3.currency = h25Var2.a();
                                long e3 = h25Var2.e();
                                tL_messageActionGiftPremium3.amount = e3;
                                if (h25Var2.h != null) {
                                    tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                }
                            } else {
                                tL_messageActionGiftPremium3.currency = "XTR";
                                tL_messageActionGiftPremium3.amount = h25Var2.g();
                            }
                        } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                            if (z10) {
                                tL_messageActionGiftCode2.currency = h25Var2.a();
                                long e4 = h25Var2.e();
                                tL_messageActionGiftCode2.amount = e4;
                                if (h25Var2.h != null) {
                                    tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                }
                            } else {
                                tL_messageActionGiftCode2.currency = "XTR";
                                tL_messageActionGiftCode2.amount = h25Var2.g();
                            }
                        }
                        ab7Var2.e6();
                        vb2Var2.e0(ab7Var2, true);
                        ydaVar.l2.O(true);
                        ydaVar.W0(true);
                    }
                }
            }
        });
        this.k1.setTitle(E0());
    }

    @Override // wz0
    public final cg9 B0(dg9 dg9Var) {
        rjc rjcVar = new rjc(this.j1, getContext(), this.P1, 0, true, new nda(this, (byte) 0), this.H0);
        this.l2 = rjcVar;
        rjcVar.r = false;
        return rjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return hi6.M0(this.O1 ? 2131749875 : 2131749881, null);
    }

    public final TLRPC.TL_textWithEntities T0() {
        if (lj7.s1(this.P1).M1(this.Q1) > 0) {
            return null;
        }
        TLRPC.MessageAction messageAction = this.c2;
        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
            return ((TLRPC.TL_messageActionStarGift) messageAction).message;
        }
        if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
            return ((TLRPC.TL_messageActionGiftCode) messageAction).message;
        }
        if (messageAction instanceof TLRPC.TL_messageActionGiftPremium) {
            return ((TLRPC.TL_messageActionGiftPremium) messageAction).message;
        }
        return null;
    }

    public m41 U0() {
        e S = LaunchActivity.S();
        if (S == null) {
            return null;
        }
        return m41.b0(S);
    }

    public final void V0(boolean z) {
        int i = this.P1;
        lj7 s1 = lj7.s1(i);
        long j = this.Q1;
        TLRPC.UserFull Y1 = s1.Y1(j);
        TLObject b2 = lj7.s1(i).b2(j);
        int i2 = 0;
        if (Y1 != null && (b2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) b2;
            user.premium = true;
            lj7.s1(i).j4(user, true, false);
            rv7.f(i).k(rv7.G0, Long.valueOf(user.id), Y1);
        }
        e eVar = this.n1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).N().getFragmentStack());
            fr5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            gw1 gw1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof gw1) {
                    gw1Var = (gw1) eVar2;
                    if (gw1Var.a() != j) {
                        eVar2.removeSelfFromStack();
                    }
                } else if (eVar2 instanceof ProfileActivity) {
                    if (z && parentLayout.getLastFragment() == eVar2) {
                        eVar2.finishFragment();
                    } else {
                        eVar2.removeSelfFromStack();
                    }
                }
            }
            if (gw1Var == null || gw1Var.a() != j) {
                ((ActionBarLayout) parentLayout).S(new gw1(d37.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void W0(boolean z) {
        CharSequence charSequence;
        a05 a05Var = this.U1;
        int i = this.P1;
        o61 o61Var = this.f2;
        if (a05Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.U1.g(currentTime);
            a05 a05Var2 = this.U1;
            if (g) {
                int i2 = a05Var2.d.auction_start_date - currentTime;
                o61Var.i(hi6.M0(2131750291, null), z, true);
                o61Var.g(hi6.a0(null, null, 2131750286, hi6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = a05Var2.f;
            if (tL_starGiftAuctionState == null) {
                o61Var.i(hi6.M0(2131750296, null), z, true);
                o61Var.g(null, z);
                return;
            } else {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                o61Var.i(hi6.M0(2131750296, null), z, true);
                o61Var.g(hi6.a0(null, null, 2131750272, hi6.c0(i3)), z);
                return;
            }
        }
        TL_stars.StarGift starGift = this.T1;
        ip2[] ip2VarArr = this.n2;
        if (starGift != null) {
            long j = d7b.v(i, false).m().amount;
            long j2 = starGift.stars + (this.i2 ? starGift.upgrade_stars : 0L) + (TextUtils.isEmpty(this.k2.getText()) ? 0L : this.a2);
            o61Var.i(j9b.a1(false, hi6.H(',', this.O1 ? "Gift2SendSelf" : "Gift2Send", (int) j2), ip2VarArr), z, true);
            if (!d7b.v(i, false).e || j2 <= j) {
                o61Var.g(null, z);
                return;
            } else {
                o61Var.g(hi6.H(',', "Gift2SendYourBalance", (int) j), z);
                return;
            }
        }
        h25 h25Var = this.V1;
        if (h25Var != null) {
            if (this.j2) {
                o61Var.i(j9b.V0(hi6.a0(null, null, 2131749931, hi6.E(h25Var.g(), ',')), 1.0f, ip2VarArr), z, true);
                ip2VarArr[0].H = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                o61Var.i(new SpannableStringBuilder(hi6.a0(null, null, 2131749932, h25Var.c())), z, true);
            }
            o61Var.g(charSequence, z);
        }
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.B3) {
            W0(true);
            rjc rjcVar = this.l2;
            if (rjcVar == null || this.V1 == null) {
                return;
            }
            rjcVar.O(true);
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        tda tdaVar = this.k2;
        int emojiPadding = tdaVar.b.getEmojiPadding();
        lw3 lw3Var = tdaVar.b;
        if (emojiPadding > 0) {
            lw3Var.m(true);
            return;
        }
        if (lw3Var.w) {
            lw3Var.l();
            return;
        }
        lw3Var.u();
        if (this.U1 != null) {
            e05.c(this.P1).n(this.U1.b, this);
        }
        this.o2 = true;
        super.dismiss();
    }

    @Override // vy0
    public final void i0() {
        this.j1.d0();
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
            LinearLayout linearLayout = this.e2;
            if (linearLayout != null) {
                int u0 = cyb.u0(cyb.b5, this.H0);
                Drawable background = linearLayout.getBackground();
                if ((background instanceof InsetDrawable) && (((InsetDrawable) background).getDrawable() instanceof ColorDrawable)) {
                    ColorDrawable colorDrawable = (ColorDrawable) ((InsetDrawable) background).getDrawable();
                    if (colorDrawable.getColor() != u0) {
                        colorDrawable.setColor(u0);
                        linearLayout.invalidate();
                    }
                } else {
                    ColorDrawable colorDrawable2 = new ColorDrawable(u0);
                    int i = this.s0;
                    linearLayout.setBackground(new InsetDrawable((Drawable) colorDrawable2, i, 0, i, 0));
                }
            }
            i55 i55Var = this.p2;
            if (i55Var != null) {
                i55Var.a(cyb.u0(cyb.b5, this.H0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rv7.f(this.P1).b(this, rv7.B3);
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        tda tdaVar = this.k2;
        int emojiPadding = tdaVar.b.getEmojiPadding();
        lw3 lw3Var = tdaVar.b;
        if (emojiPadding > 0) {
            lw3Var.m(true);
        } else if (lw3Var.w) {
            lw3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv7.f(this.P1).n(this, rv7.B3);
    }

    @Override // d05
    public final void q(a05 a05Var) {
        this.U1 = a05Var;
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        tda tdaVar = this.k2;
        if (tdaVar != null) {
            tdaVar.b.v();
        }
        super.show();
    }
}
