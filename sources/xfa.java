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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class xfa extends sz0 implements tw7, k05 {
    public final boolean O1;
    public final int P1;
    public final long Q1;
    public final boolean R1;
    public final boolean S1;
    public final TL_stars.StarGift T1;
    public h05 U1;
    public final t25 V1;
    public final String W1;
    public final Runnable X1;
    public final rfa Y1;
    public final LinearLayout Z1;
    public final long a2;
    public final ub2 b2;
    public final TLRPC.MessageAction c2;
    public final fc7 d2;
    public final LinearLayout e2;
    public final l61 f2;
    public final FrameLayout g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final sfa k2;
    public jmc l2;
    public int m2;
    public final gp2[] n2;
    public boolean o2;
    public final u55 p2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x05cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xfa(Context context, int i, final TL_stars.StarGift starGift, final t25 t25Var, long j, Runnable runnable, final boolean z, final boolean z2) {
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
        this.n2 = new gp2[1];
        this.o2 = false;
        boolean z4 = j == znc.h(i).e();
        this.O1 = z4;
        this.L0 = (byte) 4;
        F();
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
            this.U1 = l05.c(i).l(starGift.id, this);
        }
        this.V1 = t25Var;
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
            this.W1 = moc.l(pk7.u1(i).Z1(Long.valueOf(j)));
        } else {
            j2 = 0;
            TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-j));
            this.W1 = M0 == null ? "" : M0.title;
        }
        ub2 ub2Var = new ub2(this.H0, context, false);
        this.b2 = ub2Var;
        ub2Var.setDelegate(new qfa());
        rfa rfaVar = new rfa(this, context);
        this.Y1 = rfaVar;
        Drawable d = cx8.d(null, i, j, p0c.I.o());
        rfaVar.P(d);
        u55 u55Var = new u55();
        if (d instanceof ColorDrawable) {
            num = Integer.valueOf(((ColorDrawable) d).getColor());
        } else {
            if (d instanceof cp7) {
                cp7 cp7Var = (cp7) d;
                if (cp7Var.s < 0) {
                    num = -16777216;
                } else {
                    int[] iArr = cp7Var.a;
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
            u0 = p0c.u0(p0c.b5, this.H0);
        }
        u55Var.a(u0);
        this.p2 = num2 == null ? u55Var : null;
        qm0 qm0Var = new qm0(u55Var, u55Var, u55Var);
        k0c k0cVar = this.H0;
        int i5 = p0c.b5;
        qm0Var.q(new jm0(i5, k0cVar));
        qm0Var.s(bm.M(20.0f));
        qm0Var.r(bm.M(f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Z1 = linearLayout;
        linearLayout.setOrientation(1);
        if (starGift == null) {
            boolean z5 = z4;
            i2 = 6;
            if (t25Var != null) {
                if (t25Var.b != null) {
                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = new TLRPC.TL_messageActionGiftCode();
                    tL_messageActionGiftCode.unclaimed = true;
                    tL_messageActionGiftCode.via_giveaway = false;
                    tL_messageActionGiftCode.months = t25Var.d();
                    tL_messageActionGiftCode.flags |= 4;
                    tL_messageActionGiftCode.currency = t25Var.a();
                    long e = t25Var.e();
                    tL_messageActionGiftCode.amount = e;
                    z3 = z5;
                    if (t25Var.h != null) {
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
                    if (t25Var.a != null) {
                        TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium2 = new TLRPC.TL_messageActionGiftPremium();
                        tL_messageActionGiftPremium2.months = t25Var.d();
                        tL_messageActionGiftPremium2.currency = t25Var.a();
                        long e2 = t25Var.e();
                        tL_messageActionGiftPremium2.amount = e2;
                        if (t25Var.h != null) {
                            tL_messageActionGiftPremium2.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftPremium2.currency) - 6) * e2);
                        }
                        tL_messageActionGiftPremium2.flags |= 2;
                        tL_messageActionGiftPremium2.message = new TLRPC.TL_textWithEntities();
                        this.c2 = tL_messageActionGiftPremium2;
                        tL_messageActionGiftPremium = tL_messageActionGiftPremium2;
                    }
                }
            }
            nm4.j("SendGiftSheet with no star gift and no premium tier");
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
        tL_messageService.from_id = pk7.u1(i).A1(znc.h(i).e());
        tL_messageService.peer_id = pk7.u1(i).A1(j);
        tL_messageService.action = tL_messageActionGiftPremium;
        long O1 = starGift != null ? pk7.u1(i).O1(j) : j2;
        this.a2 = O1;
        fc7 fc7Var = new fc7(i, tL_messageService, false, false);
        this.d2 = fc7Var;
        byte b = 1;
        ub2Var.d0(fc7Var, true);
        linearLayout.addView(ub2Var, n6f.t(-1, -1, xw7.D1, 0, O1 > j2 ? 0 : 8, 0, 8));
        rfaVar.addView(linearLayout, n6f.e(-1, -1, xw7.D1));
        sfa sfaVar = new sfa(this, context, (oya) this.b, wi6.M0(starGift != null ? 2131750032 : 2131750031, null), pk7.u1(i).n4.T1.f(), this.H0, qm0Var, i);
        this.k2 = sfaVar;
        nw3 nw3Var = sfaVar.b;
        nw3Var.getEditText().addTextChangedListener(new aj());
        nw3Var.U = true;
        sfaVar.setShowLimitWhenNear(50);
        this.G1 = nw3Var;
        sfaVar.setShowLimitOnFocus(true);
        sfaVar.setDivider(false);
        uf3 uf3Var = new uf3(sfaVar, (byte) 18);
        nw3Var.getEditText().setImeOptions(i2);
        nw3Var.getEditText().setOnEditorActionListener(new vy1(uf3Var, b));
        int i6 = this.s0;
        sfaVar.setPadding(i6, 0, i6, 0);
        tfa tfaVar = new tfa();
        tfaVar.C = false;
        tfaVar.m = false;
        tfaVar.n(350L);
        tfaVar.o(a73.h);
        tfaVar.D = (byte) 40;
        this.j1.setItemAnimator(tfaVar);
        this.l2.O(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e2 = linearLayout2;
        linearLayout2.setOrientation(1);
        int i7 = i3;
        ColorDrawable colorDrawable = new ColorDrawable(p0c.u0(i7, this.H0));
        int i8 = this.s0;
        linearLayout2.setBackground(new InsetDrawable((Drawable) colorDrawable, i8, 0, i8, 0));
        int i9 = this.s0;
        linearLayout2.setPadding(i9, 0, i9, 0);
        this.b.addView(linearLayout2, n6f.e(-1, -2, 87));
        View view = new View(context);
        r1c.h(p0c.E5, this.H0, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(n6f.z(-1.0f), n6f.z(1.0f / bm.p));
        layoutParams.gravity = 55;
        linearLayout2.addView(view, layoutParams);
        float i10 = Utilities.i(starGift == null ? 0.0f : starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(6.0f);
        int i11 = p0c.U6;
        Drawable Z = p0c.Z(M, p0c.u0(i11, this.H0));
        n1c M2 = r1c.M(i11);
        k0c k0cVar2 = this.H0;
        frameLayout.setBackground(Z);
        r1c.j(frameLayout, Z, M2, null, k0cVar2);
        if (starGift != null) {
            if (starGift.auction) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.g2 = frameLayout2;
                frameLayout2.addView(frameLayout, n6f.k(10.0f, 14.0f, 10.0f, 14.0f, -1, 30));
                r1c.h(i7, this.H0, frameLayout2);
                TextView textView = new TextView(context);
                textView.setTextSize(1, 13.0f);
                textView.setGravity(19);
                textView.setTypeface(bm.o());
                int i12 = p0c.A6;
                r1c.X(textView, i12, this.H0);
                if (starGift != null) {
                    textView.setText(wi6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                TextView m = vu8.m(frameLayout, textView, n6f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                m.setTextSize(1, 13.0f);
                m.setGravity(21);
                m.setTypeface(bm.o());
                r1c.X(m, i12, this.H0);
                if (starGift != null) {
                    m.setText(wi6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                frameLayout.addView(m, n6f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View ufaVar = new ufa(context, starGift, i10);
                int M3 = bm.M(6.0f);
                int i13 = p0c.xi;
                Drawable Z2 = p0c.Z(M3, p0c.u0(i13, this.H0));
                n1c M4 = r1c.M(i13);
                k0c k0cVar3 = this.H0;
                ufaVar.setBackground(Z2);
                r1c.j(ufaVar, Z2, M4, null, k0cVar3);
                frameLayout.addView(ufaVar, n6f.e(-1, -1, xw7.D1));
                vfa vfaVar = new vfa(context, i10);
                vfaVar.setWillNotDraw(false);
                frameLayout.addView(vfaVar, n6f.e(-1, -1, xw7.D1));
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 13.0f);
                textView2.setGravity(19);
                textView2.setTypeface(bm.o());
                textView2.setTextColor(-1);
                if (starGift != null) {
                    textView2.setText(wi6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                vfaVar.addView(textView2, n6f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 13.0f);
                textView3.setGravity(21);
                textView3.setTypeface(bm.o());
                textView3.setTextColor(-1);
                if (starGift != null) {
                    textView3.setText(wi6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                vfaVar.addView(textView3, n6f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                l61 l61Var = new l61(this.H0, context, true);
                this.f2 = l61Var;
                l61Var.f();
                X0(false);
                linearLayout2.addView(l61Var, n6f.t(-1, 48, xw7.D1, 10, 10, 10, 10));
                l61Var.setOnClickListener(new l00(this, j, context, runnable, starGift, (byte) 3));
                ys ysVar = this.i1;
                this.F1 = true;
                ysVar.j1(true);
                this.l2.O(false);
                this.i1.g1(this.l2.E.size(), bm.M(200.0f));
                bi9 bi9Var = this.j1;
                int i14 = this.s0;
                bi9Var.setPadding(i14, 0, i14, bm.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
                this.j1.i(new wfa(this));
                this.j1.setOnItemClickListener(new ph9() { // from class: pfa
                    @Override // ph9
                    public final void e(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        xfa xfaVar = xfa.this;
                        TL_stars.StarGift starGift3 = xfaVar.T1;
                        boolean z7 = xfaVar.O1;
                        ub2 ub2Var2 = xfaVar.b2;
                        TLRPC.MessageAction messageAction = xfaVar.c2;
                        fc7 fc7Var2 = xfaVar.d2;
                        jmc jmcVar = xfaVar.l2;
                        if (!xfaVar.F1) {
                            i15--;
                        }
                        ykc G = jmcVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !xfaVar.h2;
                                xfaVar.h2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                fc7Var2.m6();
                                ub2Var2.d0(fc7Var2, true);
                                xfaVar.l2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -xfaVar.m2;
                                    xfaVar.m2 = i17;
                                    bm.E3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = xfaVar.i2;
                                xfaVar.i2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                fc7Var2.m6();
                                ub2Var2.d0(fc7Var2, true);
                                xfaVar.l2.O(true);
                                xfaVar.X0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = xfaVar.j2;
                                xfaVar.j2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                t25 t25Var2 = t25Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = t25Var2.a();
                                        long e3 = t25Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (t25Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = t25Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = t25Var2.a();
                                        long e4 = t25Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (t25Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = t25Var2.g();
                                    }
                                }
                                fc7Var2.m6();
                                ub2Var2.d0(fc7Var2, true);
                                xfaVar.l2.O(true);
                                xfaVar.X0(true);
                            }
                        }
                    }
                });
                this.k1.setTitle(F0());
            }
            if (starGift.limited) {
                i4 = 0;
                frameLayout.setVisibility(i4);
                linearLayout2.addView(frameLayout, n6f.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
                this.g2 = null;
                TextView textView4 = new TextView(context);
                textView4.setTextSize(1, 13.0f);
                textView4.setGravity(19);
                textView4.setTypeface(bm.o());
                int i122 = p0c.A6;
                r1c.X(textView4, i122, this.H0);
                if (starGift != null) {
                }
                TextView m2 = vu8.m(frameLayout, textView4, n6f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                m2.setTextSize(1, 13.0f);
                m2.setGravity(21);
                m2.setTypeface(bm.o());
                r1c.X(m2, i122, this.H0);
                if (starGift != null) {
                }
                frameLayout.addView(m2, n6f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View ufaVar2 = new ufa(context, starGift, i10);
                int M32 = bm.M(6.0f);
                int i132 = p0c.xi;
                Drawable Z22 = p0c.Z(M32, p0c.u0(i132, this.H0));
                n1c M42 = r1c.M(i132);
                k0c k0cVar32 = this.H0;
                ufaVar2.setBackground(Z22);
                r1c.j(ufaVar2, Z22, M42, null, k0cVar32);
                frameLayout.addView(ufaVar2, n6f.e(-1, -1, xw7.D1));
                vfa vfaVar2 = new vfa(context, i10);
                vfaVar2.setWillNotDraw(false);
                frameLayout.addView(vfaVar2, n6f.e(-1, -1, xw7.D1));
                TextView textView22 = new TextView(context);
                textView22.setTextSize(1, 13.0f);
                textView22.setGravity(19);
                textView22.setTypeface(bm.o());
                textView22.setTextColor(-1);
                if (starGift != null) {
                }
                vfaVar2.addView(textView22, n6f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 13.0f);
                textView32.setGravity(21);
                textView32.setTypeface(bm.o());
                textView32.setTextColor(-1);
                if (starGift != null) {
                }
                vfaVar2.addView(textView32, n6f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                l61 l61Var2 = new l61(this.H0, context, true);
                this.f2 = l61Var2;
                l61Var2.f();
                X0(false);
                linearLayout2.addView(l61Var2, n6f.t(-1, 48, xw7.D1, 10, 10, 10, 10));
                l61Var2.setOnClickListener(new l00(this, j, context, runnable, starGift, (byte) 3));
                ys ysVar2 = this.i1;
                this.F1 = true;
                ysVar2.j1(true);
                this.l2.O(false);
                this.i1.g1(this.l2.E.size(), bm.M(200.0f));
                bi9 bi9Var2 = this.j1;
                int i142 = this.s0;
                bi9Var2.setPadding(i142, 0, i142, bm.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
                this.j1.i(new wfa(this));
                this.j1.setOnItemClickListener(new ph9() { // from class: pfa
                    @Override // ph9
                    public final void e(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        xfa xfaVar = xfa.this;
                        TL_stars.StarGift starGift3 = xfaVar.T1;
                        boolean z7 = xfaVar.O1;
                        ub2 ub2Var2 = xfaVar.b2;
                        TLRPC.MessageAction messageAction = xfaVar.c2;
                        fc7 fc7Var2 = xfaVar.d2;
                        jmc jmcVar = xfaVar.l2;
                        if (!xfaVar.F1) {
                            i15--;
                        }
                        ykc G = jmcVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !xfaVar.h2;
                                xfaVar.h2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                fc7Var2.m6();
                                ub2Var2.d0(fc7Var2, true);
                                xfaVar.l2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -xfaVar.m2;
                                    xfaVar.m2 = i17;
                                    bm.E3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = xfaVar.i2;
                                xfaVar.i2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                fc7Var2.m6();
                                ub2Var2.d0(fc7Var2, true);
                                xfaVar.l2.O(true);
                                xfaVar.X0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = xfaVar.j2;
                                xfaVar.j2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                t25 t25Var2 = t25Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = t25Var2.a();
                                        long e3 = t25Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (t25Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = t25Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = t25Var2.a();
                                        long e4 = t25Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (t25Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = t25Var2.g();
                                    }
                                }
                                fc7Var2.m6();
                                ub2Var2.d0(fc7Var2, true);
                                xfaVar.l2.O(true);
                                xfaVar.X0(true);
                            }
                        }
                    }
                });
                this.k1.setTitle(F0());
            }
        }
        i4 = 8;
        frameLayout.setVisibility(i4);
        linearLayout2.addView(frameLayout, n6f.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
        this.g2 = null;
        TextView textView42 = new TextView(context);
        textView42.setTextSize(1, 13.0f);
        textView42.setGravity(19);
        textView42.setTypeface(bm.o());
        int i1222 = p0c.A6;
        r1c.X(textView42, i1222, this.H0);
        if (starGift != null) {
        }
        TextView m22 = vu8.m(frameLayout, textView42, n6f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        m22.setTextSize(1, 13.0f);
        m22.setGravity(21);
        m22.setTypeface(bm.o());
        r1c.X(m22, i1222, this.H0);
        if (starGift != null) {
        }
        frameLayout.addView(m22, n6f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View ufaVar22 = new ufa(context, starGift, i10);
        int M322 = bm.M(6.0f);
        int i1322 = p0c.xi;
        Drawable Z222 = p0c.Z(M322, p0c.u0(i1322, this.H0));
        n1c M422 = r1c.M(i1322);
        k0c k0cVar322 = this.H0;
        ufaVar22.setBackground(Z222);
        r1c.j(ufaVar22, Z222, M422, null, k0cVar322);
        frameLayout.addView(ufaVar22, n6f.e(-1, -1, xw7.D1));
        vfa vfaVar22 = new vfa(context, i10);
        vfaVar22.setWillNotDraw(false);
        frameLayout.addView(vfaVar22, n6f.e(-1, -1, xw7.D1));
        TextView textView222 = new TextView(context);
        textView222.setTextSize(1, 13.0f);
        textView222.setGravity(19);
        textView222.setTypeface(bm.o());
        textView222.setTextColor(-1);
        if (starGift != null) {
        }
        vfaVar22.addView(textView222, n6f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView322 = new TextView(context);
        textView322.setTextSize(1, 13.0f);
        textView322.setGravity(21);
        textView322.setTypeface(bm.o());
        textView322.setTextColor(-1);
        if (starGift != null) {
        }
        vfaVar22.addView(textView322, n6f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        l61 l61Var22 = new l61(this.H0, context, true);
        this.f2 = l61Var22;
        l61Var22.f();
        X0(false);
        linearLayout2.addView(l61Var22, n6f.t(-1, 48, xw7.D1, 10, 10, 10, 10));
        l61Var22.setOnClickListener(new l00(this, j, context, runnable, starGift, (byte) 3));
        ys ysVar22 = this.i1;
        this.F1 = true;
        ysVar22.j1(true);
        this.l2.O(false);
        this.i1.g1(this.l2.E.size(), bm.M(200.0f));
        bi9 bi9Var22 = this.j1;
        int i1422 = this.s0;
        bi9Var22.setPadding(i1422, 0, i1422, bm.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
        this.j1.i(new wfa(this));
        this.j1.setOnItemClickListener(new ph9() { // from class: pfa
            @Override // ph9
            public final void e(int i15, View view2) {
                TL_stars.StarGift starGift2;
                xfa xfaVar = xfa.this;
                TL_stars.StarGift starGift3 = xfaVar.T1;
                boolean z7 = xfaVar.O1;
                ub2 ub2Var2 = xfaVar.b2;
                TLRPC.MessageAction messageAction = xfaVar.c2;
                fc7 fc7Var2 = xfaVar.d2;
                jmc jmcVar = xfaVar.l2;
                if (!xfaVar.F1) {
                    i15--;
                }
                ykc G = jmcVar.G(i15);
                if (G != null) {
                    int i16 = G.d;
                    if (i16 == 1) {
                        boolean z8 = !xfaVar.h2;
                        xfaVar.h2 = z8;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                        }
                        fc7Var2.m6();
                        ub2Var2.d0(fc7Var2, true);
                        xfaVar.l2.O(true);
                        return;
                    }
                    if (i16 == 2) {
                        if (z || z2) {
                            int i17 = -xfaVar.m2;
                            xfaVar.m2 = i17;
                            bm.E3(i17, view2, null);
                            return;
                        }
                        boolean z9 = xfaVar.i2;
                        xfaVar.i2 = !z9;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                            tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                            tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                            tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                        }
                        fc7Var2.m6();
                        ub2Var2.d0(fc7Var2, true);
                        xfaVar.l2.O(true);
                        xfaVar.X0(true);
                        return;
                    }
                    if (i16 == 3) {
                        boolean z10 = xfaVar.j2;
                        xfaVar.j2 = !z10;
                        boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                        t25 t25Var2 = t25Var;
                        if (z11) {
                            TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                            if (z10) {
                                tL_messageActionGiftPremium3.currency = t25Var2.a();
                                long e3 = t25Var2.e();
                                tL_messageActionGiftPremium3.amount = e3;
                                if (t25Var2.h != null) {
                                    tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                }
                            } else {
                                tL_messageActionGiftPremium3.currency = "XTR";
                                tL_messageActionGiftPremium3.amount = t25Var2.g();
                            }
                        } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                            if (z10) {
                                tL_messageActionGiftCode2.currency = t25Var2.a();
                                long e4 = t25Var2.e();
                                tL_messageActionGiftCode2.amount = e4;
                                if (t25Var2.h != null) {
                                    tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, mj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                }
                            } else {
                                tL_messageActionGiftCode2.currency = "XTR";
                                tL_messageActionGiftCode2.amount = t25Var2.g();
                            }
                        }
                        fc7Var2.m6();
                        ub2Var2.d0(fc7Var2, true);
                        xfaVar.l2.O(true);
                        xfaVar.X0(true);
                    }
                }
            }
        });
        this.k1.setTitle(F0());
    }

    @Override // sz0
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(this.j1, getContext(), this.P1, 0, true, new mfa(this, (byte) 0), this.H0);
        this.l2 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override // sz0
    public final CharSequence F0() {
        return wi6.M0(this.O1 ? 2131749838 : 2131749844, null);
    }

    public final TLRPC.TL_textWithEntities U0() {
        if (pk7.u1(this.P1).O1(this.Q1) > 0) {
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

    public j41 V0() {
        e T = LaunchActivity.T();
        if (T == null) {
            return null;
        }
        return j41.b0(T);
    }

    public final void W0(boolean z) {
        int i = this.P1;
        pk7 u1 = pk7.u1(i);
        long j = this.Q1;
        TLRPC.UserFull a2 = u1.a2(j);
        TLObject d2 = pk7.u1(i).d2(j);
        int i2 = 0;
        if (a2 != null && (d2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) d2;
            user.premium = true;
            pk7.u1(i).l4(user, true, false);
            xw7.f(i).k(xw7.G0, Long.valueOf(user.id), a2);
        }
        e eVar = this.n1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).O().getFragmentStack());
            tr5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            zv1 zv1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof zv1) {
                    zv1Var = (zv1) eVar2;
                    if (zv1Var.a() != j) {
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
            if (zv1Var == null || zv1Var.a() != j) {
                ((ActionBarLayout) parentLayout).S(new zv1(j47.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void X0(boolean z) {
        CharSequence charSequence;
        h05 h05Var = this.U1;
        int i = this.P1;
        l61 l61Var = this.f2;
        if (h05Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.U1.g(currentTime);
            h05 h05Var2 = this.U1;
            if (g) {
                int i2 = h05Var2.d.auction_start_date - currentTime;
                l61Var.i(wi6.M0(2131750254, null), z, true);
                l61Var.g(wi6.a0(null, null, 2131750249, wi6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = h05Var2.f;
            if (tL_starGiftAuctionState == null) {
                l61Var.i(wi6.M0(2131750259, null), z, true);
                l61Var.g(null, z);
                return;
            } else {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                l61Var.i(wi6.M0(2131750259, null), z, true);
                l61Var.g(wi6.a0(null, null, 2131750235, wi6.c0(i3)), z);
                return;
            }
        }
        TL_stars.StarGift starGift = this.T1;
        gp2[] gp2VarArr = this.n2;
        if (starGift != null) {
            long j = a9b.v(i, false).m().amount;
            long j2 = starGift.stars + (this.i2 ? starGift.upgrade_stars : 0L) + (TextUtils.isEmpty(this.k2.getText()) ? 0L : this.a2);
            l61Var.i(fbb.a1(false, wi6.H(',', this.O1 ? "Gift2SendSelf" : "Gift2Send", (int) j2), gp2VarArr), z, true);
            if (!a9b.v(i, false).e || j2 <= j) {
                l61Var.g(null, z);
                return;
            } else {
                l61Var.g(wi6.H(',', "Gift2SendYourBalance", (int) j), z);
                return;
            }
        }
        t25 t25Var = this.V1;
        if (t25Var != null) {
            if (this.j2) {
                l61Var.i(fbb.V0(wi6.a0(null, null, 2131749894, wi6.E(t25Var.g(), ',')), 1.0f, gp2VarArr), z, true);
                gp2VarArr[0].H = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                l61Var.i(new SpannableStringBuilder(wi6.a0(null, null, 2131749895, t25Var.c())), z, true);
            }
            l61Var.g(charSequence, z);
        }
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.E3) {
            X0(true);
            jmc jmcVar = this.l2;
            if (jmcVar == null || this.V1 == null) {
                return;
            }
            jmcVar.O(true);
        }
    }

    @Override // ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        sfa sfaVar = this.k2;
        int emojiPadding = sfaVar.b.getEmojiPadding();
        nw3 nw3Var = sfaVar.b;
        if (emojiPadding > 0) {
            nw3Var.m(true);
            return;
        }
        if (nw3Var.w) {
            nw3Var.l();
            return;
        }
        nw3Var.u();
        if (this.U1 != null) {
            l05.c(this.P1).n(this.U1.b, this);
        }
        this.o2 = true;
        super.dismiss();
    }

    @Override // ry0
    public final void i0() {
        this.j1.e0();
    }

    @Override // ry0
    public final void l0() {
        try {
            super.l0();
            LinearLayout linearLayout = this.e2;
            if (linearLayout != null) {
                int u0 = p0c.u0(p0c.b5, this.H0);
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
            u55 u55Var = this.p2;
            if (u55Var != null) {
                u55Var.a(p0c.u0(p0c.b5, this.H0));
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
        xw7.f(this.P1).b(this, xw7.E3);
    }

    @Override // ry0, android.app.Dialog
    public final void onBackPressed() {
        sfa sfaVar = this.k2;
        int emojiPadding = sfaVar.b.getEmojiPadding();
        nw3 nw3Var = sfaVar.b;
        if (emojiPadding > 0) {
            nw3Var.m(true);
        } else if (nw3Var.w) {
            nw3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xw7.f(this.P1).n(this, xw7.E3);
    }

    @Override // k05
    public final void q(h05 h05Var) {
        this.U1 = h05Var;
    }

    @Override // ry0, android.app.Dialog
    public final void show() {
        sfa sfaVar = this.k2;
        if (sfaVar != null) {
            sfaVar.b.v();
        }
        super.show();
    }
}
