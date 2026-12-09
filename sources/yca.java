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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public class yca extends wz0 implements zu7, pz4 {
    public final boolean O1;
    public final int P1;
    public final long Q1;
    public final boolean R1;
    public final boolean S1;
    public final TL_stars.StarGift T1;
    public mz4 U1;
    public final r15 V1;
    public final String W1;
    public final Runnable X1;
    public final sca Y1;
    public final LinearLayout Z1;
    public final long a2;
    public final pm1 b2;
    public final TLRPC.MessageAction c2;
    public final pa7 d2;
    public final LinearLayout e2;
    public final l61 f2;
    public final FrameLayout g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final tca k2;
    public bic l2;
    public int m2;
    public final wo2[] n2;
    public boolean o2;
    public final s45 p2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x049b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x05cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yca(Context context, int i, final TL_stars.StarGift starGift, final r15 r15Var, long j, Runnable runnable, final boolean z, final boolean z2) {
        super(context, null, true, false, 2, null);
        float f;
        long j2;
        Integer num;
        Integer num2;
        int w0;
        int i2;
        boolean z3;
        int i3;
        TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium;
        int i4;
        this.i2 = false;
        this.j2 = false;
        this.m2 = -2;
        this.n2 = new wo2[1];
        this.o2 = false;
        boolean z4 = j == njc.h(i).e();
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
            this.U1 = qz4.c(i).l(starGift.id, this);
        }
        this.V1 = r15Var;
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
            this.W1 = bkc.l(xi7.s1(i).X1(Long.valueOf(j)));
        } else {
            j2 = 0;
            TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-j));
            this.W1 = M0 == null ? "" : M0.title;
        }
        pm1 pm1Var = new pm1(this.H0, context, false);
        this.b2 = pm1Var;
        pm1Var.setDelegate(new rca());
        sca scaVar = new sca(this, context);
        this.Y1 = scaVar;
        Drawable d = pu8.d(null, i, j, nwb.I.o());
        scaVar.P(d);
        s45 s45Var = new s45();
        if (d instanceof ColorDrawable) {
            num = Integer.valueOf(((ColorDrawable) d).getColor());
        } else {
            if (d instanceof kn7) {
                kn7 kn7Var = (kn7) d;
                if (kn7Var.s < 0) {
                    num = -16777216;
                } else {
                    int[] iArr = kn7Var.a;
                    if (iArr != null && iArr.length > 0) {
                        num = Integer.valueOf(iArr[0]);
                    }
                }
            }
            num = null;
        }
        if (num != null) {
            w0 = num.intValue();
            num2 = num;
        } else {
            num2 = num;
            w0 = nwb.w0(nwb.h5, this.H0);
        }
        s45Var.a(w0);
        this.p2 = num2 == null ? s45Var : null;
        qm0 qm0Var = new qm0(s45Var, s45Var, s45Var);
        iwb iwbVar = this.H0;
        int i5 = nwb.h5;
        qm0Var.q(new jm0(i5, iwbVar));
        qm0Var.s(bm.M(20.0f));
        qm0Var.r(bm.M(f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Z1 = linearLayout;
        linearLayout.setOrientation(1);
        if (starGift == null) {
            boolean z5 = z4;
            i2 = 6;
            if (r15Var != null) {
                if (r15Var.b != null) {
                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = new TLRPC.TL_messageActionGiftCode();
                    tL_messageActionGiftCode.unclaimed = true;
                    tL_messageActionGiftCode.via_giveaway = false;
                    tL_messageActionGiftCode.months = r15Var.d();
                    tL_messageActionGiftCode.flags |= 4;
                    tL_messageActionGiftCode.currency = r15Var.a();
                    long e = r15Var.e();
                    tL_messageActionGiftCode.amount = e;
                    z3 = z5;
                    if (r15Var.h != null) {
                        i3 = i5;
                        tL_messageActionGiftCode.amount = (long) (Math.pow(10.0d, lj0.h().g(tL_messageActionGiftCode.currency) - 6) * e);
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
                    if (r15Var.a != null) {
                        TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium2 = new TLRPC.TL_messageActionGiftPremium();
                        tL_messageActionGiftPremium2.months = r15Var.d();
                        tL_messageActionGiftPremium2.currency = r15Var.a();
                        long e2 = r15Var.e();
                        tL_messageActionGiftPremium2.amount = e2;
                        if (r15Var.h != null) {
                            tL_messageActionGiftPremium2.amount = (long) (Math.pow(10.0d, lj0.h().g(tL_messageActionGiftPremium2.currency) - 6) * e2);
                        }
                        tL_messageActionGiftPremium2.flags |= 2;
                        tL_messageActionGiftPremium2.message = new TLRPC.TL_textWithEntities();
                        this.c2 = tL_messageActionGiftPremium2;
                        tL_messageActionGiftPremium = tL_messageActionGiftPremium2;
                    }
                }
            }
            ul4.j("SendGiftSheet with no star gift and no premium tier");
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
        tL_messageService.from_id = xi7.s1(i).y1(njc.h(i).e());
        tL_messageService.peer_id = xi7.s1(i).y1(j);
        tL_messageService.action = tL_messageActionGiftPremium;
        long M1 = starGift != null ? xi7.s1(i).M1(j) : j2;
        this.a2 = M1;
        pa7 pa7Var = new pa7(i, tL_messageService, false, false);
        this.d2 = pa7Var;
        byte b = 1;
        pm1Var.h0(pa7Var, true);
        linearLayout.addView(pm1Var, k1f.t(-1, -1, dv7.D1, 0, M1 > j2 ? 0 : 8, 0, 8));
        scaVar.addView(linearLayout, k1f.e(-1, -1, dv7.D1));
        tca tcaVar = new tca(this, context, (hva) this.b, kh6.M0(starGift != null ? 2131750072 : 2131750071, null), xi7.s1(i).n4.P1.f(), this.H0, qm0Var, i);
        this.k2 = tcaVar;
        xv3 xv3Var = tcaVar.b;
        xv3Var.getEditText().addTextChangedListener(new aj());
        xv3Var.U = true;
        tcaVar.setShowLimitWhenNear(50);
        this.G1 = xv3Var;
        tcaVar.setShowLimitOnFocus(true);
        tcaVar.setDivider(false);
        ed3 ed3Var = new ed3(tcaVar, (byte) 22);
        xv3Var.getEditText().setImeOptions(i2);
        xv3Var.getEditText().setOnEditorActionListener(new gz1(ed3Var, b));
        int i6 = this.s0;
        tcaVar.setPadding(i6, 0, i6, 0);
        uca ucaVar = new uca();
        ucaVar.C = false;
        ucaVar.m = false;
        ucaVar.n(350L);
        ucaVar.o(t63.h);
        ucaVar.D = (byte) 40;
        this.j1.setItemAnimator(ucaVar);
        this.l2.O(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e2 = linearLayout2;
        linearLayout2.setOrientation(1);
        int i7 = i3;
        ColorDrawable colorDrawable = new ColorDrawable(nwb.w0(i7, this.H0));
        int i8 = this.s0;
        linearLayout2.setBackground(new InsetDrawable((Drawable) colorDrawable, i8, 0, i8, 0));
        int i9 = this.s0;
        linearLayout2.setPadding(i9, 0, i9, 0);
        this.b.addView(linearLayout2, k1f.e(-1, -2, 87));
        View view = new View(context);
        lxb.h(nwb.K5, this.H0, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(k1f.z(-1.0f), k1f.z(1.0f / bm.p));
        layoutParams.gravity = 55;
        linearLayout2.addView(view, layoutParams);
        float i10 = Utilities.i(starGift == null ? 0.0f : starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = bm.M(6.0f);
        int i11 = nwb.a7;
        Drawable b0 = nwb.b0(M, nwb.w0(i11, this.H0));
        hxb M2 = lxb.M(i11);
        iwb iwbVar2 = this.H0;
        frameLayout.setBackground(b0);
        lxb.j(frameLayout, b0, M2, null, iwbVar2);
        if (starGift != null) {
            if (starGift.auction) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.g2 = frameLayout2;
                frameLayout2.addView(frameLayout, k1f.k(10.0f, 14.0f, 10.0f, 14.0f, -1, 30));
                lxb.h(i7, this.H0, frameLayout2);
                TextView textView = new TextView(context);
                textView.setTextSize(1, 13.0f);
                textView.setGravity(19);
                textView.setTypeface(bm.o());
                int i12 = nwb.G6;
                lxb.X(textView, i12, this.H0);
                if (starGift != null) {
                    textView.setText(kh6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                TextView l = js8.l(frameLayout, textView, k1f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l.setTextSize(1, 13.0f);
                l.setGravity(21);
                l.setTypeface(bm.o());
                lxb.X(l, i12, this.H0);
                if (starGift != null) {
                    l.setText(kh6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                frameLayout.addView(l, k1f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View vcaVar = new vca(context, starGift, i10);
                int M3 = bm.M(6.0f);
                int i13 = nwb.Di;
                Drawable b02 = nwb.b0(M3, nwb.w0(i13, this.H0));
                hxb M4 = lxb.M(i13);
                iwb iwbVar3 = this.H0;
                vcaVar.setBackground(b02);
                lxb.j(vcaVar, b02, M4, null, iwbVar3);
                frameLayout.addView(vcaVar, k1f.e(-1, -1, dv7.D1));
                wca wcaVar = new wca(context, i10);
                wcaVar.setWillNotDraw(false);
                frameLayout.addView(wcaVar, k1f.e(-1, -1, dv7.D1));
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 13.0f);
                textView2.setGravity(19);
                textView2.setTypeface(bm.o());
                textView2.setTextColor(-1);
                if (starGift != null) {
                    textView2.setText(kh6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                wcaVar.addView(textView2, k1f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 13.0f);
                textView3.setGravity(21);
                textView3.setTypeface(bm.o());
                textView3.setTextColor(-1);
                if (starGift != null) {
                    textView3.setText(kh6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                wcaVar.addView(textView3, k1f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                l61 l61Var = new l61(this.H0, context, true);
                this.f2 = l61Var;
                l61Var.f();
                W0(false);
                linearLayout2.addView(l61Var, k1f.t(-1, 48, dv7.D1, 10, 10, 10, 10));
                l61Var.setOnClickListener(new k00(this, j, context, runnable, starGift, (byte) 3));
                xs xsVar = this.i1;
                this.F1 = true;
                xsVar.j1(true);
                this.l2.O(false);
                this.i1.g1(this.l2.E.size(), bm.M(200.0f));
                hf9 hf9Var = this.j1;
                int i14 = this.s0;
                hf9Var.setPadding(i14, 0, i14, bm.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
                this.j1.i(new xca(this));
                this.j1.setOnItemClickListener(new ve9() { // from class: qca
                    @Override // ve9
                    public final void d(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        yca ycaVar = yca.this;
                        TL_stars.StarGift starGift3 = ycaVar.T1;
                        boolean z7 = ycaVar.O1;
                        pm1 pm1Var2 = ycaVar.b2;
                        TLRPC.MessageAction messageAction = ycaVar.c2;
                        pa7 pa7Var2 = ycaVar.d2;
                        bic bicVar = ycaVar.l2;
                        if (!ycaVar.F1) {
                            i15--;
                        }
                        sgc G = bicVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !ycaVar.h2;
                                ycaVar.h2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                pa7Var2.b6();
                                pm1Var2.h0(pa7Var2, true);
                                ycaVar.l2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -ycaVar.m2;
                                    ycaVar.m2 = i17;
                                    bm.D3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = ycaVar.i2;
                                ycaVar.i2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                pa7Var2.b6();
                                pm1Var2.h0(pa7Var2, true);
                                ycaVar.l2.O(true);
                                ycaVar.W0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = ycaVar.j2;
                                ycaVar.j2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                r15 r15Var2 = r15Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = r15Var2.a();
                                        long e3 = r15Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (r15Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, lj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = r15Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = r15Var2.a();
                                        long e4 = r15Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (r15Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, lj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = r15Var2.g();
                                    }
                                }
                                pa7Var2.b6();
                                pm1Var2.h0(pa7Var2, true);
                                ycaVar.l2.O(true);
                                ycaVar.W0(true);
                            }
                        }
                    }
                });
                this.k1.setTitle(E0());
            }
            if (starGift.limited) {
                i4 = 0;
                frameLayout.setVisibility(i4);
                linearLayout2.addView(frameLayout, k1f.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
                this.g2 = null;
                TextView textView4 = new TextView(context);
                textView4.setTextSize(1, 13.0f);
                textView4.setGravity(19);
                textView4.setTypeface(bm.o());
                int i122 = nwb.G6;
                lxb.X(textView4, i122, this.H0);
                if (starGift != null) {
                }
                TextView l2 = js8.l(frameLayout, textView4, k1f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l2.setTextSize(1, 13.0f);
                l2.setGravity(21);
                l2.setTypeface(bm.o());
                lxb.X(l2, i122, this.H0);
                if (starGift != null) {
                }
                frameLayout.addView(l2, k1f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View vcaVar2 = new vca(context, starGift, i10);
                int M32 = bm.M(6.0f);
                int i132 = nwb.Di;
                Drawable b022 = nwb.b0(M32, nwb.w0(i132, this.H0));
                hxb M42 = lxb.M(i132);
                iwb iwbVar32 = this.H0;
                vcaVar2.setBackground(b022);
                lxb.j(vcaVar2, b022, M42, null, iwbVar32);
                frameLayout.addView(vcaVar2, k1f.e(-1, -1, dv7.D1));
                wca wcaVar2 = new wca(context, i10);
                wcaVar2.setWillNotDraw(false);
                frameLayout.addView(wcaVar2, k1f.e(-1, -1, dv7.D1));
                TextView textView22 = new TextView(context);
                textView22.setTextSize(1, 13.0f);
                textView22.setGravity(19);
                textView22.setTypeface(bm.o());
                textView22.setTextColor(-1);
                if (starGift != null) {
                }
                wcaVar2.addView(textView22, k1f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 13.0f);
                textView32.setGravity(21);
                textView32.setTypeface(bm.o());
                textView32.setTextColor(-1);
                if (starGift != null) {
                }
                wcaVar2.addView(textView32, k1f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                l61 l61Var2 = new l61(this.H0, context, true);
                this.f2 = l61Var2;
                l61Var2.f();
                W0(false);
                linearLayout2.addView(l61Var2, k1f.t(-1, 48, dv7.D1, 10, 10, 10, 10));
                l61Var2.setOnClickListener(new k00(this, j, context, runnable, starGift, (byte) 3));
                xs xsVar2 = this.i1;
                this.F1 = true;
                xsVar2.j1(true);
                this.l2.O(false);
                this.i1.g1(this.l2.E.size(), bm.M(200.0f));
                hf9 hf9Var2 = this.j1;
                int i142 = this.s0;
                hf9Var2.setPadding(i142, 0, i142, bm.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
                this.j1.i(new xca(this));
                this.j1.setOnItemClickListener(new ve9() { // from class: qca
                    @Override // ve9
                    public final void d(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        yca ycaVar = yca.this;
                        TL_stars.StarGift starGift3 = ycaVar.T1;
                        boolean z7 = ycaVar.O1;
                        pm1 pm1Var2 = ycaVar.b2;
                        TLRPC.MessageAction messageAction = ycaVar.c2;
                        pa7 pa7Var2 = ycaVar.d2;
                        bic bicVar = ycaVar.l2;
                        if (!ycaVar.F1) {
                            i15--;
                        }
                        sgc G = bicVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !ycaVar.h2;
                                ycaVar.h2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                pa7Var2.b6();
                                pm1Var2.h0(pa7Var2, true);
                                ycaVar.l2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -ycaVar.m2;
                                    ycaVar.m2 = i17;
                                    bm.D3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = ycaVar.i2;
                                ycaVar.i2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                pa7Var2.b6();
                                pm1Var2.h0(pa7Var2, true);
                                ycaVar.l2.O(true);
                                ycaVar.W0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = ycaVar.j2;
                                ycaVar.j2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                r15 r15Var2 = r15Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = r15Var2.a();
                                        long e3 = r15Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (r15Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, lj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = r15Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = r15Var2.a();
                                        long e4 = r15Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (r15Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, lj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = r15Var2.g();
                                    }
                                }
                                pa7Var2.b6();
                                pm1Var2.h0(pa7Var2, true);
                                ycaVar.l2.O(true);
                                ycaVar.W0(true);
                            }
                        }
                    }
                });
                this.k1.setTitle(E0());
            }
        }
        i4 = 8;
        frameLayout.setVisibility(i4);
        linearLayout2.addView(frameLayout, k1f.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
        this.g2 = null;
        TextView textView42 = new TextView(context);
        textView42.setTextSize(1, 13.0f);
        textView42.setGravity(19);
        textView42.setTypeface(bm.o());
        int i1222 = nwb.G6;
        lxb.X(textView42, i1222, this.H0);
        if (starGift != null) {
        }
        TextView l22 = js8.l(frameLayout, textView42, k1f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l22.setTextSize(1, 13.0f);
        l22.setGravity(21);
        l22.setTypeface(bm.o());
        lxb.X(l22, i1222, this.H0);
        if (starGift != null) {
        }
        frameLayout.addView(l22, k1f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View vcaVar22 = new vca(context, starGift, i10);
        int M322 = bm.M(6.0f);
        int i1322 = nwb.Di;
        Drawable b0222 = nwb.b0(M322, nwb.w0(i1322, this.H0));
        hxb M422 = lxb.M(i1322);
        iwb iwbVar322 = this.H0;
        vcaVar22.setBackground(b0222);
        lxb.j(vcaVar22, b0222, M422, null, iwbVar322);
        frameLayout.addView(vcaVar22, k1f.e(-1, -1, dv7.D1));
        wca wcaVar22 = new wca(context, i10);
        wcaVar22.setWillNotDraw(false);
        frameLayout.addView(wcaVar22, k1f.e(-1, -1, dv7.D1));
        TextView textView222 = new TextView(context);
        textView222.setTextSize(1, 13.0f);
        textView222.setGravity(19);
        textView222.setTypeface(bm.o());
        textView222.setTextColor(-1);
        if (starGift != null) {
        }
        wcaVar22.addView(textView222, k1f.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView322 = new TextView(context);
        textView322.setTextSize(1, 13.0f);
        textView322.setGravity(21);
        textView322.setTypeface(bm.o());
        textView322.setTextColor(-1);
        if (starGift != null) {
        }
        wcaVar22.addView(textView322, k1f.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        l61 l61Var22 = new l61(this.H0, context, true);
        this.f2 = l61Var22;
        l61Var22.f();
        W0(false);
        linearLayout2.addView(l61Var22, k1f.t(-1, 48, dv7.D1, 10, 10, 10, 10));
        l61Var22.setOnClickListener(new k00(this, j, context, runnable, starGift, (byte) 3));
        xs xsVar22 = this.i1;
        this.F1 = true;
        xsVar22.j1(true);
        this.l2.O(false);
        this.i1.g1(this.l2.E.size(), bm.M(200.0f));
        hf9 hf9Var22 = this.j1;
        int i1422 = this.s0;
        hf9Var22.setPadding(i1422, 0, i1422, bm.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
        this.j1.i(new xca(this));
        this.j1.setOnItemClickListener(new ve9() { // from class: qca
            @Override // ve9
            public final void d(int i15, View view2) {
                TL_stars.StarGift starGift2;
                yca ycaVar = yca.this;
                TL_stars.StarGift starGift3 = ycaVar.T1;
                boolean z7 = ycaVar.O1;
                pm1 pm1Var2 = ycaVar.b2;
                TLRPC.MessageAction messageAction = ycaVar.c2;
                pa7 pa7Var2 = ycaVar.d2;
                bic bicVar = ycaVar.l2;
                if (!ycaVar.F1) {
                    i15--;
                }
                sgc G = bicVar.G(i15);
                if (G != null) {
                    int i16 = G.d;
                    if (i16 == 1) {
                        boolean z8 = !ycaVar.h2;
                        ycaVar.h2 = z8;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                        }
                        pa7Var2.b6();
                        pm1Var2.h0(pa7Var2, true);
                        ycaVar.l2.O(true);
                        return;
                    }
                    if (i16 == 2) {
                        if (z || z2) {
                            int i17 = -ycaVar.m2;
                            ycaVar.m2 = i17;
                            bm.D3(i17, view2, null);
                            return;
                        }
                        boolean z9 = ycaVar.i2;
                        ycaVar.i2 = !z9;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                            tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                            tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                            tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                        }
                        pa7Var2.b6();
                        pm1Var2.h0(pa7Var2, true);
                        ycaVar.l2.O(true);
                        ycaVar.W0(true);
                        return;
                    }
                    if (i16 == 3) {
                        boolean z10 = ycaVar.j2;
                        ycaVar.j2 = !z10;
                        boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                        r15 r15Var2 = r15Var;
                        if (z11) {
                            TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                            if (z10) {
                                tL_messageActionGiftPremium3.currency = r15Var2.a();
                                long e3 = r15Var2.e();
                                tL_messageActionGiftPremium3.amount = e3;
                                if (r15Var2.h != null) {
                                    tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, lj0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                }
                            } else {
                                tL_messageActionGiftPremium3.currency = "XTR";
                                tL_messageActionGiftPremium3.amount = r15Var2.g();
                            }
                        } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                            if (z10) {
                                tL_messageActionGiftCode2.currency = r15Var2.a();
                                long e4 = r15Var2.e();
                                tL_messageActionGiftCode2.amount = e4;
                                if (r15Var2.h != null) {
                                    tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, lj0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                }
                            } else {
                                tL_messageActionGiftCode2.currency = "XTR";
                                tL_messageActionGiftCode2.amount = r15Var2.g();
                            }
                        }
                        pa7Var2.b6();
                        pm1Var2.h0(pa7Var2, true);
                        ycaVar.l2.O(true);
                        ycaVar.W0(true);
                    }
                }
            }
        });
        this.k1.setTitle(E0());
    }

    @Override // wz0
    public final gf9 B0(hf9 hf9Var) {
        bic bicVar = new bic(this.j1, getContext(), this.P1, 0, true, new nca(this, (byte) 0), this.H0);
        this.l2 = bicVar;
        bicVar.r = false;
        return bicVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return kh6.M0(this.O1 ? 2131749878 : 2131749884, null);
    }

    public final TLRPC.TL_textWithEntities T0() {
        if (xi7.s1(this.P1).M1(this.Q1) > 0) {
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
        xi7 s1 = xi7.s1(i);
        long j = this.Q1;
        TLRPC.UserFull Y1 = s1.Y1(j);
        TLObject b2 = xi7.s1(i).b2(j);
        int i2 = 0;
        if (Y1 != null && (b2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) b2;
            user.premium = true;
            xi7.s1(i).j4(user, true, false);
            dv7.f(i).k(dv7.G0, Long.valueOf(user.id), Y1);
        }
        e eVar = this.n1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).N().getFragmentStack());
            jq5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            kw1 kw1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof kw1) {
                    kw1Var = (kw1) eVar2;
                    if (kw1Var.a() != j) {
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
            if (kw1Var == null || kw1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new kw1(j07.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void W0(boolean z) {
        CharSequence charSequence;
        mz4 mz4Var = this.U1;
        int i = this.P1;
        l61 l61Var = this.f2;
        if (mz4Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.U1.g(currentTime);
            mz4 mz4Var2 = this.U1;
            if (g) {
                int i2 = mz4Var2.d.auction_start_date - currentTime;
                l61Var.i(kh6.M0(2131750294, null), z, true);
                l61Var.g(kh6.a0(null, null, 2131750289, kh6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = mz4Var2.f;
            if (tL_starGiftAuctionState == null) {
                l61Var.i(kh6.M0(2131750299, null), z, true);
                l61Var.g(null, z);
                return;
            } else {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                l61Var.i(kh6.M0(2131750299, null), z, true);
                l61Var.g(kh6.a0(null, null, 2131750275, kh6.c0(i3)), z);
                return;
            }
        }
        TL_stars.StarGift starGift = this.T1;
        wo2[] wo2VarArr = this.n2;
        if (starGift != null) {
            long j = s5b.v(i, false).m().amount;
            long j2 = starGift.stars + (this.i2 ? starGift.upgrade_stars : 0L) + (TextUtils.isEmpty(this.k2.getText()) ? 0L : this.a2);
            l61Var.i(y7b.Z0(false, kh6.H(',', this.O1 ? "Gift2SendSelf" : "Gift2Send", (int) j2), wo2VarArr), z, true);
            if (!s5b.v(i, false).e || j2 <= j) {
                l61Var.g(null, z);
                return;
            } else {
                l61Var.g(kh6.H(',', "Gift2SendYourBalance", (int) j), z);
                return;
            }
        }
        r15 r15Var = this.V1;
        if (r15Var != null) {
            if (this.j2) {
                l61Var.i(y7b.U0(kh6.a0(null, null, 2131749934, kh6.E(r15Var.g(), ',')), 1.0f, wo2VarArr), z, true);
                wo2VarArr[0].H = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                l61Var.i(new SpannableStringBuilder(kh6.a0(null, null, 2131749935, r15Var.c())), z, true);
            }
            l61Var.g(charSequence, z);
        }
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.B3) {
            W0(true);
            bic bicVar = this.l2;
            if (bicVar == null || this.V1 == null) {
                return;
            }
            bicVar.O(true);
        }
    }

    @Override // vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public final void dismiss() {
        tca tcaVar = this.k2;
        int emojiPadding = tcaVar.b.getEmojiPadding();
        xv3 xv3Var = tcaVar.b;
        if (emojiPadding > 0) {
            xv3Var.m(true);
            return;
        }
        if (xv3Var.w) {
            xv3Var.l();
            return;
        }
        xv3Var.u();
        if (this.U1 != null) {
            qz4.c(this.P1).n(this.U1.b, this);
        }
        this.o2 = true;
        super.dismiss();
    }

    @Override // vy0
    public final void i0() {
        this.j1.c0();
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
            LinearLayout linearLayout = this.e2;
            if (linearLayout != null) {
                int w0 = nwb.w0(nwb.h5, this.H0);
                Drawable background = linearLayout.getBackground();
                if ((background instanceof InsetDrawable) && (((InsetDrawable) background).getDrawable() instanceof ColorDrawable)) {
                    ColorDrawable colorDrawable = (ColorDrawable) ((InsetDrawable) background).getDrawable();
                    if (colorDrawable.getColor() != w0) {
                        colorDrawable.setColor(w0);
                        linearLayout.invalidate();
                    }
                } else {
                    ColorDrawable colorDrawable2 = new ColorDrawable(w0);
                    int i = this.s0;
                    linearLayout.setBackground(new InsetDrawable((Drawable) colorDrawable2, i, 0, i, 0));
                }
            }
            s45 s45Var = this.p2;
            if (s45Var != null) {
                s45Var.a(nwb.w0(nwb.h5, this.H0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.f(this.P1).b(this, dv7.B3);
    }

    @Override // vy0, android.app.Dialog
    public final void onBackPressed() {
        tca tcaVar = this.k2;
        int emojiPadding = tcaVar.b.getEmojiPadding();
        xv3 xv3Var = tcaVar.b;
        if (emojiPadding > 0) {
            xv3Var.m(true);
        } else if (xv3Var.w) {
            xv3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.P1).n(this, dv7.B3);
    }

    @Override // pz4
    public final void q(mz4 mz4Var) {
        this.U1 = mz4Var;
    }

    @Override // vy0, android.app.Dialog
    public final void show() {
        tca tcaVar = this.k2;
        if (tcaVar != null) {
            tcaVar.b.v();
        }
        super.show();
    }
}
