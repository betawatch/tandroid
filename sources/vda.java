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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class vda extends wz0 implements kv7, b05 {
    public final boolean O1;
    public final int P1;
    public final long Q1;
    public final boolean R1;
    public final boolean S1;
    public final TL_stars.StarGift T1;
    public yz4 U1;
    public final f25 V1;
    public final String W1;
    public final Runnable X1;
    public final pda Y1;
    public final LinearLayout Z1;
    public final long a2;
    public final vb2 b2;
    public final TLRPC.MessageAction c2;
    public final xa7 d2;
    public final LinearLayout e2;
    public final o61 f2;
    public final FrameLayout g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final qda k2;
    public kjc l2;
    public int m2;
    public final ip2[] n2;
    public boolean o2;
    public final g55 p2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x05cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vda(Context context, int i, final TL_stars.StarGift starGift, final f25 f25Var, long j, Runnable runnable, final boolean z, final boolean z2) {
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
        boolean z4 = j == wkc.h(i).e();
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
            this.U1 = c05.c(i).l(starGift.id, this);
        }
        this.V1 = f25Var;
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
            this.W1 = klc.l(ij7.s1(i).X1(Long.valueOf(j)));
        } else {
            j2 = 0;
            TLRPC.Chat M0 = ij7.s1(i).M0(Long.valueOf(-j));
            this.W1 = M0 == null ? "" : M0.title;
        }
        vb2 vb2Var = new vb2(this.H0, context, false);
        this.b2 = vb2Var;
        vb2Var.setDelegate(new oda());
        pda pdaVar = new pda(this, context);
        this.Y1 = pdaVar;
        Drawable d = gv8.d(null, i, j, vxb.I.o());
        pdaVar.P(d);
        g55 g55Var = new g55();
        if (d instanceof ColorDrawable) {
            num = Integer.valueOf(((ColorDrawable) d).getColor());
        } else {
            if (d instanceof un7) {
                un7 un7Var = (un7) d;
                if (un7Var.s < 0) {
                    num = -16777216;
                } else {
                    int[] iArr = un7Var.a;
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
            u0 = vxb.u0(vxb.b5, this.H0);
        }
        g55Var.a(u0);
        this.p2 = num2 == null ? g55Var : null;
        rm0 rm0Var = new rm0(g55Var, g55Var, g55Var);
        rxb rxbVar = this.H0;
        int i5 = vxb.b5;
        rm0Var.q(new km0(i5, rxbVar));
        rm0Var.s(bm.M(20.0f));
        rm0Var.r(bm.M(f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Z1 = linearLayout;
        linearLayout.setOrientation(1);
        if (starGift == null) {
            boolean z5 = z4;
            i2 = 6;
            if (f25Var != null) {
                if (f25Var.b != null) {
                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = new TLRPC.TL_messageActionGiftCode();
                    tL_messageActionGiftCode.unclaimed = true;
                    tL_messageActionGiftCode.via_giveaway = false;
                    tL_messageActionGiftCode.months = f25Var.d();
                    tL_messageActionGiftCode.flags |= 4;
                    tL_messageActionGiftCode.currency = f25Var.a();
                    long e = f25Var.e();
                    tL_messageActionGiftCode.amount = e;
                    z3 = z5;
                    if (f25Var.h != null) {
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
                    if (f25Var.a != null) {
                        TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium2 = new TLRPC.TL_messageActionGiftPremium();
                        tL_messageActionGiftPremium2.months = f25Var.d();
                        tL_messageActionGiftPremium2.currency = f25Var.a();
                        long e2 = f25Var.e();
                        tL_messageActionGiftPremium2.amount = e2;
                        if (f25Var.h != null) {
                            tL_messageActionGiftPremium2.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftPremium2.currency) - 6) * e2);
                        }
                        tL_messageActionGiftPremium2.flags |= 2;
                        tL_messageActionGiftPremium2.message = new TLRPC.TL_textWithEntities();
                        this.c2 = tL_messageActionGiftPremium2;
                        tL_messageActionGiftPremium = tL_messageActionGiftPremium2;
                    }
                }
            }
            im4.j("SendGiftSheet with no star gift and no premium tier");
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
        tL_messageService.from_id = ij7.s1(i).y1(wkc.h(i).e());
        tL_messageService.peer_id = ij7.s1(i).y1(j);
        tL_messageService.action = tL_messageActionGiftPremium;
        long M1 = starGift != null ? ij7.s1(i).M1(j) : j2;
        this.a2 = M1;
        xa7 xa7Var = new xa7(i, tL_messageService, false, false);
        this.d2 = xa7Var;
        byte b = 1;
        vb2Var.e0(xa7Var, true);
        linearLayout.addView(vb2Var, x2f.t(-1, -1, ov7.D1, 0, M1 > j2 ? 0 : 8, 0, 8));
        pdaVar.addView(linearLayout, x2f.e(-1, -1, ov7.D1));
        qda qdaVar = new qda(this, context, (jwa) this.b, fi6.M0(starGift != null ? 2131750069 : 2131750068, null), ij7.s1(i).n4.N1.f(), this.H0, rm0Var, i);
        this.k2 = qdaVar;
        jw3 jw3Var = qdaVar.b;
        jw3Var.getEditText().addTextChangedListener(new aj());
        jw3Var.U = true;
        qdaVar.setShowLimitWhenNear(50);
        this.G1 = jw3Var;
        qdaVar.setShowLimitOnFocus(true);
        qdaVar.setDivider(false);
        xf3 xf3Var = new xf3(qdaVar, (byte) 20);
        jw3Var.getEditText().setImeOptions(i2);
        jw3Var.getEditText().setOnEditorActionListener(new cz1(xf3Var, b));
        int i6 = this.s0;
        qdaVar.setPadding(i6, 0, i6, 0);
        rda rdaVar = new rda();
        rdaVar.C = false;
        rdaVar.m = false;
        rdaVar.n(350L);
        rdaVar.o(f73.h);
        rdaVar.D = (byte) 40;
        this.j1.setItemAnimator(rdaVar);
        this.l2.O(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e2 = linearLayout2;
        linearLayout2.setOrientation(1);
        int i7 = i3;
        ColorDrawable colorDrawable = new ColorDrawable(vxb.u0(i7, this.H0));
        int i8 = this.s0;
        linearLayout2.setBackground(new InsetDrawable((Drawable) colorDrawable, i8, 0, i8, 0));
        int i9 = this.s0;
        linearLayout2.setPadding(i9, 0, i9, 0);
        this.b.addView(linearLayout2, x2f.e(-1, -2, 87));
        View view = new View(context);
        xyb.h(vxb.E5, this.H0, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(x2f.z(-1.0f), x2f.z(1.0f / bm.p));
        layoutParams.gravity = 55;
        linearLayout2.addView(view, layoutParams);
        float i10 = Utilities.i(starGift == null ? 0.0f : starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(6.0f);
        int i11 = vxb.U6;
        Drawable Y = vxb.Y(M, vxb.u0(i11, this.H0));
        tyb M2 = xyb.M(i11);
        rxb rxbVar2 = this.H0;
        frameLayout.setBackground(Y);
        xyb.j(frameLayout, Y, M2, null, rxbVar2);
        if (starGift != null) {
            if (starGift.auction) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.g2 = frameLayout2;
                frameLayout2.addView(frameLayout, x2f.k(10.0f, 14.0f, 10.0f, 14.0f, -1, 30));
                xyb.h(i7, this.H0, frameLayout2);
                TextView textView = new TextView(context);
                textView.setTextSize(1, 13.0f);
                textView.setGravity(19);
                textView.setTypeface(bm.o());
                int i12 = vxb.A6;
                xyb.X(textView, i12, this.H0);
                if (starGift != null) {
                    textView.setText(fi6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                TextView l = zs8.l(frameLayout, textView, x2f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l.setTextSize(1, 13.0f);
                l.setGravity(21);
                l.setTypeface(bm.o());
                xyb.X(l, i12, this.H0);
                if (starGift != null) {
                    l.setText(fi6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                frameLayout.addView(l, x2f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View sdaVar = new sda(context, starGift, i10);
                int M3 = bm.M(6.0f);
                int i13 = vxb.xi;
                Drawable Y2 = vxb.Y(M3, vxb.u0(i13, this.H0));
                tyb M4 = xyb.M(i13);
                rxb rxbVar3 = this.H0;
                sdaVar.setBackground(Y2);
                xyb.j(sdaVar, Y2, M4, null, rxbVar3);
                frameLayout.addView(sdaVar, x2f.e(-1, -1, ov7.D1));
                tda tdaVar = new tda(context, i10);
                tdaVar.setWillNotDraw(false);
                frameLayout.addView(tdaVar, x2f.e(-1, -1, ov7.D1));
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 13.0f);
                textView2.setGravity(19);
                textView2.setTypeface(bm.o());
                textView2.setTextColor(-1);
                if (starGift != null) {
                    textView2.setText(fi6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                tdaVar.addView(textView2, x2f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 13.0f);
                textView3.setGravity(21);
                textView3.setTypeface(bm.o());
                textView3.setTextColor(-1);
                if (starGift != null) {
                    textView3.setText(fi6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                tdaVar.addView(textView3, x2f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                o61 o61Var = new o61(this.H0, context, true);
                this.f2 = o61Var;
                o61Var.f();
                W0(false);
                linearLayout2.addView(o61Var, x2f.t(-1, 48, ov7.D1, 10, 10, 10, 10));
                o61Var.setOnClickListener(new k00(this, j, context, runnable, starGift, (byte) 3));
                ys ysVar = this.i1;
                this.F1 = true;
                ysVar.j1(true);
                this.l2.O(false);
                this.i1.g1(this.l2.E.size(), bm.M(200.0f));
                ag9 ag9Var = this.j1;
                int i14 = this.s0;
                ag9Var.setPadding(i14, 0, i14, bm.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
                this.j1.i(new uda(this));
                this.j1.setOnItemClickListener(new of9() { // from class: nda
                    @Override // of9
                    public final void c(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        vda vdaVar = vda.this;
                        TL_stars.StarGift starGift3 = vdaVar.T1;
                        boolean z7 = vdaVar.O1;
                        vb2 vb2Var2 = vdaVar.b2;
                        TLRPC.MessageAction messageAction = vdaVar.c2;
                        xa7 xa7Var2 = vdaVar.d2;
                        kjc kjcVar = vdaVar.l2;
                        if (!vdaVar.F1) {
                            i15--;
                        }
                        zhc G = kjcVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !vdaVar.h2;
                                vdaVar.h2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                xa7Var2.e6();
                                vb2Var2.e0(xa7Var2, true);
                                vdaVar.l2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -vdaVar.m2;
                                    vdaVar.m2 = i17;
                                    bm.D3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = vdaVar.i2;
                                vdaVar.i2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                xa7Var2.e6();
                                vb2Var2.e0(xa7Var2, true);
                                vdaVar.l2.O(true);
                                vdaVar.W0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = vdaVar.j2;
                                vdaVar.j2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                f25 f25Var2 = f25Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = f25Var2.a();
                                        long e3 = f25Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (f25Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = f25Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = f25Var2.a();
                                        long e4 = f25Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (f25Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = f25Var2.g();
                                    }
                                }
                                xa7Var2.e6();
                                vb2Var2.e0(xa7Var2, true);
                                vdaVar.l2.O(true);
                                vdaVar.W0(true);
                            }
                        }
                    }
                });
                this.k1.setTitle(E0());
            }
            if (starGift.limited) {
                i4 = 0;
                frameLayout.setVisibility(i4);
                linearLayout2.addView(frameLayout, x2f.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
                this.g2 = null;
                TextView textView4 = new TextView(context);
                textView4.setTextSize(1, 13.0f);
                textView4.setGravity(19);
                textView4.setTypeface(bm.o());
                int i122 = vxb.A6;
                xyb.X(textView4, i122, this.H0);
                if (starGift != null) {
                }
                TextView l2 = zs8.l(frameLayout, textView4, x2f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l2.setTextSize(1, 13.0f);
                l2.setGravity(21);
                l2.setTypeface(bm.o());
                xyb.X(l2, i122, this.H0);
                if (starGift != null) {
                }
                frameLayout.addView(l2, x2f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View sdaVar2 = new sda(context, starGift, i10);
                int M32 = bm.M(6.0f);
                int i132 = vxb.xi;
                Drawable Y22 = vxb.Y(M32, vxb.u0(i132, this.H0));
                tyb M42 = xyb.M(i132);
                rxb rxbVar32 = this.H0;
                sdaVar2.setBackground(Y22);
                xyb.j(sdaVar2, Y22, M42, null, rxbVar32);
                frameLayout.addView(sdaVar2, x2f.e(-1, -1, ov7.D1));
                tda tdaVar2 = new tda(context, i10);
                tdaVar2.setWillNotDraw(false);
                frameLayout.addView(tdaVar2, x2f.e(-1, -1, ov7.D1));
                TextView textView22 = new TextView(context);
                textView22.setTextSize(1, 13.0f);
                textView22.setGravity(19);
                textView22.setTypeface(bm.o());
                textView22.setTextColor(-1);
                if (starGift != null) {
                }
                tdaVar2.addView(textView22, x2f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 13.0f);
                textView32.setGravity(21);
                textView32.setTypeface(bm.o());
                textView32.setTextColor(-1);
                if (starGift != null) {
                }
                tdaVar2.addView(textView32, x2f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                o61 o61Var2 = new o61(this.H0, context, true);
                this.f2 = o61Var2;
                o61Var2.f();
                W0(false);
                linearLayout2.addView(o61Var2, x2f.t(-1, 48, ov7.D1, 10, 10, 10, 10));
                o61Var2.setOnClickListener(new k00(this, j, context, runnable, starGift, (byte) 3));
                ys ysVar2 = this.i1;
                this.F1 = true;
                ysVar2.j1(true);
                this.l2.O(false);
                this.i1.g1(this.l2.E.size(), bm.M(200.0f));
                ag9 ag9Var2 = this.j1;
                int i142 = this.s0;
                ag9Var2.setPadding(i142, 0, i142, bm.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
                this.j1.i(new uda(this));
                this.j1.setOnItemClickListener(new of9() { // from class: nda
                    @Override // of9
                    public final void c(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        vda vdaVar = vda.this;
                        TL_stars.StarGift starGift3 = vdaVar.T1;
                        boolean z7 = vdaVar.O1;
                        vb2 vb2Var2 = vdaVar.b2;
                        TLRPC.MessageAction messageAction = vdaVar.c2;
                        xa7 xa7Var2 = vdaVar.d2;
                        kjc kjcVar = vdaVar.l2;
                        if (!vdaVar.F1) {
                            i15--;
                        }
                        zhc G = kjcVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !vdaVar.h2;
                                vdaVar.h2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                xa7Var2.e6();
                                vb2Var2.e0(xa7Var2, true);
                                vdaVar.l2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -vdaVar.m2;
                                    vdaVar.m2 = i17;
                                    bm.D3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = vdaVar.i2;
                                vdaVar.i2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                xa7Var2.e6();
                                vb2Var2.e0(xa7Var2, true);
                                vdaVar.l2.O(true);
                                vdaVar.W0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = vdaVar.j2;
                                vdaVar.j2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                f25 f25Var2 = f25Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = f25Var2.a();
                                        long e3 = f25Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (f25Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = f25Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = f25Var2.a();
                                        long e4 = f25Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (f25Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = f25Var2.g();
                                    }
                                }
                                xa7Var2.e6();
                                vb2Var2.e0(xa7Var2, true);
                                vdaVar.l2.O(true);
                                vdaVar.W0(true);
                            }
                        }
                    }
                });
                this.k1.setTitle(E0());
            }
        }
        i4 = 8;
        frameLayout.setVisibility(i4);
        linearLayout2.addView(frameLayout, x2f.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
        this.g2 = null;
        TextView textView42 = new TextView(context);
        textView42.setTextSize(1, 13.0f);
        textView42.setGravity(19);
        textView42.setTypeface(bm.o());
        int i1222 = vxb.A6;
        xyb.X(textView42, i1222, this.H0);
        if (starGift != null) {
        }
        TextView l22 = zs8.l(frameLayout, textView42, x2f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l22.setTextSize(1, 13.0f);
        l22.setGravity(21);
        l22.setTypeface(bm.o());
        xyb.X(l22, i1222, this.H0);
        if (starGift != null) {
        }
        frameLayout.addView(l22, x2f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View sdaVar22 = new sda(context, starGift, i10);
        int M322 = bm.M(6.0f);
        int i1322 = vxb.xi;
        Drawable Y222 = vxb.Y(M322, vxb.u0(i1322, this.H0));
        tyb M422 = xyb.M(i1322);
        rxb rxbVar322 = this.H0;
        sdaVar22.setBackground(Y222);
        xyb.j(sdaVar22, Y222, M422, null, rxbVar322);
        frameLayout.addView(sdaVar22, x2f.e(-1, -1, ov7.D1));
        tda tdaVar22 = new tda(context, i10);
        tdaVar22.setWillNotDraw(false);
        frameLayout.addView(tdaVar22, x2f.e(-1, -1, ov7.D1));
        TextView textView222 = new TextView(context);
        textView222.setTextSize(1, 13.0f);
        textView222.setGravity(19);
        textView222.setTypeface(bm.o());
        textView222.setTextColor(-1);
        if (starGift != null) {
        }
        tdaVar22.addView(textView222, x2f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView322 = new TextView(context);
        textView322.setTextSize(1, 13.0f);
        textView322.setGravity(21);
        textView322.setTypeface(bm.o());
        textView322.setTextColor(-1);
        if (starGift != null) {
        }
        tdaVar22.addView(textView322, x2f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        o61 o61Var22 = new o61(this.H0, context, true);
        this.f2 = o61Var22;
        o61Var22.f();
        W0(false);
        linearLayout2.addView(o61Var22, x2f.t(-1, 48, ov7.D1, 10, 10, 10, 10));
        o61Var22.setOnClickListener(new k00(this, j, context, runnable, starGift, (byte) 3));
        ys ysVar22 = this.i1;
        this.F1 = true;
        ysVar22.j1(true);
        this.l2.O(false);
        this.i1.g1(this.l2.E.size(), bm.M(200.0f));
        ag9 ag9Var22 = this.j1;
        int i1422 = this.s0;
        ag9Var22.setPadding(i1422, 0, i1422, bm.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
        this.j1.i(new uda(this));
        this.j1.setOnItemClickListener(new of9() { // from class: nda
            @Override // of9
            public final void c(int i15, View view2) {
                TL_stars.StarGift starGift2;
                vda vdaVar = vda.this;
                TL_stars.StarGift starGift3 = vdaVar.T1;
                boolean z7 = vdaVar.O1;
                vb2 vb2Var2 = vdaVar.b2;
                TLRPC.MessageAction messageAction = vdaVar.c2;
                xa7 xa7Var2 = vdaVar.d2;
                kjc kjcVar = vdaVar.l2;
                if (!vdaVar.F1) {
                    i15--;
                }
                zhc G = kjcVar.G(i15);
                if (G != null) {
                    int i16 = G.d;
                    if (i16 == 1) {
                        boolean z8 = !vdaVar.h2;
                        vdaVar.h2 = z8;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                        }
                        xa7Var2.e6();
                        vb2Var2.e0(xa7Var2, true);
                        vdaVar.l2.O(true);
                        return;
                    }
                    if (i16 == 2) {
                        if (z || z2) {
                            int i17 = -vdaVar.m2;
                            vdaVar.m2 = i17;
                            bm.D3(i17, view2, null);
                            return;
                        }
                        boolean z9 = vdaVar.i2;
                        vdaVar.i2 = !z9;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                            tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                            tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                            tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                        }
                        xa7Var2.e6();
                        vb2Var2.e0(xa7Var2, true);
                        vdaVar.l2.O(true);
                        vdaVar.W0(true);
                        return;
                    }
                    if (i16 == 3) {
                        boolean z10 = vdaVar.j2;
                        vdaVar.j2 = !z10;
                        boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                        f25 f25Var2 = f25Var;
                        if (z11) {
                            TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                            if (z10) {
                                tL_messageActionGiftPremium3.currency = f25Var2.a();
                                long e3 = f25Var2.e();
                                tL_messageActionGiftPremium3.amount = e3;
                                if (f25Var2.h != null) {
                                    tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                }
                            } else {
                                tL_messageActionGiftPremium3.currency = "XTR";
                                tL_messageActionGiftPremium3.amount = f25Var2.g();
                            }
                        } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                            if (z10) {
                                tL_messageActionGiftCode2.currency = f25Var2.a();
                                long e4 = f25Var2.e();
                                tL_messageActionGiftCode2.amount = e4;
                                if (f25Var2.h != null) {
                                    tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                }
                            } else {
                                tL_messageActionGiftCode2.currency = "XTR";
                                tL_messageActionGiftCode2.amount = f25Var2.g();
                            }
                        }
                        xa7Var2.e6();
                        vb2Var2.e0(xa7Var2, true);
                        vdaVar.l2.O(true);
                        vdaVar.W0(true);
                    }
                }
            }
        });
        this.k1.setTitle(E0());
    }

    @Override // wz0
    public final zf9 B0(ag9 ag9Var) {
        kjc kjcVar = new kjc(this.j1, getContext(), this.P1, 0, true, new kda(this, (byte) 0), this.H0);
        this.l2 = kjcVar;
        kjcVar.r = false;
        return kjcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return fi6.M0(this.O1 ? 2131749875 : 2131749881, null);
    }

    public final TLRPC.TL_textWithEntities T0() {
        if (ij7.s1(this.P1).M1(this.Q1) > 0) {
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
        ij7 s1 = ij7.s1(i);
        long j = this.Q1;
        TLRPC.UserFull Y1 = s1.Y1(j);
        TLObject b2 = ij7.s1(i).b2(j);
        int i2 = 0;
        if (Y1 != null && (b2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) b2;
            user.premium = true;
            ij7.s1(i).j4(user, true, false);
            ov7.f(i).k(ov7.G0, Long.valueOf(user.id), Y1);
        }
        e eVar = this.n1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).N().getFragmentStack());
            dr5 parentLayout = eVar.getParentLayout();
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
                ((ActionBarLayout) parentLayout).S(new gw1(a37.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void W0(boolean z) {
        CharSequence charSequence;
        yz4 yz4Var = this.U1;
        int i = this.P1;
        o61 o61Var = this.f2;
        if (yz4Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.U1.g(currentTime);
            yz4 yz4Var2 = this.U1;
            if (g) {
                int i2 = yz4Var2.d.auction_start_date - currentTime;
                o61Var.i(fi6.M0(2131750291, null), z, true);
                o61Var.g(fi6.a0(null, null, 2131750286, fi6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = yz4Var2.f;
            if (tL_starGiftAuctionState == null) {
                o61Var.i(fi6.M0(2131750296, null), z, true);
                o61Var.g(null, z);
                return;
            } else {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                o61Var.i(fi6.M0(2131750296, null), z, true);
                o61Var.g(fi6.a0(null, null, 2131750272, fi6.c0(i3)), z);
                return;
            }
        }
        TL_stars.StarGift starGift = this.T1;
        ip2[] ip2VarArr = this.n2;
        if (starGift != null) {
            long j = a7b.v(i, false).m().amount;
            long j2 = starGift.stars + (this.i2 ? starGift.upgrade_stars : 0L) + (TextUtils.isEmpty(this.k2.getText()) ? 0L : this.a2);
            o61Var.i(g9b.a1(false, fi6.H(',', this.O1 ? "Gift2SendSelf" : "Gift2Send", (int) j2), ip2VarArr), z, true);
            if (!a7b.v(i, false).e || j2 <= j) {
                o61Var.g(null, z);
                return;
            } else {
                o61Var.g(fi6.H(',', "Gift2SendYourBalance", (int) j), z);
                return;
            }
        }
        f25 f25Var = this.V1;
        if (f25Var != null) {
            if (this.j2) {
                o61Var.i(g9b.V0(fi6.a0(null, null, 2131749931, fi6.E(f25Var.g(), ',')), 1.0f, ip2VarArr), z, true);
                ip2VarArr[0].H = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                o61Var.i(new SpannableStringBuilder(fi6.a0(null, null, 2131749932, f25Var.c())), z, true);
            }
            o61Var.g(charSequence, z);
        }
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.B3) {
            W0(true);
            kjc kjcVar = this.l2;
            if (kjcVar == null || this.V1 == null) {
                return;
            }
            kjcVar.O(true);
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        qda qdaVar = this.k2;
        int emojiPadding = qdaVar.b.getEmojiPadding();
        jw3 jw3Var = qdaVar.b;
        if (emojiPadding > 0) {
            jw3Var.m(true);
            return;
        }
        if (jw3Var.w) {
            jw3Var.l();
            return;
        }
        jw3Var.u();
        if (this.U1 != null) {
            c05.c(this.P1).n(this.U1.b, this);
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
                int u0 = vxb.u0(vxb.b5, this.H0);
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
            g55 g55Var = this.p2;
            if (g55Var != null) {
                g55Var.a(vxb.u0(vxb.b5, this.H0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ov7.f(this.P1).b(this, ov7.B3);
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        qda qdaVar = this.k2;
        int emojiPadding = qdaVar.b.getEmojiPadding();
        jw3 jw3Var = qdaVar.b;
        if (emojiPadding > 0) {
            jw3Var.m(true);
        } else if (jw3Var.w) {
            jw3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov7.f(this.P1).n(this, ov7.B3);
    }

    @Override // b05
    public final void q(yz4 yz4Var) {
        this.U1 = yz4Var;
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        qda qdaVar = this.k2;
        if (qdaVar != null) {
            qdaVar.b.v();
        }
        super.show();
    }
}
