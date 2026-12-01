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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class v9a extends zy0 implements jr7, cy4 {
    public final boolean O1;
    public final int P1;
    public final long Q1;
    public final boolean R1;
    public final boolean S1;
    public final TL_stars.StarGift T1;
    public zx4 U1;
    public final ez4 V1;
    public final String W1;
    public final Runnable X1;
    public final p9a Y1;
    public final LinearLayout Z1;
    public final long a2;
    public final rl1 b2;
    public final TLRPC.MessageAction c2;
    public final a87 d2;
    public final LinearLayout e2;
    public final o51 f2;
    public final FrameLayout g2;
    public boolean h2;
    public boolean i2;
    public boolean j2;
    public final q9a k2;
    public oec l2;
    public int m2;
    public final zn2[] n2;
    public boolean o2;
    public final e25 p2;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x05c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public v9a(Context context, int i, final TL_stars.StarGift starGift, final ez4 ez4Var, long j, Runnable runnable, final boolean z, final boolean z2) {
        super(context, null, true, false, 2, null);
        float f;
        long j2;
        Integer num;
        Integer num2;
        int v0;
        int i2;
        boolean z3;
        int i3;
        TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium;
        int i4;
        this.i2 = false;
        this.j2 = false;
        this.m2 = -2;
        this.n2 = new zn2[1];
        this.o2 = false;
        boolean z4 = j == bgc.h(i).e();
        this.O1 = z4;
        this.L0 = (byte) 4;
        G();
        this.y1 = gl.M(4.0f);
        this.z1 = gl.M(-10.0f);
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
            this.U1 = dy4.c(i).l(starGift.id, this);
        }
        this.V1 = ez4Var;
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
            this.W1 = ogc.l(fg7.s1(i).X1(Long.valueOf(j)));
        } else {
            j2 = 0;
            TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j));
            this.W1 = M0 == null ? "" : M0.title;
        }
        rl1 rl1Var = new rl1(this.H0, context, false);
        this.b2 = rl1Var;
        rl1Var.setDelegate(new o9a());
        p9a p9aVar = new p9a(this, context);
        this.Y1 = p9aVar;
        Drawable d = dr8.d(null, i, j, ctb.I.o());
        p9aVar.U(d);
        e25 e25Var = new e25();
        if (d instanceof ColorDrawable) {
            num = Integer.valueOf(((ColorDrawable) d).getColor());
        } else {
            if (d instanceof tk7) {
                tk7 tk7Var = (tk7) d;
                if (tk7Var.q < 0) {
                    num = -16777216;
                } else {
                    int[] iArr = tk7Var.a;
                    if (iArr != null && iArr.length > 0) {
                        num = Integer.valueOf(iArr[0]);
                    }
                }
            }
            num = null;
        }
        if (num != null) {
            v0 = num.intValue();
            num2 = num;
        } else {
            num2 = num;
            v0 = ctb.v0(ctb.h5, this.H0);
        }
        e25Var.a(v0);
        this.p2 = num2 == null ? e25Var : null;
        ul0 ul0Var = new ul0(e25Var, e25Var, e25Var);
        ysb ysbVar = this.H0;
        int i5 = ctb.h5;
        ul0Var.q(new nl0(i5, ysbVar));
        ul0Var.s(gl.M(20.0f));
        ul0Var.r(gl.M(f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.Z1 = linearLayout;
        linearLayout.setOrientation(1);
        if (starGift == null) {
            boolean z5 = z4;
            i2 = 6;
            if (ez4Var != null) {
                if (ez4Var.b != null) {
                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode = new TLRPC.TL_messageActionGiftCode();
                    tL_messageActionGiftCode.unclaimed = true;
                    tL_messageActionGiftCode.via_giveaway = false;
                    tL_messageActionGiftCode.months = ez4Var.d();
                    tL_messageActionGiftCode.flags |= 4;
                    tL_messageActionGiftCode.currency = ez4Var.a();
                    long e = ez4Var.e();
                    tL_messageActionGiftCode.amount = e;
                    z3 = z5;
                    if (ez4Var.h != null) {
                        i3 = i5;
                        tL_messageActionGiftCode.amount = (long) (Math.pow(10.0d, ni0.h().g(tL_messageActionGiftCode.currency) - 6) * e);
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
                    if (ez4Var.a != null) {
                        TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium2 = new TLRPC.TL_messageActionGiftPremium();
                        tL_messageActionGiftPremium2.months = ez4Var.d();
                        tL_messageActionGiftPremium2.currency = ez4Var.a();
                        long e2 = ez4Var.e();
                        tL_messageActionGiftPremium2.amount = e2;
                        if (ez4Var.h != null) {
                            tL_messageActionGiftPremium2.amount = (long) (Math.pow(10.0d, ni0.h().g(tL_messageActionGiftPremium2.currency) - 6) * e2);
                        }
                        tL_messageActionGiftPremium2.flags |= 2;
                        tL_messageActionGiftPremium2.message = new TLRPC.TL_textWithEntities();
                        this.c2 = tL_messageActionGiftPremium2;
                        tL_messageActionGiftPremium = tL_messageActionGiftPremium2;
                    }
                }
            }
            kk4.j("SendGiftSheet with no star gift and no premium tier");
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
        tL_messageService.from_id = fg7.s1(i).y1(bgc.h(i).e());
        tL_messageService.peer_id = fg7.s1(i).y1(j);
        tL_messageService.action = tL_messageActionGiftPremium;
        long M1 = starGift != null ? fg7.s1(i).M1(j) : j2;
        this.a2 = M1;
        a87 a87Var = new a87(i, tL_messageService, false, false);
        this.d2 = a87Var;
        byte b = 1;
        rl1Var.i0(a87Var, true);
        linearLayout.addView(rl1Var, uxe.t(-1, -1, nr7.D1, 0, M1 > j2 ? 0 : 8, 0, 8));
        p9aVar.addView(linearLayout, uxe.e(-1, -1, nr7.D1));
        q9a q9aVar = new q9a(this, context, (vra) this.b, ve6.M0(starGift != null ? 2131750071 : 2131750070, null), fg7.s1(i).l4.N1.f(), this.H0, ul0Var, i);
        this.k2 = q9aVar;
        uu3 uu3Var = q9aVar.b;
        uu3Var.getEditText().addTextChangedListener(new fi());
        uu3Var.U = true;
        q9aVar.setShowLimitWhenNear(50);
        this.G1 = uu3Var;
        q9aVar.setShowLimitOnFocus(true);
        q9aVar.setDivider(false);
        ie3 ie3Var = new ie3(q9aVar, (byte) 19);
        uu3Var.getEditText().setImeOptions(i2);
        uu3Var.getEditText().setOnEditorActionListener(new ky1(ie3Var, b));
        int i6 = this.s0;
        q9aVar.setPadding(i6, 0, i6, 0);
        r9a r9aVar = new r9a();
        r9aVar.C = false;
        r9aVar.m = false;
        r9aVar.n(350L);
        r9aVar.o(q53.h);
        r9aVar.D = (byte) 40;
        this.j1.setItemAnimator(r9aVar);
        this.l2.O(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e2 = linearLayout2;
        linearLayout2.setOrientation(1);
        int i7 = i3;
        ColorDrawable colorDrawable = new ColorDrawable(ctb.v0(i7, this.H0));
        int i8 = this.s0;
        linearLayout2.setBackground(new InsetDrawable((Drawable) colorDrawable, i8, 0, i8, 0));
        int i9 = this.s0;
        linearLayout2.setPadding(i9, 0, i9, 0);
        this.b.addView(linearLayout2, uxe.e(-1, -2, 87));
        View view = new View(context);
        aub.h(ctb.K5, this.H0, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(uxe.z(-1.0f), uxe.z(1.0f / gl.p));
        layoutParams.gravity = 55;
        linearLayout2.addView(view, layoutParams);
        float i10 = Utilities.i(starGift == null ? 0.0f : starGift.availability_remains / starGift.availability_total, 1.0f, 0.0f);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = gl.M(6.0f);
        int i11 = ctb.a7;
        Drawable b0 = ctb.b0(M, ctb.v0(i11, this.H0));
        wtb M2 = aub.M(i11);
        ysb ysbVar2 = this.H0;
        frameLayout.setBackground(b0);
        aub.j(frameLayout, b0, M2, null, ysbVar2);
        if (starGift != null) {
            if (starGift.auction) {
                FrameLayout frameLayout2 = new FrameLayout(context);
                this.g2 = frameLayout2;
                frameLayout2.addView(frameLayout, uxe.k(10.0f, 14.0f, 10.0f, 14.0f, -1, 30));
                aub.h(i7, this.H0, frameLayout2);
                TextView textView = new TextView(context);
                textView.setTextSize(1, 13.0f);
                textView.setGravity(19);
                textView.setTypeface(gl.o());
                int i12 = ctb.G6;
                aub.X(textView, i12, this.H0);
                if (starGift != null) {
                    textView.setText(ve6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                TextView l = yo8.l(frameLayout, textView, uxe.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l.setTextSize(1, 13.0f);
                l.setGravity(21);
                l.setTypeface(gl.o());
                aub.X(l, i12, this.H0);
                if (starGift != null) {
                    l.setText(ve6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                frameLayout.addView(l, uxe.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View s9aVar = new s9a(context, starGift, i10);
                int M3 = gl.M(6.0f);
                int i13 = ctb.Fi;
                Drawable b02 = ctb.b0(M3, ctb.v0(i13, this.H0));
                wtb M4 = aub.M(i13);
                ysb ysbVar3 = this.H0;
                s9aVar.setBackground(b02);
                aub.j(s9aVar, b02, M4, null, ysbVar3);
                frameLayout.addView(s9aVar, uxe.e(-1, -1, nr7.D1));
                t9a t9aVar = new t9a(context, i10);
                t9aVar.setWillNotDraw(false);
                frameLayout.addView(t9aVar, uxe.e(-1, -1, nr7.D1));
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 13.0f);
                textView2.setGravity(19);
                textView2.setTypeface(gl.o());
                textView2.setTextColor(-1);
                if (starGift != null) {
                    textView2.setText(ve6.H(',', "Gift2AvailabilityLeft", starGift.availability_remains));
                }
                t9aVar.addView(textView2, uxe.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView3 = new TextView(context);
                textView3.setTextSize(1, 13.0f);
                textView3.setGravity(21);
                textView3.setTypeface(gl.o());
                textView3.setTextColor(-1);
                if (starGift != null) {
                    textView3.setText(ve6.H(',', "Gift2AvailabilitySold", starGift.availability_total - starGift.availability_remains));
                }
                t9aVar.addView(textView3, uxe.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                o51 o51Var = new o51(this.H0, context, true);
                this.f2 = o51Var;
                o51Var.f();
                W0(false);
                linearLayout2.addView(o51Var, uxe.t(-1, 48, nr7.D1, 10, 10, 10, 10));
                o51Var.setOnClickListener(new lz(this, j, context, runnable, starGift, (byte) 3));
                yr yrVar = this.i1;
                this.F1 = true;
                yrVar.j1(true);
                this.l2.O(false);
                this.i1.g1(this.l2.E.size(), gl.M(200.0f));
                tb9 tb9Var = this.j1;
                int i14 = this.s0;
                tb9Var.setPadding(i14, 0, i14, gl.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
                this.j1.i(new u9a(this));
                this.j1.setOnItemClickListener(new hb9() { // from class: n9a
                    @Override // hb9
                    public final void c(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        v9a v9aVar = v9a.this;
                        TL_stars.StarGift starGift3 = v9aVar.T1;
                        boolean z7 = v9aVar.O1;
                        rl1 rl1Var2 = v9aVar.b2;
                        TLRPC.MessageAction messageAction = v9aVar.c2;
                        a87 a87Var2 = v9aVar.d2;
                        oec oecVar = v9aVar.l2;
                        if (!v9aVar.F1) {
                            i15--;
                        }
                        fdc G = oecVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !v9aVar.h2;
                                v9aVar.h2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                a87Var2.Z5();
                                rl1Var2.i0(a87Var2, true);
                                v9aVar.l2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -v9aVar.m2;
                                    v9aVar.m2 = i17;
                                    gl.B3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = v9aVar.i2;
                                v9aVar.i2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                a87Var2.Z5();
                                rl1Var2.i0(a87Var2, true);
                                v9aVar.l2.O(true);
                                v9aVar.W0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = v9aVar.j2;
                                v9aVar.j2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                ez4 ez4Var2 = ez4Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = ez4Var2.a();
                                        long e3 = ez4Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (ez4Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, ni0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = ez4Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = ez4Var2.a();
                                        long e4 = ez4Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (ez4Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, ni0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = ez4Var2.g();
                                    }
                                }
                                a87Var2.Z5();
                                rl1Var2.i0(a87Var2, true);
                                v9aVar.l2.O(true);
                                v9aVar.W0(true);
                            }
                        }
                    }
                });
                this.k1.setTitle(E0());
            }
            if (starGift.limited) {
                i4 = 0;
                frameLayout.setVisibility(i4);
                linearLayout2.addView(frameLayout, uxe.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
                this.g2 = null;
                TextView textView4 = new TextView(context);
                textView4.setTextSize(1, 13.0f);
                textView4.setGravity(19);
                textView4.setTypeface(gl.o());
                int i122 = ctb.G6;
                aub.X(textView4, i122, this.H0);
                if (starGift != null) {
                }
                TextView l2 = yo8.l(frameLayout, textView4, uxe.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
                l2.setTextSize(1, 13.0f);
                l2.setGravity(21);
                l2.setTypeface(gl.o());
                aub.X(l2, i122, this.H0);
                if (starGift != null) {
                }
                frameLayout.addView(l2, uxe.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                View s9aVar2 = new s9a(context, starGift, i10);
                int M32 = gl.M(6.0f);
                int i132 = ctb.Fi;
                Drawable b022 = ctb.b0(M32, ctb.v0(i132, this.H0));
                wtb M42 = aub.M(i132);
                ysb ysbVar32 = this.H0;
                s9aVar2.setBackground(b022);
                aub.j(s9aVar2, b022, M42, null, ysbVar32);
                frameLayout.addView(s9aVar2, uxe.e(-1, -1, nr7.D1));
                t9a t9aVar2 = new t9a(context, i10);
                t9aVar2.setWillNotDraw(false);
                frameLayout.addView(t9aVar2, uxe.e(-1, -1, nr7.D1));
                TextView textView22 = new TextView(context);
                textView22.setTextSize(1, 13.0f);
                textView22.setGravity(19);
                textView22.setTypeface(gl.o());
                textView22.setTextColor(-1);
                if (starGift != null) {
                }
                t9aVar2.addView(textView22, uxe.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
                TextView textView32 = new TextView(context);
                textView32.setTextSize(1, 13.0f);
                textView32.setGravity(21);
                textView32.setTypeface(gl.o());
                textView32.setTextColor(-1);
                if (starGift != null) {
                }
                t9aVar2.addView(textView32, uxe.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
                o51 o51Var2 = new o51(this.H0, context, true);
                this.f2 = o51Var2;
                o51Var2.f();
                W0(false);
                linearLayout2.addView(o51Var2, uxe.t(-1, 48, nr7.D1, 10, 10, 10, 10));
                o51Var2.setOnClickListener(new lz(this, j, context, runnable, starGift, (byte) 3));
                yr yrVar2 = this.i1;
                this.F1 = true;
                yrVar2.j1(true);
                this.l2.O(false);
                this.i1.g1(this.l2.E.size(), gl.M(200.0f));
                tb9 tb9Var2 = this.j1;
                int i142 = this.s0;
                tb9Var2.setPadding(i142, 0, i142, gl.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
                this.j1.i(new u9a(this));
                this.j1.setOnItemClickListener(new hb9() { // from class: n9a
                    @Override // hb9
                    public final void c(int i15, View view2) {
                        TL_stars.StarGift starGift2;
                        v9a v9aVar = v9a.this;
                        TL_stars.StarGift starGift3 = v9aVar.T1;
                        boolean z7 = v9aVar.O1;
                        rl1 rl1Var2 = v9aVar.b2;
                        TLRPC.MessageAction messageAction = v9aVar.c2;
                        a87 a87Var2 = v9aVar.d2;
                        oec oecVar = v9aVar.l2;
                        if (!v9aVar.F1) {
                            i15--;
                        }
                        fdc G = oecVar.G(i15);
                        if (G != null) {
                            int i16 = G.d;
                            if (i16 == 1) {
                                boolean z8 = !v9aVar.h2;
                                v9aVar.h2 = z8;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                                }
                                a87Var2.Z5();
                                rl1Var2.i0(a87Var2, true);
                                v9aVar.l2.O(true);
                                return;
                            }
                            if (i16 == 2) {
                                if (z || z2) {
                                    int i17 = -v9aVar.m2;
                                    v9aVar.m2 = i17;
                                    gl.B3(i17, view2, null);
                                    return;
                                }
                                boolean z9 = v9aVar.i2;
                                v9aVar.i2 = !z9;
                                if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                                    TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                                    tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                                    tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                                    tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                                }
                                a87Var2.Z5();
                                rl1Var2.i0(a87Var2, true);
                                v9aVar.l2.O(true);
                                v9aVar.W0(true);
                                return;
                            }
                            if (i16 == 3) {
                                boolean z10 = v9aVar.j2;
                                v9aVar.j2 = !z10;
                                boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                                ez4 ez4Var2 = ez4Var;
                                if (z11) {
                                    TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftPremium3.currency = ez4Var2.a();
                                        long e3 = ez4Var2.e();
                                        tL_messageActionGiftPremium3.amount = e3;
                                        if (ez4Var2.h != null) {
                                            tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, ni0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                        }
                                    } else {
                                        tL_messageActionGiftPremium3.currency = "XTR";
                                        tL_messageActionGiftPremium3.amount = ez4Var2.g();
                                    }
                                } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                                    TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                                    if (z10) {
                                        tL_messageActionGiftCode2.currency = ez4Var2.a();
                                        long e4 = ez4Var2.e();
                                        tL_messageActionGiftCode2.amount = e4;
                                        if (ez4Var2.h != null) {
                                            tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, ni0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                        }
                                    } else {
                                        tL_messageActionGiftCode2.currency = "XTR";
                                        tL_messageActionGiftCode2.amount = ez4Var2.g();
                                    }
                                }
                                a87Var2.Z5();
                                rl1Var2.i0(a87Var2, true);
                                v9aVar.l2.O(true);
                                v9aVar.W0(true);
                            }
                        }
                    }
                });
                this.k1.setTitle(E0());
            }
        }
        i4 = 8;
        frameLayout.setVisibility(i4);
        linearLayout2.addView(frameLayout, uxe.k(10.0f, 10.0f, 10.0f, 0.0f, -1, 30));
        this.g2 = null;
        TextView textView42 = new TextView(context);
        textView42.setTextSize(1, 13.0f);
        textView42.setGravity(19);
        textView42.setTypeface(gl.o());
        int i1222 = ctb.G6;
        aub.X(textView42, i1222, this.H0);
        if (starGift != null) {
        }
        TextView l22 = yo8.l(frameLayout, textView42, uxe.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f), context);
        l22.setTextSize(1, 13.0f);
        l22.setGravity(21);
        l22.setTypeface(gl.o());
        aub.X(l22, i1222, this.H0);
        if (starGift != null) {
        }
        frameLayout.addView(l22, uxe.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        View s9aVar22 = new s9a(context, starGift, i10);
        int M322 = gl.M(6.0f);
        int i1322 = ctb.Fi;
        Drawable b0222 = ctb.b0(M322, ctb.v0(i1322, this.H0));
        wtb M422 = aub.M(i1322);
        ysb ysbVar322 = this.H0;
        s9aVar22.setBackground(b0222);
        aub.j(s9aVar22, b0222, M422, null, ysbVar322);
        frameLayout.addView(s9aVar22, uxe.e(-1, -1, nr7.D1));
        t9a t9aVar22 = new t9a(context, i10);
        t9aVar22.setWillNotDraw(false);
        frameLayout.addView(t9aVar22, uxe.e(-1, -1, nr7.D1));
        TextView textView222 = new TextView(context);
        textView222.setTextSize(1, 13.0f);
        textView222.setGravity(19);
        textView222.setTypeface(gl.o());
        textView222.setTextColor(-1);
        if (starGift != null) {
        }
        t9aVar22.addView(textView222, uxe.d(-1, -1.0f, 3, 11.0f, 0.0f, 11.0f, 0.0f));
        TextView textView322 = new TextView(context);
        textView322.setTextSize(1, 13.0f);
        textView322.setGravity(21);
        textView322.setTypeface(gl.o());
        textView322.setTextColor(-1);
        if (starGift != null) {
        }
        t9aVar22.addView(textView322, uxe.d(-1, -1.0f, 5, 11.0f, 0.0f, 11.0f, 0.0f));
        o51 o51Var22 = new o51(this.H0, context, true);
        this.f2 = o51Var22;
        o51Var22.f();
        W0(false);
        linearLayout2.addView(o51Var22, uxe.t(-1, 48, nr7.D1, 10, 10, 10, 10));
        o51Var22.setOnClickListener(new lz(this, j, context, runnable, starGift, (byte) 3));
        yr yrVar22 = this.i1;
        this.F1 = true;
        yrVar22.j1(true);
        this.l2.O(false);
        this.i1.g1(this.l2.E.size(), gl.M(200.0f));
        tb9 tb9Var22 = this.j1;
        int i1422 = this.s0;
        tb9Var22.setPadding(i1422, 0, i1422, gl.M(68 + ((starGift == null && starGift.limited && this.g2 == null) ? 40 : 0)));
        this.j1.i(new u9a(this));
        this.j1.setOnItemClickListener(new hb9() { // from class: n9a
            @Override // hb9
            public final void c(int i15, View view2) {
                TL_stars.StarGift starGift2;
                v9a v9aVar = v9a.this;
                TL_stars.StarGift starGift3 = v9aVar.T1;
                boolean z7 = v9aVar.O1;
                rl1 rl1Var2 = v9aVar.b2;
                TLRPC.MessageAction messageAction = v9aVar.c2;
                a87 a87Var2 = v9aVar.d2;
                oec oecVar = v9aVar.l2;
                if (!v9aVar.F1) {
                    i15--;
                }
                fdc G = oecVar.G(i15);
                if (G != null) {
                    int i16 = G.d;
                    if (i16 == 1) {
                        boolean z8 = !v9aVar.h2;
                        v9aVar.h2 = z8;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            ((TLRPC.TL_messageActionStarGift) messageAction).name_hidden = z8;
                        }
                        a87Var2.Z5();
                        rl1Var2.i0(a87Var2, true);
                        v9aVar.l2.O(true);
                        return;
                    }
                    if (i16 == 2) {
                        if (z || z2) {
                            int i17 = -v9aVar.m2;
                            v9aVar.m2 = i17;
                            gl.B3(i17, view2, null);
                            return;
                        }
                        boolean z9 = v9aVar.i2;
                        v9aVar.i2 = !z9;
                        if (messageAction instanceof TLRPC.TL_messageActionStarGift) {
                            TLRPC.TL_messageActionStarGift tL_messageActionStarGift3 = (TLRPC.TL_messageActionStarGift) messageAction;
                            tL_messageActionStarGift3.can_upgrade = !z9 || (z7 && (starGift2 = starGift) != null && starGift2.can_upgrade);
                            tL_messageActionStarGift3.upgrade_stars = (z7 || z9) ? 0L : starGift3.upgrade_stars;
                            tL_messageActionStarGift3.convert_stars = z9 ? starGift3.convert_stars : 0L;
                        }
                        a87Var2.Z5();
                        rl1Var2.i0(a87Var2, true);
                        v9aVar.l2.O(true);
                        v9aVar.W0(true);
                        return;
                    }
                    if (i16 == 3) {
                        boolean z10 = v9aVar.j2;
                        v9aVar.j2 = !z10;
                        boolean z11 = messageAction instanceof TLRPC.TL_messageActionGiftPremium;
                        ez4 ez4Var2 = ez4Var;
                        if (z11) {
                            TLRPC.TL_messageActionGiftPremium tL_messageActionGiftPremium3 = (TLRPC.TL_messageActionGiftPremium) messageAction;
                            if (z10) {
                                tL_messageActionGiftPremium3.currency = ez4Var2.a();
                                long e3 = ez4Var2.e();
                                tL_messageActionGiftPremium3.amount = e3;
                                if (ez4Var2.h != null) {
                                    tL_messageActionGiftPremium3.amount = (long) (Math.pow(10.0d, ni0.h().g(tL_messageActionGiftPremium3.currency) - 6) * e3);
                                }
                            } else {
                                tL_messageActionGiftPremium3.currency = "XTR";
                                tL_messageActionGiftPremium3.amount = ez4Var2.g();
                            }
                        } else if (messageAction instanceof TLRPC.TL_messageActionGiftCode) {
                            TLRPC.TL_messageActionGiftCode tL_messageActionGiftCode2 = (TLRPC.TL_messageActionGiftCode) messageAction;
                            if (z10) {
                                tL_messageActionGiftCode2.currency = ez4Var2.a();
                                long e4 = ez4Var2.e();
                                tL_messageActionGiftCode2.amount = e4;
                                if (ez4Var2.h != null) {
                                    tL_messageActionGiftCode2.amount = (long) (Math.pow(10.0d, ni0.h().g(tL_messageActionGiftCode2.currency) - 6) * e4);
                                }
                            } else {
                                tL_messageActionGiftCode2.currency = "XTR";
                                tL_messageActionGiftCode2.amount = ez4Var2.g();
                            }
                        }
                        a87Var2.Z5();
                        rl1Var2.i0(a87Var2, true);
                        v9aVar.l2.O(true);
                        v9aVar.W0(true);
                    }
                }
            }
        });
        this.k1.setTitle(E0());
    }

    @Override // zy0
    public final sb9 B0(tb9 tb9Var) {
        oec oecVar = new oec(this.j1, getContext(), this.P1, 0, true, new k9a(this, (byte) 0), this.H0);
        this.l2 = oecVar;
        oecVar.r = false;
        return oecVar;
    }

    @Override // zy0
    public final CharSequence E0() {
        return ve6.M0(this.O1 ? 2131749876 : 2131749882, null);
    }

    public final TLRPC.TL_textWithEntities T0() {
        if (fg7.s1(this.P1).M1(this.Q1) > 0) {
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

    public p31 U0() {
        e S = LaunchActivity.S();
        if (S == null) {
            return null;
        }
        return p31.b0(S);
    }

    public final void V0(boolean z) {
        int i = this.P1;
        fg7 s1 = fg7.s1(i);
        long j = this.Q1;
        TLRPC.UserFull Y1 = s1.Y1(j);
        TLObject b2 = fg7.s1(i).b2(j);
        int i2 = 0;
        if (Y1 != null && (b2 instanceof TLRPC.User)) {
            TLRPC.User user = (TLRPC.User) b2;
            user.premium = true;
            fg7.s1(i).i4(user, true, false);
            nr7.f(i).k(nr7.E0, Long.valueOf(user.id), Y1);
        }
        e eVar = this.n1;
        if (eVar != null) {
            ArrayList arrayList = new ArrayList(((LaunchActivity) eVar.getParentActivity()).N().getFragmentStack());
            xn5 parentLayout = eVar.getParentLayout();
            int size = arrayList.size();
            ov1 ov1Var = null;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                e eVar2 = (e) obj;
                if (eVar2 instanceof ov1) {
                    ov1Var = (ov1) eVar2;
                    if (ov1Var.a() != j) {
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
            if (ov1Var == null || ov1Var.a() != j) {
                ((ActionBarLayout) parentLayout).T(new ov1(sw6.k(j, "user_id")), true);
            }
        }
        dismiss();
    }

    public final void W0(boolean z) {
        CharSequence charSequence;
        zx4 zx4Var = this.U1;
        int i = this.P1;
        o51 o51Var = this.f2;
        if (zx4Var != null) {
            int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
            boolean g = this.U1.g(currentTime);
            zx4 zx4Var2 = this.U1;
            if (g) {
                int i2 = zx4Var2.d.auction_start_date - currentTime;
                o51Var.i(ve6.M0(2131750293, null), z, true);
                o51Var.g(ve6.a0(null, null, 2131750288, ve6.c0(i2)), z);
                return;
            }
            TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = zx4Var2.f;
            if (tL_starGiftAuctionState == null) {
                o51Var.i(ve6.M0(2131750298, null), z, true);
                o51Var.g(null, z);
                return;
            } else {
                int i3 = tL_starGiftAuctionState.end_date - currentTime;
                o51Var.i(ve6.M0(2131750298, null), z, true);
                o51Var.g(ve6.a0(null, null, 2131750274, ve6.c0(i3)), z);
                return;
            }
        }
        TL_stars.StarGift starGift = this.T1;
        zn2[] zn2VarArr = this.n2;
        if (starGift != null) {
            long j = i2b.v(i, false).m().amount;
            long j2 = starGift.stars + (this.i2 ? starGift.upgrade_stars : 0L) + (TextUtils.isEmpty(this.k2.getText()) ? 0L : this.a2);
            o51Var.i(l4b.Y0(false, ve6.H(',', this.O1 ? "Gift2SendSelf" : "Gift2Send", (int) j2), zn2VarArr), z, true);
            if (!i2b.v(i, false).e || j2 <= j) {
                o51Var.g(null, z);
                return;
            } else {
                o51Var.g(ve6.H(',', "Gift2SendYourBalance", (int) j), z);
                return;
            }
        }
        ez4 ez4Var = this.V1;
        if (ez4Var != null) {
            if (this.j2) {
                o51Var.i(l4b.T0(ve6.a0(null, null, 2131749932, ve6.E(ez4Var.g(), ',')), 1.0f, zn2VarArr), z, true);
                zn2VarArr[0].H = 0.85f;
                charSequence = null;
            } else {
                charSequence = null;
                o51Var.i(new SpannableStringBuilder(ve6.a0(null, null, 2131749933, ez4Var.c())), z, true);
            }
            o51Var.g(charSequence, z);
        }
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.z3) {
            W0(true);
            oec oecVar = this.l2;
            if (oecVar == null || this.V1 == null) {
                return;
            }
            oecVar.O(true);
        }
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        q9a q9aVar = this.k2;
        int emojiPadding = q9aVar.b.getEmojiPadding();
        uu3 uu3Var = q9aVar.b;
        if (emojiPadding > 0) {
            uu3Var.m(true);
            return;
        }
        if (uu3Var.w) {
            uu3Var.l();
            return;
        }
        uu3Var.u();
        if (this.U1 != null) {
            dy4.c(this.P1).n(this.U1.b, this);
        }
        this.o2 = true;
        super.dismiss();
    }

    @Override // yx0
    public final void i0() {
        this.j1.c0();
    }

    @Override // yx0
    public final void l0() {
        try {
            super.l0();
            LinearLayout linearLayout = this.e2;
            if (linearLayout != null) {
                int v0 = ctb.v0(ctb.h5, this.H0);
                Drawable background = linearLayout.getBackground();
                if ((background instanceof InsetDrawable) && (((InsetDrawable) background).getDrawable() instanceof ColorDrawable)) {
                    ColorDrawable colorDrawable = (ColorDrawable) ((InsetDrawable) background).getDrawable();
                    if (colorDrawable.getColor() != v0) {
                        colorDrawable.setColor(v0);
                        linearLayout.invalidate();
                    }
                } else {
                    ColorDrawable colorDrawable2 = new ColorDrawable(v0);
                    int i = this.s0;
                    linearLayout.setBackground(new InsetDrawable((Drawable) colorDrawable2, i, 0, i, 0));
                }
            }
            e25 e25Var = this.p2;
            if (e25Var != null) {
                e25Var.a(ctb.v0(ctb.h5, this.H0));
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        nr7.f(this.P1).b(this, nr7.z3);
    }

    @Override // yx0, android.app.Dialog
    public final void onBackPressed() {
        q9a q9aVar = this.k2;
        int emojiPadding = q9aVar.b.getEmojiPadding();
        uu3 uu3Var = q9aVar.b;
        if (emojiPadding > 0) {
            uu3Var.m(true);
        } else if (uu3Var.w) {
            uu3Var.l();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nr7.f(this.P1).n(this, nr7.z3);
    }

    @Override // cy4
    public final void q(zx4 zx4Var) {
        this.U1 = zx4Var;
    }

    @Override // yx0, android.app.Dialog
    public final void show() {
        q9a q9aVar = this.k2;
        if (q9aVar != null) {
            q9aVar.b.v();
        }
        super.show();
    }
}
