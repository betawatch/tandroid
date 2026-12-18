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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class wla extends k01 implements r18, h45 {
    public final boolean R1;
    public final int S1;
    public final long T1;
    public final boolean U1;
    public final boolean V1;
    public final TL_stars.StarGift W1;
    public e45 X1;
    public final m65 Y1;
    public final String Z1;
    public final Runnable a2;
    public final qla b2;
    public final LinearLayout c2;
    public final long d2;
    public final yc2 e2;
    public final TLRPC.MessageAction f2;
    public final ug7 g2;
    public final LinearLayout h2;
    public final f71 i2;
    public final FrameLayout j2;
    public boolean k2;
    public boolean l2;
    public boolean m2;
    public final rla n2;
    public ksc o2;
    public int p2;
    public final mq2[] q2;
    public boolean r2;
    public final y95 s2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x05c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wla(Context context, int i, final TL_stars.StarGift starGift, final m65 m65Var, long j, Runnable runnable, final boolean z, final boolean z2) {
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
        this.l2 = false;
        this.m2 = false;
        this.p2 = -2;
        this.q2 = new mq2[1];
        this.r2 = false;
        boolean z4 = j == ztc.h(i).e();
        this.R1 = z4;
        this.O0 = (byte) 4;
        D();
        this.B1 = cm.M(4.0f);
        this.C1 = cm.M(-10.0f);
        if (z4) {
            this.k2 = true;
        }
        this.S1 = i;
        this.T1 = j;
        this.W1 = starGift;
        if (starGift == null || !starGift.auction) {
            f = 4.0f;
        } else {
            f = 4.0f;
            this.X1 = i45.c(i).l(starGift.id, this);
        }
        this.Y1 = m65Var;
        this.a2 = runnable;
        this.U1 = z;
        this.V1 = z2;
        if (z) {
            this.l2 = true;
        } else if (z2) {
            this.l2 = false;
        }
        this.t1 = 0.2f;
        if (j >= 0) {
            j2 = 0;
            this.Z1 = muc.l(ep7.s1(i).X1(Long.valueOf(j)));
        } else {
            j2 = 0;
            TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-j));
            this.Z1 = M0 == null ? "" : M0.title;
        }
        yc2 yc2Var = new yc2(this.K0, context, false);
        this.e2 = yc2Var;
        yc2Var.setDelegate(new pla());
        qla qlaVar = new qla(this, context);
        this.b2 = qlaVar;
        Drawable d = f29.d(null, i, j, j6c.I.o());
        qlaVar.O(d);
        y95 y95Var = new y95();
        if (d instanceof ColorDrawable) {
            num = Integer.valueOf(((ColorDrawable) d).getColor());
        } else {
            if (d instanceof rt7) {
                rt7 rt7Var = (rt7) d;
                if (rt7Var.s < 0) {
                    num = -16777216;
                } else {
                    int[] iArr = rt7Var.a;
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
            u0 = j6c.u0(j6c.b5, this.K0);
        }
        y95Var.a(u0);
        this.s2 = num2 == null ? y95Var : null;
        hn0 hn0Var = new hn0(y95Var, y95Var, y95Var);
        f6c f6cVar = this.K0;
        int i5 = j6c.b5;
        hn0Var.q(new an0(i5, f6cVar));
        hn0Var.s(cm.M(20.0f));
        hn0Var.r(cm.M(f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c2 = linearLayout;
        linearLayout.setOrientation(1);
        if (starGift == null) {
            boolean z5 = z4;
            i2 = 6;
            if (m65Var != null) {
                if (m65Var.b != null) {
                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = new TLRPC.TL_messageActionGiftCode();
                    tL_messageActionGiftCode.unclaimed = true;
                    tL_messageActionGiftCode.via_giveaway = false;
                    tL_messageActionGiftCode.months = m65Var.d();
                    tL_messageActionGiftCode.flags |= 4;
                    tL_messageActionGiftCode.currency = m65Var.a();
                    long e = m65Var.e();
                    tL_messageActionGiftCode.amount = e;
                    z3 = z5;
                    if (m65Var.h != null) {
                        i3 = i5;
                        tL_messageActionGiftCode.amount = (long) (Math.pow(10.0d, yj0.h().g(tL_messageActionGiftCode.currency) - 6) * e);
                    } else {
                        i3 = i5;
                    }
                    tL_messageActionGiftCode.flags |= 16;
                    tL_messageActionGiftCode.message = new TLRPC.TL_textWithEntities();
                    this.f2 = tL_messageActionGiftCode;
                    tL_messageActionGiftPremium = tL_messageActionGiftCode;
                } else {
                    z3 = z5;
                    i3 = i5;
                    if (m65Var.a != null) {
                        TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium2 = new TLRPC.TL_messageActionGiftPremium();
                        tL_messageActionGiftPremium2.months = m65Var.d();
                        tL_messageActionGiftPremium2.currency = m65Var.a();
                        long e2 = m65Var.e();
                        tL_messageActionGiftPremium2.amount = e2;
                        if (m65Var.h != null) {
                            tL_messageActionGiftPremium2.amount = (long) (Math.pow(10.0d, yj0.h().g(tL_messageActionGiftPremium2.currency) - 6) * e2);
                        }
                        tL_messageActionGiftPremium2.flags |= 2;
                        tL_messageActionGiftPremium2.message = new TLRPC.TL_textWithEntities();
                        this.f2 = tL_messageActionGiftPremium2;
                        tL_messageActionGiftPremium = tL_messageActionGiftPremium2;
                    }
                }
            }
            cq4.i("SendGiftSheet with no star gift and no premium tier");
            throw null;
        }
        i2 = 6;
        TLRPC.TL_messageActionStarGift tL_messageActionStarGift = new TLRPC.TL_messageActionStarGift();
        tL_messageActionStarGift.gift = starGift;
        tL_messageActionStarGift.flags |= 2;
        tL_messageActionStarGift.message = new TLRPC.TL_textWithEntities();
        tL_messageActionStarGift.convert_stars = starGift.convert_stars;
        tL_messageActionStarGift.forceIn = true;
        this.f2 = tL_messageActionStarGift;
        z3 = z4;
        i3 = i5;
        tL_messageActionGiftPremium = tL_messageActionStarGift;
        if (tL_messageActionGiftPremium instanceof TLRPC.TL_messageActionStarGift) {
            TLRPC.TL_messageActionStarGift tL_messageActionStarGift2 = (TLRPC.TL_messageActionStarGift) tL_messageActionGiftPremium;
            boolean z6 = this.l2;
            tL_messageActionStarGift2.can_upgrade = z6 || (z3 && starGift != null && starGift.can_upgrade);
            tL_messageActionStarGift2.upgrade_stars = (z3 || !z6) ? j2 : starGift.upgrade_stars;
            tL_messageActionStarGift2.convert_stars = z6 ? j2 : starGift.convert_stars;
        }
        TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
        tL_messageService.id = 1;
        tL_messageService.dialog_id = j;
        tL_messageService.from_id = ep7.s1(i).y1(ztc.h(i).e());
        tL_messageService.peer_id = ep7.s1(i).y1(j);
        tL_messageService.action = tL_messageActionGiftPremium;
        long M1 = starGift != null ? ep7.s1(i).M1(j) : j2;
        this.d2 = M1;
        ug7 ug7Var = new ug7(i, tL_messageService, false, false);
        this.g2 = ug7Var;
        byte b = 1;
        yc2Var.d0(ug7Var, true);
        linearLayout.addView(yc2Var, zdf.t(-1, -1, v18.D1, 0, M1 > j2 ? 0 : 8, 0, 8));
        qlaVar.addView(linearLayout, zdf.e(-1, -1, v18.D1));
        rla rlaVar = new rla(this, context, (l4b) this.b, on6.M0(starGift != null ? 2131750045 : 2131750044, null), ep7.s1(i).q4.O1.f(), this.K0, hn0Var, i);
        this.n2 = rlaVar;
        zy3 zy3Var = rlaVar.b;
        zy3Var.getEditText().addTextChangedListener(new bj());
        zy3Var.a0 = true;
        rlaVar.setShowLimitWhenNear(50);
        this.J1 = zy3Var;
        rlaVar.setShowLimitOnFocus(true);
        rlaVar.setDivider(false);
        pi3 pi3Var = new pi3(rlaVar, (byte) 19);
        zy3Var.getEditText().setImeOptions(i2);
        zy3Var.getEditText().setOnEditorActionListener(new a02(pi3Var, b));
        int i6 = this.v0;
        rlaVar.setPadding(i6, 0, i6, 0);
        sla slaVar = new sla();
        slaVar.C = false;
        slaVar.m = false;
        slaVar.n(350L);
        slaVar.o(i83.h);
        slaVar.D = (byte) 40;
        this.m1.setItemAnimator(slaVar);
        this.o2.O(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h2 = linearLayout2;
        linearLayout2.setOrientation(1);
        int i7 = i3;
        ColorDrawable colorDrawable = new ColorDrawable(j6c.u0(i7, this.K0));
        int i8 = this.v0;
        linearLayout2.setBackground(new InsetDrawable((Drawable) colorDrawable, i8, 0, i8, 0));
        int i9 = this.v0;
        linearLayout2.setPadding(i9, 0, i9, 0);
        this.b.addView(linearLayout2, zdf.e(-1, -2, 87));
        View view = new View(context);
        m7c.h(j6c.E5, this.K0, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(zdf.z(-1.0f), zdf.z(1.0f / cm.p));
        layoutParams.gravity = 55;
        linearLayout2.addView(view, layoutParams);
        float i10 = Utilities.i(starGift == null ? 0.0f : starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = cm.M(6.0f);
        int i11 = j6c.U6;
        Drawable Y = j6c.Y(M, j6c.u0(i11, this.K0));
        i7c M2 = m7c.M(i11);
        f6c f6cVar2 = this.K0;
        frameLayout.setBackground(Y);
        m7c.j(frameLayout, Y, M2, null, f6cVar2);
        if (starGift != null) {
            if (starGift.auction) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.j2 = frameLayout2;
                frameLayout2.addView(frameLayout, zdf.k(10.0f, 14.0f, 10.0f, 14.0f, -1, 30));
                m7c.h(i7, this.K0, frameLayout2);
                TextView textView = new TextView(context);
                textView.setTextSize(1, 13.0f);
                textView.setGravity(19);
                textView.setTypeface(cm.o());
                int i12 = j6c.A6;
                m7c.X(textView, i12, this.K0);
                if (starGift != null) {
                    textView.setText(on6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                TextView l = wz8.l(frameLayout, textView, zdf.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l.setTextSize(1, 13.0f);
                l.setGravity(21);
                l.setTypeface(cm.o());
                m7c.X(l, i12, this.K0);
                if (starGift != null) {
                    l.setText(on6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                frameLayout.addView(l, zdf.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View tlaVar = new tla(context, starGift, i10);
                int M3 = cm.M(6.0f);
                int i13 = j6c.xi;
                Drawable Y2 = j6c.Y(M3, j6c.u0(i13, this.K0));
                i7c M4 = m7c.M(i13);
                f6c f6cVar3 = this.K0;
                tlaVar.setBackground(Y2);
                m7c.j(tlaVar, Y2, M4, null, f6cVar3);
                frameLayout.addView(tlaVar, zdf.e(-1, -1, v18.D1));
                ula ulaVar = new ula(context, i10);
                ulaVar.setWillNotDraw(false);
                frameLayout.addView(ulaVar, zdf.e(-1, -1, v18.D1));
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 13.0f);
                textView2.setGravity(19);
                textView2.setTypeface(cm.o());
                textView2.setTextColor(-1);
                if (starGift != null) {
                    textView2.setText(on6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                ulaVar.addView(textView2, zdf.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 13.0f);
                textView3.setGravity(21);
                textView3.setTypeface(cm.o());
                textView3.setTextColor(-1);
                if (starGift != null) {
                    textView3.setText(on6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                ulaVar.addView(textView3, zdf.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                f71 f71Var = new f71(this.K0, context, true);
                this.i2 = f71Var;
                f71Var.f();
                W0(false);
                linearLayout2.addView(f71Var, zdf.t(-1, 48, v18.D1, 10, 10, 10, 10));
                f71Var.setOnClickListener(new q00(this, j, context, runnable, starGift, (byte) 3));
                zs zsVar = this.l1;
                this.I1 = true;
                zsVar.j1(true);
                this.o2.O(false);
                this.l1.g1(this.o2.H.size(), cm.M(200.0f));
                bn9 bn9Var = this.m1;
                int i14 = this.v0;
                bn9Var.setPadding(i14, 0, i14, cm.M(68 + ((starGift == null && starGift.limited && this.j2 == null) ? 40 : 0)));
                this.m1.i(new vla(this));
                this.m1.setOnItemClickListener(new pm9() { // from class: ola
                    @Override // pm9
                    public final void d(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        wla wlaVar = wla.this;
                        TL_stars.StarGift starGift3 = wlaVar.W1;
                        boolean z7 = wlaVar.R1;
                        yc2 yc2Var2 = wlaVar.e2;
                        TLRPC.MessageAction messageAction = wlaVar.f2;
                        ug7 ug7Var2 = wlaVar.g2;
                        ksc kscVar = wlaVar.o2;
                        if (!wlaVar.I1) {
                            i15--;
                        }
                        zqc G = kscVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !wlaVar.k2;
                                wlaVar.k2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                ug7Var2.h6();
                                yc2Var2.d0(ug7Var2, true);
                                wlaVar.o2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -wlaVar.p2;
                                    wlaVar.p2 = i17;
                                    cm.D3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = wlaVar.l2;
                                wlaVar.l2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                ug7Var2.h6();
                                yc2Var2.d0(ug7Var2, true);
                                wlaVar.o2.O(true);
                                wlaVar.W0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = wlaVar.m2;
                                wlaVar.m2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                m65 m65Var2 = m65Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = m65Var2.a();
                                        long e3 = m65Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (m65Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, yj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = m65Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = m65Var2.a();
                                        long e4 = m65Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (m65Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, yj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = m65Var2.g();
                                    }
                                }
                                ug7Var2.h6();
                                yc2Var2.d0(ug7Var2, true);
                                wlaVar.o2.O(true);
                                wlaVar.W0(true);
                            }
                        }
                    }
                });
                this.n1.setTitle(E0());
            }
            if (starGift.limited) {
                i4 = 0;
                frameLayout.setVisibility(i4);
                linearLayout2.addView(frameLayout, zdf.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
                this.j2 = null;
                TextView textView4 = new TextView(context);
                textView4.setTextSize(1, 13.0f);
                textView4.setGravity(19);
                textView4.setTypeface(cm.o());
                int i122 = j6c.A6;
                m7c.X(textView4, i122, this.K0);
                if (starGift != null) {
                }
                TextView l2 = wz8.l(frameLayout, textView4, zdf.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l2.setTextSize(1, 13.0f);
                l2.setGravity(21);
                l2.setTypeface(cm.o());
                m7c.X(l2, i122, this.K0);
                if (starGift != null) {
                }
                frameLayout.addView(l2, zdf.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View tlaVar2 = new tla(context, starGift, i10);
                int M32 = cm.M(6.0f);
                int i132 = j6c.xi;
                Drawable Y22 = j6c.Y(M32, j6c.u0(i132, this.K0));
                i7c M42 = m7c.M(i132);
                f6c f6cVar32 = this.K0;
                tlaVar2.setBackground(Y22);
                m7c.j(tlaVar2, Y22, M42, null, f6cVar32);
                frameLayout.addView(tlaVar2, zdf.e(-1, -1, v18.D1));
                ula ulaVar2 = new ula(context, i10);
                ulaVar2.setWillNotDraw(false);
                frameLayout.addView(ulaVar2, zdf.e(-1, -1, v18.D1));
                TextView textView22 = new TextView(context);
                textView22.setTextSize(1, 13.0f);
                textView22.setGravity(19);
                textView22.setTypeface(cm.o());
                textView22.setTextColor(-1);
                if (starGift != null) {
                }
                ulaVar2.addView(textView22, zdf.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 13.0f);
                textView32.setGravity(21);
                textView32.setTypeface(cm.o());
                textView32.setTextColor(-1);
                if (starGift != null) {
                }
                ulaVar2.addView(textView32, zdf.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                f71 f71Var2 = new f71(this.K0, context, true);
                this.i2 = f71Var2;
                f71Var2.f();
                W0(false);
                linearLayout2.addView(f71Var2, zdf.t(-1, 48, v18.D1, 10, 10, 10, 10));
                f71Var2.setOnClickListener(new q00(this, j, context, runnable, starGift, (byte) 3));
                zs zsVar2 = this.l1;
                this.I1 = true;
                zsVar2.j1(true);
                this.o2.O(false);
                this.l1.g1(this.o2.H.size(), cm.M(200.0f));
                bn9 bn9Var2 = this.m1;
                int i142 = this.v0;
                bn9Var2.setPadding(i142, 0, i142, cm.M(68 + ((starGift == null && starGift.limited && this.j2 == null) ? 40 : 0)));
                this.m1.i(new vla(this));
                this.m1.setOnItemClickListener(new pm9() { // from class: ola
                    @Override // pm9
                    public final void d(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        wla wlaVar = wla.this;
                        TL_stars.StarGift starGift3 = wlaVar.W1;
                        boolean z7 = wlaVar.R1;
                        yc2 yc2Var2 = wlaVar.e2;
                        TLRPC.MessageAction messageAction = wlaVar.f2;
                        ug7 ug7Var2 = wlaVar.g2;
                        ksc kscVar = wlaVar.o2;
                        if (!wlaVar.I1) {
                            i15--;
                        }
                        zqc G = kscVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !wlaVar.k2;
                                wlaVar.k2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                ug7Var2.h6();
                                yc2Var2.d0(ug7Var2, true);
                                wlaVar.o2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -wlaVar.p2;
                                    wlaVar.p2 = i17;
                                    cm.D3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = wlaVar.l2;
                                wlaVar.l2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                ug7Var2.h6();
                                yc2Var2.d0(ug7Var2, true);
                                wlaVar.o2.O(true);
                                wlaVar.W0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = wlaVar.m2;
                                wlaVar.m2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                m65 m65Var2 = m65Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = m65Var2.a();
                                        long e3 = m65Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (m65Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, yj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = m65Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = m65Var2.a();
                                        long e4 = m65Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (m65Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, yj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = m65Var2.g();
                                    }
                                }
                                ug7Var2.h6();
                                yc2Var2.d0(ug7Var2, true);
                                wlaVar.o2.O(true);
                                wlaVar.W0(true);
                            }
                        }
                    }
                });
                this.n1.setTitle(E0());
            }
        }
        i4 = 8;
        frameLayout.setVisibility(i4);
        linearLayout2.addView(frameLayout, zdf.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
        this.j2 = null;
        TextView textView42 = new TextView(context);
        textView42.setTextSize(1, 13.0f);
        textView42.setGravity(19);
        textView42.setTypeface(cm.o());
        int i1222 = j6c.A6;
        m7c.X(textView42, i1222, this.K0);
        if (starGift != null) {
        }
        TextView l22 = wz8.l(frameLayout, textView42, zdf.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l22.setTextSize(1, 13.0f);
        l22.setGravity(21);
        l22.setTypeface(cm.o());
        m7c.X(l22, i1222, this.K0);
        if (starGift != null) {
        }
        frameLayout.addView(l22, zdf.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View tlaVar22 = new tla(context, starGift, i10);
        int M322 = cm.M(6.0f);
        int i1322 = j6c.xi;
        Drawable Y222 = j6c.Y(M322, j6c.u0(i1322, this.K0));
        i7c M422 = m7c.M(i1322);
        f6c f6cVar322 = this.K0;
        tlaVar22.setBackground(Y222);
        m7c.j(tlaVar22, Y222, M422, null, f6cVar322);
        frameLayout.addView(tlaVar22, zdf.e(-1, -1, v18.D1));
        ula ulaVar22 = new ula(context, i10);
        ulaVar22.setWillNotDraw(false);
        frameLayout.addView(ulaVar22, zdf.e(-1, -1, v18.D1));
        TextView textView222 = new TextView(context);
        textView222.setTextSize(1, 13.0f);
        textView222.setGravity(19);
        textView222.setTypeface(cm.o());
        textView222.setTextColor(-1);
        if (starGift != null) {
        }
        ulaVar22.addView(textView222, zdf.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView322 = new TextView(context);
        textView322.setTextSize(1, 13.0f);
        textView322.setGravity(21);
        textView322.setTypeface(cm.o());
        textView322.setTextColor(-1);
        if (starGift != null) {
        }
        ulaVar22.addView(textView322, zdf.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        f71 f71Var22 = new f71(this.K0, context, true);
        this.i2 = f71Var22;
        f71Var22.f();
        W0(false);
        linearLayout2.addView(f71Var22, zdf.t(-1, 48, v18.D1, 10, 10, 10, 10));
        f71Var22.setOnClickListener(new q00(this, j, context, runnable, starGift, (byte) 3));
        zs zsVar22 = this.l1;
        this.I1 = true;
        zsVar22.j1(true);
        this.o2.O(false);
        this.l1.g1(this.o2.H.size(), cm.M(200.0f));
        bn9 bn9Var22 = this.m1;
        int i1422 = this.v0;
        bn9Var22.setPadding(i1422, 0, i1422, cm.M(68 + ((starGift == null && starGift.limited && this.j2 == null) ? 40 : 0)));
        this.m1.i(new vla(this));
        this.m1.setOnItemClickListener(new pm9() { // from class: ola
            @Override // pm9
            public final void d(int i15, View view2) {
                TL_stars.StarGift starGift2;
                wla wlaVar = wla.this;
                TL_stars.StarGift starGift3 = wlaVar.W1;
                boolean z7 = wlaVar.R1;
                yc2 yc2Var2 = wlaVar.e2;
                TLRPC.MessageAction messageAction = wlaVar.f2;
                ug7 ug7Var2 = wlaVar.g2;
                ksc kscVar = wlaVar.o2;
                if (!wlaVar.I1) {
                    i15--;
                }
                zqc G = kscVar.G(i15);
                if (G != null) {
                    int i16 = G.d;
                    if (i16 == 1) {
                        boolean z8 = !wlaVar.k2;
                        wlaVar.k2 = z8;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                        }
                        ug7Var2.h6();
                        yc2Var2.d0(ug7Var2, true);
                        wlaVar.o2.O(true);
                        return;
                    }
                    if (i16 == 2) {
                        if (z || z2) {
                            int i17 = -wlaVar.p2;
                            wlaVar.p2 = i17;
                            cm.D3(i17, view2, null);
                            return;
                        }
                        boolean z9 = wlaVar.l2;
                        wlaVar.l2 = !z9;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                            tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                            tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                            tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                        }
                        ug7Var2.h6();
                        yc2Var2.d0(ug7Var2, true);
                        wlaVar.o2.O(true);
                        wlaVar.W0(true);
                        return;
                    }
                    if (i16 == 3) {
                        boolean z10 = wlaVar.m2;
                        wlaVar.m2 = !z10;
                        boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                        m65 m65Var2 = m65Var;
                        if (z11) {
                            TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                            if (z10) {
                                tL_messageActionGiftPremium3.currency = m65Var2.a();
                                long e3 = m65Var2.e();
                                tL_messageActionGiftPremium3.amount = e3;
                                if (m65Var2.h != null) {
                                    tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, yj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                }
                            } else {
                                tL_messageActionGiftPremium3.currency = "XTR";
                                tL_messageActionGiftPremium3.amount = m65Var2.g();
                            }
                        } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                            if (z10) {
                                tL_messageActionGiftCode2.currency = m65Var2.a();
                                long e4 = m65Var2.e();
                                tL_messageActionGiftCode2.amount = e4;
                                if (m65Var2.h != null) {
                                    tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, yj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                }
                            } else {
                                tL_messageActionGiftCode2.currency = "XTR";
                                tL_messageActionGiftCode2.amount = m65Var2.g();
                            }
                        }
                        ug7Var2.h6();
                        yc2Var2.d0(ug7Var2, true);
                        wlaVar.o2.O(true);
                        wlaVar.W0(true);
                    }
                }
            }
        });
        this.n1.setTitle(E0());
    }

    @Override // k01
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(this.m1, getContext(), this.S1, 0, true, new lla(this, (byte) 0), this.K0);
        this.o2 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override // k01
    public final CharSequence E0() {
        return on6.M0(this.R1 ? 2131749851 : 2131749857, null);
    }

    public final TLRPC.TL_textWithEntities T0() {
        if (ep7.s1(this.S1).M1(this.T1) > 0) {
            return null;
        }
        TLRPC.MessageAction messageAction = this.f2;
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

    public d51 U0() {
        e S = LaunchActivity.S();
        if (S == null) {
            return null;
        }
        return d51.b0(S);
    }

    public final void V0(boolean z) {
        int i = this.S1;
        ep7 s1 = ep7.s1(i);
        long j = this.T1;
        TLRPC.UserFull Y1 = s1.Y1(j);
        TLObject b2 = ep7.s1(i).b2(j);
        int i2 = 0;
        if (Y1 != null && (b2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) b2;
            user.premium = true;
            ep7.s1(i).j4(user, true, false);
            v18.f(i).k(v18.G0, Long.valueOf(user.id), Y1);
        }
        e eVar = this.q1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).N().getFragmentStack());
            aw5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            zw1 zw1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof zw1) {
                    zw1Var = (zw1) eVar2;
                    if (zw1Var.a() != j) {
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
            if (zw1Var == null || zw1Var.a() != j) {
                ((ActionBarLayout) parentLayout).S(new zw1(ny6.i(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void W0(boolean z) {
        CharSequence charSequence;
        e45 e45Var = this.X1;
        int i = this.S1;
        f71 f71Var = this.i2;
        if (e45Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.X1.g(currentTime);
            e45 e45Var2 = this.X1;
            if (g) {
                int i2 = e45Var2.d.auction_start_date - currentTime;
                f71Var.i(on6.M0(2131750267, null), z, true);
                f71Var.g(on6.a0(null, null, 2131750262, on6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = e45Var2.f;
            if (tL_starGiftAuctionState == null) {
                f71Var.i(on6.M0(2131750272, null), z, true);
                f71Var.g(null, z);
                return;
            } else {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                f71Var.i(on6.M0(2131750272, null), z, true);
                f71Var.g(on6.a0(null, null, 2131750248, on6.c0(i3)), z);
                return;
            }
        }
        TL_stars.StarGift starGift = this.W1;
        mq2[] mq2VarArr = this.q2;
        if (starGift != null) {
            long j = afb.v(i, false).m().amount;
            long j2 = starGift.stars + (this.l2 ? starGift.upgrade_stars : 0L) + (TextUtils.isEmpty(this.n2.getText()) ? 0L : this.d2);
            f71Var.i(fhb.h1(false, on6.H(',', this.R1 ? "Gift2SendSelf" : "Gift2Send", (int) j2), mq2VarArr), z, true);
            if (!afb.v(i, false).e || j2 <= j) {
                f71Var.g(null, z);
                return;
            } else {
                f71Var.g(on6.H(',', "Gift2SendYourBalance", (int) j), z);
                return;
            }
        }
        m65 m65Var = this.Y1;
        if (m65Var != null) {
            if (this.m2) {
                f71Var.i(fhb.c1(on6.a0(null, null, 2131749907, on6.E(m65Var.g(), ',')), 1.0f, mq2VarArr), z, true);
                mq2VarArr[0].K = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                f71Var.i(new SpannableStringBuilder(on6.a0(null, null, 2131749908, m65Var.c())), z, true);
            }
            f71Var.g(charSequence, z);
        }
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.B3) {
            W0(true);
            ksc kscVar = this.o2;
            if (kscVar == null || this.Y1 == null) {
                return;
            }
            kscVar.O(true);
        }
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        rla rlaVar = this.n2;
        int emojiPadding = rlaVar.b.getEmojiPadding();
        zy3 zy3Var = rlaVar.b;
        if (emojiPadding > 0) {
            zy3Var.m(true);
            return;
        }
        if (zy3Var.w) {
            zy3Var.l();
            return;
        }
        zy3Var.u();
        if (this.X1 != null) {
            i45.c(this.S1).n(this.X1.b, this);
        }
        this.r2 = true;
        super.dismiss();
    }

    @Override // jz0
    public final void h0() {
        this.m1.e0();
    }

    @Override // jz0
    public final void k0() {
        try {
            super.k0();
            LinearLayout linearLayout = this.h2;
            if (linearLayout != null) {
                int u0 = j6c.u0(j6c.b5, this.K0);
                Drawable background = linearLayout.getBackground();
                if ((background instanceof InsetDrawable) && (((InsetDrawable) background).getDrawable() instanceof ColorDrawable)) {
                    ColorDrawable colorDrawable = (ColorDrawable) ((InsetDrawable) background).getDrawable();
                    if (colorDrawable.getColor() != u0) {
                        colorDrawable.setColor(u0);
                        linearLayout.invalidate();
                    }
                } else {
                    ColorDrawable colorDrawable2 = new ColorDrawable(u0);
                    int i = this.v0;
                    linearLayout.setBackground(new InsetDrawable((Drawable) colorDrawable2, i, 0, i, 0));
                }
            }
            y95 y95Var = this.s2;
            if (y95Var != null) {
                y95Var.a(j6c.u0(j6c.b5, this.K0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(this.S1).b(this, v18.B3);
    }

    @Override // jz0, android.app.Dialog
    public final void onBackPressed() {
        rla rlaVar = this.n2;
        int emojiPadding = rlaVar.b.getEmojiPadding();
        zy3 zy3Var = rlaVar.b;
        if (emojiPadding > 0) {
            zy3Var.m(true);
        } else if (zy3Var.w) {
            zy3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.S1).n(this, v18.B3);
    }

    @Override // h45
    public final void q(e45 e45Var) {
        this.X1 = e45Var;
    }

    @Override // jz0, android.app.Dialog
    public final void show() {
        rla rlaVar = this.n2;
        if (rlaVar != null) {
            rlaVar.b.v();
        }
        super.show();
    }
}
