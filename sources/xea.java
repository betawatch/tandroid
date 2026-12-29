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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class xea extends d01 implements ax7, g15 {
    public final boolean R1;
    public final int S1;
    public final long T1;
    public final boolean U1;
    public final boolean V1;
    public final TL_stars.StarGift W1;
    public d15 X1;
    public final p35 Y1;
    public final String Z1;
    public final Runnable a2;
    public final rea b2;
    public final LinearLayout c2;
    public final long d2;
    public final pb2 e2;
    public final aec f2;
    public final dc7 g2;
    public final LinearLayout h2;
    public final w61 i2;
    public final FrameLayout j2;
    public boolean k2;
    public boolean l2;
    public boolean m2;
    public final sea n2;
    public f8f o2;
    public int p2;
    public final to2[] q2;
    public boolean r2;
    public final a75 s2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x05d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xea(Context context, int i, final TL_stars.StarGift starGift, final p35 p35Var, long j, Runnable runnable, final boolean z, final boolean z2) {
        super(context, null, true, false, 2, null);
        float f;
        long j2;
        Integer num;
        Integer num2;
        int u0;
        int i2;
        boolean z3;
        int i3;
        ffc ffcVar;
        int i4;
        this.l2 = false;
        this.m2 = false;
        this.p2 = -2;
        this.q2 = new to2[1];
        this.r2 = false;
        boolean z4 = j == t9f.h(i).e();
        this.R1 = z4;
        this.O0 = (byte) 4;
        D();
        this.B1 = nm.M(4.0f);
        this.C1 = nm.M(-10.0f);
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
            this.X1 = h15.c(i).l(starGift.id, this);
        }
        this.Y1 = p35Var;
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
            this.Z1 = faf.l(mk7.w1(i).b2(Long.valueOf(j)));
        } else {
            j2 = 0;
            bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
            this.Z1 = O0 == null ? "" : O0.title;
        }
        pb2 pb2Var = new pb2(this.K0, context, false);
        this.e2 = pb2Var;
        pb2Var.setDelegate(new qea());
        rea reaVar = new rea(this, context);
        this.b2 = reaVar;
        Drawable d = tw8.d(null, i, j, yle.I.o());
        reaVar.O(d);
        a75 a75Var = new a75();
        if (d instanceof ColorDrawable) {
            num = Integer.valueOf(((ColorDrawable) d).getColor());
        } else {
            if (d instanceof bp7) {
                bp7 bp7Var = (bp7) d;
                if (bp7Var.s < 0) {
                    num = -16777216;
                } else {
                    int[] iArr = bp7Var.a;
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
            u0 = yle.u0(yle.b5, this.K0);
        }
        a75Var.a(u0);
        this.s2 = num2 == null ? a75Var : null;
        in0 in0Var = new in0(a75Var, a75Var, a75Var);
        ule uleVar = this.K0;
        int i5 = yle.b5;
        in0Var.q(new bn0(i5, uleVar));
        in0Var.s(nm.M(20.0f));
        in0Var.r(nm.M(f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c2 = linearLayout;
        linearLayout.setOrientation(1);
        if (starGift == null) {
            boolean z5 = z4;
            i2 = 6;
            if (p35Var != null) {
                if (p35Var.b != null) {
                    efc efcVar = new efc();
                    efcVar.unclaimed = true;
                    efcVar.via_giveaway = false;
                    efcVar.days = p35Var.d() * 30;
                    efcVar.flags |= 4;
                    efcVar.currency = p35Var.a();
                    long e = p35Var.e();
                    efcVar.amount = e;
                    z3 = z5;
                    if (p35Var.g != null) {
                        i3 = i5;
                        efcVar.amount = (long) (Math.pow(10.0d, ck0.h().g(efcVar.currency) - 6) * e);
                    } else {
                        i3 = i5;
                    }
                    efcVar.flags |= 16;
                    efcVar.message = new TLRPC.TL_textWithEntities();
                    this.f2 = efcVar;
                    ffcVar = efcVar;
                } else {
                    z3 = z5;
                    i3 = i5;
                    if (p35Var.a != null) {
                        ffc ffcVar2 = new ffc();
                        ffcVar2.days = p35Var.d() * 30;
                        ffcVar2.currency = p35Var.a();
                        long e2 = p35Var.e();
                        ffcVar2.amount = e2;
                        if (p35Var.g != null) {
                            ffcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(ffcVar2.currency) - 6) * e2);
                        }
                        ffcVar2.flags |= 2;
                        ffcVar2.message = new TLRPC.TL_textWithEntities();
                        this.f2 = ffcVar2;
                        ffcVar = ffcVar2;
                    }
                }
            }
            gn4.h("SendGiftSheet with no star gift and no premium tier");
            throw null;
        }
        i2 = 6;
        ugc ugcVar = new ugc();
        ugcVar.gift = starGift;
        ugcVar.flags |= 2;
        ugcVar.message = new TLRPC.TL_textWithEntities();
        ugcVar.convert_stars = starGift.convert_stars;
        ugcVar.forceIn = true;
        this.f2 = ugcVar;
        z3 = z4;
        i3 = i5;
        ffcVar = ugcVar;
        if (ffcVar instanceof ugc) {
            ugc ugcVar2 = (ugc) ffcVar;
            boolean z6 = this.l2;
            ugcVar2.can_upgrade = z6 || (z3 && starGift != null && starGift.can_upgrade);
            ugcVar2.upgrade_stars = (z3 || !z6) ? j2 : starGift.upgrade_stars;
            ugcVar2.convert_stars = z6 ? j2 : starGift.convert_stars;
        }
        TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
        tL_messageService.id = 1;
        tL_messageService.dialog_id = j;
        tL_messageService.from_id = mk7.w1(i).C1(t9f.h(i).e());
        tL_messageService.peer_id = mk7.w1(i).C1(j);
        tL_messageService.action = ffcVar;
        long Q1 = starGift != null ? mk7.w1(i).Q1(j) : j2;
        this.d2 = Q1;
        dc7 dc7Var = new dc7(i, tL_messageService, false, false);
        this.g2 = dc7Var;
        byte b = 1;
        pb2Var.e0(dc7Var, true);
        linearLayout.addView(pb2Var, euh.t(-1, -1, ex7.D1, 0, Q1 > j2 ? 0 : 8, 0, 8));
        reaVar.addView(linearLayout, euh.e(-1, -1, ex7.D1));
        sea seaVar = new sea(this, context, (uwa) this.b, fj6.M0(starGift != null ? 2131749998 : 2131749997, null), mk7.w1(i).r4.W1.f(), this.K0, in0Var, i);
        this.n2 = seaVar;
        bx3 bx3Var = seaVar.b;
        bx3Var.getEditText().addTextChangedListener(new rj());
        bx3Var.a0 = true;
        seaVar.setShowLimitWhenNear(50);
        this.J1 = bx3Var;
        seaVar.setShowLimitOnFocus(true);
        seaVar.setDivider(false);
        fd3 fd3Var = new fd3(seaVar, (byte) 24);
        bx3Var.getEditText().setImeOptions(i2);
        bx3Var.getEditText().setOnEditorActionListener(new xy1(fd3Var, b));
        int i6 = this.v0;
        seaVar.setPadding(i6, 0, i6, 0);
        tea teaVar = new tea();
        teaVar.C = false;
        teaVar.m = false;
        teaVar.n(350L);
        teaVar.o(i63.h);
        teaVar.D = (byte) 40;
        this.m1.setItemAnimator(teaVar);
        this.o2.O(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.h2 = linearLayout2;
        linearLayout2.setOrientation(1);
        int i7 = i3;
        ColorDrawable colorDrawable = new ColorDrawable(yle.u0(i7, this.K0));
        int i8 = this.v0;
        linearLayout2.setBackground(new InsetDrawable((Drawable) colorDrawable, i8, 0, i8, 0));
        int i9 = this.v0;
        linearLayout2.setPadding(i9, 0, i9, 0);
        this.b.addView(linearLayout2, euh.e(-1, -2, 87));
        View view = new View(context);
        ane.h(yle.E5, this.K0, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(euh.z(-1.0f), euh.z(1.0f / nm.p));
        layoutParams.gravity = 55;
        linearLayout2.addView(view, layoutParams);
        float i10 = Utilities.i(starGift == null ? 0.0f : starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = nm.M(6.0f);
        int i11 = yle.U6;
        Drawable Z = yle.Z(M, yle.u0(i11, this.K0));
        wme M2 = ane.M(i11);
        ule uleVar2 = this.K0;
        frameLayout.setBackground(Z);
        ane.j(frameLayout, Z, M2, null, uleVar2);
        if (starGift != null) {
            if (starGift.auction) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.j2 = frameLayout2;
                frameLayout2.addView(frameLayout, euh.k(10.0f, 14.0f, 10.0f, 14.0f, -1, 30));
                ane.h(i7, this.K0, frameLayout2);
                TextView textView = new TextView(context);
                textView.setTextSize(1, 13.0f);
                textView.setGravity(19);
                textView.setTypeface(nm.o());
                int i12 = yle.A6;
                ane.X(textView, i12, this.K0);
                if (starGift != null) {
                    textView.setText(fj6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                TextView m = nu8.m(frameLayout, textView, euh.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                m.setTextSize(1, 13.0f);
                m.setGravity(21);
                m.setTypeface(nm.o());
                ane.X(m, i12, this.K0);
                if (starGift != null) {
                    m.setText(fj6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                frameLayout.addView(m, euh.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View ueaVar = new uea(context, starGift, i10);
                int M3 = nm.M(6.0f);
                int i13 = yle.xi;
                Drawable Z2 = yle.Z(M3, yle.u0(i13, this.K0));
                wme M4 = ane.M(i13);
                ule uleVar3 = this.K0;
                ueaVar.setBackground(Z2);
                ane.j(ueaVar, Z2, M4, null, uleVar3);
                frameLayout.addView(ueaVar, euh.e(-1, -1, ex7.D1));
                vea veaVar = new vea(context, i10);
                veaVar.setWillNotDraw(false);
                frameLayout.addView(veaVar, euh.e(-1, -1, ex7.D1));
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 13.0f);
                textView2.setGravity(19);
                textView2.setTypeface(nm.o());
                textView2.setTextColor(-1);
                if (starGift != null) {
                    textView2.setText(fj6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                veaVar.addView(textView2, euh.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 13.0f);
                textView3.setGravity(21);
                textView3.setTypeface(nm.o());
                textView3.setTextColor(-1);
                if (starGift != null) {
                    textView3.setText(fj6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                veaVar.addView(textView3, euh.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                w61 w61Var = new w61(this.K0, context, true);
                this.i2 = w61Var;
                w61Var.f();
                X0(false);
                linearLayout2.addView(w61Var, euh.t(-1, 48, ex7.D1, 10, 10, 10, 10));
                w61Var.setOnClickListener(new z00(this, j, context, runnable, starGift, (byte) 3));
                lt ltVar = this.l1;
                this.I1 = true;
                ltVar.j1(true);
                this.o2.O(false);
                this.l1.g1(this.o2.H.size(), nm.M(200.0f));
                ch9 ch9Var = this.m1;
                int i14 = this.v0;
                ch9Var.setPadding(i14, 0, i14, nm.M(68 + ((starGift == null && starGift.limited && this.j2 == null) ? 40 : 0)));
                this.m1.i(new wea(this));
                this.m1.setOnItemClickListener(new qg9() { // from class: pea
                    @Override // qg9
                    public final void f(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        xea xeaVar = xea.this;
                        TL_stars.StarGift starGift3 = xeaVar.W1;
                        boolean z7 = xeaVar.R1;
                        pb2 pb2Var2 = xeaVar.e2;
                        aec aecVar = xeaVar.f2;
                        dc7 dc7Var2 = xeaVar.g2;
                        f8f f8fVar = xeaVar.o2;
                        if (!xeaVar.I1) {
                            i15--;
                        }
                        v6f G = f8fVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !xeaVar.k2;
                                xeaVar.k2 = z8;
                                if (aecVar instanceof ugc) {
                                    ((ugc) aecVar).name_hidden = z8;
                                }
                                dc7Var2.q6();
                                pb2Var2.e0(dc7Var2, true);
                                xeaVar.o2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -xeaVar.p2;
                                    xeaVar.p2 = i17;
                                    nm.F3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = xeaVar.l2;
                                xeaVar.l2 = !z9;
                                if (aecVar instanceof ugc) {
                                    ugc ugcVar3 = (ugc) aecVar;
                                    ugcVar3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    ugcVar3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    ugcVar3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                dc7Var2.q6();
                                pb2Var2.e0(dc7Var2, true);
                                xeaVar.o2.O(true);
                                xeaVar.X0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = xeaVar.m2;
                                xeaVar.m2 = !z10;
                                boolean z11 = aecVar instanceof ffc;
                                p35 p35Var2 = p35Var;
                                if (z11) {
                                    ffc ffcVar3 = (ffc) aecVar;
                                    if (z10) {
                                        ffcVar3.currency = p35Var2.a();
                                        long e3 = p35Var2.e();
                                        ffcVar3.amount = e3;
                                        if (p35Var2.g != null) {
                                            ffcVar3.amount = (long) (Math.pow(10.0d, ck0.h().g(ffcVar3.currency) - 6) * e3);
                                        }
                                    } else {
                                        ffcVar3.currency = "XTR";
                                        ffcVar3.amount = p35Var2.g();
                                    }
                                } else if (aecVar instanceof efc) {
                                    efc efcVar2 = (efc) aecVar;
                                    if (z10) {
                                        efcVar2.currency = p35Var2.a();
                                        long e4 = p35Var2.e();
                                        efcVar2.amount = e4;
                                        if (p35Var2.g != null) {
                                            efcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(efcVar2.currency) - 6) * e4);
                                        }
                                    } else {
                                        efcVar2.currency = "XTR";
                                        efcVar2.amount = p35Var2.g();
                                    }
                                }
                                dc7Var2.q6();
                                pb2Var2.e0(dc7Var2, true);
                                xeaVar.o2.O(true);
                                xeaVar.X0(true);
                            }
                        }
                    }
                });
                this.n1.setTitle(F0());
            }
            if (starGift.limited) {
                i4 = 0;
                frameLayout.setVisibility(i4);
                linearLayout2.addView(frameLayout, euh.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
                this.j2 = null;
                TextView textView4 = new TextView(context);
                textView4.setTextSize(1, 13.0f);
                textView4.setGravity(19);
                textView4.setTypeface(nm.o());
                int i122 = yle.A6;
                ane.X(textView4, i122, this.K0);
                if (starGift != null) {
                }
                TextView m2 = nu8.m(frameLayout, textView4, euh.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                m2.setTextSize(1, 13.0f);
                m2.setGravity(21);
                m2.setTypeface(nm.o());
                ane.X(m2, i122, this.K0);
                if (starGift != null) {
                }
                frameLayout.addView(m2, euh.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View ueaVar2 = new uea(context, starGift, i10);
                int M32 = nm.M(6.0f);
                int i132 = yle.xi;
                Drawable Z22 = yle.Z(M32, yle.u0(i132, this.K0));
                wme M42 = ane.M(i132);
                ule uleVar32 = this.K0;
                ueaVar2.setBackground(Z22);
                ane.j(ueaVar2, Z22, M42, null, uleVar32);
                frameLayout.addView(ueaVar2, euh.e(-1, -1, ex7.D1));
                vea veaVar2 = new vea(context, i10);
                veaVar2.setWillNotDraw(false);
                frameLayout.addView(veaVar2, euh.e(-1, -1, ex7.D1));
                TextView textView22 = new TextView(context);
                textView22.setTextSize(1, 13.0f);
                textView22.setGravity(19);
                textView22.setTypeface(nm.o());
                textView22.setTextColor(-1);
                if (starGift != null) {
                }
                veaVar2.addView(textView22, euh.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 13.0f);
                textView32.setGravity(21);
                textView32.setTypeface(nm.o());
                textView32.setTextColor(-1);
                if (starGift != null) {
                }
                veaVar2.addView(textView32, euh.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                w61 w61Var2 = new w61(this.K0, context, true);
                this.i2 = w61Var2;
                w61Var2.f();
                X0(false);
                linearLayout2.addView(w61Var2, euh.t(-1, 48, ex7.D1, 10, 10, 10, 10));
                w61Var2.setOnClickListener(new z00(this, j, context, runnable, starGift, (byte) 3));
                lt ltVar2 = this.l1;
                this.I1 = true;
                ltVar2.j1(true);
                this.o2.O(false);
                this.l1.g1(this.o2.H.size(), nm.M(200.0f));
                ch9 ch9Var2 = this.m1;
                int i142 = this.v0;
                ch9Var2.setPadding(i142, 0, i142, nm.M(68 + ((starGift == null && starGift.limited && this.j2 == null) ? 40 : 0)));
                this.m1.i(new wea(this));
                this.m1.setOnItemClickListener(new qg9() { // from class: pea
                    @Override // qg9
                    public final void f(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        xea xeaVar = xea.this;
                        TL_stars.StarGift starGift3 = xeaVar.W1;
                        boolean z7 = xeaVar.R1;
                        pb2 pb2Var2 = xeaVar.e2;
                        aec aecVar = xeaVar.f2;
                        dc7 dc7Var2 = xeaVar.g2;
                        f8f f8fVar = xeaVar.o2;
                        if (!xeaVar.I1) {
                            i15--;
                        }
                        v6f G = f8fVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !xeaVar.k2;
                                xeaVar.k2 = z8;
                                if (aecVar instanceof ugc) {
                                    ((ugc) aecVar).name_hidden = z8;
                                }
                                dc7Var2.q6();
                                pb2Var2.e0(dc7Var2, true);
                                xeaVar.o2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -xeaVar.p2;
                                    xeaVar.p2 = i17;
                                    nm.F3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = xeaVar.l2;
                                xeaVar.l2 = !z9;
                                if (aecVar instanceof ugc) {
                                    ugc ugcVar3 = (ugc) aecVar;
                                    ugcVar3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    ugcVar3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    ugcVar3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                dc7Var2.q6();
                                pb2Var2.e0(dc7Var2, true);
                                xeaVar.o2.O(true);
                                xeaVar.X0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = xeaVar.m2;
                                xeaVar.m2 = !z10;
                                boolean z11 = aecVar instanceof ffc;
                                p35 p35Var2 = p35Var;
                                if (z11) {
                                    ffc ffcVar3 = (ffc) aecVar;
                                    if (z10) {
                                        ffcVar3.currency = p35Var2.a();
                                        long e3 = p35Var2.e();
                                        ffcVar3.amount = e3;
                                        if (p35Var2.g != null) {
                                            ffcVar3.amount = (long) (Math.pow(10.0d, ck0.h().g(ffcVar3.currency) - 6) * e3);
                                        }
                                    } else {
                                        ffcVar3.currency = "XTR";
                                        ffcVar3.amount = p35Var2.g();
                                    }
                                } else if (aecVar instanceof efc) {
                                    efc efcVar2 = (efc) aecVar;
                                    if (z10) {
                                        efcVar2.currency = p35Var2.a();
                                        long e4 = p35Var2.e();
                                        efcVar2.amount = e4;
                                        if (p35Var2.g != null) {
                                            efcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(efcVar2.currency) - 6) * e4);
                                        }
                                    } else {
                                        efcVar2.currency = "XTR";
                                        efcVar2.amount = p35Var2.g();
                                    }
                                }
                                dc7Var2.q6();
                                pb2Var2.e0(dc7Var2, true);
                                xeaVar.o2.O(true);
                                xeaVar.X0(true);
                            }
                        }
                    }
                });
                this.n1.setTitle(F0());
            }
        }
        i4 = 8;
        frameLayout.setVisibility(i4);
        linearLayout2.addView(frameLayout, euh.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
        this.j2 = null;
        TextView textView42 = new TextView(context);
        textView42.setTextSize(1, 13.0f);
        textView42.setGravity(19);
        textView42.setTypeface(nm.o());
        int i1222 = yle.A6;
        ane.X(textView42, i1222, this.K0);
        if (starGift != null) {
        }
        TextView m22 = nu8.m(frameLayout, textView42, euh.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        m22.setTextSize(1, 13.0f);
        m22.setGravity(21);
        m22.setTypeface(nm.o());
        ane.X(m22, i1222, this.K0);
        if (starGift != null) {
        }
        frameLayout.addView(m22, euh.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View ueaVar22 = new uea(context, starGift, i10);
        int M322 = nm.M(6.0f);
        int i1322 = yle.xi;
        Drawable Z222 = yle.Z(M322, yle.u0(i1322, this.K0));
        wme M422 = ane.M(i1322);
        ule uleVar322 = this.K0;
        ueaVar22.setBackground(Z222);
        ane.j(ueaVar22, Z222, M422, null, uleVar322);
        frameLayout.addView(ueaVar22, euh.e(-1, -1, ex7.D1));
        vea veaVar22 = new vea(context, i10);
        veaVar22.setWillNotDraw(false);
        frameLayout.addView(veaVar22, euh.e(-1, -1, ex7.D1));
        TextView textView222 = new TextView(context);
        textView222.setTextSize(1, 13.0f);
        textView222.setGravity(19);
        textView222.setTypeface(nm.o());
        textView222.setTextColor(-1);
        if (starGift != null) {
        }
        veaVar22.addView(textView222, euh.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView322 = new TextView(context);
        textView322.setTextSize(1, 13.0f);
        textView322.setGravity(21);
        textView322.setTypeface(nm.o());
        textView322.setTextColor(-1);
        if (starGift != null) {
        }
        veaVar22.addView(textView322, euh.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        w61 w61Var22 = new w61(this.K0, context, true);
        this.i2 = w61Var22;
        w61Var22.f();
        X0(false);
        linearLayout2.addView(w61Var22, euh.t(-1, 48, ex7.D1, 10, 10, 10, 10));
        w61Var22.setOnClickListener(new z00(this, j, context, runnable, starGift, (byte) 3));
        lt ltVar22 = this.l1;
        this.I1 = true;
        ltVar22.j1(true);
        this.o2.O(false);
        this.l1.g1(this.o2.H.size(), nm.M(200.0f));
        ch9 ch9Var22 = this.m1;
        int i1422 = this.v0;
        ch9Var22.setPadding(i1422, 0, i1422, nm.M(68 + ((starGift == null && starGift.limited && this.j2 == null) ? 40 : 0)));
        this.m1.i(new wea(this));
        this.m1.setOnItemClickListener(new qg9() { // from class: pea
            @Override // qg9
            public final void f(int i15, View view2) {
                TL_stars.StarGift starGift2;
                xea xeaVar = xea.this;
                TL_stars.StarGift starGift3 = xeaVar.W1;
                boolean z7 = xeaVar.R1;
                pb2 pb2Var2 = xeaVar.e2;
                aec aecVar = xeaVar.f2;
                dc7 dc7Var2 = xeaVar.g2;
                f8f f8fVar = xeaVar.o2;
                if (!xeaVar.I1) {
                    i15--;
                }
                v6f G = f8fVar.G(i15);
                if (G != null) {
                    int i16 = G.d;
                    if (i16 == 1) {
                        boolean z8 = !xeaVar.k2;
                        xeaVar.k2 = z8;
                        if (aecVar instanceof ugc) {
                            ((ugc) aecVar).name_hidden = z8;
                        }
                        dc7Var2.q6();
                        pb2Var2.e0(dc7Var2, true);
                        xeaVar.o2.O(true);
                        return;
                    }
                    if (i16 == 2) {
                        if (z || z2) {
                            int i17 = -xeaVar.p2;
                            xeaVar.p2 = i17;
                            nm.F3(i17, view2, null);
                            return;
                        }
                        boolean z9 = xeaVar.l2;
                        xeaVar.l2 = !z9;
                        if (aecVar instanceof ugc) {
                            ugc ugcVar3 = (ugc) aecVar;
                            ugcVar3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                            ugcVar3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                            ugcVar3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                        }
                        dc7Var2.q6();
                        pb2Var2.e0(dc7Var2, true);
                        xeaVar.o2.O(true);
                        xeaVar.X0(true);
                        return;
                    }
                    if (i16 == 3) {
                        boolean z10 = xeaVar.m2;
                        xeaVar.m2 = !z10;
                        boolean z11 = aecVar instanceof ffc;
                        p35 p35Var2 = p35Var;
                        if (z11) {
                            ffc ffcVar3 = (ffc) aecVar;
                            if (z10) {
                                ffcVar3.currency = p35Var2.a();
                                long e3 = p35Var2.e();
                                ffcVar3.amount = e3;
                                if (p35Var2.g != null) {
                                    ffcVar3.amount = (long) (Math.pow(10.0d, ck0.h().g(ffcVar3.currency) - 6) * e3);
                                }
                            } else {
                                ffcVar3.currency = "XTR";
                                ffcVar3.amount = p35Var2.g();
                            }
                        } else if (aecVar instanceof efc) {
                            efc efcVar2 = (efc) aecVar;
                            if (z10) {
                                efcVar2.currency = p35Var2.a();
                                long e4 = p35Var2.e();
                                efcVar2.amount = e4;
                                if (p35Var2.g != null) {
                                    efcVar2.amount = (long) (Math.pow(10.0d, ck0.h().g(efcVar2.currency) - 6) * e4);
                                }
                            } else {
                                efcVar2.currency = "XTR";
                                efcVar2.amount = p35Var2.g();
                            }
                        }
                        dc7Var2.q6();
                        pb2Var2.e0(dc7Var2, true);
                        xeaVar.o2.O(true);
                        xeaVar.X0(true);
                    }
                }
            }
        });
        this.n1.setTitle(F0());
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(this.m1, getContext(), this.S1, 0, true, new mea(this, (byte) 0), this.K0);
        this.o2 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        return fj6.M0(this.R1 ? 2131749804 : 2131749810, null);
    }

    public final TLRPC.TL_textWithEntities U0() {
        if (mk7.w1(this.S1).Q1(this.T1) > 0) {
            return null;
        }
        aec aecVar = this.f2;
        if (aecVar instanceof ugc) {
            return ((ugc) aecVar).message;
        }
        if (aecVar instanceof efc) {
            return ((efc) aecVar).message;
        }
        if (aecVar instanceof ffc) {
            return ((ffc) aecVar).message;
        }
        return null;
    }

    public v41 V0() {
        e T = LaunchActivity.T();
        if (T == null) {
            return null;
        }
        return v41.b0(T);
    }

    public final void W0(boolean z) {
        int i = this.S1;
        mk7 w1 = mk7.w1(i);
        long j = this.T1;
        l2d c2 = w1.c2(j);
        TLObject f2 = mk7.w1(i).f2(j);
        int i2 = 0;
        if (c2 != null && (f2 instanceof k2d)) {
            k2d k2dVar = (k2d) f2;
            k2dVar.premium = true;
            mk7.w1(i).n4(k2dVar, true, false);
            ex7.f(i).k(ex7.G0, Long.valueOf(k2dVar.id), c2);
        }
        e eVar = this.q1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).O().getFragmentStack());
            lr5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            yv1 yv1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof yv1) {
                    yv1Var = (yv1) eVar2;
                    if (yv1Var.a() != j) {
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
            if (yv1Var == null || yv1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new yv1(zt6.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void X0(boolean z) {
        CharSequence charSequence;
        d15 d15Var = this.X1;
        int i = this.S1;
        w61 w61Var = this.i2;
        if (d15Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.X1.g(currentTime);
            d15 d15Var2 = this.X1;
            if (g) {
                int i2 = d15Var2.d.auction_start_date - currentTime;
                w61Var.i(fj6.M0(2131750220, null), z, true);
                w61Var.g(fj6.a0(null, null, 2131750215, fj6.c0(i2)), z);
                return;
            }
            vsc vscVar = d15Var2.f;
            if (vscVar == null) {
                w61Var.i(fj6.M0(2131750225, null), z, true);
                w61Var.g(null, z);
                return;
            } else {
                int i3 = vscVar.end_date - currentTime;
                w61Var.i(fj6.M0(2131750225, null), z, true);
                w61Var.g(fj6.a0(null, null, 2131750201, fj6.c0(i3)), z);
                return;
            }
        }
        TL_stars.StarGift starGift = this.W1;
        to2[] to2VarArr = this.q2;
        if (starGift != null) {
            long j = h7b.v(i, false).m().amount;
            long j2 = starGift.stars + (this.l2 ? starGift.upgrade_stars : 0L) + (TextUtils.isEmpty(this.n2.getText()) ? 0L : this.d2);
            w61Var.i(l9b.h1(false, fj6.H(',', this.R1 ? "Gift2SendSelf" : "Gift2Send", (int) j2), to2VarArr), z, true);
            if (!h7b.v(i, false).e || j2 <= j) {
                w61Var.g(null, z);
                return;
            } else {
                w61Var.g(fj6.H(',', "Gift2SendYourBalance", (int) j), z);
                return;
            }
        }
        p35 p35Var = this.Y1;
        if (p35Var != null) {
            if (this.m2) {
                w61Var.i(l9b.c1(fj6.a0(null, null, 2131749860, fj6.E(p35Var.g(), ',')), 1.0f, to2VarArr), z, true);
                to2VarArr[0].K = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                w61Var.i(new SpannableStringBuilder(fj6.a0(null, null, 2131749861, p35Var.c())), z, true);
            }
            w61Var.g(charSequence, z);
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.E3) {
            X0(true);
            f8f f8fVar = this.o2;
            if (f8fVar == null || this.Y1 == null) {
                return;
            }
            f8fVar.O(true);
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        sea seaVar = this.n2;
        int emojiPadding = seaVar.b.getEmojiPadding();
        bx3 bx3Var = seaVar.b;
        if (emojiPadding > 0) {
            bx3Var.m(true);
            return;
        }
        if (bx3Var.w) {
            bx3Var.l();
            return;
        }
        bx3Var.u();
        if (this.X1 != null) {
            h15.c(this.S1).n(this.X1.b, this);
        }
        this.r2 = true;
        super.dismiss();
    }

    @Override // dz0
    public final void j0() {
        this.m1.e0();
    }

    @Override // dz0
    public final void m0() {
        try {
            super.m0();
            LinearLayout linearLayout = this.h2;
            if (linearLayout != null) {
                int u0 = yle.u0(yle.b5, this.K0);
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
            a75 a75Var = this.s2;
            if (a75Var != null) {
                a75Var.a(yle.u0(yle.b5, this.K0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(this.S1).b(this, ex7.E3);
    }

    @Override // dz0, android.app.Dialog
    public final void onBackPressed() {
        sea seaVar = this.n2;
        int emojiPadding = seaVar.b.getEmojiPadding();
        bx3 bx3Var = seaVar.b;
        if (emojiPadding > 0) {
            bx3Var.m(true);
        } else if (bx3Var.w) {
            bx3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.S1).n(this, ex7.E3);
    }

    @Override // g15
    public final void q(d15 d15Var) {
        this.X1 = d15Var;
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        sea seaVar = this.n2;
        if (seaVar != null) {
            seaVar.b.v();
        }
        super.show();
    }
}
