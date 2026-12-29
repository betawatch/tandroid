// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import j$.util.Objects;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class v4b extends d01 implements ax7 {
    public static final int[] E3 = {0, 2000, 3000, 5000, 10000, 15000};
    public final e3b A2;
    public Boolean A3;
    public boolean B2;
    public boolean B3;
    public voc C2;
    public an5 C3;
    public z6b D2;
    public View D3;
    public dc7 E2;
    public String F2;
    public TL_stars.TL_starGiftUnique G2;
    public boolean H2;
    public boolean I2;
    public boolean J2;
    public boolean K2;
    public boolean L2;
    public h4b M2;
    public boolean N2;
    public g3b O2;
    public boolean P2;
    public em9 Q2;
    public final long R1;
    public final int[] R2;
    public final h3b S1;
    public vc S2;
    public final d3b T1;
    public int T2;
    public final mo4 U1;
    public String U2;
    public final View V1;
    public final HashSet V2;
    public k45 W1;
    public final HashSet W2;
    public k45 X1;
    public fn9 X2;
    public final f3b Y1;
    public to2 Y2;
    public final r4b Z1;
    public boolean Z2;
    public final e3b a2;
    public v2b a3;
    public final od6 b2;
    public Float b3;
    public final jhe c2;
    public x3b c3;
    public final od6 d2;
    public ValueAnimator d3;
    public final w61 e2;
    public to2 e3;
    public final w61 f2;
    public boolean f3;
    public boolean g2;
    public TL_wallet.nftItem g3;
    public a45 h2;
    public erf h3;
    public final FrameLayout i2;
    public frf i3;
    public final od6 j2;
    public TL_wallet.walletTransaction j3;
    public final FrameLayout k2;
    public final LinearLayout k3;
    public final View l2;
    public final TextView l3;
    public final FrameLayout m2;
    public final TextView m3;
    public t4b n2;
    public View n3;
    public boolean o2;
    public y39 o3;
    public final e3b p2;
    public boolean p3;
    public final cc[] q2;
    public Boolean q3;
    public final View r2;
    public boolean r3;
    public final LinearLayout s2;
    public ArrayList s3;
    public final ki2 t2;
    public ArrayList t3;
    public final TextView u2;
    public ArrayList u3;
    public final LinearLayout v2;
    public boolean v3;
    public final ki2 w2;
    public shd w3;
    public boolean x2;
    public final to2[] x3;
    public final e3b y2;
    public final f1b y3;
    public final TextView z2;
    public int z3;

    public v4b(Context context, int i, long j, ule uleVar, View view) {
        super(context, (e) null, false, false, uleVar);
        this.o2 = false;
        this.R2 = new int[2];
        this.T2 = -1;
        this.U2 = "";
        this.V2 = new HashSet();
        this.W2 = new HashSet();
        this.c3 = new x3b(0, 0);
        this.f3 = true;
        this.x3 = new to2[1];
        this.y3 = new f1b(this, (byte) 15);
        this.B3 = true;
        this.a = i;
        this.R1 = j;
        this.t1 = Math.max(0.05f, nm.M(82.0f) / (nm.q.y + nm.m));
        this.w = true;
        this.b = new c3b((byte) 0, context, this);
        h3b h3bVar = new h3b(this, context);
        this.S1 = h3bVar;
        d3b d3bVar = new d3b(this, context);
        this.T1 = d3bVar;
        d3bVar.setAdapter(new ap0((byte) 8, context, this));
        G2();
        View view2 = new View(context);
        this.V1 = view2;
        int i2 = yle.b5;
        ane.h(i2, uleVar, view2);
        FrameLayout.LayoutParams e = euh.e(-1, 50, 80);
        int i3 = this.v0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(d3bVar, euh.e(-1, -1, ex7.D1));
        F(i2);
        nm.F2(this.m1);
        h3bVar.addView(this.m1, euh.e(-1, -1, ex7.D1));
        if (Build.VERSION.SDK_INT >= 26) {
            this.m1.setDefaultFocusHighlightEnabled(false);
        }
        e3b e3bVar = new e3b(this, context, (byte) 0);
        this.a2 = e3bVar;
        e3bVar.setOrientation(1);
        e3bVar.setPadding(nm.M(14.0f) + this.v0, nm.M(16.0f), nm.M(14.0f) + this.v0, nm.M(68.0f));
        h3bVar.addView(e3bVar, euh.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.k3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.l3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        eu2.t(textView, 1, 40.0f);
        int i4 = yle.xi;
        ane.X(textView, i4, uleVar);
        linearLayout.addView(textView, euh.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.m3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        ane.X(textView2, yle.t6, uleVar);
        linearLayout.addView(textView2, euh.t(-1, 20, 1, 0, 3, 0, 0));
        e3bVar.addView(linearLayout, euh.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        od6 od6Var = new od6(context, uleVar);
        this.b2 = od6Var;
        int i5 = yle.k5;
        ane.X(od6Var, i5, uleVar);
        od6Var.setTextSize(1, 12.0f);
        od6Var.setGravity(17);
        od6Var.setLineSpacing(nm.M(2.0f), 1.0f);
        ane.G(od6Var, yle.Rc, uleVar);
        od6Var.setDisablePaddingsOffsetY(true);
        e3bVar.addView(od6Var, euh.t(-2, -2, 1, 4, -2, 4, 16));
        od6Var.setVisibility(8);
        jhe jheVar = new jhe(context, uleVar);
        this.c2 = jheVar;
        e3bVar.addView(jheVar, euh.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        od6 od6Var2 = new od6(context, uleVar);
        this.d2 = od6Var2;
        ane.X(od6Var2, i5, uleVar);
        od6Var2.setTextSize(1, 12.0f);
        od6Var2.setGravity(17);
        od6Var2.setLineSpacing(nm.M(2.0f), 1.0f);
        ane.G(od6Var2, i4, uleVar);
        od6Var2.setDisablePaddingsOffsetY(true);
        od6Var2.setPadding(nm.M(5.0f), 0, nm.M(5.0f), 0);
        e3bVar.addView(od6Var2, euh.t(-2, -2, 1, 4, 2, 4, 8));
        od6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.v2 = linearLayout2;
        linearLayout2.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(12.0f), nm.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = yle.c6;
        qw9 W = yle.W(yle.u0(i6, uleVar), 21, 21);
        wme M = ane.M(i6);
        linearLayout2.setBackground(W);
        ane.j(linearLayout2, W, null, M, uleVar);
        ki2 ki2Var = new ki2(24, uleVar, context);
        this.w2 = ki2Var;
        int i7 = yle.b7;
        int i8 = yle.d7;
        int i9 = yle.e7;
        ki2Var.b(i7, i8, i9);
        ki2Var.setDrawUnchecked(true);
        ki2Var.a(false, false);
        ki2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(ki2Var, euh.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = yle.d5;
        ane.X(textView3, i10, uleVar);
        eu2.q(14.0f, 1, 2131750269, textView3, null);
        linearLayout2.addView(textView3, euh.t(-2, -2, 16, 9, 0, 0, 0));
        e3bVar.addView(linearLayout2, euh.t(-2, -2, 1, 0, -4, 0, 4));
        u0i.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new b1b(this, (byte) 27));
        linearLayout2.setVisibility(8);
        e3b e3bVar2 = new e3b(this, context, (byte) 1);
        this.p2 = e3bVar2;
        e3bVar2.setOrientation(1);
        e3bVar2.setPadding(nm.M(4.0f) + this.v0, nm.M(24.0f), nm.M(4.0f) + this.v0, nm.M(66.0f));
        h3bVar.addView(e3bVar2, euh.e(-1, -1, 55));
        cc[] ccVarArr = {r9, r7, r7};
        this.q2 = ccVarArr;
        cc ccVar = new cc(uleVar, context, false);
        ccVar.a(R.drawable.menu_feature_unique, fj6.M0(2131749731, null), fj6.M0(2131749234, null));
        e3bVar2.addView(ccVarArr[0], euh.o(-1, -2));
        cc ccVar2 = new cc(uleVar, context, false);
        ccVar2.a(R.drawable.menu_feature_tradable, fj6.M0(2131749725, null), fj6.M0(2131749232, null));
        e3bVar2.addView(ccVarArr[1], euh.o(-1, -2));
        cc ccVar3 = new cc(uleVar, context, false);
        ccVar3.a(R.drawable.menu_wear, fj6.M0(2131749229, null), fj6.M0(2131749230, null));
        e3bVar2.addView(ccVarArr[2], euh.o(-1, -2));
        View view3 = new View(context);
        this.r2 = view3;
        int i11 = yle.X6;
        ane.h(i11, uleVar, view3);
        e3bVar2.addView(view3, euh.n(1.0f / nm.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.s2 = linearLayout3;
        linearLayout3.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(12.0f), nm.M(8.0f));
        linearLayout3.setOrientation(0);
        qw9 W2 = yle.W(yle.u0(i6, uleVar), 6, 6);
        wme M2 = ane.M(i6);
        linearLayout3.setBackground(W2);
        ane.j(linearLayout3, W2, null, M2, uleVar);
        ki2 ki2Var2 = new ki2(24, uleVar, context);
        this.t2 = ki2Var2;
        ki2Var2.b(i7, i8, i9);
        ki2Var2.setDrawUnchecked(true);
        ki2Var2.a(false, false);
        ki2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(ki2Var2, euh.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.u2 = textView4;
        ane.X(textView4, i10, uleVar);
        eu2.q(14.0f, 1, 2131750277, textView4, null);
        linearLayout3.addView(textView4, euh.t(-2, -2, 16, 9, 0, 0, 0));
        e3bVar2.addView(linearLayout3, euh.t(-2, -2, 1, 0, 0, 0, 4));
        u0i.b(linearLayout3, 0.025f, 1.5f);
        e3b e3bVar3 = new e3b(this, context, (byte) 2);
        this.y2 = e3bVar3;
        e3bVar3.setOrientation(1);
        e3bVar3.setPadding(nm.M(4.0f) + this.v0, nm.M(20.0f), nm.M(4.0f) + this.v0, nm.M(66.0f));
        h3bVar.addView(e3bVar3, euh.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.z2 = textView5;
        ane.X(textView5, i10, uleVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(nm.o());
        e3bVar3.addView(textView5, euh.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        ane.X(textView6, i10, uleVar);
        textView6.setTextSize(1, 14.0f);
        y69.p(textView6, 17, null, 2131749700);
        e3bVar3.addView(textView6, euh.t(-1, -2, 7, 20, 6, 20, 24));
        cc ccVar4 = new cc(uleVar, context, false);
        ccVar4.a(R.drawable.menu_feature_unique, fj6.M0(2131749706, null), fj6.M0(2131749707, null));
        e3bVar3.addView(r6[0], euh.o(-1, -2));
        cc ccVar5 = new cc(uleVar, context, false);
        ccVar5.a(R.drawable.menu_feature_cover, fj6.M0(2131749704, null), fj6.M0(2131749705, null));
        e3bVar3.addView(r6[1], euh.o(-1, -2));
        cc ccVar6 = new cc(uleVar, context, false);
        cc[] ccVarArr2 = {ccVar4, ccVar5, ccVar6};
        ccVar6.a(R.drawable.menu_verification, fj6.M0(2131749702, null), fj6.M0(2131749703, null));
        e3bVar3.addView(ccVarArr2[2], euh.o(-1, -2));
        e3b e3bVar4 = new e3b(this, context, (byte) 3);
        this.A2 = e3bVar4;
        e3bVar4.setOrientation(1);
        e3bVar4.setPadding(nm.M(4.0f) + this.v0, nm.M(10.0f), nm.M(4.0f) + this.v0, nm.M(92.0f));
        h3bVar.addView(e3bVar4, euh.e(-1, -1, 55));
        cc ccVar7 = new cc(uleVar, context, false);
        ccVar7.a(R.drawable.menu_feature_unique, fj6.M0(2131749651, null), fj6.M0(2131749652, null));
        e3bVar4.addView(r7[0], euh.o(-1, -2));
        cc ccVar8 = new cc(uleVar, context, false);
        ccVar8.a(R.drawable.menu_random, fj6.M0(2131749649, null), fj6.M0(2131749650, null));
        e3bVar4.addView(r7[1], euh.o(-1, -2));
        cc ccVar9 = new cc(uleVar, context, false);
        cc[] ccVarArr3 = {ccVar7, ccVar8, ccVar9};
        ccVar9.a(R.drawable.menu_feature_affect, fj6.M0(2131749647, null), fj6.M0(2131749648, null));
        e3bVar4.addView(ccVarArr3[2], euh.o(-1, -2));
        e3bVar.setAlpha(1.0f);
        e3bVar2.setAlpha(0.0f);
        e3bVar3.setAlpha(0.0f);
        e3bVar4.setAlpha(0.0f);
        r4b r4bVar = new r4b(context, uleVar, new f1b(this, (byte) 16), new b1b(this, (byte) 28), new b1b(this, (byte) 29), new o2b(this, (byte) 0), new o2b(this, (byte) 1), new o2b(this, (byte) 2), new o2b(this, (byte) 3), new o2b(this, (byte) 4));
        this.Z1 = r4bVar;
        r4bVar.Q.c.setOnClickListener(new b1b(this, (byte) 24));
        int i12 = this.v0;
        r4bVar.setPadding(i12, 0, i12, 0);
        h3bVar.addView(r4bVar, euh.e(-1, -2, 55));
        lt ltVar = this.l1;
        this.I1 = true;
        ltVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i2 = frameLayout;
        ane.h(i2, uleVar, frameLayout);
        View view4 = new View(context);
        this.l2 = view4;
        ane.h(i11, uleVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, euh.a(-1.0f, 1.0f / nm.p, 55));
        w61 h = mob.h(24, uleVar, context, true);
        this.e2 = h;
        h.i(fj6.M0(2131747363, null), false, true);
        h.g(null, false);
        FrameLayout.LayoutParams d = euh.d(-1, 48.0f, ex7.D1, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = nm.M(14.0f) + this.v0;
        d.rightMargin = nm.M(14.0f) + this.v0;
        frameLayout.addView(h, d);
        h3bVar.addView(frameLayout, euh.e(-1, 72, 87));
        w61 w61Var = new w61(uleVar, context, true);
        w61Var.setRoundRadius(24);
        w61Var.e();
        this.f2 = w61Var;
        w61Var.i(fj6.M0(2131749601, null), false, true);
        w61Var.setVisibility(8);
        w61Var.setOnClickListener(new b1b(this, (byte) 25));
        FrameLayout.LayoutParams d2 = euh.d(-1, 48.0f, 55, 0.0f, 68.0f, 0.0f, 8.0f);
        d2.leftMargin = d.leftMargin;
        d2.rightMargin = d.rightMargin;
        frameLayout.addView(w61Var, d2);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.k2 = frameLayout2;
        ane.h(i2, uleVar, frameLayout2);
        od6 od6Var3 = new od6(context, null);
        this.j2 = od6Var3;
        od6Var3.setTextSize(1, 12.0f);
        ane.X(od6Var3, i4, uleVar);
        ane.G(od6Var3, i4, uleVar);
        od6Var3.setGravity(17);
        frameLayout2.addView(od6Var3, euh.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        h3bVar.addView(frameLayout2, euh.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.m1.setOnScrollListener(new aua(this, (byte) 3));
        linearLayout3.setOnClickListener(new b1b(this, (byte) 26));
        mo4 mo4Var = new mo4(context);
        this.U1 = mo4Var;
        h3bVar.addView(mo4Var, euh.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.m2 = frameLayout3;
        frameLayout3.setPadding(nm.M(6.0f) + this.v0, 0, nm.M(6.0f) + this.v0, 0);
        h3bVar.addView(frameLayout3, euh.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        nm.F2(this.n1);
        h3bVar.addView(this.n1, euh.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        f3b f3bVar = new f3b(context);
        this.Y1 = f3bVar;
        h3bVar.addView(f3bVar, euh.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        nm.o2(new fq9(f3bVar, (byte) 12), 12.0f, 12, arrayList);
    }

    public static boolean D1(int i, TL_stars.StarGift starGift) {
        if (!v38.p(starGift)) {
            return false;
        }
        ss ssVar = mk7.w1(i).r4;
        if (((TL_stars.TL_starGiftUnique) starGift).fixed_sale) {
            return false;
        }
        return !ssVar.s.f;
    }

    public static boolean F1(int i, long j) {
        return j >= 0 ? t9f.h(i).e() == j : qe2.w(5, mk7.w1(i).O0(Long.valueOf(-j)));
    }

    public static boolean G1(int i, long j) {
        if (j >= 0) {
            return t9f.h(i).e() == j;
        }
        bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
        return O0 != null && O0.creator;
    }

    public static boolean I1(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique == null) {
            return false;
        }
        ukc ukcVar = tL_starGiftUnique.owner_id;
        if (ukcVar == null) {
            ukcVar = tL_starGiftUnique.host_id;
        }
        long n = gj3.n(ukcVar);
        if (n == 0) {
            return false;
        }
        if (n > 0) {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(n));
            if (b2 != null) {
                TLRPC.EmojiStatus emojiStatus = b2.emoji_status;
                return (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus).collectible_id == tL_starGiftUnique.id;
            }
        } else {
            bxb O0 = mk7.w1(i).O0(Long.valueOf(-n));
            if (O0 != null) {
                TLRPC.EmojiStatus emojiStatus2 = O0.emoji_status;
                if ((emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) && ((TLRPC.TL_emojiStatusCollectible) emojiStatus2).collectible_id == tL_starGiftUnique.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow V0(jhe jheVar, String str, String str2, float f, float f2, ule uleVar) {
        if (!WalletEngine2.isValidAddress(str2)) {
            return jheVar.g(str, str2, null, null);
        }
        float M = nm.M(f);
        TextView y2bVar = new y2b(jheVar.getContext(), M);
        y2bVar.setTypeface(nm.r1("fonts/rmono.ttf"));
        int i = 0;
        y2bVar.setTextSize(0, M);
        y2bVar.setLineSpacing(nm.O(f2), 1.0f);
        ane.X(y2bVar, yle.A6, uleVar);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i2 = 0;
        while (i < str2.length()) {
            int i3 = i2 / 4;
            int i4 = i2 % 4;
            if (i2 > 0) {
                spannableStringBuilder.append((CharSequence) (i4 == 0 ? "\n" : " "));
            }
            int length = spannableStringBuilder.length();
            int i5 = i + 4;
            spannableStringBuilder.append((CharSequence) str2, i, Math.min(str2.length(), i5));
            if (((i3 + i4) & 1) == 1) {
                spannableStringBuilder.setSpan(new bt4(yle.s6, uleVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        y2bVar.setText(spannableStringBuilder);
        return jheVar.d(y2bVar, str);
    }

    public static void X0(jhe jheVar, xrc xrcVar) {
        String M0;
        if (xrcVar instanceof lsc) {
            M0 = fj6.M0(2131750267, null);
        } else if (xrcVar instanceof psc) {
            M0 = fj6.M0(2131750260, null);
        } else if (!(xrcVar instanceof jsc)) {
            return;
        } else {
            M0 = fj6.M0(2131750268, null);
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        jheVar.f(str, xrcVar.name, y1(xrcVar.rarity, numArr), null, numArr[0]);
    }

    public static void h2(e eVar) {
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        ai0 ai0Var = new ai0();
        ai0Var.a = true;
        T.showAsSheet(eVar, ai0Var);
    }

    public static SpannableStringBuilder k2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new to2(R.drawable.filled_understood, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new to2(R.drawable.filled_reactions, 0), 0, spannableString2.length(), 33);
        nm.N2(spannableStringBuilder, spannableString, "👌");
        nm.N2(spannableStringBuilder, spannableString2, "👍");
        return spannableStringBuilder;
    }

    public static boolean l1(voc vocVar, voc vocVar2) {
        if (vocVar == vocVar2) {
            return true;
        }
        if (vocVar == null) {
            return false;
        }
        TL_stars.StarGift starGift = vocVar.gift;
        TL_stars.StarGift starGift2 = vocVar2.gift;
        if (starGift != starGift2) {
            return ((starGift instanceof TL_stars.TL_starGiftUnique) && (starGift2 instanceof TL_stars.TL_starGiftUnique)) ? starGift.id == starGift2.id : (starGift instanceof TL_stars.TL_starGift) && (starGift2 instanceof TL_stars.TL_starGift) && starGift.id == starGift2.id && vocVar.date == vocVar2.date;
        }
        return true;
    }

    public static boolean m1(TL_stars.TL_starGiftUnique tL_starGiftUnique, TL_stars.TL_starGiftUnique tL_starGiftUnique2) {
        if (tL_starGiftUnique == tL_starGiftUnique2) {
            return true;
        }
        if (tL_starGiftUnique != null) {
            return tL_starGiftUnique.id == tL_starGiftUnique2.id || TextUtils.equals(tL_starGiftUnique.slug, tL_starGiftUnique2.slug);
        }
        return false;
    }

    public static String n1(int i) {
        Date date = new Date(i * 1000);
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(date);
        fj6 D0 = fj6.D0();
        return fj6.a0(null, null, 2131742094, (calendar.get(1) == calendar2.get(1) ? D0.p0() : D0.r0()).format(date), D0.o0().format(date));
    }

    public static String s1(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return (!(starGift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(starGift.title)) ? fj6.M0(2131750070, null) : starGift.title;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) starGift).title);
        sb.append(" #");
        return zt6.m(r3.num, ',', sb);
    }

    public static String y1(dsc dscVar, Integer[] numArr) {
        if (dscVar instanceof isc) {
            numArr[0] = -12539616;
            return fj6.M0(2131749308, null);
        }
        if (dscVar instanceof hsc) {
            numArr[0] = -15619394;
            return fj6.M0(2131749309, null);
        }
        if (dscVar instanceof fsc) {
            numArr[0] = -6988581;
            return fj6.M0(2131749311, null);
        }
        if (dscVar instanceof gsc) {
            numArr[0] = -4229632;
            return fj6.M0(2131749310, null);
        }
        if (!(dscVar instanceof esc)) {
            return "";
        }
        int i = ((esc) dscVar).permille;
        return i <= 0 ? "<0.1%" : dc.R0(i);
    }

    @Override // dz0
    public final boolean A() {
        if (this.c3.c(4) && this.Z1.Q.m0) {
            return false;
        }
        return this.f0;
    }

    public final TL_stars.TL_starGiftUnique A1() {
        TL_stars.StarGift q1 = q1();
        if (q1 instanceof TL_stars.TL_starGiftUnique) {
            return (TL_stars.TL_starGiftUnique) q1;
        }
        return null;
    }

    public final boolean A2() {
        if (!v38.p(A1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = fj6.M0(2131749784, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131749376, null);
        if (f1()) {
            alertDialog$Builder.j(fj6.M0(2131750312, null), new x1b(this, (byte) 2));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.j(fj6.M0(2131747363, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    @Override // dz0
    public final boolean B(MotionEvent motionEvent) {
        if (this.c3.c(4)) {
            boolean z = this.Z1.Q.m0;
        }
        return false;
    }

    public final boolean B1(boolean z) {
        return (w1(z) == null && x1(z) == null) ? false : true;
    }

    public final boolean B2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!nu8.B(tL_starGiftUnique) || TextUtils.isEmpty(tL_starGiftUnique.gift_address) || TextUtils.isEmpty(tL_starGiftUnique.owner_address) || v38.p(tL_starGiftUnique)) {
            return false;
        }
        c F = c.F(this.a);
        return c.b(tL_starGiftUnique.owner_address, F.A()) || F.D().c(tL_starGiftUnique.gift_address);
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        vc vcVar = new vc(this, (byte) 18);
        this.S2 = vcVar;
        return vcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, mc5 mc5Var) {
        a9e a9eVar;
        w9c t1 = t1();
        if (t1 == null) {
            if (mc5Var != null) {
                mc5Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (z) {
            fae faeVar = new fae();
            faeVar.keep_on_profile = this.B3;
            faeVar.stargift = t1;
            faeVar.tmp_password = bArr;
            a9eVar = faeVar;
        } else {
            a9e a9eVar2 = new a9e();
            a9eVar2.stargift = t1;
            a9eVar2.tmp_password = bArr;
            a9eVar = a9eVar2;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(a9eVar, new jk1(this, mc5Var, twoStepVerificationActivity, z));
    }

    public final void C2(boolean z, ze zeVar, e21 e21Var, Runnable runnable) {
        e21Var.d();
        t9f h = t9f.h(this.a);
        j7d j7dVar = h.y;
        if (j7dVar != null && j7dVar.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        j7d j7dVar2 = h.y;
        if (j7dVar2 == null) {
            Z1(z, e21Var, runnable);
        } else {
            C1(j7dVar2.tmp_password, null, z, new mc5(this, z, e21Var, runnable, zeVar));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D2(int i, boolean z, f18 f18Var) {
        int i2;
        an5 an5Var;
        h4b h4bVar;
        ValueAnimator valueAnimator = this.d3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.d3 = null;
        }
        r4b r4bVar = this.Z1;
        if (i != 1) {
            nm.r(r4bVar.t0);
        }
        if (!this.f3) {
            this.b3 = Float.valueOf(this.S1.b());
        }
        x3b x3bVar = this.c3;
        this.c3 = new x3b(x3bVar == null ? (byte) 0 : x3bVar.b, i);
        vc vcVar = this.S2;
        int finalHeight = r4bVar.getFinalHeight();
        int o1 = o1();
        if (this.c3.d(1)) {
            FrameLayout frameLayout = this.k2;
            if (frameLayout.getVisibility() == 0) {
                i2 = frameLayout.getMeasuredHeight();
                vcVar.K(finalHeight, o1 + i2);
                if (this.c3.b == 0 && (h4bVar = this.M2) != null) {
                    h4bVar.c();
                }
                x3b x3bVar2 = this.c3;
                e3b e3bVar = this.A2;
                e3b e3bVar2 = this.y2;
                e3b e3bVar3 = this.p2;
                e3b e3bVar4 = this.a2;
                if (z) {
                    x3bVar2.c = 1.0f;
                    O1();
                    e3bVar4.setVisibility(i == 0 ? 0 : 8);
                    e3bVar3.setVisibility(i == 1 ? 0 : 8);
                    e3bVar2.setVisibility(i == 2 ? 0 : 8);
                    e3bVar.setVisibility(i != 3 ? 8 : 0);
                    F2();
                    if (f18Var != null) {
                        f18Var.run();
                    }
                } else {
                    e3bVar4.setVisibility(x3bVar2.b(0) ? 0 : 8);
                    e3bVar3.setVisibility(this.c3.b(1) ? 0 : 8);
                    e3bVar2.setVisibility(this.c3.b(2) ? 0 : 8);
                    e3bVar.setVisibility(this.c3.b(3) ? 0 : 8);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.d3 = ofFloat;
                    ofFloat.addUpdateListener(new f8a(this, (byte) 16));
                    this.d3.addListener(new w2b(this, i, f18Var));
                    this.d3.setInterpolator(i63.h);
                    this.d3.setDuration(320L);
                    this.d3.start();
                    x3b x3bVar3 = this.c3;
                    cg0[] cg0VarArr = r4bVar.d;
                    byte b = x3bVar3.a;
                    byte b2 = x3bVar3.b;
                    if (b != b2) {
                        ic9 x = cg0VarArr[b].getImageReceiver().x();
                        ic9 x2 = cg0VarArr[b2].getImageReceiver().x();
                        if (x2 != null && x != null) {
                            x2.P(false, x.p());
                        }
                    }
                }
                an5Var = this.C3;
                if (an5Var == null) {
                    an5Var.f(true);
                    this.C3 = null;
                    return;
                }
                return;
            }
        }
        i2 = 0;
        vcVar.K(finalHeight, o1 + i2);
        if (this.c3.b == 0) {
            h4bVar.c();
        }
        x3b x3bVar22 = this.c3;
        e3b e3bVar5 = this.A2;
        e3b e3bVar22 = this.y2;
        e3b e3bVar32 = this.p2;
        e3b e3bVar42 = this.a2;
        if (z) {
        }
        an5Var = this.C3;
        if (an5Var == null) {
        }
    }

    @Override // d01
    public final int E0() {
        return nm.M(12.0f);
    }

    public final boolean E1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (tL_starGiftUnique != null && !TextUtils.isEmpty(tL_starGiftUnique.owner_address)) {
            c F = c.F(this.a);
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                ukc ukcVar = tL_starGiftUnique.host_id;
                return ukcVar != null && gj3.n(ukcVar) == t9f.h(this.a).e();
            }
            if (c.b(tL_starGiftUnique.owner_address, A) || F.D().c(tL_starGiftUnique.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final void E2(boolean z) {
        v4b v4bVar;
        int i;
        int i2;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        mk7.g1().edit().putInt("statusgiftpage", 3).apply();
        boolean I1 = I1(this.a, A1());
        boolean z2 = !I1;
        boolean I12 = I1(this.a, A1());
        w61 w61Var = this.e2;
        if (I12) {
            mk7.w1(this.a).z5(p1(), new TLRPC.TL_emojiStatusEmpty(), null, null);
            v4bVar = this;
        } else {
            long p1 = p1();
            if (p1 >= 0) {
                if (!t9f.h(this.a).p()) {
                    o41 P = i().P(R.raw.star_premium_2, nm.S2(fj6.M0(2131750303, null), -1, 2, new f1b(this, (byte) 7), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                mk7 w1 = mk7.w1(this.a);
                w61Var.setLoading(true);
                mk7.w1(this.a).I0().a(p1, new i3f((Object) this, (Object) w1, p1, (byte) 8));
                return;
            }
            v4bVar = this;
            TLRPC.TL_inputEmojiStatusCollectible tL_inputEmojiStatusCollectible = new TLRPC.TL_inputEmojiStatusCollectible();
            tL_inputEmojiStatusCollectible.collectible_id = A1.id;
            mk7.w1(v4bVar.a).z5(v4bVar.p1(), tL_inputEmojiStatusCollectible, A1, null);
        }
        r89 r89Var = v4bVar.Z1.M[1];
        if (I1) {
            i = R.drawable.filled_crown_on;
            i2 = 2131750305;
        } else {
            i = R.drawable.filled_crown_off;
            i2 = 2131750302;
        }
        r89Var.a(i, fj6.M0(i2, null), true);
        if (v4bVar.x2) {
            v4bVar.dismiss();
            return;
        }
        byte b = 16;
        f18 f18Var = new f18(v4bVar, z2, b);
        if (v4bVar.c3.c(0)) {
            f18Var.run();
        } else {
            v4bVar.D2(0, true, f18Var);
        }
        w61Var.i(fj6.M0(2131747363, null), !v4bVar.f3, true);
        w61Var.g(null, !v4bVar.f3);
        w61Var.setOnClickListener(new b1b(v4bVar, b));
    }

    @Override // d01
    public final CharSequence F0() {
        return this.U2;
    }

    public final void F2() {
        FrameLayout frameLayout = this.k2;
        int visibility = frameLayout.getVisibility();
        FrameLayout frameLayout2 = this.m2;
        FrameLayout frameLayout3 = this.i2;
        if (visibility != 0) {
            frameLayout3.setTranslationY(0.0f);
            frameLayout.setTranslationY(0.0f);
            frameLayout2.setTranslationY(0.0f);
        } else {
            frameLayout3.setTranslationY(this.c3.a(1) * (-frameLayout.getMeasuredHeight()));
            frameLayout.setTranslationY((1.0f - this.c3.a(1)) * frameLayout.getMeasuredHeight());
            frameLayout2.setTranslationY(this.c3.a(1) * (-frameLayout.getMeasuredHeight()));
        }
    }

    public final void G2() {
        boolean B1 = B1(false);
        d3b d3bVar = this.T1;
        d3bVar.setPosition(B1 ? 1 : 0);
        d3bVar.D(false);
        if (this.D2 == null || B1(true) || this.D2.e() >= this.D2.c()) {
            return;
        }
        this.D2.a();
    }

    public final boolean H1(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        if (!nu8.B(tL_starGiftUnique) || !v38.p(tL_starGiftUnique)) {
            return false;
        }
        if (tL_starGiftUnique.my_sale || this.g3 != null) {
            return true;
        }
        ukc ukcVar = tL_starGiftUnique.host_id;
        if (ukcVar == null || gj3.n(ukcVar) != t9f.h(this.a).e()) {
            return !TextUtils.isEmpty(tL_starGiftUnique.owner_address) && c.b(tL_starGiftUnique.owner_address, c.F(this.a).A());
        }
        return true;
    }

    public final void H2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        TL_wallet.nftItem nftitem = this.g3;
        LinearLayout linearLayout = this.v2;
        if (nftitem == null || A1 == null) {
            linearLayout.setVisibility(8);
            return;
        }
        this.b2.setVisibility(8);
        this.d2.setVisibility(8);
        linearLayout.setVisibility(0);
        this.w2.a(A1.host_id != null, linearLayout.isAttachedToWindow());
    }

    public final TL_wallet.nftItem I2() {
        TL_wallet.nftItem nftitem = this.g3;
        if (nftitem != null) {
            return nftitem;
        }
        TL_stars.TL_starGiftUnique A1 = A1();
        if (B2(A1)) {
            return c.F(this.a).g(A1);
        }
        return null;
    }

    public final void J1(djd djdVar) {
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) djdVar.gift;
        this.G2 = tL_starGiftUnique;
        o2(tL_starGiftUnique, false, null, null);
        super.show();
    }

    public final void K1(ze zeVar, dc7 dc7Var) {
        zeVar.dismiss();
        this.J2 = true;
        l2(dc7Var, null);
        super.show();
    }

    public final void L1(ze zeVar, voc vocVar) {
        if (vocVar != null) {
            zeVar.dismiss();
            this.L2 = true;
            m2(vocVar, null);
            super.show();
            return;
        }
        zeVar.dismiss();
        e T = LaunchActivity.T();
        if (T != null) {
            o41 Q = v41.b0(T).Q(R.raw.error, 36, fj6.M0(2131748158, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void M1(long j) {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (this.e2.U || A1 == null || D1(this.a, A1) || H1(A1)) {
            return;
        }
        if (v38.p(A1) && !mk7.w1(this.a).r4.D0.f) {
            e T = LaunchActivity.T();
            dismiss();
            if (T != null) {
                T.presentFragment(new wfe());
                return;
            }
            return;
        }
        if (v38.p(A1)) {
            if (this.G2 == null || !this.H2 || j == t9f.h(this.a).e()) {
                a1(A1, j, null, true, null);
                return;
            }
            g35 g35Var = new g35(getContext(), this.K0, A1, j);
            g35Var.E1 = new fp1((Object) this, (Object) g35Var, (Object) A1, j, (byte) 9);
            g35Var.show();
            return;
        }
        vk vkVar = A1.resale_ton_only ? vk.b : vk.a;
        if (this.G2 == null || !this.H2 || j == t9f.h(this.a).e()) {
            this.e2.setLoading(true);
            h7b.u(this.a, vkVar).E(A1, j, null, true, new q1b(this, null, vkVar, A1, j, null, true));
        } else {
            g35 g35Var2 = new g35(getContext(), this.K0, A1, j);
            g35Var2.E1 = new cq1(this, g35Var2, A1, j, vkVar, (byte) 3);
            g35Var2.show();
        }
    }

    public final void N1() {
        v2b v2bVar = this.a3;
        if (v2bVar != null && !v2bVar.L) {
            v2bVar.dismiss();
        }
        String u1 = u1();
        v2b v2bVar2 = new v2b(this, getContext(), u1, u1, this.K0);
        this.a3 = v2bVar2;
        v2bVar2.m2 = new hj8((Object) this, (byte) 21);
        v2bVar2.show();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0088, code lost:
    
        if (org.telegram.tgnet.TLObject.hasFlag(r8.flags, 65536) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00bb, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00aa, code lost:
    
        if (((ygc) r6).can_craft_at > 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b9, code lost:
    
        if (r6.can_craft_at > 0) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void O1() {
        TL_stars.TL_starGiftUnique A1;
        f3b f3bVar = this.Y1;
        h3b h3bVar = this.S1;
        this.a2.setAlpha(this.c3.a(0));
        this.p2.setAlpha(this.c3.a(1));
        this.y2.setAlpha(this.c3.a(2));
        this.A2.setAlpha(this.c3.a(3));
        FrameLayout frameLayout = this.i2;
        frameLayout.setAlpha(1.0f - this.c3.a(4));
        r4b r4bVar = this.Z1;
        r4bVar.d(this.c3);
        ImageView imageView = r4bVar.V;
        if (this.c3.c(0) && (A1 = A1()) != null && !A1.crafted) {
            if (mk7.w1(this.a).r4.D0.f) {
                TL_wallet.nftItem I2 = I2();
                c[] cVarArr = c.U;
                if (I2 != null) {
                    TL_stars.StarGift starGift = I2.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        if (!starGift.crafted) {
                        }
                    }
                }
            }
            if (G1(this.a, gj3.n(A1.owner_id))) {
                dc7 dc7Var = this.E2;
                if (dc7Var != null) {
                    TLRPC.Message message = dc7Var.k;
                    if (message != null) {
                        aec aecVar = message.action;
                        if (aecVar instanceof ygc) {
                        }
                    }
                } else {
                    voc vocVar = this.C2;
                    if (vocVar != null) {
                        if (vocVar.gift instanceof TL_stars.TL_starGiftUnique) {
                        }
                    }
                }
                imageView.setVisibility(r6);
                f3bVar.setAlpha(this.c3.a(0) * Utilities.l(nm.B1(h3bVar.b() - f3bVar.getHeight(), 0.0f, nm.M(32.0f))));
                h3bVar.c();
                h3bVar.invalidate();
                frameLayout.setVisibility(this.c3.c(4) ? 8 : 0);
                F2();
            }
        }
        int i = 8;
        imageView.setVisibility(i);
        f3bVar.setAlpha(this.c3.a(0) * Utilities.l(nm.B1(h3bVar.b() - f3bVar.getHeight(), 0.0f, nm.M(32.0f))));
        h3bVar.c();
        h3bVar.invalidate();
        frameLayout.setVisibility(this.c3.c(4) ? 8 : 0);
        F2();
    }

    public final void P1(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        int i;
        if (getContext() == null) {
            return;
        }
        if (tL_error == null) {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
            }
            v41.c0("NULL_ERROR");
            return;
        }
        byte b = 0;
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new rnd(), new d1b(this, twoStepVerificationActivity, z, b), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(tL_error.text) || "WALLET_UNAVAILABLE".equals(tL_error.text))) {
                v38.v(getContext(), this.a, this.K0, null, tL_error.text, null);
                return;
            }
            String str = tL_error.text;
            if (str == null || !str.startsWith("FLOOD_WAIT")) {
                v41.e0(tL_error);
                return;
            } else {
                mob.w(null, 2131750605, v41.Y(), null);
                return;
            }
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.B0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = fj6.M0(2131749766, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setPadding(nm.M(24.0f), nm.M(2.0f), nm.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(getContext());
        int i2 = yle.d5;
        ane.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((fj6.a0 ? 5 : 3) | 48);
        textView.setText(nm.X2(fj6.M0(2131749770, null)));
        linearLayout.addView(textView, euh.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(fj6.a0 ? nm.M(11.0f) : 0, nm.M(9.0f), fj6.a0 ? 0 : nm.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ane.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(getContext());
        ane.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((fj6.a0 ? 5 : 3) | 48);
        textView2.setText(nm.X2(fj6.M0(2131749769, null)));
        if (fj6.a0) {
            linearLayout2.addView(textView2, euh.o(-1, -2));
            linearLayout2.addView(imageView, euh.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, euh.o(-2, -2));
            linearLayout2.addView(textView2, euh.o(-1, -2));
        }
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setOrientation(0);
        linearLayout.addView(linearLayout3, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(fj6.a0 ? nm.M(11.0f) : 0, nm.M(9.0f), fj6.a0 ? 0 : nm.M(11.0f), 0);
        ane.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(getContext());
        ane.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((fj6.a0 ? 5 : 3) | 48);
        textView3.setText(nm.X2(fj6.M0(2131749768, null)));
        if (fj6.a0) {
            linearLayout3.addView(textView3, euh.o(-1, -2));
            i = 5;
            linearLayout3.addView(imageView2, euh.r(-2, -2, 5));
        } else {
            i = 5;
            linearLayout3.addView(imageView2, euh.o(-2, -2));
            linearLayout3.addView(textView3, euh.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(fj6.M0(2131749765, null), new xha(this, (byte) 17));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        } else {
            TextView textView4 = new TextView(getContext());
            ane.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            y69.p(textView4, (fj6.a0 ? i : 3) | 48, null, 2131749767);
            linearLayout.addView(textView4, euh.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(fj6.M0(2131747363, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(zeVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    @Override // d01
    public final boolean Q0() {
        return false;
    }

    public final void Q1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        if (!v38.B(A1)) {
            l9b.r1(getContext(), this.a, A1, new s2b(this, A1, (byte) 2), this.K0);
        } else if (f1()) {
            V1();
        } else {
            v38.v(getContext(), this.a, this.K0, i(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(A1.fixed_sale));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ef A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R1() {
        int i;
        CharSequence V;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        long j;
        String str;
        String str2;
        ArrayList arrayList;
        String str3;
        long j2;
        String str4;
        TL_wallet.nftItem nftitem;
        String str5;
        erf erfVar = this.h3;
        if (erfVar != null) {
            i = ((e) erfVar.c).currentAccount;
            if (!auf.G(i, erfVar.a.slug)) {
                erf erfVar2 = this.h3;
                auf aufVar = erfVar2.c.s0;
                if (aufVar == null || (nftitem = erfVar2.b) == null || (str5 = nftitem.address) == null || !str5.equals(aufVar.T0)) {
                    Context context = getContext();
                    int i2 = this.a;
                    v41 i3 = i();
                    ule uleVar = this.K0;
                    TL_stars.TL_starGiftUnique A1 = A1();
                    ArrayList arrayList2 = new ArrayList((Set) mk7.w1(i2).r4.G0.g);
                    if (arrayList2.isEmpty()) {
                        return;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    boolean z = 0;
                    int i4 = 0;
                    while (i4 < size) {
                        int i5 = i4 + 1;
                        String str6 = (String) arrayList2.get(i4);
                        String str7 = "[^\\p{L}\\p{N}]";
                        String replaceAll = str6.replaceAll("[^\\p{L}\\p{N}]", "");
                        Locale locale = Locale.ROOT;
                        String lowerCase = replaceAll.toLowerCase(locale);
                        if (A1 == null || (str4 = A1.title) == null || !lowerCase.equals(str4.replaceAll("[^\\p{L}\\p{N}]", "").toLowerCase(locale))) {
                            h7b v = h7b.v(i2, z);
                            v.U();
                            ArrayList arrayList4 = v.H;
                            int size2 = arrayList4.size();
                            ArrayList arrayList5 = arrayList4;
                            int i6 = z;
                            while (i6 < size2) {
                                Object obj = arrayList5.get(i6);
                                int i7 = i6 + 1;
                                tL_starGiftUnique = A1;
                                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                                if (starGift != null) {
                                    arrayList = arrayList5;
                                    String str8 = starGift.title;
                                    if (str8 != null) {
                                        str2 = str7;
                                        if (lowerCase.equals(str8.replaceAll(str7, "").toLowerCase(Locale.ROOT))) {
                                            str3 = starGift.title;
                                            j2 = starGift.id;
                                        }
                                    } else {
                                        str2 = str7;
                                    }
                                } else {
                                    str2 = str7;
                                    arrayList = arrayList5;
                                }
                                arrayList5 = arrayList;
                                A1 = tL_starGiftUnique;
                                str7 = str2;
                                i6 = i7;
                            }
                            tL_starGiftUnique = A1;
                            j = 0;
                            str = null;
                            if (str != null) {
                                str = str6.replaceAll("(?<=[a-z0-9])(?=[A-Z])", " ");
                            }
                            String str9 = str;
                            SpannableString spannableString = new SpannableString(str9);
                            spannableString.setSpan(new x2b(new boolean[1], i2, context, uleVar, j, str9, str6), 0, spannableString.length(), 33);
                            arrayList3.add(spannableString);
                            z = 0;
                            i4 = i5;
                            A1 = tL_starGiftUnique;
                        } else {
                            str3 = A1.title;
                            j2 = A1.gift_id;
                            tL_starGiftUnique = A1;
                        }
                        str = str3;
                        j = j2;
                        if (str != null) {
                        }
                        String str92 = str;
                        SpannableString spannableString2 = new SpannableString(str92);
                        spannableString2.setSpan(new x2b(new boolean[1], i2, context, uleVar, j, str92, str6), 0, spannableString2.length(), 33);
                        arrayList3.add(spannableString2);
                        z = 0;
                        i4 = i5;
                        A1 = tL_starGiftUnique;
                    }
                    int i8 = z;
                    if (arrayList3.size() == 1) {
                        Object[] objArr = new Object[1];
                        objArr[i8] = arrayList3.get(i8);
                        V = fj6.V(null, null, 2131742514, objArr);
                    } else {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        int i9 = 0;
                        for (int i10 = 1; i9 < arrayList3.size() - i10; i10 = 1) {
                            if (i9 > 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            spannableStringBuilder.append((CharSequence) arrayList3.get(i9));
                            i9++;
                        }
                        V = fj6.V(null, null, 2131742515, spannableStringBuilder, h50.g(1, arrayList3));
                    }
                    o41 M = i3.M(context.getResources().getDrawable(R.drawable.filled_card_color_28).mutate(), V);
                    t31 t31Var = M.e;
                    if (t31Var instanceof v31) {
                        TextView textView = ((v31) t31Var).b;
                        textView.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        textView.setEllipsize(null);
                    }
                    M.j();
                    return;
                }
            }
            erf erfVar3 = this.h3;
            dismiss();
            Objects.requireNonNull(erfVar3);
            nm.i3(new qwa((Object) erfVar3, (byte) 3), 250L);
        }
    }

    public final void S1() {
        if (t9f.h(this.a).p() && (I1(this.a, A1()) || this.Z2)) {
            E2(false);
            return;
        }
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        ukc ukcVar = A1.owner_id;
        if (ukcVar == null) {
            ukcVar = A1.host_id;
        }
        long n = gj3.n(ukcVar);
        StringBuilder sb = new StringBuilder();
        sb.append(A1.title);
        sb.append(" #");
        this.z2.setText(fj6.a0(null, null, 2131749699, zt6.m(A1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131749701, null));
        if (!t9f.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            to2 to2Var = this.Y2;
            if (to2Var == null) {
                to2Var = new to2(R.drawable.msg_mini_lock3, 0);
                this.Y2 = to2Var;
            }
            spannableStringBuilder.setSpan(to2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        w61 w61Var = this.e2;
        w61Var.i(spannableStringBuilder, true, true);
        w61Var.g(null, true);
        w61Var.setOnClickListener(new b1b(this, (byte) 13));
        this.Z1.setWearPreview(mk7.w1(this.a).f2(n));
        D2(2, true, null);
    }

    public final void T1(boolean z) {
        int i;
        dc7 dc7Var = this.E2;
        int i2 = 0;
        if (dc7Var != null) {
            TLRPC.Message message = dc7Var.k;
            if (message != null) {
                aec aecVar = message.action;
                if (aecVar instanceof ygc) {
                    i = ((ygc) aecVar).can_craft_at;
                }
            }
            i = 0;
        } else {
            voc vocVar = this.C2;
            if (vocVar != null) {
                i = vocVar.can_craft_at;
            }
            i = 0;
        }
        byte b = 1;
        if (i > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            alertDialog$Builder.a.V = fj6.M0(2131749643, null);
            alertDialog$Builder.a.X = fj6.a0(null, null, 2131749644, fj6.x(i, true));
            h50.v(null, 2131747363, alertDialog$Builder, null);
            return;
        }
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(A1.gift_address) && !mk7.w1(this.a).r4.z.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.K0, getContext());
            alertDialog$Builder2.a.V = fj6.M0(2131749658, null);
            alertDialog$Builder2.a.X = fj6.M0(2131749659, null);
            h50.v(null, 2131747363, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.Z1.Q.b(this.a, A1.gift_id, A1.getDocument(), A1.title);
            if (c1()) {
                u3b u3bVar = this.Z1.Q;
                TL_stars.TL_starGiftUnique A12 = A1();
                if (A12 == null) {
                    u3bVar.getClass();
                } else {
                    while (true) {
                        s3b[] s3bVarArr = u3bVar.n;
                        if (i2 >= s3bVarArr.length) {
                            break;
                        }
                        s3b s3bVar = s3bVarArr[i2];
                        TL_stars.StarGift starGift = s3bVar.r;
                        if (starGift == null) {
                            starGift = null;
                        }
                        if (starGift == null) {
                            s3bVar.a(A12, true);
                            break;
                        }
                        i2++;
                    }
                    u3bVar.e(true);
                }
            }
        }
        this.Z1.Q.setOnCraft(new n1b(this, b));
        if (this.X2 == null) {
            fn9 fn9Var = new fn9(this.a, A1.gift_id);
            this.X2 = fn9Var;
            fn9Var.a();
        }
        this.Z1.Q.setOnAddGift(new s2b(this, A1, b));
        this.Z1.Q.setOnClose(new p2b(this, b));
        this.Z1.Q.setOnPendingTap(new p2b(this, (byte) 2));
        D2(4, true, null);
    }

    public final v41 U0() {
        uy0 uy0Var = this.c;
        o41.a(uy0Var, new b3b(this, uy0Var));
        return new v41(uy0Var, this.K0);
    }

    public final void U1(long j) {
        byte b = 0;
        if (j <= 0 || !faf.c(mk7.w1(this.a).c2(j))) {
            new x45(getContext(), this.a, j, null, new i1b(this, b)).show();
        } else {
            i().Q(R.raw.error, 36, nm.X2(fj6.a0(null, null, 2131743157, gj3.s(j)))).k(false);
        }
    }

    public final void V1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        byte b = 0;
        if (A1 == null || !A1.fixed_sale) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            String M0 = fj6.M0(2131750142, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131749515, null);
            alertDialog$Builder.j(fj6.M0(2131750312, null), new x1b(this, b));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            alertDialog$Builder.o();
            return;
        }
        if (f1()) {
            b48 b48Var = new b48(this.a, this.K0, new r1b(this, r5, A1, (byte) 1), getContext());
            b48[] b48VarArr = {b48Var};
            vk vkVar = vk.b;
            long j = A1.getResellAmount(vkVar).b;
            b48Var.t1 = true;
            b48Var.u1 = j;
            b48Var.q1.setText(fj6.M0(2131750142, null));
            if (j > 0) {
                String b2 = uk.j(j, vkVar).b();
                EditTextBoldCursor editTextBoldCursor = b48Var.m1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                b48Var.v1 = true;
                editTextBoldCursor.setText(b2);
                b48Var.v1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            b48Var.z0(b48Var.r1);
            b48VarArr[0].show();
        }
    }

    public final void W0(xrc xrcVar) {
        String M0;
        char c;
        h4b h4bVar;
        Runnable runnable;
        Runnable p1bVar;
        byte b = 0;
        if (xrcVar instanceof lsc) {
            M0 = fj6.M0(2131750267, null);
            c = 2;
        } else if (xrcVar instanceof psc) {
            M0 = fj6.M0(2131750260, null);
            c = 1;
        } else {
            if (!(xrcVar instanceof jsc)) {
                return;
            }
            M0 = fj6.M0(2131750268, null);
            c = 0;
        }
        if (this.N2 || ((h4bVar = this.M2) != null && h4bVar.o)) {
            m4b m4bVar = new m4b(getContext(), this.K0, new n1b(this, b));
            TableRow tableRow = new TableRow(getContext());
            TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
            jhe jheVar = this.c2;
            tableRow.addView(new ihe(jheVar, M0), layoutParams);
            tableRow.addView(new ghe(jheVar, m4bVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
            jheVar.addView(tableRow);
            h4b h4bVar2 = this.M2;
            if (h4bVar2 != null) {
                if (c == 0) {
                    h4bVar2.d = m4bVar;
                }
                if (c == 1) {
                    h4bVar2.c = m4bVar;
                }
                if (c == 2) {
                    h4bVar2.b = m4bVar;
                    return;
                }
                return;
            }
            return;
        }
        boolean[] zArr = new boolean[1];
        s61[] s61VarArr = new s61[1];
        Integer[] numArr = new Integer[1];
        String y1 = y1(xrcVar.rarity, numArr);
        boolean z = this.Q2 != null && (q1() instanceof TL_stars.TL_starGiftUnique);
        if (z) {
            p1bVar = new o1b(this, xrcVar, b);
        } else {
            if (!(xrcVar.rarity instanceof esc)) {
                runnable = null;
                TableRow f = this.c2.f(M0, xrcVar.name, y1, runnable, numArr[0]);
                s61VarArr[0] = (s61) ((ghe) f.getChildAt(1)).getChildAt(0);
                if (z || f.getChildCount() < 2) {
                }
                View childAt = f.getChildAt(1);
                if (childAt instanceof ghe) {
                    ghe gheVar = (ghe) childAt;
                    if (gheVar.getChildCount() > 0 && (gheVar.getChildAt(0) instanceof TextView)) {
                        TextView textView = (TextView) gheVar.getChildAt(0);
                        if (textView.getText() instanceof Spanned) {
                            for (t61 t61Var : (t61[]) ((Spanned) textView.getText()).getSpans(0, textView.length(), t61.class)) {
                                t61Var.n = nm.M(1.0f);
                                int u0 = yle.u0(yle.C6, this.K0);
                                Integer num = t61Var.f;
                                if (num == null) {
                                    num = Integer.valueOf(u0);
                                    t61Var.f = num;
                                }
                                t61Var.h = num.intValue() == u0 ? 0.12f : 0.14f;
                            }
                            textView.setText(textView.getText());
                        }
                        textView.setSingleLine(true);
                        textView.setMaxLines(1);
                        textView.setEllipsize(null);
                        textView.addOnLayoutChangeListener(new g2b(textView, textView.getText(), b));
                    }
                }
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), nm.M(25.0f) + viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                    viewGroup.setClipToPadding(false);
                    u91 u91Var = new u91(getContext(), yle.u0(yle.C6, this.K0));
                    u91Var.setContentDescription(fj6.M0(2131749611, null));
                    u91Var.setOnClickListener(new yka(f, (byte) 8));
                    u0i.b(u91Var, 0.15f, 1.5f);
                    viewGroup.addView(u91Var, euh.d(36, 36.0f, 21, 0.0f, -9.0f, -34.5f, -9.0f));
                }
                f.setBackground(null);
                f.setClickable(true);
                f.setOnClickListener(new ko3(runnable, (byte) 10));
                return;
            }
            p1bVar = new p1b(this, zArr, xrcVar, s61VarArr, (byte) 0);
        }
        runnable = p1bVar;
        TableRow f2 = this.c2.f(M0, xrcVar.name, y1, runnable, numArr[0]);
        s61VarArr[0] = (s61) ((ghe) f2.getChildAt(1)).getChildAt(0);
        if (z) {
        }
    }

    public final void W1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (f1()) {
            b48[] b48VarArr = new b48[1];
            b48VarArr[0] = new b48(this.a, this.K0, new r1b(this, b48VarArr, A1, (byte) 0), getContext());
            ss ssVar = mk7.w1(this.a).r4;
            b48 b48Var = b48VarArr[0];
            boolean z = (A1 == null || !A1.onchain_sale) ? ssVar.t.f : A1.fixed_sale;
            b48Var.w1 = z;
            if (!b48Var.t1) {
                b48Var.q1.setText(fj6.M0(z ? 2131749390 : 2131749377, null));
            }
            b48Var.z0(b48Var.r1);
            b48VarArr[0].show();
        }
    }

    public final void X1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (f1()) {
            Context context = getContext();
            int i = this.a;
            ule uleVar = this.K0;
            w61 w61Var = this.e2;
            Objects.requireNonNull(w61Var);
            byte b = 8;
            mc7 mc7Var = new mc7(w61Var, b);
            v41 i2 = i();
            f1b f1bVar = new f1b(this, b);
            HashMap hashMap = v38.a;
            if (A1 == null || TextUtils.isEmpty(A1.slug)) {
                return;
            }
            q7e q7eVar = new q7e();
            q7eVar.slug = A1.slug;
            v38.s(context, i, q7eVar, Boolean.valueOf(A1.fixed_sale), uleVar, mc7Var, i2, new vc5(A1, context, i, uleVar, v38.j(A1), f1bVar), null);
        }
    }

    public final void Y0(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        ule uleVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ane.s(imageView, i3, uleVar, mode);
        linearLayout.addView(imageView, euh.t(i2, i2, 16, i2 < 15 ? 1 : 0, 0, i2 < 15 ? 1 : 0, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i4 = yle.l5;
        ane.X(textView, i4, this.K0);
        textView.setText(str);
        linearLayout.addView(textView, euh.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.msg_mini_topicarrow);
            ane.s(imageView2, i4, this.K0, mode);
            linearLayout.addView(imageView2, euh.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void Y1(long j) {
        an5 an5Var = this.C3;
        if (an5Var != null) {
            an5Var.f(true);
            this.C3 = null;
        }
        dismiss();
        e T = LaunchActivity.T();
        if (T == null || faf.C(j)) {
            return;
        }
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
            if (j == t9f.h(this.a).e()) {
                bundle.putBoolean("my_profile", true);
            }
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putBoolean("open_gifts", true);
        T.presentFragment(new ProfileActivity(bundle, null));
    }

    public final void Z0(w9c w9cVar, y1d y1dVar, Runnable runnable) {
        TLRPC.Message message;
        TL_stars.StarGift starGift;
        if (y1dVar == null) {
            h7b.v(this.a, false).M(p1());
            dismiss();
            return;
        }
        rvc rvcVar = y1dVar.update;
        if (rvcVar instanceof zyc) {
            message = ((zyc) rvcVar).message;
        } else {
            if (y1dVar.updates != null) {
                for (int i = 0; i < y1dVar.updates.size(); i++) {
                    rvc rvcVar2 = y1dVar.updates.get(i);
                    if (rvcVar2 instanceof zyc) {
                        message = ((zyc) rvcVar2).message;
                        break;
                    }
                }
            }
            message = null;
        }
        if (message == null) {
            h7b.v(this.a, false).M(p1());
            dismiss();
            return;
        }
        voc vocVar = this.C2;
        if (vocVar != null && (!(w9cVar instanceof z9c) ? !(!(w9cVar instanceof x9c) ? !(w9cVar instanceof y9c) || (starGift = vocVar.gift) == null || !TextUtils.equals(starGift.slug, ((y9c) w9cVar).slug) : vocVar.saved_id != ((x9c) w9cVar).saved_id) : vocVar.msg_id == ((z9c) w9cVar).msg_id)) {
            aec aecVar = message.action;
            if (aecVar instanceof ygc) {
                this.N2 = true;
                ygc ygcVar = (ygc) aecVar;
                voc vocVar2 = this.C2;
                vocVar2.gift = ygcVar.gift;
                int i2 = vocVar2.flags | 8;
                vocVar2.msg_id = message.id;
                vocVar2.flags = i2 & (-2049);
                vocVar2.saved_id = 0L;
                vocVar2.unsaved = !ygcVar.saved;
                vocVar2.refunded = ygcVar.refunded;
                vocVar2.can_upgrade = false;
                vocVar2.can_resell_at = ygcVar.can_resell_at;
                vocVar2.can_transfer_at = ygcVar.can_transfer_at;
                vocVar2.can_export_at = ygcVar.can_export_at;
                m2(vocVar2, this.D2);
                this.s3 = null;
                this.N2 = false;
                z6b z6bVar = this.D2;
                if (z6bVar != null) {
                    z6bVar.d();
                } else {
                    h7b.v(this.a, false).M(this.R1);
                }
                nm.h3(runnable);
                return;
            }
        }
        if (this.D2 == null) {
            h7b.v(this.a, false).M(p1());
        }
        this.N2 = true;
        this.C2 = null;
        this.B2 = false;
        dc7 dc7Var = new dc7(this.a, message, false, false);
        dc7Var.b6();
        l2(dc7Var, this.D2);
        this.s3 = null;
        this.N2 = false;
        nm.h3(runnable);
    }

    public final void Z1(boolean z, e21 e21Var, Runnable runnable) {
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        byte b = z ? (byte) 3 : (byte) 2;
        ii iiVar = new ii((Object) this, (Object) twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.c0 = b;
        twoStepVerificationActivity.e0 = iiVar;
        twoStepVerificationActivity.d0 = r1();
        twoStepVerificationActivity.F0(new uka(this, runnable, e21Var, twoStepVerificationActivity));
    }

    public final void a1(TL_stars.TL_starGiftUnique tL_starGiftUnique, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, g35 g35Var) {
        v41 i;
        z6b z6bVar = this.D2;
        if (g35Var != null) {
            uy0 uy0Var = g35Var.c;
            nm.x1(uy0Var.findFocus());
            i = new v41(uy0Var, this.K0);
        } else {
            i = i();
        }
        byte b = 0;
        v38.d(getContext(), this.a, tL_starGiftUnique, j, tL_textWithEntities, !z, this.K0, new u1b(this, g35Var, b), i, new v1b(this, g35Var, b), new w1b(z6bVar, tL_starGiftUnique, b), null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a2() {
        int i;
        TLRPC.Message message;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        int i2;
        int i3;
        TLRPC.Message message2;
        TLRPC.Message message3;
        an5 an5Var = this.C3;
        if (an5Var != null) {
            an5Var.f(true);
            this.C3 = null;
        }
        if (A2()) {
            return;
        }
        dc7 dc7Var = this.E2;
        if (dc7Var != null && (message3 = dc7Var.k) != null) {
            aec aecVar = message3.action;
            if (aecVar instanceof ygc) {
                i = ((ygc) aecVar).can_transfer_at;
                if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                    Context context = getContext();
                    dc7 dc7Var2 = this.E2;
                    if (dc7Var2 != null && (message2 = dc7Var2.k) != null) {
                        aec aecVar2 = message2.action;
                        if (aecVar2 instanceof ygc) {
                            i3 = ((ygc) aecVar2).can_transfer_at;
                            z2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
                            return;
                        }
                    }
                    voc vocVar = this.C2;
                    i3 = vocVar != null ? vocVar.can_transfer_at : 0;
                    z2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
                    return;
                }
                voc vocVar2 = this.C2;
                if (vocVar2 != null) {
                    TL_stars.StarGift starGift = vocVar2.gift;
                    if (starGift instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                        i2 = vocVar2.can_export_at;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                        int e = currentTime <= i2 ? 0 : y69.e(Math.max(0, i2 - currentTime), 86400.0f, 1);
                        y35 y35Var = new y35();
                        y35Var.a = fj6.M0(2131749780, null);
                        y35Var.c = true;
                        y35Var.d = e;
                        y35Var.e = new zh(this, currentTime, i2, e, r8, tL_starGiftUnique2);
                        Context context2 = getContext();
                        int i4 = this.a;
                        a45 a45Var = new a45(context2, i4, false, ml0.a(i4).b(), null, y35Var, this.K0);
                        a45[] a45VarArr = {a45Var};
                        a45Var.show();
                        return;
                    }
                }
                dc7 dc7Var3 = this.E2;
                if (dc7Var3 == null || (message = dc7Var3.k) == null) {
                    return;
                }
                aec aecVar3 = message.action;
                if (aecVar3 instanceof ygc) {
                    ygc ygcVar = (ygc) aecVar3;
                    TL_stars.StarGift starGift2 = ygcVar.gift;
                    if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                        tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift2;
                        i2 = ygcVar.can_export_at;
                        TL_stars.TL_starGiftUnique tL_starGiftUnique22 = tL_starGiftUnique;
                        int currentTime2 = ConnectionsManager.getInstance(this.a).getCurrentTime();
                        if (currentTime2 <= i2) {
                        }
                        y35 y35Var2 = new y35();
                        y35Var2.a = fj6.M0(2131749780, null);
                        y35Var2.c = true;
                        y35Var2.d = e;
                        y35Var2.e = new zh(this, currentTime2, i2, e, a45VarArr, tL_starGiftUnique22);
                        Context context22 = getContext();
                        int i42 = this.a;
                        a45 a45Var2 = new a45(context22, i42, false, ml0.a(i42).b(), null, y35Var2, this.K0);
                        a45[] a45VarArr2 = {a45Var2};
                        a45Var2.show();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        voc vocVar3 = this.C2;
        i = vocVar3 != null ? vocVar3.can_transfer_at : 0;
        if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
        }
    }

    public final boolean b1() {
        ukc ukcVar;
        if (t1() == null) {
            return false;
        }
        dc7 dc7Var = this.E2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (dc7Var != null) {
            aec aecVar = dc7Var.k.action;
            if (aecVar instanceof ugc) {
                ugc ugcVar = (ugc) aecVar;
                return ((!(ugcVar.peer != null) && (!dc7Var.c4() || ((dc7.E0(this.E2.k) > t9f.h(this.a).e() ? 1 : (dc7.E0(this.E2.k) == t9f.h(this.a).e() ? 0 : -1)) == 0))) || ((ukcVar = ugcVar.peer) != null && G1(this.a, gj3.n(ukcVar)))) && !ugcVar.converted && ugcVar.convert_stars > 0 && ((int) mk7.w1(this.a).r4.N3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.E2.k.date) > 0;
            }
        } else {
            voc vocVar = this.C2;
            if (vocVar != null) {
                int g = ((int) mk7.w1(this.a).r4.N3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - vocVar.date);
                int i = this.a;
                long j = this.R1;
                if (G1(i, j)) {
                    int i2 = this.C2.flags;
                    if (((j < 0 ? 2048 : 8) & i2) != 0 && (i2 & 16) != 0 && (i2 & 2) != 0 && g > 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b2(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, ubf ubfVar) {
        String str;
        bxb bxbVar;
        SpannableStringBuilder X2;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        int i = this.a;
        if (j >= 0) {
            k2d b2 = mk7.w1(i).b2(Long.valueOf(j));
            str = faf.l(b2);
            bxbVar = b2;
        } else {
            bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
            if (O0 == null) {
                str = "";
                bxbVar = O0;
            } else {
                str = O0.title;
                bxbVar = O0;
            }
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(new w3b(getContext(), A1, bxbVar), euh.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        ane.X(textView, yle.d5, this.K0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            X2 = spannableStringBuilder;
        } else {
            X2 = nm.X2(j2 > 0 ? fj6.K("Gift2TransferPriceText", (int) j2, ',', r1(), gj3.s(j)) : fj6.a0(null, null, 2131749779, r1(), str));
        }
        textView.setText(X2);
        linearLayout.addView(textView, euh.t(-1, -2, 48, 24, 4, 24, 4));
        jhe jheVar = new jhe(getContext(), this.K0);
        X0(jheVar, h7b.i(A1.attributes, lsc.class));
        X0(jheVar, h7b.i(A1.attributes, jsc.class));
        X0(jheVar, h7b.i(A1.attributes, psc.class));
        if (!TextUtils.isEmpty(A1.slug) && (A1.flags & 256) != 0) {
            ck0.h();
            jheVar.g(fj6.M0(2131749251, null), h50.i("~", ck0.f(A1.value_currency, ck0.h().g(A1.value_currency), A1.value_amount, true)), null, null);
        }
        linearLayout.addView(jheVar, euh.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(j2 > 0 ? l9b.b1(fj6.a0(null, null, 2131749786, Integer.valueOf((int) j2))) : fj6.M0(2131749787, null), new t72(ubfVar, (byte) 3));
        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.Y0 = z;
        zeVar.show();
    }

    public final boolean c1() {
        int i;
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null || A1.crafted || v38.p(A1)) {
            return false;
        }
        if (mk7.w1(this.a).r4.D0.f) {
            TL_wallet.nftItem I2 = I2();
            c[] cVarArr = c.U;
            if (I2 != null) {
                TL_stars.StarGift starGift = I2.gift;
                if ((starGift instanceof TL_stars.TL_starGiftUnique) && !starGift.crafted && TLObject.hasFlag(starGift.flags, 65536)) {
                    return true;
                }
            }
        }
        if (!G1(this.a, gj3.n(A1.owner_id))) {
            return false;
        }
        dc7 dc7Var = this.E2;
        if (dc7Var != null) {
            TLRPC.Message message = dc7Var.k;
            if (message == null) {
                return false;
            }
            aec aecVar = message.action;
            if (!(aecVar instanceof ygc)) {
                return false;
            }
            i = ((ygc) aecVar).can_craft_at;
        } else {
            voc vocVar = this.C2;
            if (vocVar == null || !(vocVar.gift instanceof TL_stars.TL_starGiftUnique)) {
                return false;
            }
            i = vocVar.can_craft_at;
        }
        return i > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= i;
    }

    public final void c2(long j, ubf ubfVar) {
        TLRPC.Message message;
        long j2;
        voc vocVar = this.C2;
        if (vocVar == null || !(vocVar.gift instanceof TL_stars.TL_starGiftUnique)) {
            dc7 dc7Var = this.E2;
            if (dc7Var == null || (message = dc7Var.k) == null) {
                return;
            }
            aec aecVar = message.action;
            if (!(aecVar instanceof ygc)) {
                return;
            }
            ygc ygcVar = (ygc) aecVar;
            if (!(ygcVar.gift instanceof TL_stars.TL_starGiftUnique)) {
                return;
            } else {
                j2 = ygcVar.transfer_stars;
            }
        } else {
            j2 = vocVar.transfer_stars;
        }
        b2(j, j2, null, true, ubfVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d1() {
        if (this.g3 == null && t1() != null) {
            dc7 dc7Var = this.E2;
            if (dc7Var != null) {
                TLRPC.Message message = dc7Var.k;
                if (message != null) {
                    aec aecVar = message.action;
                    if (aecVar instanceof ugc) {
                        ugc ugcVar = (ugc) aecVar;
                        TL_stars.StarGift starGift = ugcVar.gift;
                        if ((starGift instanceof TL_stars.TL_starGift) && !starGift.limited && starGift.availability_total <= 0 && !starGift.auction && !ugcVar.converted && !ugcVar.upgraded && !ugcVar.refunded && ugcVar.convert_stars > 0) {
                            boolean c4 = dc7Var.c4();
                            boolean z = dc7.E0(this.E2.k) == t9f.h(this.a).e();
                            ukc ukcVar = ugcVar.peer;
                            if (ukcVar != null) {
                                return G1(this.a, gj3.n(ukcVar));
                            }
                            if (!c4 || z) {
                                return true;
                            }
                        }
                    }
                }
            } else {
                voc vocVar = this.C2;
                if (vocVar != null) {
                    TL_stars.StarGift starGift2 = vocVar.gift;
                    if (!(starGift2 instanceof TL_stars.TL_starGift) || starGift2.limited || starGift2.availability_total > 0 || starGift2.auction || vocVar.refunded || !G1(this.a, this.R1)) {
                    }
                }
            }
        }
        return false;
    }

    public final void d2() {
        w9c t1;
        long j;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        boolean z4;
        an5 an5Var = this.C3;
        if (an5Var != null) {
            an5Var.f(true);
            this.C3 = null;
        }
        if (this.d3 != null || (t1 = t1()) == null) {
            return;
        }
        dc7 dc7Var = this.E2;
        long j4 = this.R1;
        if (dc7Var != null) {
            aec aecVar = dc7Var.k.action;
            if (!(aecVar instanceof ugc)) {
                return;
            }
            ugc ugcVar = (ugc) aecVar;
            j2 = ugcVar.gift.id;
            j3 = ugcVar.upgrade_stars;
            z = ugcVar.name_hidden;
            TLRPC.TL_textWithEntities tL_textWithEntities = ugcVar.message;
            z2 = (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text)) ? false : true;
            j = 0;
            z3 = ugcVar.peer instanceof hlc;
            str = ugcVar.prepaid_upgrade_hash;
            z4 = ugcVar.prepaid_upgrade ? gj3.n(ugcVar.from_id) != this.E2.d1() : ugcVar.upgrade_separate;
        } else {
            j = 0;
            voc vocVar = this.C2;
            if (vocVar == null) {
                return;
            }
            TL_stars.StarGift starGift = vocVar.gift;
            j2 = starGift.id;
            j3 = vocVar.upgrade_stars;
            z = (starGift instanceof TL_stars.TL_starGift) && vocVar.name_hidden;
            TLRPC.TL_textWithEntities tL_textWithEntities2 = vocVar.message;
            z2 = (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? false : true;
            z3 = j4 < 0;
            voc vocVar2 = this.C2;
            str = vocVar2.prepaid_upgrade_hash;
            z4 = vocVar2.upgrade_separate;
        }
        TextView textView = this.u2;
        if (z) {
            textView.setText(fj6.M0(z3 ? 2131750278 : 2131750279, null));
        } else if (z2) {
            textView.setText(fj6.M0(2131750276, null));
        } else {
            textView.setText(fj6.M0(2131750277, null));
        }
        boolean z5 = (z || j3 <= j || z4) ? false : true;
        ki2 ki2Var = this.t2;
        ki2Var.a(z5, false);
        if (this.s3 == null) {
            h7b.v(this.a, false).H(j2, new i1b(this, (byte) 2));
        } else if (j3 > j || this.w3 != null) {
            e2();
            return;
        }
        if (j3 > j || this.w3 != null) {
            return;
        }
        this.v3 = true;
        n8e n8eVar = new n8e();
        if (TextUtils.isEmpty(str)) {
            p7c p7cVar = new p7c();
            p7cVar.keep_original_details = ki2Var.a.q;
            p7cVar.stargift = t1;
            n8eVar.invoice = p7cVar;
        } else {
            m7c m7cVar = new m7c();
            m7cVar.hash = str;
            m7cVar.peer = mk7.w1(this.a).n1(j4);
            n8eVar.invoice = m7cVar;
        }
        JSONObject u = ny0.u(this.K0, false);
        if (u != null) {
            d0c d0cVar = new d0c();
            n8eVar.theme_params = d0cVar;
            d0cVar.data = u.toString();
        }
        ConnectionsManager.getInstance(this.a).sendRequest(n8eVar, new u2b(this, (byte) 0));
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.M3;
        r4b r4bVar = this.Z1;
        if (i != i3) {
            if (i == ex7.i4) {
                r4bVar.setInWallet(this.j3 == null && this.g3 == null && B2(A1()));
                return;
            }
            return;
        }
        if (this.D2 == ((y6b) objArr[1])) {
            u3b u3bVar = r4bVar.Q;
            if (u3bVar == null || !u3bVar.m0) {
                G2();
            }
        }
    }

    @Override // dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        if (this.c3.c(4) && this.Z1.Q.m0) {
            return;
        }
        fn9 fn9Var = this.X2;
        if (fn9Var != null) {
            fn9Var.b();
            this.X2 = null;
        }
        o41.h(this.c);
        h4b h4bVar = this.M2;
        if (h4bVar != null) {
            h4bVar.a();
        }
        super.dismiss();
    }

    public final boolean e1() {
        ArrayList<TL_stars.StarsAmount> arrayList;
        String A;
        TL_stars.TL_starGiftUnique A1;
        ukc ukcVar;
        if (this.j3 == null) {
            int i = this.a;
            TL_stars.TL_starGiftUnique A12 = A1();
            boolean z = (this.g3 == null && !E1(A1()) && ((A1 = A1()) == null || (ukcVar = A1.host_id) == null || gj3.n(ukcVar) != t9f.h(this.a).e())) ? false : true;
            HashMap hashMap = d38.a;
            if (A12 != null && !TextUtils.isEmpty(A12.gift_address) && !TextUtils.isEmpty(A12.owner_address) && !TextUtils.isEmpty(A12.slug) && !z && A12.offer_min_amount > 0 && (((arrayList = A12.resell_amount) == null || arrayList.isEmpty()) && mk7.w1(i).r4.D0.f)) {
                long n = gj3.n(A12.owner_id);
                if ((n == 0 || n != t9f.h(i).e()) && (TextUtils.isEmpty(A12.owner_address) || (A = c.F(i).A()) == null || !c.b(A12.owner_address, A))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x0031, code lost:
    
        if (android.text.TextUtils.isEmpty(r1.prepaid_upgrade_hash) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001e, code lost:
    
        if (android.text.TextUtils.isEmpty(r1.prepaid_upgrade_hash) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0033, code lost:
    
        r1 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e2() {
        long j;
        boolean z;
        boolean z2;
        byte b;
        int i;
        String M0;
        String M02;
        btc btcVar;
        dc7 dc7Var = this.E2;
        if (dc7Var != null) {
            aec aecVar = dc7Var.k.action;
            if (!(aecVar instanceof ugc)) {
                return;
            }
            ugc ugcVar = (ugc) aecVar;
            j = ugcVar.upgrade_stars;
            if (j <= 0) {
            }
            z = false;
        } else {
            voc vocVar = this.C2;
            if (vocVar == null) {
                return;
            }
            j = vocVar.upgrade_stars;
            if (j <= 0) {
            }
            z = false;
        }
        if (this.s3 != null) {
            if (j > 0 || this.w3 != null) {
                long j2 = 0;
                if (this.w3 != null) {
                    for (int i2 = 0; i2 < this.w3.invoice.prices.size(); i2++) {
                        j2 += this.w3.invoice.prices.get(i2).amount;
                    }
                }
                h4b h4bVar = this.M2;
                r4b r4bVar = this.Z1;
                if (h4bVar == null) {
                    h4bVar = new h4b(r4bVar);
                    this.M2 = h4bVar;
                }
                ArrayList arrayList = this.s3;
                r4b r4bVar2 = h4bVar.a;
                ArrayList arrayList2 = h4bVar.g;
                ArrayList arrayList3 = h4bVar.f;
                ArrayList arrayList4 = h4bVar.e;
                int size = arrayList4.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList4.get(i3);
                    i3++;
                    ((f4b) obj).a();
                }
                arrayList4.clear();
                arrayList3.clear();
                arrayList2.clear();
                ArrayList j3 = h7b.j(arrayList, lsc.class);
                int size2 = j3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = j3.get(i4);
                    i4++;
                    f4b f4bVar = new f4b(r4bVar2.c, (lsc) obj2);
                    if (r4bVar2.isAttachedToWindow() && f4bVar.c) {
                        f4bVar.d.H();
                    }
                    arrayList4.add(f4bVar);
                }
                ArrayList j4 = h7b.j(arrayList, jsc.class);
                int size3 = j4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = j4.get(i5);
                    i5++;
                    arrayList3.add(new e4b((jsc) obj3));
                }
                ArrayList j5 = h7b.j(arrayList, psc.class);
                int size4 = j5.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj4 = j5.get(i6);
                    i6++;
                    arrayList2.add(new g4b((psc) obj4));
                }
                r4bVar.setPreviewingAttributes(this.s3);
                long j6 = this.R1;
                if (z) {
                    z2 = true;
                    r4bVar.i(1, fj6.M0(2131749939, null), fj6.a0(null, null, 2131749940, gj3.r(this.a, j6)), null);
                } else {
                    z2 = true;
                    r4bVar.i(1, fj6.M0(2131749717, null), fj6.M0(2131749718, null), null);
                }
                w61 w61Var = this.e2;
                w61Var.setFilled(z2);
                w61Var.g(null, z2);
                if (j2 > 0) {
                    int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                    if (this.u3 != null) {
                        for (int i7 = 0; i7 < this.u3.size(); i7++) {
                            btcVar = (btc) this.u3.get(i7);
                            if (btcVar.date >= currentTime) {
                                break;
                            }
                        }
                    }
                    btcVar = null;
                    ArrayList arrayList5 = this.t3;
                    FrameLayout frameLayout = this.k2;
                    if (arrayList5 == null || btcVar == null || arrayList5.isEmpty()) {
                        frameLayout.setVisibility(8);
                    } else {
                        frameLayout.setVisibility(0);
                        this.j2.setText(nm.J2(nm.S2("**" + fj6.M0(2131749736, null) + "**", -1, 0, new f1b(this, (byte) 4), null), false, nm.M(0.6666667f), nm.M(0.66f)));
                    }
                    F2();
                    to2[] to2VarArr = this.x3;
                    if (z) {
                        w61Var.i(l9b.c1(fj6.a0(null, null, 2131749944, Long.valueOf(j2)), 1.13f, to2VarArr), true, true);
                    } else {
                        w61Var.i(l9b.c1(fj6.a0(null, null, 2131749743, Long.valueOf(j2)), 1.13f, to2VarArr), true, true);
                    }
                } else {
                    w61Var.i(fj6.M0(2131751740, null), true, true);
                }
                w61Var.setOnClickListener(new b1b(this, (byte) 15));
                View view = this.r2;
                cc[] ccVarArr = this.q2;
                LinearLayout linearLayout = this.s2;
                if (z) {
                    linearLayout.setVisibility(8);
                    view.setVisibility(8);
                    cc ccVar = ccVarArr[0];
                    String M03 = fj6.M0(2131749731, null);
                    if (z) {
                        i = 1;
                        b = 2;
                        M0 = fj6.a0(null, null, 2131749943, gj3.r(this.a, j6));
                    } else {
                        i = 1;
                        b = 2;
                        M0 = fj6.M0(2131749733, null);
                    }
                    ccVar.a(R.drawable.menu_feature_unique, M03, M0);
                    cc ccVar2 = ccVarArr[i];
                    String M04 = fj6.M0(2131749728, null);
                    if (z) {
                        Object[] objArr = new Object[i];
                        objArr[0] = gj3.r(this.a, j6);
                        M02 = fj6.a0(null, null, 2131749942, objArr);
                    } else {
                        M02 = fj6.M0(2131749730, null);
                    }
                    ccVar2.a(R.drawable.menu_feature_transfer, M04, M02);
                    ccVarArr[b].a(R.drawable.menu_feature_tradable, fj6.M0(2131749725, null), z ? fj6.a0(null, null, 2131749941, gj3.r(this.a, j6)) : fj6.M0(2131749727, null));
                } else {
                    b = 2;
                    linearLayout.setVisibility(0);
                    view.setVisibility(0);
                    ccVarArr[0].a(R.drawable.menu_feature_unique, fj6.M0(2131749731, null), fj6.M0(2131749234, null));
                    ccVarArr[1].a(R.drawable.menu_feature_tradable, fj6.M0(2131749725, null), fj6.M0(2131749232, null));
                    ccVarArr[2].a(R.drawable.menu_wear, fj6.M0(2131749229, null), fj6.M0(2131749230, null));
                }
                nm.h3(new h1b(this, j2, b));
            }
        }
    }

    public final boolean f1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null || TextUtils.isEmpty(A1.slug)) {
            return false;
        }
        if (this.g3 == null && !H1(A1) && !E1(A1) && (!v38.B(A1) || !F1(this.a, gj3.n(A1.owner_id)))) {
            return false;
        }
        ss ssVar = mk7.w1(this.a).r4;
        if (ssVar.D0.f) {
            return ssVar.s.f || ssVar.t.f || H1(A1);
        }
        return false;
    }

    public final void f2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A2() || I2() == null || A1 == null || TextUtils.isEmpty(A1.slug)) {
            return;
        }
        y35 y35Var = new y35();
        y35Var.a = fj6.M0(2131749780, null);
        y35Var.b = true;
        y35Var.e = new q2b(this, r1, (byte) 1);
        Context context = getContext();
        int i = this.a;
        a45 a45Var = new a45(context, i, false, ml0.a(i).b(), null, y35Var, this.K0);
        a45[] a45VarArr = {a45Var};
        a45Var.show();
    }

    public final boolean g1() {
        TL_stars.TL_starGiftUnique A1 = A1();
        return (!this.g2 || !this.H2 || this.G2 == null || A1 == null || A1.resell_amount == null || z1() != t9f.h(this.a).e() || D1(this.a, A1) || H1(A1)) ? false : true;
    }

    public final void g2(ArrayList arrayList, int i, wy6 wy6Var) {
        if (i >= arrayList.size()) {
            return;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i);
        wq2 wq2Var = new wq2((dz0) this, (Object) arrayList, i, (Object) wy6Var, (byte) 8);
        wy6 wy6Var2 = new wy6((Object) this, (Object) tL_starGiftUnique, (Object) wy6Var, (byte) 16);
        int i2 = this.a;
        c F = c.F(i2);
        long e = t9f.h(i2).e();
        o1b o1bVar = new o1b((Object) wq2Var, (Object) wy6Var2, (byte) 5);
        d8e d8eVar = new d8e();
        d8eVar.peer = mk7.w1(i2).n1(e);
        d8eVar.slug = tL_starGiftUnique.slug;
        ConnectionsManager.getInstance(i2).sendRequestTyped(d8eVar, new lc((byte) 0), new kc5(this, o1bVar, F, i2, e, tL_starGiftUnique, wq2Var, wy6Var2));
    }

    public final void h1() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = fj6.M0(2131750144, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = fj6.M0(2131750145, null);
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 != null && !TextUtils.isEmpty(A1.slug)) {
            alertDialog$Builder.j(fj6.M0(2131747337, null), new r2b(this, A1, (byte) 1));
        }
        nu8.z(null, 2131752532, alertDialog$Builder, null);
    }

    @Override // dz0, zh0
    public v41 i() {
        return new v41(this.m2, this.K0);
    }

    public final void i1(long j, lid lidVar, long j2, e21 e21Var, a45 a45Var) {
        TL_wallet.nftItem I2 = I2();
        TL_stars.TL_starGiftUnique A1 = A1();
        if (I2 == null || A1 == null || TextUtils.isEmpty(A1.slug)) {
            return;
        }
        byte b = 0;
        boolean z = this.g3 != null;
        String r1 = r1();
        e21Var.d();
        z1b z1bVar = new z1b(this, j2, e21Var, j, A1, I2, a45Var, z, r1);
        if (lidVar != null) {
            z1bVar.a(lidVar);
            return;
        }
        d8e d8eVar = new d8e();
        d8eVar.peer = mk7.w1(this.a).n1(j);
        d8eVar.slug = A1.slug;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(d8eVar, new lc(b), new ew0((Object) this, (Object) e21Var, (Object) a45Var, (Object) z1bVar, (byte) 15));
    }

    public final SpannableStringBuilder i2(ukc ukcVar) {
        if (ukcVar != null) {
            String q = gj3.q(mk7.w1(this.a).f2(gj3.n(ukcVar)));
            if (!TextUtils.isEmpty(q)) {
                return nm.S2(fj6.a0(null, null, 2131749920, h50.i("@", q)), -1, 0, new c1b(this, q, (byte) 2), null);
            }
        }
        return null;
    }

    public final void j1(long j, ubf ubfVar) {
        TLRPC.Message message;
        long n;
        long j2;
        w9c t1 = t1();
        if (t1 != null) {
            voc vocVar = this.C2;
            if (vocVar == null || !(vocVar.gift instanceof TL_stars.TL_starGiftUnique)) {
                dc7 dc7Var = this.E2;
                if (dc7Var == null || (message = dc7Var.k) == null) {
                    return;
                }
                aec aecVar = message.action;
                if (!(aecVar instanceof ygc)) {
                    return;
                }
                ygc ygcVar = (ygc) aecVar;
                n = gj3.n(ygcVar.gift.owner_id);
                j2 = ygcVar.transfer_stars;
            } else {
                j2 = vocVar.transfer_stars;
                n = this.R1;
            }
            long j3 = n;
            if (j2 <= 0) {
                z9e z9eVar = new z9e();
                z9eVar.stargift = t1;
                z9eVar.to_id = mk7.w1(this.a).n1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(z9eVar, new ex6(this, ubfVar, j, j3, (byte) 2));
                return;
            }
            h7b v = h7b.v(this.a, false);
            if (!v.e) {
                v.o(new hb9((Object) this, (Object) v, j, (Object) ubfVar, (byte) 3));
                return;
            }
            o7c o7cVar = new o7c();
            o7cVar.stargift = t1;
            o7cVar.to_id = mk7.w1(this.a).n1(j);
            n8e n8eVar = new n8e();
            n8eVar.invoice = o7cVar;
            JSONObject u = ny0.u(this.K0, false);
            if (u != null) {
                d0c d0cVar = new d0c();
                n8eVar.theme_params = d0cVar;
                d0cVar.data = u.toString();
            }
            ConnectionsManager.getInstance(this.a).sendRequest(n8eVar, new ch5(this, o7cVar, j, j3, ubfVar));
        }
    }

    public final SpannableStringBuilder j2(TL_stars.StarGift starGift) {
        if (starGift == null || (starGift instanceof TL_stars.TL_starGiftUnique)) {
            return null;
        }
        return i2(starGift.released_by);
    }

    public final void k1() {
        w9c t1;
        long j;
        w61 w61Var = this.e2;
        if (w61Var.U || (t1 = t1()) == null) {
            return;
        }
        dc7 dc7Var = this.E2;
        String str = null;
        long j2 = 0;
        if (dc7Var != null) {
            aec aecVar = dc7Var.k.action;
            if (!(aecVar instanceof ugc)) {
                return;
            }
            ugc ugcVar = (ugc) aecVar;
            j = ugcVar.upgrade_stars;
            if (j <= 0) {
                str = ugcVar.prepaid_upgrade_hash;
            }
        } else {
            voc vocVar = this.C2;
            if (vocVar == null) {
                return;
            }
            j = vocVar.upgrade_stars;
            if (j <= 0) {
                str = vocVar.prepaid_upgrade_hash;
            }
        }
        if (j > 0 || this.w3 != null) {
            w61Var.setLoading(true);
            ki2 ki2Var = this.t2;
            if (j > 0) {
                dae daeVar = new dae();
                daeVar.keep_original_details = ki2Var.a.q;
                daeVar.stargift = t1;
                ConnectionsManager.getInstance(this.a).sendRequest(daeVar, new sua(this, t1, (byte) 4));
                return;
            }
            int i = 0;
            h7b v = h7b.v(this.a, false);
            if (!v.e) {
                v.o(new o1b((Object) this, (Object) v, (byte) 3));
                return;
            }
            w9e w9eVar = new w9e();
            w9eVar.form_id = this.w3.form_id;
            if (TextUtils.isEmpty(str)) {
                p7c p7cVar = new p7c();
                p7cVar.keep_original_details = ki2Var.a.q;
                p7cVar.stargift = t1;
                w9eVar.invoice = p7cVar;
            } else {
                m7c m7cVar = new m7c();
                m7cVar.hash = str;
                m7cVar.peer = mk7.w1(this.a).n1(this.R1);
                w9eVar.invoice = m7cVar;
            }
            ArrayList<ddc> arrayList = this.w3.invoice.prices;
            int size = arrayList.size();
            while (i < size) {
                ddc ddcVar = arrayList.get(i);
                i++;
                j2 += ddcVar.amount;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(w9eVar, new wu0((Object) this, (Object) str, (Object) t1, j2, (byte) 6));
        }
    }

    @Override // dz0
    public final void l0() {
        an5 an5Var = this.C3;
        if (an5Var != null) {
            an5Var.f(true);
            this.C3 = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:318:0x0352, code lost:
    
        if (G1(r58.a, gj3.n(r7)) != false) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x0361, code lost:
    
        if (r45 > 0) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x03a9, code lost:
    
        if (r8 == false) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x03ab, code lost:
    
        if (r30 == false) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x03af, code lost:
    
        if (r27 <= 0) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x03b1, code lost:
    
        r13 = null;
        r5 = fj6.a0(null, null, 2131750043, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x03c2, code lost:
    
        r13 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x03c6, code lost:
    
        if (r47 == false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x03c8, code lost:
    
        if (r23 != false) goto L188;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x03ca, code lost:
    
        r5 = fj6.a0(null, null, 2131750021, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x03d7, code lost:
    
        if (r23 == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x03d9, code lost:
    
        r5 = "Gift2InfoOutConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x03de, code lost:
    
        r5 = fj6.K(r5, (int) r10, ',', r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x03ec, code lost:
    
        r13 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x03dc, code lost:
    
        r5 = "Gift2InfoOut";
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x03ee, code lost:
    
        if (r23 == false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x03f0, code lost:
    
        if (r39 == false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x03f2, code lost:
    
        r5 = "Gift2InfoChannelConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x03ff, code lost:
    
        r5 = fj6.H(',', r5, (int) r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x03f5, code lost:
    
        r5 = "Gift2InfoConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x03f8, code lost:
    
        if (r39 == false) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x03fa, code lost:
    
        r5 = "Gift2Info3Channel";
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x03fd, code lost:
    
        r5 = "Gift2Info3";
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x03a7, code lost:
    
        if (r6 > 0) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d8, code lost:
    
        if (r12 != r10.id) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0796  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0490  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0779  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0793  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x079c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x07ae  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0870  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0942  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x08a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x07c9  */
    /* JADX WARN: Type inference failed for: r8v10, types: [ihe[], s61[], to2[]] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l2(dc7 dc7Var, z6b z6bVar) {
        boolean z;
        ukc ukcVar;
        TL_stars.StarGift starGift;
        ukc ukcVar2;
        long j;
        long j2;
        int i;
        boolean z2;
        boolean z3;
        ukc ukcVar3;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        boolean z4;
        boolean z5;
        String str;
        boolean z6;
        String M0;
        boolean z7;
        String str2;
        String M02;
        boolean z8;
        CharSequence charSequence;
        int i2;
        CharSequence concat;
        int i3;
        boolean z9;
        jhe jheVar;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        boolean z10;
        String str3;
        String str4;
        boolean z11;
        int i4;
        boolean z12;
        TL_stars.StarGift starGift2;
        TLRPC.Document document;
        TL_stars.StarGift starGift3;
        boolean z13;
        boolean z14;
        boolean z15;
        int i5;
        CharSequence charSequence2;
        String M03;
        ?? r8;
        boolean z16;
        boolean z17;
        String str5;
        String M04;
        h4b h4bVar;
        boolean z18;
        String str6;
        String str7;
        boolean z19;
        float f;
        String M05;
        od6 od6Var;
        int i6;
        int i7;
        TLObject f2;
        boolean z20;
        h4b h4bVar2;
        TL_stars.TL_starGiftUnique tL_starGiftUnique;
        w9c t1;
        if (dc7Var == null || dc7Var.k == null) {
            return;
        }
        boolean z21 = false;
        this.B2 = false;
        ukc ukcVar4 = null;
        this.C2 = null;
        this.E2 = dc7Var;
        this.D2 = z6bVar;
        this.Y1.set(dc7Var);
        long e = t9f.h(this.a).e();
        boolean z22 = dc7.E0(dc7Var.k) == e;
        aec aecVar = dc7Var.k.action;
        boolean z23 = aecVar instanceof ugc;
        byte b = 3;
        r4b r4bVar = this.Z1;
        w61 w61Var = this.e2;
        if (!z23) {
            if (!(aecVar instanceof ygc)) {
                return;
            }
            if (!(((ygc) aecVar).gift instanceof TL_stars.TL_starGift)) {
                ygc ygcVar = (ygc) aecVar;
                if (ygcVar.gift instanceof TL_stars.TL_starGiftUnique) {
                    if (ygcVar.name_hidden) {
                        f2 = null;
                    } else {
                        mk7 w1 = mk7.w1(this.a);
                        ukc ukcVar5 = ygcVar.from_id;
                        f2 = w1.f2(ukcVar5 != null ? gj3.n(ukcVar5) : dc7Var.d1());
                    }
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) ygcVar.gift;
                    z13 = ygcVar.refunded;
                    o2(tL_starGiftUnique2, z13, f2, ygcVar.message);
                    z15 = ygcVar.saved;
                    starGift3 = ygcVar.gift;
                    boolean z24 = (ygcVar.upgrade ^ true) == dc7Var.c4();
                    if (dc7.E0(dc7Var.k) == e) {
                        z24 = false;
                    }
                    if (!this.K2 && !this.L2 && this.E2 != null && (t1 = t1()) != null) {
                        this.K2 = true;
                        h7b.v(this.a, false).J(t1, new i1b(this, b));
                    }
                    if (this.N2 || (h4bVar2 = this.M2) == null || !h4bVar2.o || (tL_starGiftUnique = h4bVar2.l) == null) {
                        z20 = z24;
                    } else {
                        if (starGift3 != null) {
                            long j3 = tL_starGiftUnique.id;
                            z20 = z24;
                        } else {
                            z20 = z24;
                        }
                        h4bVar2.a();
                        this.M2 = null;
                        r4bVar.b.setAlpha(1.0f);
                        r4bVar.c.setAlpha(0.0f);
                    }
                    z2 = false;
                    tL_textWithEntities2 = null;
                    z14 = z20;
                    z18 = z22;
                    z11 = true;
                    str4 = null;
                    if (this.p3) {
                        w61Var.setFilled(z11);
                        w61Var.i(fj6.M0(2131749660, str4), false, z11);
                        w61Var.setOnClickListener(new b1b(this, (byte) 21));
                    }
                    if (starGift3 != null) {
                        str6 = null;
                        str7 = null;
                    } else {
                        str6 = starGift3.owner_address;
                        str7 = starGift3.gift_address;
                    }
                    z19 = starGift3 == null && starGift3.host_id != null;
                    od6 od6Var2 = this.b2;
                    if (z13) {
                        f = 2.6666667f;
                        if (z19 && !TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                            od6Var2.setVisibility(0);
                            od6Var2.setText(nm.J2(nm.S2(fj6.M0(2131750059, null), -1, 0, new c1b(this, str7, (byte) 5), null), true, nm.M(2.6666667f), nm.M(0.66f)));
                            ane.X(od6Var2, yle.k5, this.K0);
                        } else if (TextUtils.isEmpty(str6) && TextUtils.isEmpty(str7) && z21 && !z18) {
                            od6Var2.setVisibility(0);
                            if (z14) {
                                M05 = fj6.a0(null, null, (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? 2131749965 : 2131749964, gj3.s(dc7.E0(dc7Var.k)));
                            } else {
                                M05 = fj6.M0((tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? 2131750058 : 2131750057, null);
                            }
                            od6Var2.setText(M05);
                            ane.X(od6Var2, yle.k5, this.K0);
                        } else {
                            od6Var2.setVisibility(8);
                        }
                    } else {
                        f = 2.6666667f;
                        od6Var2.setVisibility(0);
                        od6Var2.setText(fj6.M0(2131749922, null));
                        ane.X(od6Var2, yle.k7, this.K0);
                    }
                    od6Var = this.d2;
                    if (z19 && !TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                        od6Var.setVisibility(0);
                        od6Var.setText(nm.J2(nm.S2(fj6.M0(2131750059, null), -1, 0, new c1b(this, str7, (byte) 6), null), true, nm.M(f), nm.M(0.66f)));
                    } else if (z2 && !z13 && starGift3 != null && F1(this.a, p1()) && ukcVar4 == null) {
                        od6Var.setVisibility(0);
                        byte b2 = 12;
                        if (p1() >= 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (z15) {
                                i6 = 0;
                                i7 = 2131749932;
                            } else {
                                spannableStringBuilder.append((CharSequence) ". ");
                                i6 = 0;
                                spannableStringBuilder.setSpan(new to2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                                i7 = 2131749935;
                            }
                            spannableStringBuilder.append((CharSequence) nm.S2(fj6.M0(i7, null), -1, i6, new f1b(this, b2), null));
                            od6Var.setText(nm.J2(spannableStringBuilder, true, nm.M(f), nm.M(0.66f)));
                        } else {
                            od6Var.setText(nm.J2(nm.S2(fj6.M0(z15 ? 2131750131 : 2131750132, null), -1, 0, new f1b(this, b2), null), true, nm.M(f), nm.M(0.66f)));
                        }
                    } else {
                        od6Var.setVisibility(8);
                    }
                    if (this.f3) {
                        D2(0, false, null);
                        this.l1.m0(1);
                        this.f3 = false;
                    }
                    this.n1.setTitle(this.U2);
                    G2();
                }
                return;
            }
        }
        if (!this.N2 && (h4bVar = this.M2) != null && h4bVar.o && h4bVar.l != null) {
            h4bVar.a();
            this.M2 = null;
            r4bVar.b.setVisibility(0);
            r4bVar.c.setVisibility(4);
        }
        boolean c4 = z22 ? false : dc7Var.c4();
        TLRPC.Message message = dc7Var.k;
        int i8 = message.date;
        aec aecVar2 = message.action;
        if (aecVar2 instanceof ugc) {
            ugc ugcVar = (ugc) aecVar2;
            boolean z25 = ugcVar.converted;
            boolean z26 = ugcVar.saved;
            boolean z27 = ugcVar.refunded;
            boolean z28 = ugcVar.name_hidden;
            TL_stars.StarGift starGift4 = ugcVar.gift;
            boolean z29 = ugcVar.can_upgrade;
            long j4 = ugcVar.convert_stars;
            j2 = ugcVar.upgrade_stars;
            TLRPC.TL_textWithEntities tL_textWithEntities3 = ugcVar.message;
            ukc ukcVar6 = ugcVar.from_id;
            tL_textWithEntities = tL_textWithEntities3;
            ukc ukcVar7 = ugcVar.peer;
            z5 = ugcVar.prepaid_upgrade;
            str = ugcVar.prepaid_upgrade_hash;
            ukc ukcVar8 = ugcVar.auction_acquired ? ugcVar.to_id : null;
            ukcVar2 = ukcVar6;
            ukcVar = ukcVar7;
            z4 = z29;
            z = z27;
            i = ugcVar.gift_num;
            z6 = z26;
            ukcVar3 = ukcVar8;
            z3 = z28;
            starGift = starGift4;
            z2 = z25;
            j = j4;
        } else {
            ygc ygcVar2 = (ygc) aecVar2;
            boolean z30 = ygcVar2.saved;
            boolean z31 = ygcVar2.refunded;
            TL_stars.StarGift starGift5 = ygcVar2.gift;
            ukc ukcVar9 = ygcVar2.from_id;
            z = z31;
            ukcVar = ygcVar2.peer;
            starGift = starGift5;
            ukcVar2 = ukcVar9;
            j = 0;
            j2 = 0;
            i = 0;
            z2 = false;
            z3 = false;
            ukcVar3 = null;
            tL_textWithEntities = null;
            z4 = false;
            z5 = false;
            str = null;
            z6 = z30;
        }
        long j5 = this.R1;
        String s = gj3.s(j5);
        boolean v = faf.v(mk7.w1(this.a).b2(Long.valueOf(j5)));
        boolean z32 = ukcVar != null && gj3.n(ukcVar) < 0;
        boolean I1 = I1(this.a, A1());
        u1();
        r4bVar.f(starGift, false, false, I1);
        r4bVar.setShowOptions(d1());
        CharSequence charSequence3 = "";
        byte b3 = 2;
        if (z22) {
            if (i == 0 || starGift.title == null) {
                z17 = z22;
                str5 = null;
                M04 = fj6.M0(2131749806, null);
            } else {
                StringBuilder sb = new StringBuilder();
                z17 = z22;
                sb.append(starGift.title);
                sb.append(" #");
                M04 = zt6.m(i, ',', sb);
                str5 = null;
            }
            this.U2 = M04;
            CharSequence charSequence4 = str5;
            if (!z) {
                if (z4) {
                    charSequence4 = nm.X2(fj6.M0(2131749863, str5));
                } else if (j > 0) {
                    charSequence4 = nm.X2(fj6.H(',', z2 ? "Gift2SelfInfoConverted" : "Gift2SelfInfoConvert", (int) j));
                } else {
                    charSequence4 = nm.X2(fj6.M0(2131749870, null));
                }
            }
            r4bVar.i(0, M04, charSequence4, j2(starGift));
            z16 = z17;
        } else {
            boolean z33 = z22;
            if (z32 && !this.B2) {
                r4bVar.i(0, fj6.M0(2131749808, null), null, j2(starGift));
                z16 = z33;
            } else {
                if ((!c4 && !z4) || j2 <= 0) {
                    if (i == 0 || starGift.title == null) {
                        M0 = fj6.M0(c4 ? 2131749803 : 2131749807, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(starGift.title);
                        sb2.append(" #");
                        M0 = zt6.m(i, ',', sb2);
                    }
                    this.U2 = M0;
                    if (z) {
                        z7 = z6;
                        concat = null;
                        i2 = 0;
                    } else {
                        if (!v && t1() != null) {
                            dc7 dc7Var2 = this.E2;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            if (dc7Var2 != null) {
                                aec aecVar3 = dc7Var2.k.action;
                                if (aecVar3 instanceof ugc) {
                                    ugc ugcVar2 = (ugc) aecVar3;
                                    boolean z34 = ugcVar2.peer != null;
                                    dc7Var2.c4();
                                    boolean z35 = z34;
                                    dc7.E0(this.E2.k);
                                    t9f.h(this.a).e();
                                    z7 = z6;
                                    int g = ((int) mk7.w1(this.a).r4.N3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.E2.k.date);
                                    if (z35) {
                                        ukc ukcVar10 = ugcVar2.peer;
                                        if (ukcVar10 != null) {
                                            i3 = g;
                                        }
                                        if (c4) {
                                            str2 = null;
                                            M02 = fj6.M0(!z7 ? z32 ? 2131750051 : 2131750056 : z32 ? 2131750050 : 2131750055, null);
                                        } else {
                                            str2 = null;
                                            M02 = fj6.a0(null, null, (!z4 || j2 <= 0) ? 2131750044 : 2131750043, s);
                                        }
                                    } else {
                                        i3 = g;
                                    }
                                    if (!ugcVar2.converted) {
                                        if (ugcVar2.convert_stars > 0) {
                                        }
                                    }
                                    if (c4) {
                                    }
                                }
                            } else {
                                z7 = z6;
                                voc vocVar = this.C2;
                                if (vocVar != null) {
                                    int g2 = ((int) mk7.w1(this.a).r4.N3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - vocVar.date);
                                    if (G1(this.a, j5)) {
                                        int i9 = this.C2.flags;
                                        if (((j5 < 0 ? 2048 : 8) & i9) != 0) {
                                            if ((i9 & 16) != 0) {
                                                if ((i9 & 2) != 0) {
                                                }
                                            }
                                        }
                                    }
                                }
                                if (c4) {
                                }
                            }
                            SpannableStringBuilder X2 = nm.X2(M02);
                            if (v && b1()) {
                                z8 = true;
                                charSequence = nm.I2(nm.U2(fj6.M0(2131749988, str2).replace(' ', (char) 160), new f1b(this, (byte) 10)), true);
                            } else {
                                z8 = true;
                                charSequence = "";
                            }
                            boolean z36 = z8;
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            i2 = 0;
                            charSequenceArr[0] = X2;
                            charSequenceArr[z36 ? 1 : 0] = " ";
                            charSequenceArr[2] = charSequence;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        z7 = z6;
                        if (c4) {
                        }
                        SpannableStringBuilder X22 = nm.X2(M02);
                        if (v) {
                        }
                        z8 = true;
                        charSequence = "";
                        boolean z362 = z8;
                        CharSequence[] charSequenceArr2 = new CharSequence[3];
                        i2 = 0;
                        charSequenceArr2[0] = X22;
                        charSequenceArr2[z362 ? 1 : 0] = " ";
                        charSequenceArr2[2] = charSequence;
                        concat = TextUtils.concat(charSequenceArr2);
                    }
                    r4bVar.i(i2, M0, concat, j2(starGift));
                    z9 = z33;
                    jheVar = this.c2;
                    jheVar.removeAllViews();
                    long n = ukcVar2 == null ? gj3.n(ukcVar2) : c4 ? e : j5;
                    if (ukcVar == null) {
                        j5 = gj3.n(ukcVar);
                    } else if (!c4) {
                        j5 = e;
                    }
                    k2d b22 = mk7.w1(this.a).b2(Long.valueOf(n));
                    if (ukcVar3 == null) {
                        long n2 = gj3.n(ukcVar3);
                        this.c2.n(fj6.M0(2131749802, null), this.a, n2, new h1b(this, n2, (byte) 5), null, z32 ? null : new h1b(this, n2, (byte) 6));
                        tL_textWithEntities2 = tL_textWithEntities;
                        z10 = c4;
                    } else {
                        tL_textWithEntities2 = tL_textWithEntities;
                        if (n != e || z5 || z32) {
                            String M06 = fj6.M0(2131750071, null);
                            int i10 = this.a;
                            h1b h1bVar = new h1b(this, n, (byte) 7);
                            if (n == e || n == 2666000 || faf.z(b22) || v || z32) {
                                z10 = c4;
                                str3 = null;
                            } else {
                                z10 = c4;
                                str3 = fj6.M0(2131750162, null);
                            }
                            this.c2.n(M06, i10, n, h1bVar, str3, z32 ? null : new h1b(this, n, (byte) 8));
                        } else {
                            z10 = c4;
                        }
                        if (j5 != e || z32) {
                            this.c2.n(fj6.M0(2131749802, null), this.a, j5, new h1b(this, j5, (byte) 9), null, z32 ? null : new h1b(this, j5, (byte) 10));
                        }
                    }
                    jheVar.h(i8, fj6.M0(2131744380, null));
                    if (starGift.stars > 0) {
                        String M07 = fj6.M0(2131749713, null);
                        String concat2 = "⭐️ ".concat(fj6.E(starGift.stars + j2, ','));
                        if (!b1() || z) {
                            r8 = 0;
                        } else {
                            r8 = 0;
                            charSequence3 = t61.b(fj6.H(',', "Gift2ButtonSell", (int) j), new f1b(this, (byte) 14), this.K0, null);
                        }
                        jheVar.g(M07, l9b.j1(false, TextUtils.concat(concat2, " ", charSequence3), 0.8f, r8), r8, r8);
                    }
                    if (starGift.limited && !z) {
                        l9b.K0(jheVar, this.a, starGift, this.K0);
                    }
                    if (tL_textWithEntities2 != null && !TextUtils.isEmpty(tL_textWithEntities2.text) && !z) {
                        jheVar.c(tL_textWithEntities2.text, tL_textWithEntities2.entities);
                    }
                    if (z10 && z4 && !z) {
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                        to2 to2Var = this.e3;
                        if (to2Var == null) {
                            i5 = 0;
                            to2Var = new to2(0, new s4b(w61Var, yle.u0(yle.xi, this.K0)));
                            this.e3 = to2Var;
                        } else {
                            i5 = 0;
                        }
                        spannableStringBuilder2.setSpan(to2Var, i5, 1, 33);
                        if (j2 > 0) {
                            charSequence2 = null;
                            M03 = fj6.M0(2131749741, null);
                        } else {
                            charSequence2 = null;
                            M03 = fj6.M0(2131749740, null);
                        }
                        spannableStringBuilder2.append((CharSequence) M03);
                        w61Var.setFilled(true);
                        w61Var.i(spannableStringBuilder2, !this.f3, true);
                        w61Var.g(charSequence2, !this.f3);
                        w61Var.setOnClickListener(new b1b(this, (byte) 23));
                    } else {
                        if (this.o2 || this.T1 == null || this.D2 == null || v1() < 0 || this.D2.b(v1()) < 0) {
                            if ((starGift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(str)) {
                                str4 = null;
                                z11 = true;
                                w61Var.setFilled(true);
                                w61Var.i(fj6.M0(2131747363, null), !this.f3, true);
                                w61Var.g(null, !this.f3);
                                w61Var.setOnClickListener(new b1b(this, (byte) 20));
                            } else {
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("^  ");
                                to2 to2Var2 = this.e3;
                                if (to2Var2 == null) {
                                    i4 = 0;
                                    to2Var2 = new to2(0, new s4b(w61Var, yle.u0(yle.xi, this.K0)));
                                    this.e3 = to2Var2;
                                } else {
                                    i4 = 0;
                                }
                                z11 = true;
                                spannableStringBuilder3.setSpan(to2Var2, i4, 1, 33);
                                str4 = null;
                                spannableStringBuilder3.append((CharSequence) fj6.M0(2131750069, null));
                                w61Var.setFilled(true);
                                w61Var.i(spannableStringBuilder3, !this.f3, true);
                                w61Var.g(null, !this.f3);
                                w61Var.setOnClickListener(new b1b(this, (byte) 19));
                            }
                            starGift3 = starGift;
                            z13 = z;
                            z21 = z3;
                            ukcVar4 = ukcVar3;
                            z14 = z10;
                            z15 = z7;
                            z18 = z9;
                            if (this.p3) {
                            }
                            if (starGift3 != null) {
                            }
                            if (starGift3 == null) {
                            }
                            od6 od6Var22 = this.b2;
                            if (z13) {
                            }
                            od6Var = this.d2;
                            if (z19) {
                            }
                            if (z2) {
                            }
                            od6Var.setVisibility(8);
                            if (this.f3) {
                            }
                            this.n1.setTitle(this.U2);
                            G2();
                        }
                        w61Var.setFilled(false);
                        int b4 = this.D2.b(v1());
                        SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                        spannableStringBuilder4.append((CharSequence) fj6.M0(2131749721, null));
                        Object obj = this.D2.get(b4);
                        if (!(obj instanceof voc) || (starGift2 = ((voc) obj).gift) == null || (document = starGift2.getDocument()) == null) {
                            z12 = true;
                        } else {
                            spannableStringBuilder4.append((CharSequence) " e");
                            z12 = true;
                            spannableStringBuilder4.setSpan(new nn(document, w61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                        }
                        w61Var.i(spannableStringBuilder4, this.f3 ^ z12, z12);
                        w61Var.g(null, this.f3 ^ z12);
                        w61Var.setOnClickListener(new e1b(this, b4, b3));
                    }
                    str4 = null;
                    z11 = true;
                    starGift3 = starGift;
                    z13 = z;
                    z21 = z3;
                    ukcVar4 = ukcVar3;
                    z14 = z10;
                    z15 = z7;
                    z18 = z9;
                    if (this.p3) {
                    }
                    if (starGift3 != null) {
                    }
                    if (starGift3 == null) {
                    }
                    od6 od6Var222 = this.b2;
                    if (z13) {
                    }
                    od6Var = this.d2;
                    if (z19) {
                    }
                    if (z2) {
                    }
                    od6Var.setVisibility(8);
                    if (this.f3) {
                    }
                    this.n1.setTitle(this.U2);
                    G2();
                }
                String M08 = fj6.M0(c4 ? 2131749803 : 2131749807, null);
                this.U2 = M08;
                r4bVar.i(0, M08, z ? null : !c4 ? fj6.M0(2131750026, null) : fj6.a0(null, null, 2131750027, s), j2(starGift));
                z16 = z33;
            }
        }
        z7 = z6;
        z9 = z16;
        jheVar = this.c2;
        jheVar.removeAllViews();
        if (ukcVar2 == null) {
        }
        if (ukcVar == null) {
        }
        k2d b222 = mk7.w1(this.a).b2(Long.valueOf(n));
        if (ukcVar3 == null) {
        }
        jheVar.h(i8, fj6.M0(2131744380, null));
        if (starGift.stars > 0) {
        }
        if (starGift.limited) {
            l9b.K0(jheVar, this.a, starGift, this.K0);
        }
        if (tL_textWithEntities2 != null) {
            jheVar.c(tL_textWithEntities2.text, tL_textWithEntities2.entities);
        }
        if (z10) {
        }
        if (this.o2) {
        }
        if (starGift instanceof TL_stars.TL_starGift) {
        }
        str4 = null;
        z11 = true;
        w61Var.setFilled(true);
        w61Var.i(fj6.M0(2131747363, null), !this.f3, true);
        w61Var.g(null, !this.f3);
        w61Var.setOnClickListener(new b1b(this, (byte) 20));
        starGift3 = starGift;
        z13 = z;
        z21 = z3;
        ukcVar4 = ukcVar3;
        z14 = z10;
        z15 = z7;
        z18 = z9;
        if (this.p3) {
        }
        if (starGift3 != null) {
        }
        if (starGift3 == null) {
        }
        od6 od6Var2222 = this.b2;
        if (z13) {
        }
        od6Var = this.d2;
        if (z19) {
        }
        if (z2) {
        }
        od6Var.setVisibility(8);
        if (this.f3) {
        }
        this.n1.setTitle(this.U2);
        G2();
    }

    @Override // dz0
    public final void m0() {
        super.m0();
        try {
            F(yle.b5);
            r4b r4bVar = this.Z1;
            if (r4bVar != null) {
                r4bVar.l();
            }
            to2 to2Var = this.e3;
            if (to2Var != null) {
                Drawable drawable = to2Var.c;
                if (drawable instanceof s4b) {
                    ((s4b) drawable).d.setColor(yle.u0(yle.xi, this.K0));
                    w61 w61Var = this.e2;
                    if (w61Var != null) {
                        w61Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02ee A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03af A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03ef A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x047b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0313  */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28, types: [ihe[], s61[], to2[]] */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r14v45 */
    /* JADX WARN: Type inference failed for: r14v51, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v53 */
    /* JADX WARN: Type inference failed for: r14v57 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.ViewGroup, jhe] */
    /* JADX WARN: Type inference failed for: r34v0 */
    /* JADX WARN: Type inference failed for: r35v0, types: [d01, dz0, v4b] */
    /* JADX WARN: Type inference failed for: r7v15, types: [android.view.View, w61] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2(voc vocVar, z6b z6bVar) {
        long j;
        int i;
        String M0;
        int i2;
        CharSequence charSequence;
        String str;
        String a0;
        int i3;
        boolean z;
        SpannableStringBuilder spannableStringBuilder;
        TL_stars.StarGift starGift;
        ?? r13;
        SpannableString spannableString;
        TL_stars.StarGift starGift2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        boolean z2;
        ?? r7;
        byte b;
        int i4;
        boolean z3;
        TL_stars.StarGift starGift3;
        TLRPC.Document document;
        byte b2;
        String str2;
        String str3;
        int i5;
        CharSequence charSequence2;
        String M02;
        String str4;
        String M03;
        TL_stars.StarGift starGift4;
        float f;
        float f2;
        ?? r14;
        boolean z4;
        h4b h4bVar;
        if (vocVar == null) {
            return;
        }
        int i6 = this.a;
        long j2 = this.R1;
        this.B2 = F1(i6, j2);
        this.C2 = vocVar;
        this.D2 = z6bVar;
        this.E2 = null;
        boolean z5 = this.N2;
        r4b r4bVar = this.Z1;
        if (!z5 && (h4bVar = this.M2) != null && h4bVar.o && h4bVar.l != null) {
            h4bVar.a();
            this.M2 = null;
            r4bVar.b.setVisibility(0);
            r4bVar.c.setVisibility(4);
        }
        this.Y1.a(this.a, vocVar);
        String s = gj3.s(j2);
        long n = gj3.n(vocVar.from_id);
        boolean v = faf.v(mk7.w1(this.a).b2(Long.valueOf(n)));
        int g = ((int) mk7.w1(this.a).r4.N3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - vocVar.date);
        long e = t9f.h(this.a).e();
        if ((vocVar.flags & 2) == 0) {
            n = 2666000;
        }
        int i7 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        boolean z6 = i7 < 0;
        TLRPC.TL_textWithEntities tL_textWithEntities2 = vocVar.message;
        boolean z7 = vocVar.refunded;
        TL_stars.StarGift starGift5 = vocVar.gift;
        if (starGift5 instanceof TL_stars.TL_starGiftUnique) {
            str2 = starGift5.owner_address;
            str3 = starGift5.gift_address;
            b2 = starGift5.host_id != null ? (byte) 1 : (byte) 0;
            o2((TL_stars.TL_starGiftUnique) starGift5, z7, !vocVar.name_hidden ? mk7.w1(this.a).f2(gj3.n(vocVar.from_id)) : null, vocVar.message);
            i = i7;
            b = 0;
        } else {
            boolean z8 = this.B2 && e == n && i7 >= 0;
            boolean I1 = I1(this.a, A1());
            u1();
            r4bVar.f(starGift5, false, false, I1);
            r4bVar.setShowOptions(d1());
            ?? r2 = this.c2;
            r2.removeAllViews();
            ?? r34 = "";
            if (z8) {
                if (vocVar.gift_num == 0 || (starGift4 = vocVar.gift) == null || starGift4.title == null) {
                    j = e;
                    str4 = null;
                    M03 = fj6.M0(2131749806, null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(vocVar.gift.title);
                    sb.append(" #");
                    j = e;
                    M03 = zt6.m(vocVar.gift_num, ',', sb);
                    str4 = null;
                }
                this.U2 = M03;
                CharSequence charSequence3 = str4;
                if (!z7) {
                    if (vocVar.can_upgrade) {
                        charSequence3 = nm.X2(fj6.M0(2131749863, str4));
                    } else {
                        long j3 = vocVar.convert_stars;
                        charSequence3 = j3 > 0 ? nm.X2(fj6.H(',', "Gift2SelfInfoConvert", (int) j3)) : nm.X2(fj6.M0(2131749870, null));
                    }
                }
                r4bVar.i(0, M03, charSequence3, j2(vocVar.gift));
            } else {
                j = e;
                if (!z6 || this.B2) {
                    boolean z9 = this.B2;
                    if (!z9 || vocVar.can_upgrade) {
                        i = i7;
                        if (vocVar.upgrade_stars > 0) {
                            String M04 = fj6.M0(z9 ? 2131749807 : 2131749808, null);
                            this.U2 = M04;
                            r4bVar.i(0, M04, z7 ? null : this.B2 ? fj6.M0(2131750026, null) : null, j2(vocVar.gift));
                            if (j == n || z6) {
                                this.c2.n(fj6.M0(2131750071, null), this.a, n, new h1b(this, n, (byte) 11), (n != j || n == 2666000 || v || faf.z(mk7.w1(this.a).b2(Long.valueOf(n))) || z6) ? null : fj6.M0(2131750162, null), new h1b(this, n, (byte) 12));
                            }
                            r2.g(fj6.M0(2131744380, null), fj6.a0(null, null, 2131742094, fj6.D0().r0().format(new Date(vocVar.date * 1000)), fj6.D0().o0().format(new Date(vocVar.date * 1000))), null, null);
                            String M05 = fj6.M0(2131749713, null);
                            String concat = "⭐️ ".concat(fj6.E(vocVar.gift.stars + vocVar.upgrade_stars, ','));
                            if (b1() || z7) {
                                r13 = 0;
                                spannableString = r34;
                            } else {
                                r13 = 0;
                                spannableString = t61.b(fj6.H(',', "Gift2ButtonSell", (int) vocVar.convert_stars), new f1b(this, (byte) 14), this.K0, null);
                            }
                            r2.g(M05, l9b.j1(false, TextUtils.concat(concat, " ", spannableString), 0.8f, r13), r13, r13);
                            starGift2 = vocVar.gift;
                            if (starGift2.limited && !z7) {
                                l9b.K0(r2, this.a, starGift2, this.K0);
                            }
                            tL_textWithEntities = vocVar.message;
                            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text) && !z7) {
                                TLRPC.TL_textWithEntities tL_textWithEntities3 = vocVar.message;
                                r2.c(tL_textWithEntities3.text, tL_textWithEntities3.entities);
                            }
                            z2 = this.B2;
                            r7 = this.e2;
                            if (!z2 && vocVar.can_upgrade) {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                                to2 to2Var = this.e3;
                                if (to2Var == null) {
                                    i5 = 0;
                                    to2Var = new to2(0, new s4b(r7, yle.u0(yle.xi, this.K0)));
                                    this.e3 = to2Var;
                                } else {
                                    i5 = 0;
                                }
                                spannableStringBuilder2.setSpan(to2Var, i5, 1, 33);
                                if (vocVar.upgrade_stars > 0) {
                                    charSequence2 = null;
                                    M02 = fj6.M0(2131749741, null);
                                } else {
                                    charSequence2 = null;
                                    M02 = fj6.M0(2131749740, null);
                                }
                                spannableStringBuilder2.append((CharSequence) M02);
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder2, !this.f3, true);
                                r7.g(charSequence2, !this.f3);
                                r7.setOnClickListener(new o2b(this, (byte) 7));
                            } else if (!this.o2 && z2 && this.T1 != null && this.D2 != null && v1() >= 0 && this.D2.b(v1()) >= 0) {
                                r7.setFilled(false);
                                int b3 = this.D2.b(v1());
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                spannableStringBuilder3.append((CharSequence) fj6.M0(2131749721, null));
                                Object obj = this.D2.get(b3);
                                if (!(obj instanceof voc) || (starGift3 = ((voc) obj).gift) == null || (document = starGift3.getDocument()) == null) {
                                    z3 = true;
                                } else {
                                    spannableStringBuilder3.append((CharSequence) " e");
                                    z3 = true;
                                    spannableStringBuilder3.setSpan(new nn(document, r7.getTextPaint().getFontMetricsInt()), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 33);
                                }
                                r7.i(spannableStringBuilder3, this.f3 ^ z3, z3);
                                r7.g(null, this.f3 ^ z3);
                                r7.setOnClickListener(new e1b(this, b3, (byte) 3));
                            } else if ((vocVar.gift instanceof TL_stars.TL_starGift) || TextUtils.isEmpty(vocVar.prepaid_upgrade_hash)) {
                                r7.setFilled(true);
                                r7.i(fj6.M0(2131747363, null), !this.f3, true);
                                r7.g(null, !this.f3);
                                b = 0;
                                r7.setOnClickListener(new b1b(this, b));
                                b2 = b;
                                str2 = null;
                                str3 = null;
                            } else {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder("^  ");
                                to2 to2Var2 = this.e3;
                                if (to2Var2 == null) {
                                    i4 = 0;
                                    to2Var2 = new to2(0, new s4b(r7, yle.u0(yle.xi, this.K0)));
                                    this.e3 = to2Var2;
                                } else {
                                    i4 = 0;
                                }
                                spannableStringBuilder4.setSpan(to2Var2, i4, 1, 33);
                                spannableStringBuilder4.append((CharSequence) fj6.M0(2131750069, null));
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder4, !this.f3, true);
                                r7.g(null, !this.f3);
                                r7.setOnClickListener(new o2b(this, (byte) 8));
                            }
                            b = 0;
                            b2 = b;
                            str2 = null;
                            str3 = null;
                        }
                    } else {
                        i = i7;
                    }
                    if (vocVar.gift_num == 0 || (starGift = vocVar.gift) == null || starGift.title == null) {
                        M0 = fj6.M0(z9 ? 2131749807 : 2131749808, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(vocVar.gift.title);
                        sb2.append(" #");
                        M0 = zt6.m(vocVar.gift_num, ',', sb2);
                    }
                    this.U2 = M0;
                    if (z7 || !this.B2) {
                        i2 = 0;
                        charSequence = null;
                    } else {
                        if (!v && b1()) {
                            if (this.B2) {
                                a0 = fj6.H(',', g <= 0 ? z6 ? "Gift2Info2ChannelExpired" : "Gift2Info2Expired" : z6 ? "Gift2Info3Channel" : "Gift2Info3", (int) vocVar.convert_stars);
                            } else {
                                a0 = fj6.K("Gift2Info2Out", (int) vocVar.convert_stars, ',', s);
                            }
                            str = null;
                        } else if (this.B2) {
                            if (vocVar.unsaved) {
                                i3 = z6 ? 2131750051 : 2131750056;
                                str = null;
                            } else {
                                str = null;
                                i3 = z6 ? 2131750050 : 2131750055;
                            }
                            a0 = fj6.M0(i3, str);
                        } else {
                            str = null;
                            a0 = fj6.a0(null, null, (!vocVar.can_upgrade || vocVar.upgrade_stars <= 0) ? 2131750044 : 2131750043, s);
                        }
                        SpannableStringBuilder X2 = nm.X2(a0);
                        if (v || !b1()) {
                            z = true;
                            spannableStringBuilder = r34;
                        } else {
                            z = true;
                            spannableStringBuilder = nm.I2(nm.U2(fj6.M0(2131749988, str).replace(' ', (char) 160), new p2b(this, (byte) 4)), true);
                        }
                        boolean z10 = z;
                        CharSequence[] charSequenceArr = new CharSequence[3];
                        i2 = 0;
                        charSequenceArr[0] = X2;
                        charSequenceArr[z10 ? 1 : 0] = " ";
                        charSequenceArr[2] = spannableStringBuilder;
                        charSequence = TextUtils.concat(charSequenceArr);
                    }
                    r4bVar.i(i2, M0, charSequence, j2(vocVar.gift));
                    if (j == n) {
                    }
                    this.c2.n(fj6.M0(2131750071, null), this.a, n, new h1b(this, n, (byte) 11), (n != j || n == 2666000 || v || faf.z(mk7.w1(this.a).b2(Long.valueOf(n))) || z6) ? null : fj6.M0(2131750162, null), new h1b(this, n, (byte) 12));
                    r2.g(fj6.M0(2131744380, null), fj6.a0(null, null, 2131742094, fj6.D0().r0().format(new Date(vocVar.date * 1000)), fj6.D0().o0().format(new Date(vocVar.date * 1000))), null, null);
                    String M052 = fj6.M0(2131749713, null);
                    String concat2 = "⭐️ ".concat(fj6.E(vocVar.gift.stars + vocVar.upgrade_stars, ','));
                    if (b1()) {
                    }
                    r13 = 0;
                    spannableString = r34;
                    r2.g(M052, l9b.j1(false, TextUtils.concat(concat2, " ", spannableString), 0.8f, r13), r13, r13);
                    starGift2 = vocVar.gift;
                    if (starGift2.limited) {
                        l9b.K0(r2, this.a, starGift2, this.K0);
                    }
                    tL_textWithEntities = vocVar.message;
                    if (tL_textWithEntities != null) {
                        TLRPC.TL_textWithEntities tL_textWithEntities32 = vocVar.message;
                        r2.c(tL_textWithEntities32.text, tL_textWithEntities32.entities);
                    }
                    z2 = this.B2;
                    r7 = this.e2;
                    if (!z2) {
                    }
                    if (!this.o2) {
                    }
                    if (vocVar.gift instanceof TL_stars.TL_starGift) {
                    }
                    r7.setFilled(true);
                    r7.i(fj6.M0(2131747363, null), !this.f3, true);
                    r7.g(null, !this.f3);
                    b = 0;
                    r7.setOnClickListener(new b1b(this, b));
                    b2 = b;
                    str2 = null;
                    str3 = null;
                } else {
                    String M06 = fj6.M0(2131749808, null);
                    this.U2 = M06;
                    r4bVar.i(0, M06, null, i2(vocVar.gift.released_by));
                }
            }
            i = i7;
            if (j == n) {
            }
            this.c2.n(fj6.M0(2131750071, null), this.a, n, new h1b(this, n, (byte) 11), (n != j || n == 2666000 || v || faf.z(mk7.w1(this.a).b2(Long.valueOf(n))) || z6) ? null : fj6.M0(2131750162, null), new h1b(this, n, (byte) 12));
            r2.g(fj6.M0(2131744380, null), fj6.a0(null, null, 2131742094, fj6.D0().r0().format(new Date(vocVar.date * 1000)), fj6.D0().o0().format(new Date(vocVar.date * 1000))), null, null);
            String M0522 = fj6.M0(2131749713, null);
            String concat22 = "⭐️ ".concat(fj6.E(vocVar.gift.stars + vocVar.upgrade_stars, ','));
            if (b1()) {
            }
            r13 = 0;
            spannableString = r34;
            r2.g(M0522, l9b.j1(false, TextUtils.concat(concat22, " ", spannableString), 0.8f, r13), r13, r13);
            starGift2 = vocVar.gift;
            if (starGift2.limited) {
            }
            tL_textWithEntities = vocVar.message;
            if (tL_textWithEntities != null) {
            }
            z2 = this.B2;
            r7 = this.e2;
            if (!z2) {
            }
            if (!this.o2) {
            }
            if (vocVar.gift instanceof TL_stars.TL_starGift) {
            }
            r7.setFilled(true);
            r7.i(fj6.M0(2131747363, null), !this.f3, true);
            r7.g(null, !this.f3);
            b = 0;
            r7.setOnClickListener(new b1b(this, b));
            b2 = b;
            str2 = null;
            str3 = null;
        }
        boolean z11 = vocVar.refunded;
        od6 od6Var = this.b2;
        if (z11) {
            od6Var.setVisibility(b);
            od6Var.setText(fj6.M0(2131749922, null));
            ane.X(od6Var, yle.k7, this.K0);
            f = 2.6666667f;
            f2 = 0.66f;
        } else if (b2 == 0 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 2.6666667f;
            f2 = 0.66f;
            if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && this.B2 && (vocVar.gift instanceof TL_stars.TL_starGift) && vocVar.name_hidden) {
                od6Var.setVisibility(0);
                od6Var.setText(fj6.M0((tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? 2131750058 : 2131750057, null));
                ane.X(od6Var, yle.k5, this.K0);
            } else {
                od6Var.setVisibility(8);
            }
        } else {
            f2 = 0.66f;
            f = 2.6666667f;
            od6Var.setText(nm.J2(nm.S2(fj6.M0(2131750059, null), -1, 0, new c1b(this, str3, (byte) 0), null), true, nm.M(2.6666667f), nm.M(0.66f)));
            od6Var.setVisibility(0);
            ane.X(od6Var, yle.k5, this.K0);
        }
        od6 od6Var2 = this.d2;
        if (b2 == 0 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            od6Var2.setText(nm.J2(nm.S2(fj6.M0(2131750059, null), -1, 0, new c1b(this, str3, (byte) 1), null), true, nm.M(f), nm.M(f2)));
            od6Var2.setVisibility(0);
            r14 = 0;
        } else if (this.B2 && F1(this.a, j2)) {
            if (i >= 0) {
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                if (vocVar.unsaved) {
                    spannableStringBuilder5.append((CharSequence) ". ");
                    spannableStringBuilder5.setSpan(new to2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                }
                spannableStringBuilder5.append((CharSequence) nm.S2(fj6.M0(!vocVar.unsaved ? 2131749932 : 2131749935, null), -1, 0, new f1b(this, (byte) 12), null));
                od6Var2.setText(nm.J2(spannableStringBuilder5, true, nm.M(f), nm.M(f2)));
                z4 = false;
            } else {
                z4 = false;
                od6Var2.setText(nm.J2(nm.S2(fj6.M0(!vocVar.unsaved ? 2131750131 : 2131750132, null), -1, 0, new f1b(this, (byte) 12), null), true, nm.M(f), nm.M(f2)));
            }
            od6Var2.setVisibility(z4 ? 1 : 0);
            r14 = z4;
        } else {
            r14 = 0;
            od6Var2.setVisibility(8);
        }
        if (this.f3) {
            D2(r14, r14, null);
            this.l1.m0(1);
            this.f3 = r14;
        }
        this.n1.setTitle(this.U2);
        G2();
    }

    public final void n2(String str, TL_stars.TL_starGiftUnique tL_starGiftUnique, z6b z6bVar) {
        float f;
        h4b h4bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        this.F2 = str;
        this.G2 = tL_starGiftUnique;
        this.D2 = z6bVar;
        this.H2 = (this.j3 != null || tL_starGiftUnique.resell_amount == null || F1(this.a, gj3.n(tL_starGiftUnique.owner_id)) || D1(this.a, tL_starGiftUnique) || H1(tL_starGiftUnique)) ? false : true;
        if (!this.N2 && (h4bVar = this.M2) != null && h4bVar.o && (tL_starGiftUnique2 = h4bVar.l) != null && tL_starGiftUnique2.id != tL_starGiftUnique.id) {
            h4bVar.a();
            this.M2 = null;
            r4b r4bVar = this.Z1;
            r4bVar.b.setAlpha(1.0f);
            r4bVar.c.setAlpha(0.0f);
        }
        this.Y1.a(this.a, this.C2);
        o2(tL_starGiftUnique, false, null, null);
        String str2 = tL_starGiftUnique.owner_address;
        String str3 = tL_starGiftUnique.gift_address;
        boolean z = tL_starGiftUnique.host_id != null;
        TL_wallet.walletTransaction wallettransaction = this.j3;
        od6 od6Var = this.b2;
        if (wallettransaction != null || !z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            od6Var.setVisibility(8);
        } else {
            f = 0.66f;
            od6Var.setText(nm.J2(nm.S2(fj6.M0(2131750059, null), -1, 0, new c1b(this, str3, (byte) 3), null), true, nm.M(2.6666667f), nm.M(0.66f)));
            od6Var.setVisibility(0);
            ane.X(od6Var, yle.k5, this.K0);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.j3;
        od6 od6Var2 = this.d2;
        if (wallettransaction2 != null || z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            od6Var2.setVisibility(8);
        } else {
            od6Var2.setText(nm.J2(nm.S2(fj6.M0(2131750059, null), -1, 0, new c1b(this, str3, (byte) 4), null), true, nm.M(2.6666667f), nm.M(f)));
            od6Var2.setVisibility(0);
        }
        H2();
        if (this.H2) {
            p2(tL_starGiftUnique);
            this.e2.setOnClickListener(new b1b(this, (byte) 18));
        }
        boolean g1 = g1();
        w61 w61Var = this.f2;
        if ((w61Var.getVisibility() == 0) != g1) {
            w61Var.setVisibility(g1 ? 0 : 8);
            e3b e3bVar = this.a2;
            e3bVar.setPadding(e3bVar.getPaddingLeft(), e3bVar.getPaddingTop(), e3bVar.getPaddingRight(), nm.M(g1 ? 124.0f : 68.0f));
        }
        if (this.f3) {
            D2(0, false, null);
            this.l1.m0(1);
            this.f3 = false;
        }
        G2();
    }

    public final int o1() {
        if (this.c3.d(1)) {
            return this.p2.getMeasuredHeight();
        }
        if (this.c3.d(2)) {
            return this.y2.getMeasuredHeight();
        }
        if (this.c3.d(3)) {
            return this.A2.getMeasuredHeight();
        }
        if (this.c3.d(4)) {
            return 0;
        }
        return this.a2.getMeasuredHeight();
    }

    /* JADX WARN: Code restructure failed: missing block: B:330:0x0bc7, code lost:
    
        if (r4.owner_id != null) goto L392;
     */
    /* JADX WARN: Code restructure failed: missing block: B:391:0x06bf, code lost:
    
        if (((ygc) r7).drop_original_details_stars >= 0) goto L230;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x07b4  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0b23  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0cb9  */
    /* JADX WARN: Removed duplicated region for block: B:305:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0b32  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0b51  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0b15  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x07ae  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x024d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02a3  */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23, types: [ihe[], java.lang.String, s61[]] */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27, types: [ihe[], java.lang.String, s61[]] */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v61 */
    /* JADX WARN: Type inference failed for: r12v66 */
    /* JADX WARN: Type inference failed for: r12v67 */
    /* JADX WARN: Type inference failed for: r15v31 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v41 */
    /* JADX WARN: Type inference failed for: r15v42 */
    /* JADX WARN: Type inference failed for: r15v5, types: [ihe[], java.lang.String, s61[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z, TLObject tLObject, TLRPC.TL_textWithEntities tL_textWithEntities) {
        r4b r4bVar;
        byte b;
        CharSequence charSequence;
        CharSequence charSequence2;
        Spannable spannable;
        jhe jheVar;
        ?? r12;
        Class cls;
        byte b2;
        ?? r15;
        String str;
        Class cls2;
        nsc nscVar;
        float f;
        r4b r4bVar2;
        Class cls3;
        Class cls4;
        Class cls5;
        h4b h4bVar;
        TL_stars.TL_starGiftUnique tL_starGiftUnique2;
        boolean z2;
        TL_stars.StarGift starGift;
        TLRPC.Document document;
        h4b h4bVar2;
        boolean z3;
        ?? r11;
        int i;
        ?? r112;
        int i2;
        SpannableString spannableString;
        Spannable spannable2;
        CharSequence V;
        CharSequence V2;
        TLRPC.Message message;
        String str2;
        dc7 dc7Var;
        jhe jheVar2;
        jhe jheVar3;
        final byte b3;
        Object obj;
        byte b4;
        int i3;
        TL_wallet.nftItem nftitem;
        String str3;
        TL_wallet.nftItem nftitem2;
        String str4;
        ztf ztfVar;
        h4b h4bVar3;
        TL_stars.TL_starGiftUnique tL_starGiftUnique3;
        long n = gj3.n(tL_starGiftUnique.owner_id);
        long n2 = gj3.n(tL_starGiftUnique.host_id);
        StringBuilder sb = new StringBuilder();
        sb.append(tL_starGiftUnique.title);
        sb.append(" #");
        this.U2 = zt6.m(tL_starGiftUnique.num, ',', sb);
        boolean z4 = this.N2;
        r4b r4bVar3 = this.Z1;
        if (!z4 && (h4bVar3 = this.M2) != null && h4bVar3.o && (tL_starGiftUnique3 = h4bVar3.l) != null && tL_starGiftUnique3.id != tL_starGiftUnique.id) {
            h4bVar3.a();
            this.M2 = null;
            r4bVar3.b.setAlpha(1.0f);
            r4bVar3.c.setAlpha(0.0f);
        } else if (z4 && this.M2 == null) {
            this.M2 = new h4b(r4bVar3);
        }
        byte b5 = 1;
        boolean z5 = this.j3 == null;
        r4bVar3.setInWallet(z5 && this.g3 == null && B2(tL_starGiftUnique));
        TextPaint textPaint = r4bVar3.K;
        boolean z6 = z5 && G1(this.a, n);
        boolean z7 = z5 && G1(this.a, n2);
        boolean I1 = I1(this.a, A1());
        u1();
        r4bVar3.f(tL_starGiftUnique, z6, z7, I1);
        r4bVar3.setShowOptions(false);
        byte b6 = 12;
        byte b7 = 9;
        if (this.g3 != null) {
            if (this.i3 != null) {
                r4bVar3.j(new b1b(this, b5), this.h3 == null ? null : new b1b(this, (byte) 7), new b1b(this, b7), true);
                frf frfVar = this.i3;
                auf aufVar = frfVar.b.s0;
                r4bVar3.setWalletCard((aufVar == null || (nftitem2 = frfVar.a) == null || (str4 = nftitem2.address) == null || (ztfVar = (ztf) aufVar.f.get(str4)) == null || !ztfVar.b()) ? false : true);
            } else {
                r4bVar3.j(new b1b(this, (byte) 10), this.h3 == null ? null : new b1b(this, (byte) 11), new b1b(this, b6), tL_starGiftUnique.host_id != null);
            }
            erf erfVar = this.h3;
            if (erfVar != null) {
                i3 = ((e) erfVar.c).currentAccount;
                boolean G = auf.G(i3, erfVar.a.slug);
                erf erfVar2 = this.h3;
                auf aufVar2 = erfVar2.c.s0;
                boolean z8 = (aufVar2 == null || (nftitem = erfVar2.b) == null || (str3 = nftitem.address) == null || !str3.equals(aufVar2.T0)) ? false : true;
                r89 r89Var = r4bVar3.N;
                r89Var.a(R.drawable.filled_card_color, fj6.M0(z8 ? 2131742510 : 2131742516, null), false);
                r89Var.setAlpha((G || z8) ? 1.0f : 0.5f);
            }
        }
        lsc lscVar = (lsc) h7b.i(tL_starGiftUnique.attributes, lsc.class);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) tL_starGiftUnique.title);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "#".concat(fj6.E(tL_starGiftUnique.num, ',')));
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
        jsc jscVar = (jsc) h7b.i(tL_starGiftUnique.attributes, jsc.class);
        if (!r4bVar3.S || jscVar == null) {
            r4bVar = r4bVar3;
            spannableStringBuilder.setSpan(new yl((byte) 2, ex7.T2, false), length, spannableStringBuilder.length(), 33);
        } else {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(jscVar.text_color | (-16777216)), length, spannableStringBuilder.length(), 33);
            r4bVar = r4bVar3;
        }
        TL_wallet.walletTransaction wallettransaction = this.j3;
        if (wallettransaction == null || w38.c(wallettransaction) == null) {
            TL_wallet.walletTransaction wallettransaction2 = this.j3;
            if (wallettransaction2 != null) {
                charSequence = fj6.M0(wallettransaction2.incoming ? 2131742482 : 2131742481, null);
            } else {
                if (tLObject != null) {
                    b = 1;
                    charSequence2 = nm.X2(fj6.a0(null, null, 2131743297, gj3.t(tLObject)));
                } else {
                    b = 1;
                    if (tL_starGiftUnique.released_by != null || lscVar == null) {
                        charSequence = null;
                        if (tL_textWithEntities != null || textPaint == null) {
                            spannable = null;
                        } else {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                            dc7.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
                            spannable = dc7.Q5(oz3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                        }
                        r4b r4bVar4 = r4bVar;
                        r4bVar4.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                        this.n3 = null;
                        jhe jheVar4 = this.c2;
                        jheVar4.removeAllViews();
                        if (z) {
                            jheVar = jheVar4;
                            r12 = b;
                            cls = jsc.class;
                            b2 = 0;
                            r15 = 0;
                        } else {
                            ukc ukcVar = tL_starGiftUnique.host_id;
                            String str5 = tL_starGiftUnique.owner_address;
                            if (ukcVar != null) {
                                if (TextUtils.isEmpty(str5)) {
                                    jheVar3 = jheVar4;
                                    b3 = 0;
                                } else {
                                    final String str6 = tL_starGiftUnique.owner_address;
                                    jheVar3 = jheVar4;
                                    b3 = 0;
                                    V0(jheVar3, fj6.M0(2131750060, null), str6, 14.0f, 2.0f, this.K0).setOnClickListener(new View.OnClickListener(this) { // from class: g1b
                                        public final /* synthetic */ v4b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b8 = b3;
                                            String str7 = str6;
                                            v4b v4bVar = this.b;
                                            switch (b8) {
                                                case 0:
                                                    nm.g(str7);
                                                    v4bVar.i().Q(R.raw.copy, 36, fj6.M0(2131742611, null)).k(false);
                                                    break;
                                                case 1:
                                                    nm.g(str7);
                                                    v4bVar.i().Q(R.raw.copy, 36, fj6.M0(2131742611, null)).k(false);
                                                    break;
                                                default:
                                                    nm.g(str7);
                                                    v4bVar.i().Q(R.raw.copy, 36, fj6.M0(2131742611, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                if (n2 != 0) {
                                    b2 = b3;
                                    obj = null;
                                    byte b8 = b;
                                    this.n3 = ((ghe) this.c2.p(fj6.M0(2131750061, null), this.a, n2, new h1b(this, n2, b3)).getChildAt(b8)).getChildAt(b2);
                                    b4 = b8;
                                    cls = jsc.class;
                                } else {
                                    b2 = b3;
                                    obj = null;
                                    b4 = b;
                                    cls = jsc.class;
                                }
                                jheVar = jheVar3;
                                r12 = b4;
                                r15 = obj;
                            } else {
                                final byte b9 = b;
                                b2 = 0;
                                r15 = 0;
                                r15 = 0;
                                if (TextUtils.isEmpty(str5)) {
                                    jhe jheVar5 = jheVar4;
                                    if (n == 0) {
                                        jheVar2 = jheVar5;
                                        if (tL_starGiftUnique.owner_name != null) {
                                            jheVar5.g(fj6.M0(2131749963, null), tL_starGiftUnique.owner_name, null, null);
                                            jheVar2 = jheVar5;
                                        }
                                    } else {
                                        cls = jsc.class;
                                        byte b10 = b9;
                                        this.n3 = ((ghe) this.c2.p(fj6.M0(2131749963, null), this.a, n, new h1b(this, n, b9)).getChildAt(b10 == true ? 1 : 0)).getChildAt(0);
                                        jheVar = jheVar5;
                                        r12 = b10;
                                    }
                                } else {
                                    final String str7 = tL_starGiftUnique.owner_address;
                                    jheVar2 = jheVar4;
                                    V0(jheVar4, fj6.M0(2131749963, null), str7, 14.0f, 2.0f, this.K0).setOnClickListener(new View.OnClickListener(this) { // from class: g1b
                                        public final /* synthetic */ v4b b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b82 = b9;
                                            String str72 = str7;
                                            v4b v4bVar = this.b;
                                            switch (b82) {
                                                case 0:
                                                    nm.g(str72);
                                                    v4bVar.i().Q(R.raw.copy, 36, fj6.M0(2131742611, null)).k(false);
                                                    break;
                                                case 1:
                                                    nm.g(str72);
                                                    v4bVar.i().Q(R.raw.copy, 36, fj6.M0(2131742611, null)).k(false);
                                                    break;
                                                default:
                                                    nm.g(str72);
                                                    v4bVar.i().Q(R.raw.copy, 36, fj6.M0(2131742611, null)).k(false);
                                                    break;
                                            }
                                        }
                                    });
                                }
                                r12 = b9;
                                cls = jsc.class;
                                jheVar = jheVar2;
                            }
                        }
                        W0(h7b.i(tL_starGiftUnique.attributes, lsc.class));
                        W0(h7b.i(tL_starGiftUnique.attributes, psc.class));
                        W0(h7b.i(tL_starGiftUnique.attributes, cls));
                        String str8 = "+";
                        if (!z) {
                            if (this.E2 == null) {
                                jheVar.g(fj6.M0(2131749931, r15), fj6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(fj6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r15, r15);
                            } else if (this.J2) {
                                jheVar.g(fj6.M0(2131749931, r15), fj6.H(',', "Gift2QuantityIssued1", tL_starGiftUnique.availability_issued).concat(fj6.H(',', "Gift2QuantityIssued2", tL_starGiftUnique.availability_total)), r15, r15);
                            } else {
                                TextView textView = (TextView) ((ghe) jheVar.g(fj6.M0(2131749931, r15), "", r15, r15).getChildAt(r12)).getChildAt(b2);
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                                xh6 xh6Var = new xh6(textView, nm.M(90.0f), b2, this.K0);
                                int i4 = yle.A6;
                                xh6Var.a(yle.q1(0.21f, yle.u0(i4, this.K0)), yle.q1(0.08f, yle.u0(i4, this.K0)));
                                spannableStringBuilder3.setSpan(xh6Var, 0, r12, 33);
                                textView.setText(spannableStringBuilder3, TextView.BufferType.SPANNABLE);
                                if (!this.I2 && !this.J2 && (dc7Var = this.E2) != null) {
                                    this.I2 = r12;
                                    int j1 = dc7Var.j1();
                                    y1e y1eVar = new y1e();
                                    y1eVar.id.add(mk7.l1(j1));
                                    ConnectionsManager.getInstance(this.a).sendRequest(y1eVar, new j32(this, j1, (byte) 5));
                                }
                            }
                            if (!TextUtils.isEmpty(tL_starGiftUnique.slug) && (tL_starGiftUnique.flags & 256) != 0) {
                                ck0.h();
                                String f2 = ck0.f(tL_starGiftUnique.value_currency, ck0.h().g(tL_starGiftUnique.value_currency), tL_starGiftUnique.value_amount, r12);
                                String e = ck0.h().e(tL_starGiftUnique.value_amount, tL_starGiftUnique.value_currency);
                                if (TLObject.hasFlag(tL_starGiftUnique.flags, TLObject.FLAG_22)) {
                                    long j = tL_starGiftUnique.value_week_ago_usd_amount;
                                    if (j > 0) {
                                        cls2 = cls;
                                        long round = Math.round(((tL_starGiftUnique.value_usd_amount - j) * 100.0d) / j);
                                        if (round == 0) {
                                            str = "+";
                                            str2 = null;
                                            String M0 = fj6.M0(2131749251, null);
                                            String str9 = str2;
                                            if (str2 == null) {
                                                str9 = h50.i("~", f2);
                                            }
                                            this.c2.f(M0, str9, fj6.M0(2131749250, null), new uka((Object) this, (Object) tL_starGiftUnique, (Object) e, (byte) 12), null);
                                            nscVar = (nsc) h7b.i(tL_starGiftUnique.attributes, nsc.class);
                                            if (nscVar == null) {
                                                if ((nscVar.flags & 1) != 0) {
                                                    long n3 = gj3.n(nscVar.sender_id);
                                                    f = 14.0f;
                                                    spannableString = new SpannableString(gj3.k(t9f.w0, n3));
                                                    spannableString.setSpan(new z2b(this, n3), 0, spannableString.length(), 33);
                                                } else {
                                                    f = 14.0f;
                                                    spannableString = null;
                                                }
                                                long n4 = gj3.n(nscVar.recipient_id);
                                                SpannableString spannableString2 = new SpannableString(gj3.k(t9f.w0, n4));
                                                spannableString2.setSpan(new a3b(this, n4), 0, spannableString2.length(), 33);
                                                if (nscVar.message != null) {
                                                    TextPaint textPaint2 = new TextPaint(1);
                                                    textPaint2.setTextSize(nm.M(f));
                                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(nscVar.message.text);
                                                    dc7.b(spannableStringBuilder4, nscVar.message.entities, false, false, false, false, 0);
                                                    spannable2 = dc7.Q5(oz3.m(spannableStringBuilder4, textPaint2.getFontMetricsInt(), false, null, 0), nscVar.message.entities, textPaint2.getFontMetricsInt(), false);
                                                } else {
                                                    spannable2 = null;
                                                }
                                                String replaceAll = fj6.D0().B0().format(nscVar.date * 1000).replaceAll("\\.", "/");
                                                if (nscVar.sender_id != nscVar.recipient_id) {
                                                    if (spannableString == null) {
                                                        V = spannable2 == null ? fj6.V(null, null, 2131750264, spannableString2, replaceAll) : fj6.V(null, null, 2131750263, spannableString2, replaceAll, spannable2);
                                                    } else if (spannable2 == null) {
                                                        V2 = fj6.V(null, null, 2131750266, spannableString, spannableString2, replaceAll);
                                                        V = V2;
                                                    } else {
                                                        V = fj6.V(null, null, 2131750265, spannableString, spannableString2, replaceAll, spannable2);
                                                    }
                                                    if (F1(this.a, gj3.n(tL_starGiftUnique.owner_id))) {
                                                    }
                                                    hhe b11 = jheVar.b(V);
                                                    b11.setFilled(true);
                                                    qza qzaVar = (qza) b11.getChildAt(0);
                                                    qzaVar.setTextSize(1, 12.0f);
                                                    qzaVar.setGravity(17);
                                                } else if (spannable2 == null) {
                                                    V = fj6.V(null, null, 2131750262, spannableString, replaceAll);
                                                    if (F1(this.a, gj3.n(tL_starGiftUnique.owner_id))) {
                                                        voc vocVar = this.C2;
                                                        if (vocVar == null || vocVar.drop_original_details_stars < 0) {
                                                            dc7 dc7Var2 = this.E2;
                                                            if (dc7Var2 != null && (message = dc7Var2.k) != null) {
                                                                aec aecVar = message.action;
                                                                if (aecVar instanceof ygc) {
                                                                }
                                                            }
                                                        }
                                                        LinearLayout linearLayout = new LinearLayout(getContext());
                                                        linearLayout.setPadding(nm.M(12.66f), nm.M(9.33f), nm.M(12.66f), nm.M(9.33f));
                                                        linearLayout.setOrientation(0);
                                                        qza qzaVar2 = new qza(getContext());
                                                        ane.X(qzaVar2, yle.A6, this.K0);
                                                        ane.G(qzaVar2, yle.Rc, this.K0);
                                                        qzaVar2.setTextSize(1, 12.0f);
                                                        qzaVar2.setGravity(3);
                                                        qzaVar2.setText(V);
                                                        linearLayout.addView(qzaVar2, euh.p(-1, -2, 1.0f, 19));
                                                        ImageView imageView = new ImageView(getContext());
                                                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                                                        int i5 = yle.xi;
                                                        qw9 W = yle.W(yle.q1(0.1f, yle.u0(i5, this.K0)), 6, 6);
                                                        wme K = ane.K(0.1f, i5);
                                                        ule uleVar = this.K0;
                                                        imageView.setBackground(W);
                                                        ane.j(imageView, W, null, K, uleVar);
                                                        imageView.setImageResource(R.drawable.menu_delete_old);
                                                        ane.s(imageView, i5, this.K0, PorterDuff.Mode.SRC_IN);
                                                        u0i.a(imageView);
                                                        imageView.setOnClickListener(new rz8(this, V, (byte) 20));
                                                        linearLayout.addView(imageView, euh.q(32, 32, 0.0f, 21, 8, 0, 0, 0));
                                                        TableRow tableRow = new TableRow(getContext());
                                                        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
                                                        layoutParams.span = 2;
                                                        tableRow.addView(new hhe(jheVar, linearLayout, true), layoutParams);
                                                        jheVar.addView(tableRow);
                                                    }
                                                    hhe b112 = jheVar.b(V);
                                                    b112.setFilled(true);
                                                    qza qzaVar3 = (qza) b112.getChildAt(0);
                                                    qzaVar3.setTextSize(1, 12.0f);
                                                    qzaVar3.setGravity(17);
                                                } else {
                                                    V2 = fj6.V(null, null, 2131750261, spannableString, replaceAll, spannable2);
                                                    V = V2;
                                                    if (F1(this.a, gj3.n(tL_starGiftUnique.owner_id))) {
                                                    }
                                                    hhe b1122 = jheVar.b(V);
                                                    b1122.setFilled(true);
                                                    qza qzaVar32 = (qza) b1122.getChildAt(0);
                                                    qzaVar32.setTextSize(1, 12.0f);
                                                    qzaVar32.setGravity(17);
                                                }
                                            } else {
                                                f = 14.0f;
                                            }
                                            if (this.j3 == null) {
                                                this.n3 = null;
                                                jhe jheVar6 = this.c2;
                                                jheVar6.removeAllViews();
                                                w38 c = w38.c(this.j3);
                                                int i6 = c != null ? 0 : 8;
                                                LinearLayout linearLayout2 = this.k3;
                                                linearLayout2.setVisibility(i6);
                                                if (c != null) {
                                                    long j2 = c.e;
                                                    int i7 = c.j;
                                                    byte b12 = c.a;
                                                    long j3 = c.g;
                                                    long j4 = c.f;
                                                    long abs = Math.abs(j2);
                                                    cls5 = cls2;
                                                    SpannableStringBuilder w = c.w(c.u(abs, false), 0.75f);
                                                    if (abs != 0) {
                                                        if (j2 <= 0) {
                                                            str = "–";
                                                        }
                                                        String str10 = str;
                                                        r4bVar2 = r4bVar4;
                                                        w.insert(0, (CharSequence) str10);
                                                    } else {
                                                        r4bVar2 = r4bVar4;
                                                    }
                                                    cls4 = psc.class;
                                                    cls3 = lsc.class;
                                                    w.setSpan(new ForegroundColorSpan(yle.u0(j2 > 0 ? yle.dk : yle.A6, this.K0)), 0, w.length(), 33);
                                                    linearLayout2.setVisibility((abs == 0 || (b12 == 9 || b12 == 4)) ? 8 : 0);
                                                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder(c.r("GramCapital", w, 2131749178));
                                                    int indexOf = TextUtils.indexOf(spannableStringBuilder5, w);
                                                    int length2 = w.length() + indexOf;
                                                    if (indexOf > 0) {
                                                        i = 33;
                                                        spannableStringBuilder5.setSpan(new RelativeSizeSpan(0.75f), 0, indexOf, 33);
                                                    } else {
                                                        i = 33;
                                                    }
                                                    if (indexOf >= 0 && length2 < spannableStringBuilder5.length()) {
                                                        spannableStringBuilder5.setSpan(new RelativeSizeSpan(0.75f), length2, spannableStringBuilder5.length(), i);
                                                    }
                                                    this.l3.setText(spannableStringBuilder5);
                                                    this.m3.setText(c.F(this.a).s(abs, false));
                                                    boolean z9 = b12 == 0 || b12 == 1 || b12 == 2;
                                                    if (b12 == 0 && j4 > 0 && j3 > 0) {
                                                        jheVar6.g(fj6.M0(2131749394, null), v38.l(j4), null, null);
                                                    } else if (z9 && j4 > 0) {
                                                        jheVar6.g(fj6.M0(2131749396, null), v38.l(j4), null, null);
                                                    }
                                                    if (z9 && j3 > 0) {
                                                        CharSequence l = v38.l(j3);
                                                        if (j4 > 0) {
                                                            double d = (j3 * 100.0d) / j4;
                                                            SpannableString spannableString3 = new SpannableString(zt6.o("(", h50.k(new StringBuilder(), Math.abs(d - ((double) Math.round(d))) < 0.05d ? String.valueOf(Math.round(d)) : String.format(Locale.US, "%.1f", Double.valueOf(d)), "%"), ")"));
                                                            spannableString3.setSpan(new bt4(yle.t6, this.K0), 0, spannableString3.length(), 33);
                                                            l = TextUtils.concat(l, " ", spannableString3);
                                                        }
                                                        jheVar6.g(fj6.M0(2131749436, null), l, null, null);
                                                    }
                                                    long j5 = this.j3.fee;
                                                    if (j5 != 0) {
                                                        long abs2 = Math.abs(j5);
                                                        StringBuilder sb2 = new StringBuilder("⭐️ ");
                                                        BigDecimal movePointLeft = new BigDecimal(abs2).movePointLeft(9);
                                                        sb2.append((movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
                                                        SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder(l9b.j1(true, sb2.toString(), 0.8f, null));
                                                        CharSequence s = c.F(this.a).s(abs2, true);
                                                        if (!TextUtils.isEmpty(s)) {
                                                            int length3 = spannableStringBuilder6.length();
                                                            spannableStringBuilder6.append((CharSequence) " ~").append(s);
                                                            spannableStringBuilder6.setSpan(new bt4(yle.t6, this.K0), length3, spannableStringBuilder6.length(), 33);
                                                        }
                                                        jheVar6.g(fj6.M0(2131749399, null), spannableStringBuilder6, null, null);
                                                    }
                                                    boolean z10 = b12 == 9;
                                                    if ((b12 == 3 || z10) && j4 > 0) {
                                                        r112 = 0;
                                                        jheVar6.g(fj6.M0(z10 ? 2131749398 : 2131749396, null), v38.l(j4), null, null);
                                                    } else {
                                                        r112 = 0;
                                                    }
                                                    if (z10 && c.i > 0) {
                                                        jheVar6.g(fj6.M0(2131749397, r112), v38.m(c.i), r112, r112);
                                                    }
                                                    if (b12 == 5 && i7 > 0) {
                                                        jheVar6.g(fj6.M0(2131749400, r112), n1(i7), r112, r112);
                                                    }
                                                    if (b12 == 6 && c.k) {
                                                        jheVar6.g(fj6.M0(2131749402, r112), v38.l(c.h), r112, r112);
                                                    }
                                                    final String str11 = c.l;
                                                    if (str11 != null && (i2 = c.m) != 0) {
                                                        final byte b13 = 2;
                                                        V0(jheVar6, fj6.M0(i2, r112), str11, 14.0f, 2.0f, this.K0).setOnClickListener(new View.OnClickListener(this) { // from class: g1b
                                                            public final /* synthetic */ v4b b;

                                                            {
                                                                this.b = this;
                                                            }

                                                            @Override // android.view.View.OnClickListener
                                                            public final void onClick(View view) {
                                                                byte b82 = b13;
                                                                String str72 = str11;
                                                                v4b v4bVar = this.b;
                                                                switch (b82) {
                                                                    case 0:
                                                                        nm.g(str72);
                                                                        v4bVar.i().Q(R.raw.copy, 36, fj6.M0(2131742611, null)).k(false);
                                                                        break;
                                                                    case 1:
                                                                        nm.g(str72);
                                                                        v4bVar.i().Q(R.raw.copy, 36, fj6.M0(2131742611, null)).k(false);
                                                                        break;
                                                                    default:
                                                                        nm.g(str72);
                                                                        v4bVar.i().Q(R.raw.copy, 36, fj6.M0(2131742611, null)).k(false);
                                                                        break;
                                                                }
                                                            }
                                                        });
                                                    }
                                                    if (this.j3.date != 0) {
                                                        jheVar6.g(fj6.M0(2131742552, null), n1(this.j3.date), null, null);
                                                    }
                                                } else {
                                                    r4bVar2 = r4bVar4;
                                                    cls3 = lsc.class;
                                                    cls4 = psc.class;
                                                    cls5 = cls2;
                                                    long e2 = t9f.h(this.a).e();
                                                    this.c2.o(fj6.M0(this.j3.incoming ? 2131742402 : 2131742427, null), this.a, e2, new h1b(this, e2, (byte) 3));
                                                    long abs3 = Math.abs(this.j3.fee);
                                                    if (abs3 > 0) {
                                                        TextView textView2 = new TextView(getContext());
                                                        textView2.setGravity(16);
                                                        textView2.setIncludeFontPadding(false);
                                                        textView2.setTextSize(1, f);
                                                        ane.X(textView2, yle.A6, this.K0);
                                                        textView2.setText(wrf.x0(this.a, abs3, this.K0));
                                                        r11 = 0;
                                                        jheVar6.d(textView2, fj6.M0(2131742528, null));
                                                    } else {
                                                        r11 = 0;
                                                    }
                                                    if (this.j3.date != 0) {
                                                        jheVar6.g(fj6.M0(2131742552, r11), fj6.Q(this.j3.date), r11, r11);
                                                    }
                                                }
                                            } else {
                                                r4bVar2 = r4bVar4;
                                                cls3 = lsc.class;
                                                cls4 = psc.class;
                                                cls5 = cls2;
                                            }
                                            h4bVar = this.M2;
                                            w61 w61Var = this.e2;
                                            if (h4bVar != null || !h4bVar.o) {
                                                if (this.j3 == null) {
                                                    w61Var.setFilled(true);
                                                    w61Var.i(fj6.M0(2131747363, null), !this.f3, true);
                                                    w61Var.g(null, !this.f3);
                                                    w61Var.setOnClickListener(new b1b(this, (byte) 2));
                                                } else {
                                                    if (!H1(tL_starGiftUnique) || !f1()) {
                                                        tL_starGiftUnique2 = tL_starGiftUnique;
                                                        if (F1(this.a, gj3.n(tL_starGiftUnique2.owner_id)) || tL_starGiftUnique2.resell_amount == null || D1(this.a, tL_starGiftUnique2)) {
                                                            if (this.P2) {
                                                                if (!e1()) {
                                                                    HashMap hashMap = d38.a;
                                                                    if (TextUtils.isEmpty(tL_starGiftUnique2.owner_address)) {
                                                                        if (tL_starGiftUnique2.offer_min_stars > 0) {
                                                                        }
                                                                    }
                                                                }
                                                                w61Var.setFilled(true);
                                                                SpannableStringBuilder spannableStringBuilder7 = new SpannableStringBuilder("$ ");
                                                                spannableStringBuilder7.setSpan(new to2(R.drawable.settings_dollar_circle, 0), 0, 1, 33);
                                                                spannableStringBuilder7.append((CharSequence) fj6.M0(2131749535, null));
                                                                w61Var.i(spannableStringBuilder7, !this.f3, true);
                                                                w61Var.g(null, !this.f3);
                                                                w61Var.setOnClickListener(new b1b(this, (byte) 5));
                                                            }
                                                            if (!this.o2 || this.T1 == null || this.D2 == null || v1() < 0 || this.D2.b(v1()) < 0) {
                                                                w61Var.setFilled(true);
                                                                w61Var.i(fj6.M0(2131747363, null), !this.f3, true);
                                                                w61Var.g(null, !this.f3);
                                                                w61Var.setOnClickListener(new b1b(this, (byte) 6));
                                                            } else {
                                                                w61Var.setFilled(false);
                                                                int b14 = this.D2.b(v1());
                                                                SpannableStringBuilder spannableStringBuilder8 = new SpannableStringBuilder();
                                                                spannableStringBuilder8.append((CharSequence) fj6.M0(2131749721, null));
                                                                Object obj2 = this.D2.get(b14);
                                                                if (!(obj2 instanceof voc) || (starGift = ((voc) obj2).gift) == null || (document = starGift.getDocument()) == null) {
                                                                    z2 = true;
                                                                } else {
                                                                    spannableStringBuilder8.append((CharSequence) " e");
                                                                    z2 = true;
                                                                    spannableStringBuilder8.setSpan(new nn(document, w61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder8.length() - 1, spannableStringBuilder8.length(), 33);
                                                                }
                                                                w61Var.i(spannableStringBuilder8, this.f3 ^ z2, z2);
                                                                w61Var.g(null, this.f3 ^ z2);
                                                                w61Var.setOnClickListener(new e1b(this, b14, (byte) 0));
                                                            }
                                                        } else {
                                                            w61Var.setFilled(true);
                                                            p2(tL_starGiftUnique);
                                                            w61Var.setOnClickListener(new b1b(this, (byte) 4));
                                                        }
                                                        this.n1.setTitle(this.U2);
                                                        h4bVar2 = this.M2;
                                                        if (h4bVar2 != null) {
                                                            boolean z11 = this.N2;
                                                            f1b f1bVar = new f1b(this, (byte) 0);
                                                            f1b f1bVar2 = new f1b(this, (byte) 1);
                                                            ArrayList arrayList = h4bVar2.f;
                                                            r4b r4bVar5 = h4bVar2.a;
                                                            TL_stars.TL_starGiftUnique tL_starGiftUnique4 = h4bVar2.l;
                                                            if (tL_starGiftUnique4 != null && tL_starGiftUnique4.id == tL_starGiftUnique2.id) {
                                                                z3 = h4bVar2.o;
                                                            } else if (z11) {
                                                                cg0 upgradeImageView = r4bVar5.getUpgradeImageView();
                                                                k4b k4bVar = r4bVar5.c;
                                                                lsc upgradeImageViewAttribute = r4bVar5.getUpgradeImageViewAttribute();
                                                                psc upgradePatternAttribute = r4bVar5.getUpgradePatternAttribute();
                                                                jsc upgradeBackdropAttribute = r4bVar5.getUpgradeBackdropAttribute();
                                                                lsc lscVar2 = (lsc) h7b.i(tL_starGiftUnique2.attributes, cls3);
                                                                psc pscVar = (psc) h7b.i(tL_starGiftUnique2.attributes, cls4);
                                                                jsc jscVar2 = (jsc) h7b.i(tL_starGiftUnique2.attributes, cls5);
                                                                h4bVar2.o = true;
                                                                h4bVar2.l = tL_starGiftUnique2;
                                                                h4bVar2.r = f1bVar;
                                                                h4bVar2.s = f1bVar2;
                                                                h4bVar2.t = (float) Math.random();
                                                                h4bVar2.m = System.currentTimeMillis();
                                                                h4bVar2.n = 0.0f;
                                                                h4bVar2.p = false;
                                                                h4bVar2.q = false;
                                                                h4bVar2.o = true;
                                                                d4b d4bVar = h4bVar2.h;
                                                                if (d4bVar != null) {
                                                                    d4bVar.a();
                                                                }
                                                                f4b f4bVar = new f4b(k4bVar, lscVar2);
                                                                if (k4bVar.isAttachedToWindow() && f4bVar.c) {
                                                                    f4bVar.d.H();
                                                                }
                                                                h4bVar2.h = new d4b(new b4b(h4bVar2, (byte) 0), h4bVar2.e, new f4b(upgradeImageView, upgradeImageViewAttribute), f4bVar, 0.9f, h4bVar2.t > 0.5f ? 3 : 2);
                                                                d4b d4bVar2 = h4bVar2.i;
                                                                if (d4bVar2 != null) {
                                                                    d4bVar2.a();
                                                                }
                                                                h4bVar2.i = new d4b(new b4b(h4bVar2, (byte) 0), h4bVar2.g, new g4b(upgradePatternAttribute), new g4b(pscVar), 1.0f, h4bVar2.t > 0.5f ? 2 : 1);
                                                                d4b d4bVar3 = h4bVar2.j;
                                                                if (d4bVar3 != null) {
                                                                    d4bVar3.a();
                                                                }
                                                                h4bVar2.j = new d4b(new b4b(h4bVar2, (byte) 0), arrayList, new e4b(upgradeBackdropAttribute), new e4b(jscVar2), 0.5f, h4bVar2.t > 0.5f ? 2 : 1);
                                                                d4b d4bVar4 = h4bVar2.k;
                                                                if (d4bVar4 != null) {
                                                                    d4bVar4.a();
                                                                }
                                                                h4bVar2.k = new d4b(new b4b(h4bVar2, (byte) 0), arrayList, new e4b(upgradeBackdropAttribute), new e4b(jscVar2), 1.25f, h4bVar2.t > 0.5f ? 2 : 1);
                                                                h4bVar2.b();
                                                                z3 = true;
                                                            } else {
                                                                z3 = false;
                                                            }
                                                            if (z3) {
                                                                r4b r4bVar6 = r4bVar2;
                                                                r4bVar6.b.setAlpha(0.0f);
                                                                r4bVar6.c.setAlpha(1.0f);
                                                                w61Var.i(fj6.M0(2131749296, null), true, true);
                                                                w61Var.setFilled(true);
                                                                w61Var.setOnClickListener(new b1b(this, (byte) 8));
                                                                int length4 = ((v4b) this.S2.d).R2.length - 1;
                                                                ch9 ch9Var = this.m1;
                                                                ch9Var.B0(length4);
                                                                ch9Var.post(new f1b(this, (byte) 2));
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    w61Var.setFilled(true);
                                                    w61Var.i(fj6.M0(2131750312, null), !this.f3, true);
                                                    w61Var.g(null, !this.f3);
                                                    w61Var.setOnClickListener(new b1b(this, (byte) 3));
                                                }
                                            }
                                            tL_starGiftUnique2 = tL_starGiftUnique;
                                            this.n1.setTitle(this.U2);
                                            h4bVar2 = this.M2;
                                            if (h4bVar2 != null) {
                                            }
                                        } else {
                                            if (round > 0) {
                                                str = "+";
                                            } else {
                                                str = "+";
                                                str8 = "-";
                                            }
                                            SpannableString spannableString4 = new SpannableString(fj6.a0(null, null, 2131749236, str8 + fj6.E(Math.abs(round), ' ') + "%"));
                                            spannableString4.setSpan(new ForegroundColorSpan(yle.u0(round > 0 ? yle.dk : yle.k7, this.K0)), 0, spannableString4.length(), 33);
                                            str2 = spannableString4;
                                            String M02 = fj6.M0(2131749251, null);
                                            String str92 = str2;
                                            if (str2 == null) {
                                            }
                                            this.c2.f(M02, str92, fj6.M0(2131749250, null), new uka((Object) this, (Object) tL_starGiftUnique, (Object) e, (byte) 12), null);
                                            nscVar = (nsc) h7b.i(tL_starGiftUnique.attributes, nsc.class);
                                            if (nscVar == null) {
                                            }
                                            if (this.j3 == null) {
                                            }
                                            h4bVar = this.M2;
                                            w61 w61Var2 = this.e2;
                                            if (h4bVar != null) {
                                            }
                                            if (this.j3 == null) {
                                            }
                                            tL_starGiftUnique2 = tL_starGiftUnique;
                                            this.n1.setTitle(this.U2);
                                            h4bVar2 = this.M2;
                                            if (h4bVar2 != null) {
                                            }
                                        }
                                    }
                                }
                                str = "+";
                                cls2 = cls;
                                str2 = null;
                                String M022 = fj6.M0(2131749251, null);
                                String str922 = str2;
                                if (str2 == null) {
                                }
                                this.c2.f(M022, str922, fj6.M0(2131749250, null), new uka((Object) this, (Object) tL_starGiftUnique, (Object) e, (byte) 12), null);
                                nscVar = (nsc) h7b.i(tL_starGiftUnique.attributes, nsc.class);
                                if (nscVar == null) {
                                }
                                if (this.j3 == null) {
                                }
                                h4bVar = this.M2;
                                w61 w61Var22 = this.e2;
                                if (h4bVar != null) {
                                }
                                if (this.j3 == null) {
                                }
                                tL_starGiftUnique2 = tL_starGiftUnique;
                                this.n1.setTitle(this.U2);
                                h4bVar2 = this.M2;
                                if (h4bVar2 != null) {
                                }
                            }
                        }
                        str = "+";
                        cls2 = cls;
                        nscVar = (nsc) h7b.i(tL_starGiftUnique.attributes, nsc.class);
                        if (nscVar == null) {
                        }
                        if (this.j3 == null) {
                        }
                        h4bVar = this.M2;
                        w61 w61Var222 = this.e2;
                        if (h4bVar != null) {
                        }
                        if (this.j3 == null) {
                        }
                        tL_starGiftUnique2 = tL_starGiftUnique;
                        this.n1.setTitle(this.U2);
                        h4bVar2 = this.M2;
                        if (h4bVar2 != null) {
                        }
                    } else {
                        charSequence2 = lscVar.name;
                    }
                }
                charSequence = charSequence2;
                if (tL_textWithEntities != null) {
                }
                spannable = null;
                r4b r4bVar42 = r4bVar;
                r4bVar42.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
                this.n3 = null;
                jhe jheVar42 = this.c2;
                jheVar42.removeAllViews();
                if (z) {
                }
                W0(h7b.i(tL_starGiftUnique.attributes, lsc.class));
                W0(h7b.i(tL_starGiftUnique.attributes, psc.class));
                W0(h7b.i(tL_starGiftUnique.attributes, cls));
                String str82 = "+";
                if (!z) {
                }
                str = "+";
                cls2 = cls;
                nscVar = (nsc) h7b.i(tL_starGiftUnique.attributes, nsc.class);
                if (nscVar == null) {
                }
                if (this.j3 == null) {
                }
                h4bVar = this.M2;
                w61 w61Var2222 = this.e2;
                if (h4bVar != null) {
                }
                if (this.j3 == null) {
                }
                tL_starGiftUnique2 = tL_starGiftUnique;
                this.n1.setTitle(this.U2);
                h4bVar2 = this.M2;
                if (h4bVar2 != null) {
                }
            }
        } else {
            charSequence = w38.c(this.j3).e();
        }
        b = 1;
        if (tL_textWithEntities != null) {
        }
        spannable = null;
        r4b r4bVar422 = r4bVar;
        r4bVar422.h(0, spannableStringBuilder, charSequence, i2(tL_starGiftUnique.released_by), null, tLObject, spannable);
        this.n3 = null;
        jhe jheVar422 = this.c2;
        jheVar422.removeAllViews();
        if (z) {
        }
        W0(h7b.i(tL_starGiftUnique.attributes, lsc.class));
        W0(h7b.i(tL_starGiftUnique.attributes, psc.class));
        W0(h7b.i(tL_starGiftUnique.attributes, cls));
        String str822 = "+";
        if (!z) {
        }
        str = "+";
        cls2 = cls;
        nscVar = (nsc) h7b.i(tL_starGiftUnique.attributes, nsc.class);
        if (nscVar == null) {
        }
        if (this.j3 == null) {
        }
        h4bVar = this.M2;
        w61 w61Var22222 = this.e2;
        if (h4bVar != null) {
        }
        if (this.j3 == null) {
        }
        tL_starGiftUnique2 = tL_starGiftUnique;
        this.n1.setTitle(this.U2);
        h4bVar2 = this.M2;
        if (h4bVar2 != null) {
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(this.a).b(this, ex7.M3);
        ex7.f(this.a).b(this, ex7.i4);
    }

    @Override // dz0, android.app.Dialog
    public final void onBackPressed() {
        r4b r4bVar;
        u3b u3bVar;
        if (this.c3.c(4) && (r4bVar = this.Z1) != null && (u3bVar = r4bVar.Q) != null) {
            if (u3bVar.m0) {
                return;
            }
            if (u3bVar.n0) {
                super.onBackPressed();
                return;
            }
        }
        if (this.x2 || this.c3.b <= 0 || this.e2.U || this.r3) {
            super.onBackPressed();
            return;
        }
        dc7 dc7Var = this.E2;
        if (dc7Var != null) {
            l2(dc7Var, null);
        } else {
            voc vocVar = this.C2;
            if (vocVar != null) {
                m2(vocVar, this.D2);
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
                if (tL_starGiftUnique != null) {
                    n2(this.F2, tL_starGiftUnique, this.D2);
                }
            }
        }
        D2(0, true, null);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.a).n(this, ex7.M3);
        ex7.f(this.a).n(this, ex7.i4);
    }

    public final long p1() {
        ukc ukcVar;
        dc7 dc7Var = this.E2;
        if (dc7Var == null) {
            voc vocVar = this.C2;
            if (vocVar != null) {
                TL_stars.StarGift starGift = vocVar.gift;
                return starGift instanceof TL_stars.TL_starGiftUnique ? gj3.n(((TL_stars.TL_starGiftUnique) starGift).owner_id) : this.R1;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
            if (tL_starGiftUnique != null) {
                return gj3.n(tL_starGiftUnique.owner_id);
            }
            return 0L;
        }
        TLRPC.Message message = dc7Var.k;
        if (message == null) {
            return 0L;
        }
        aec aecVar = message.action;
        if (aecVar instanceof ugc) {
            ukc ukcVar2 = ((ugc) aecVar).peer;
            return ukcVar2 != null ? gj3.n(ukcVar2) : dc7Var.c4() ? dc7.E0(this.E2.k) : t9f.h(this.a).e();
        }
        if (!(aecVar instanceof ygc)) {
            return 0L;
        }
        ygc ygcVar = (ygc) aecVar;
        TL_stars.StarGift starGift2 = ygcVar.gift;
        if ((starGift2 instanceof TL_stars.TL_starGiftUnique) && (ukcVar = starGift2.owner_id) != null) {
            return gj3.n(ukcVar);
        }
        ukc ukcVar3 = ygcVar.peer;
        if (ukcVar3 != null) {
            return gj3.n(ukcVar3);
        }
        return 0L;
    }

    public final void p2(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        uk resellAmount = tL_starGiftUnique.getResellAmount(vk.a);
        boolean z = tL_starGiftUnique.resale_ton_only;
        vk vkVar = vk.b;
        w61 w61Var = this.e2;
        if (z) {
            w61Var.i(l9b.B1(l9b.d1(fj6.a0(null, null, 2131745674, tL_starGiftUnique.getResellAmount(vkVar).d()), true), true), !this.f3, true);
            w61Var.g(v38.p(tL_starGiftUnique) ? null : l9b.b1(fj6.H(',', "ResellGiftBuyEq", (int) resellAmount.a())), !this.f3);
            return;
        }
        w61Var.i(l9b.b1(fj6.H(',', "ResellGiftBuy", (int) resellAmount.a())), !this.f3, true);
        uk resellAmount2 = tL_starGiftUnique.getResellAmount(vkVar);
        if (resellAmount2 != null && resellAmount2.b > 0 && v38.g(this.a, tL_starGiftUnique, z1())) {
            r4 = l9b.B1(l9b.d1(fj6.a0(null, null, 2131745675, resellAmount2.d()), true), true);
        }
        w61Var.g(r4, !this.f3);
    }

    public final TL_stars.StarGift q1() {
        dc7 dc7Var = this.E2;
        if (dc7Var != null) {
            TLRPC.Message message = dc7Var.k;
            if (message == null) {
                return null;
            }
            aec aecVar = message.action;
            if (aecVar instanceof ugc) {
                return ((ugc) aecVar).gift;
            }
            if (aecVar instanceof ygc) {
                return ((ygc) aecVar).gift;
            }
        } else {
            voc vocVar = this.C2;
            if (vocVar != null) {
                return vocVar.gift;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
            if (tL_starGiftUnique != null) {
                return tL_starGiftUnique;
            }
        }
        return null;
    }

    public final void q2() {
        r4b r4bVar = this.Z1;
        r4bVar.S = true;
        e3b e3bVar = this.a2;
        e3bVar.setPadding(e3bVar.getPaddingLeft(), nm.M(18.0f), e3bVar.getPaddingRight(), e3bVar.getPaddingBottom());
        jhe jheVar = this.c2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) jheVar.getLayoutParams();
        marginLayoutParams.bottomMargin = nm.M(9.33f);
        jheVar.setLayoutParams(marginLayoutParams);
        r4bVar.d[0].setOnClickListener(new o2b(this, (byte) 5));
        od6 od6Var = r4bVar.H[0];
        if (od6Var != null) {
            od6Var.setTypeface(Typeface.DEFAULT);
        }
    }

    public final String r1() {
        TL_stars.StarGift q1 = q1();
        if (!(q1 instanceof TL_stars.TL_starGiftUnique)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((TL_stars.TL_starGiftUnique) q1).title);
        sb.append(" #");
        return zt6.m(r3.num, ',', sb);
    }

    public final void r2(TL_stars.TL_starGiftUnique tL_starGiftUnique, boolean z) {
        if (z) {
            llc llcVar = new llc();
            llcVar.user_id = t9f.h(this.a).e();
            tL_starGiftUnique.host_id = llcVar;
            tL_starGiftUnique.flags |= TLObject.FLAG_12;
        } else {
            tL_starGiftUnique.host_id = null;
            tL_starGiftUnique.flags &= -4097;
        }
        this.Z1.setWalletDisplayed(z);
        H2();
    }

    public final void s2(boolean z) {
        int v1 = v1();
        if (v1 >= 0) {
            int i = (z ? 1 : -1) + v1;
            int i2 = this.T2;
            if (i2 >= 0 && (!z ? i2 < v1 : i2 > v1)) {
                i = i2;
            }
            z6b z6bVar = this.D2;
            Object obj = (z6bVar == null || i < 0 || i >= z6bVar.e()) ? null : this.D2.get(i);
            if (obj != null) {
                if ((z ? this.X1 : this.W1) != null) {
                    if (obj instanceof voc) {
                        if (l1((z ? this.X1 : this.W1).C2, (voc) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof TL_stars.TL_starGiftUnique) {
                        if (m1((z ? this.X1 : this.W1).G2, (TL_stars.TL_starGiftUnique) obj)) {
                            return;
                        }
                    }
                }
                k45 k45Var = new k45(this, getContext(), this.a, this.R1, this.K0, this.S1.getRootView());
                if (this.Z1.S) {
                    k45Var.q2();
                }
                em9 em9Var = this.Q2;
                if (em9Var != null) {
                    k45Var.Q2 = em9Var;
                }
                if (this.g2) {
                    k45Var.g2 = true;
                }
                if (obj instanceof voc) {
                    k45Var.m2((voc) obj, this.D2);
                } else if (obj instanceof TL_stars.TL_starGiftUnique) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj;
                    k45Var.n2(tL_starGiftUnique.slug, tL_starGiftUnique, this.D2);
                }
                nm.F2(k45Var.b);
                if (z) {
                    this.X1 = k45Var;
                } else {
                    this.W1 = k45Var;
                }
            }
        }
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        dc7 dc7Var;
        TLRPC.Message message;
        String str;
        if (mk7.w1(this.a).B2()) {
            csg.b(this.a);
            return;
        }
        TL_wallet.nftItem nftitem = this.g3;
        if (nftitem != null && (str = this.F2) != null && this.G2 != null) {
            m9e m9eVar = new m9e();
            m9eVar.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(m9eVar, new pc8((ax7) this, (Object) nftitem, str, (byte) 21));
        }
        if (this.F2 != null && this.G2 == null) {
            ze zeVar = new ze(3, null, getContext());
            zeVar.r(500L);
            m9e m9eVar2 = new m9e();
            m9eVar2.slug = this.F2;
            ConnectionsManager.getInstance(this.a).sendRequest(m9eVar2, new sua(this, zeVar, (byte) 2));
        } else if (this.C2 == null && (dc7Var = this.E2) != null && (message = dc7Var.k) != null) {
            aec aecVar = message.action;
            if (aecVar instanceof ugc) {
                ugc ugcVar = (ugc) aecVar;
                if (ugcVar.upgraded) {
                    if (ugcVar.upgrade_msg_id != 0) {
                        ze zeVar2 = new ze(3, null, getContext());
                        zeVar2.r(500L);
                        y1e y1eVar = new y1e();
                        y1eVar.id.add(mk7.l1(ugcVar.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(y1eVar, new pc8((Object) this, (Object) ugcVar, (Object) zeVar2, (byte) 20));
                        return;
                    }
                    if (t1() != null) {
                        ze zeVar3 = new ze(3, null, getContext());
                        zeVar3.r(500L);
                        h7b.v(this.a, false).J(t1(), new yn9(this, zeVar3, (byte) 13));
                        return;
                    }
                }
            }
        }
        super.show();
    }

    public final w9c t1() {
        TLRPC.Message message;
        TLRPC.Message message2;
        TLRPC.Message message3;
        long j = this.R1;
        if (j < 0) {
            x9c x9cVar = new x9c();
            x9cVar.peer = mk7.w1(this.a).n1(j);
            dc7 dc7Var = this.E2;
            if (dc7Var == null || (message3 = dc7Var.k) == null) {
                voc vocVar = this.C2;
                if (vocVar != null) {
                    if ((vocVar.flags & 2048) == 0) {
                        return null;
                    }
                    x9cVar.saved_id = vocVar.saved_id;
                    return x9cVar;
                }
                if (this.G2 == null || TextUtils.isEmpty(this.F2)) {
                    return x9cVar;
                }
                y9c y9cVar = new y9c();
                y9cVar.slug = this.F2;
                return y9cVar;
            }
            aec aecVar = message3.action;
            if (aecVar instanceof ugc) {
                ugc ugcVar = (ugc) aecVar;
                if ((ugcVar.flags & TLObject.FLAG_12) == 0) {
                    return null;
                }
                x9cVar.saved_id = ugcVar.saved_id;
                return x9cVar;
            }
            if (!(aecVar instanceof ygc)) {
                return null;
            }
            ygc ygcVar = (ygc) aecVar;
            if ((ygcVar.flags & 128) == 0) {
                return null;
            }
            x9cVar.saved_id = ygcVar.saved_id;
            return x9cVar;
        }
        dc7 dc7Var2 = this.E2;
        if (dc7Var2 != null && (message2 = dc7Var2.k) != null) {
            aec aecVar2 = message2.action;
            if ((aecVar2 instanceof ugc) && (aecVar2.flags & TLObject.FLAG_12) != 0) {
                ugc ugcVar2 = (ugc) aecVar2;
                x9c x9cVar2 = new x9c();
                mk7 w1 = mk7.w1(this.a);
                ukc ukcVar = ugcVar2.peer;
                x9cVar2.peer = w1.n1(ukcVar != null ? gj3.n(ukcVar) : dc7.E0(this.E2.k));
                x9cVar2.saved_id = ugcVar2.saved_id;
                return x9cVar2;
            }
        }
        if (dc7Var2 != null && (message = dc7Var2.k) != null) {
            aec aecVar3 = message.action;
            if ((aecVar3 instanceof ygc) && (aecVar3.flags & 128) != 0) {
                ygc ygcVar2 = (ygc) aecVar3;
                x9c x9cVar3 = new x9c();
                mk7 w12 = mk7.w1(this.a);
                ukc ukcVar2 = ygcVar2.peer;
                x9cVar3.peer = w12.n1(ukcVar2 != null ? gj3.n(ukcVar2) : dc7.E0(this.E2.k));
                x9cVar3.saved_id = ygcVar2.saved_id;
                return x9cVar3;
            }
        }
        z9c z9cVar = new z9c();
        dc7 dc7Var3 = this.E2;
        if (dc7Var3 != null) {
            TLRPC.Message message4 = dc7Var3.k;
            if (message4 != null) {
                aec aecVar4 = message4.action;
                if ((aecVar4 instanceof ugc) && (aecVar4.flags & 32768) != 0) {
                    z9cVar.msg_id = ((ugc) aecVar4).gift_msg_id;
                    return z9cVar;
                }
            }
            z9cVar.msg_id = dc7Var3.j1();
            return z9cVar;
        }
        voc vocVar2 = this.C2;
        if (vocVar2 != null) {
            z9cVar.msg_id = vocVar2.msg_id;
            return z9cVar;
        }
        if (this.G2 == null || TextUtils.isEmpty(this.F2)) {
            return z9cVar;
        }
        y9c y9cVar2 = new y9c();
        y9cVar2.slug = this.F2;
        return y9cVar2;
    }

    public final void t2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        if (A1 == null) {
            return;
        }
        ukc ukcVar = A1.owner_id;
        if (ukcVar == null) {
            ukcVar = A1.host_id;
        }
        long n = gj3.n(ukcVar);
        StringBuilder sb = new StringBuilder();
        sb.append(A1.title);
        sb.append(" #");
        this.z2.setText(fj6.a0(null, null, 2131749699, zt6.m(A1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fj6.M0(2131749701, null));
        if (n == t9f.h(this.a).e() && !t9f.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            to2 to2Var = this.Y2;
            if (to2Var == null) {
                to2Var = new to2(R.drawable.msg_mini_lock3, 0);
                this.Y2 = to2Var;
            }
            spannableStringBuilder.setSpan(to2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        w61 w61Var = this.e2;
        w61Var.i(spannableStringBuilder, true, true);
        w61Var.g(null, true);
        w61Var.setOnClickListener(new b1b(this, (byte) 14));
        this.Z1.setWearPreview(mk7.w1(this.a).f2(n));
        D2(2, false, null);
        this.x2 = true;
    }

    @Override // dz0
    public final void u0(int i) {
        super.u0(i);
        nm.t3(this, 0, false, null);
    }

    public final String u1() {
        TL_stars.StarGift q1 = q1();
        if (!(q1 instanceof TL_stars.TL_starGiftUnique) || q1.slug == null) {
            return null;
        }
        return mk7.w1(this.a).S2 + "/nft/" + q1.slug;
    }

    public final void u2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, new y73(), getContext());
        String M0 = fj6.M0(2131749618, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        zeVar.X = nm.X2(fj6.M0(2131749620, null));
        h50.v(null, 2131747363, alertDialog$Builder, null);
    }

    public final int v1() {
        int indexOf;
        z6b z6bVar = this.D2;
        if (z6bVar == null) {
            return -1;
        }
        voc vocVar = this.C2;
        if (vocVar != null) {
            indexOf = z6bVar.indexOf(vocVar);
        } else {
            TL_stars.TL_starGiftUnique tL_starGiftUnique = this.G2;
            if (tL_starGiftUnique == null) {
                return -1;
            }
            indexOf = z6bVar.indexOf(tL_starGiftUnique);
        }
        if (indexOf >= 0) {
            return indexOf;
        }
        TL_stars.StarGift q1 = q1();
        for (int i = 0; i < this.D2.e(); i++) {
            Object obj = this.D2.get(i);
            if (obj instanceof voc) {
                voc vocVar2 = this.C2;
                if (vocVar2 != null) {
                    if (l1(vocVar2, (voc) obj)) {
                        return i;
                    }
                }
                if (q1 != null) {
                    TL_stars.StarGift starGift = ((voc) obj).gift;
                    if (q1 != starGift) {
                        if ((q1 instanceof TL_stars.TL_starGiftUnique) && (starGift instanceof TL_stars.TL_starGiftUnique) && q1.id == starGift.id) {
                        }
                    }
                    return i;
                }
                continue;
            } else {
                if ((obj instanceof TL_stars.TL_starGiftUnique) && m1(this.G2, (TL_stars.TL_starGiftUnique) obj)) {
                    return i;
                }
            }
        }
        return -1;
    }

    public final void v2(CharSequence charSequence) {
        TL_stars.TL_starGiftUnique A1 = A1();
        w9c t1 = t1();
        if (t1 == null || A1 == null) {
            return;
        }
        l7c l7cVar = new l7c();
        l7cVar.stargift = t1;
        n8e n8eVar = new n8e();
        n8eVar.invoice = l7cVar;
        JSONObject u = ny0.u(this.K0, false);
        if (u != null) {
            d0c d0cVar = new d0c();
            n8eVar.theme_params = d0cVar;
            d0cVar.data = u.toString();
        }
        ConnectionsManager.getInstance(this.a).sendRequest(n8eVar, new rv0((Object) this, (Object) charSequence, (Object) A1, (Object) l7cVar, (byte) 20));
    }

    public final voc w1(boolean z) {
        int v1 = v1();
        if (v1 >= 0) {
            int i = (z ? 1 : -1) + v1;
            int i2 = this.T2;
            if (i2 >= 0 && (!z ? i2 < v1 : i2 > v1)) {
                i = i2;
            }
            z6b z6bVar = this.D2;
            Object obj = (z6bVar == null || i < 0 || i >= z6bVar.e()) ? null : this.D2.get(i);
            if (obj instanceof voc) {
                return (voc) obj;
            }
        }
        return null;
    }

    public final void w2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        Context context = getContext();
        new o35(this.a, gj3.n(A1.owner_id), new f1b(this, (byte) 6), this.K0, context, A1).show();
    }

    public final TL_stars.TL_starGiftUnique x1(boolean z) {
        int v1 = v1();
        if (v1 >= 0) {
            int i = (z ? 1 : -1) + v1;
            int i2 = this.T2;
            if (i2 >= 0 && (!z ? i2 < v1 : i2 > v1)) {
                i = i2;
            }
            z6b z6bVar = this.D2;
            Object obj = (z6bVar == null || i < 0 || i >= z6bVar.e()) ? null : this.D2.get(i);
            if (obj instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) obj;
            }
        }
        return null;
    }

    public final void x2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        float primaryHorizontal;
        an5 an5Var = this.C3;
        if ((an5Var != null && an5Var.c0 && this.D3 == view) || view == null) {
            return;
        }
        if (!z) {
            if (view instanceof TextView) {
                layout = ((TextView) view).getLayout();
            } else if (!(view instanceof bwa)) {
                return;
            } else {
                layout = ((bwa) view).getLayout();
            }
            if (layout == null) {
                return;
            }
            CharSequence text = layout.getText();
            if (!(text instanceof Spanned)) {
                return;
            }
            Spanned spanned = (Spanned) text;
            t61[] t61VarArr = (t61[]) spanned.getSpans(0, spanned.length(), t61.class);
            if (t61VarArr == null || t61VarArr.length <= 0) {
                return;
            }
            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(t61VarArr[t61VarArr.length - 1])) + view.getPaddingLeft() + (r5.a() / 2.0f);
        } else {
            if (!(view instanceof bwa)) {
                return;
            }
            bwa bwaVar = (bwa) view;
            primaryHorizontal = (bwaVar.getRightDrawableWidth() / 2.0f) + bwaVar.getRightDrawableX();
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr);
        h3b h3bVar = this.S1;
        h3bVar.getLocationOnScreen(iArr2);
        iArr[0] = iArr[0] - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        an5 an5Var2 = this.C3;
        if (an5Var2 != null) {
            an5Var2.f(true);
            this.C3 = null;
        }
        an5 an5Var3 = new an5(getContext(), 3);
        an5Var3.r(!z);
        an5Var3.v(charSequence);
        an5Var3.q(0.0f, (iArr[0] + primaryHorizontal) - (nm.M(16.0f) + this.v0));
        an5Var3.setTranslationY(((iArr[1] - nm.M(100.0f)) - (view.getHeight() / 2.0f)) + nm.M((z ? 18 : 0) + 4.33f));
        an5Var3.d = 3000L;
        an5Var3.setPadding(nm.M(16.0f) + this.v0, 0, nm.M(16.0f) + this.v0, 0);
        an5Var3.u0 = new ni(an5Var3, (byte) 8);
        an5Var3.y();
        h3bVar.addView(an5Var3, euh.c(100.0f, -1));
        this.C3 = an5Var3;
        this.D3 = view;
    }

    public final void y2() {
        TL_stars.TL_starGiftUnique A1 = A1();
        Context context = getContext();
        new a48(this.a, gj3.n(A1.owner_id), new f1b(this, (byte) 3), this.K0, context, A1).show();
    }

    @Override // d01, dz0
    public final boolean z() {
        if (this.c3.c(4)) {
            boolean z = this.Z1.Q.m0;
        }
        return false;
    }

    public final long z1() {
        if (this.G2 != null && this.H2) {
            long j = this.R1;
            if (j != 0) {
                return j;
            }
        }
        return t9f.h(this.a).e();
    }

    public final void z2(int i, Context context, boolean z) {
        LinearLayout j = y69.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = nm.M(64.0f);
        int i2 = yle.xi;
        ShapeDrawable I = yle.I(M, yle.u0(i2, this.K0));
        wme M2 = ane.M(i2);
        ule uleVar = this.K0;
        frameLayout.setBackground(I);
        ane.j(frameLayout, I, M2, null, uleVar);
        j.addView(frameLayout, euh.t(64, 64, 49, 0, 6, 0, 0));
        lc9 lc9Var = new lc9(context);
        lc9Var.setScaleType(ImageView.ScaleType.CENTER);
        lc9Var.f(R.raw.timer_3, 42, 42, null);
        frameLayout.addView(lc9Var, euh.r(64, 64, 17));
        lc9Var.d();
        TextView b = s3i.b(context, 20.0f, yle.A6, true, null);
        b.setGravity(17);
        b.setText(fj6.M0(z ? 2131749871 : 2131749777, null));
        j.addView(b, euh.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = s3i.b(context, 14.0f, yle.z6, false, null);
        b2.setGravity(17);
        b2.setText(fj6.a0(null, null, z ? 2131749872 : 2131749778, fj6.c0(Math.max(10, i))));
        j.addView(b2, euh.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, context);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(fj6.M0(2131747363, null), null);
        alertDialog$Builder.o();
    }
}
