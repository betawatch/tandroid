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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class zxa extends sz0 implements ss7 {
    public static final int[] E3 = {0, 2000, 3000, 5000, 10000, 15000};
    public final kwa A2;
    public Boolean A3;
    public boolean B2;
    public boolean B3;
    public etc C2;
    public wj5 C3;
    public d0b D2;
    public View D3;
    public z77 E2;
    public String F2;
    public nxc G2;
    public boolean H2;
    public boolean I2;
    public boolean J2;
    public boolean K2;
    public boolean L2;
    public lxa M2;
    public boolean N2;
    public mwa O2;
    public boolean P2;
    public sg9 Q2;
    public final long R1;
    public final int[] R2;
    public final nwa S1;
    public xc S2;
    public final tr1 T1;
    public int T2;
    public final zl4 U1;
    public String U2;
    public final View V1;
    public final HashSet V2;
    public r15 W1;
    public final HashSet W2;
    public r15 X1;
    public sh9 X2;
    public final lwa Y1;
    public fn2 Y2;
    public final vxa Z1;
    public boolean Z2;
    public final kwa a2;
    public v a3;
    public final aa6 b2;
    public Float b3;
    public final mqe c2;
    public cxa c3;
    public final aa6 d2;
    public ValueAnimator d3;
    public final k61 e2;
    public fn2 e3;
    public final k61 f2;
    public boolean f3;
    public boolean g2;
    public wud g3;
    public i15 h2;
    public qqf h3;
    public final FrameLayout i2;
    public k49 i3;
    public final aa6 j2;
    public TL_wallet.walletTransaction j3;
    public final FrameLayout k2;
    public final LinearLayout k3;
    public final View l2;
    public final TextView l3;
    public final FrameLayout m2;
    public final TextView m3;
    public xxa n2;
    public View n3;
    public boolean o2;
    public sy8 o3;
    public final kwa p2;
    public boolean p3;
    public final ec[] q2;
    public Boolean q3;
    public final View r2;
    public boolean r3;
    public final LinearLayout s2;
    public ArrayList s3;
    public final xg2 t2;
    public ArrayList t3;
    public final TextView u2;
    public ArrayList u3;
    public final LinearLayout v2;
    public boolean v3;
    public final xg2 w2;
    public hqd w3;
    public boolean x2;
    public final fn2[] x3;
    public final kwa y2;
    public final rua y3;
    public final TextView z2;
    public int z3;

    public zxa(Context context, int i, long j, wue wueVar, View view) {
        super(context, (e) null, false, false, wueVar);
        this.o2 = false;
        this.R2 = new int[2];
        this.T2 = -1;
        this.U2 = "";
        this.V2 = new HashSet();
        this.W2 = new HashSet();
        this.c3 = new cxa(0, 0);
        this.f3 = true;
        this.x3 = new fn2[1];
        this.y3 = new rua(this, (byte) 13);
        this.B3 = true;
        this.a = i;
        this.R1 = j;
        this.t1 = Math.max(0.05f, pm.M(82.0f) / (pm.q.y + pm.m));
        this.w = true;
        this.b = new kna((byte) 1, context, this);
        nwa nwaVar = new nwa(this, context);
        this.S1 = nwaVar;
        tr1 tr1Var = new tr1((byte) 9, context, this);
        this.T1 = tr1Var;
        tr1Var.setAdapter(new to0((byte) 8, context, this));
        H2();
        View view2 = new View(context);
        this.V1 = view2;
        int i2 = ave.b5;
        bwe.h(i2, wueVar, view2);
        FrameLayout.LayoutParams e = g2i.e(-1, 50, 80);
        int i3 = this.v0;
        e.rightMargin = i3;
        e.leftMargin = i3;
        this.b.addView(view2, e);
        this.b.addView(tr1Var, g2i.e(-1, -1, ws7.D1));
        F(i2);
        pm.F2(this.m1);
        nwaVar.addView(this.m1, g2i.e(-1, -1, ws7.D1));
        if (Build.VERSION.SDK_INT >= 26) {
            this.m1.setDefaultFocusHighlightEnabled(false);
        }
        kwa kwaVar = new kwa(this, context, (byte) 0);
        this.a2 = kwaVar;
        kwaVar.setOrientation(1);
        kwaVar.setPadding(pm.M(14.0f) + this.v0, pm.M(16.0f), pm.M(14.0f) + this.v0, pm.M(68.0f));
        nwaVar.addView(kwaVar, g2i.e(-1, -1, 55));
        LinearLayout linearLayout = new LinearLayout(context);
        this.k3 = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        this.l3 = textView;
        textView.setSingleLine(true);
        textView.setGravity(17);
        textView.setIncludeFontPadding(false);
        os2.t(textView, 1, 40.0f);
        int i4 = ave.xi;
        bwe.X(textView, i4, wueVar);
        linearLayout.addView(textView, g2i.r(-1, 50, 1));
        TextView textView2 = new TextView(context);
        this.m3 = textView2;
        textView2.setGravity(17);
        textView2.setIncludeFontPadding(false);
        textView2.setTextSize(1, 14.0f);
        bwe.X(textView2, ave.t6, wueVar);
        linearLayout.addView(textView2, g2i.t(-1, 20, 1, 0, 3, 0, 0));
        kwaVar.addView(linearLayout, g2i.k(0.0f, 4.0f, 0.0f, 16.0f, -1, -2));
        linearLayout.setVisibility(8);
        aa6 aa6Var = new aa6(context, wueVar);
        this.b2 = aa6Var;
        int i5 = ave.k5;
        bwe.X(aa6Var, i5, wueVar);
        aa6Var.setTextSize(1, 12.0f);
        aa6Var.setGravity(17);
        aa6Var.setLineSpacing(pm.M(2.0f), 1.0f);
        bwe.G(aa6Var, ave.Rc, wueVar);
        aa6Var.setDisablePaddingsOffsetY(true);
        kwaVar.addView(aa6Var, g2i.t(-2, -2, 1, 4, -2, 4, 16));
        aa6Var.setVisibility(8);
        mqe mqeVar = new mqe(context, wueVar);
        this.c2 = mqeVar;
        kwaVar.addView(mqeVar, g2i.k(0.0f, 0.0f, 0.0f, 12.0f, -1, -2));
        aa6 aa6Var2 = new aa6(context, wueVar);
        this.d2 = aa6Var2;
        bwe.X(aa6Var2, i5, wueVar);
        aa6Var2.setTextSize(1, 12.0f);
        aa6Var2.setGravity(17);
        aa6Var2.setLineSpacing(pm.M(2.0f), 1.0f);
        bwe.G(aa6Var2, i4, wueVar);
        aa6Var2.setDisablePaddingsOffsetY(true);
        aa6Var2.setPadding(pm.M(5.0f), 0, pm.M(5.0f), 0);
        kwaVar.addView(aa6Var2, g2i.t(-2, -2, 1, 4, 2, 4, 8));
        aa6Var2.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.v2 = linearLayout2;
        linearLayout2.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(12.0f), pm.M(8.0f));
        linearLayout2.setOrientation(0);
        int i6 = ave.c6;
        rq9 W = ave.W(ave.u0(i6, wueVar), 21, 21);
        xve M = bwe.M(i6);
        linearLayout2.setBackground(W);
        bwe.j(linearLayout2, W, null, M, wueVar);
        xg2 xg2Var = new xg2(24, wueVar, context);
        this.w2 = xg2Var;
        int i7 = ave.b7;
        int i8 = ave.d7;
        int i9 = ave.e7;
        xg2Var.b(i7, i8, i9);
        xg2Var.setDrawUnchecked(true);
        xg2Var.a(false, false);
        xg2Var.setDrawBackgroundAsArc(10);
        linearLayout2.addView(xg2Var, g2i.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        int i10 = ave.d5;
        bwe.X(textView3, i10, wueVar);
        os2.q(14.0f, 1, 2131750269, textView3, null);
        linearLayout2.addView(textView3, g2i.t(-2, -2, 16, 9, 0, 0, 0));
        kwaVar.addView(linearLayout2, g2i.t(-2, -2, 1, 0, -4, 0, 4));
        u8i.b(linearLayout2, 0.025f, 1.5f);
        linearLayout2.setOnClickListener(new mua(this, (byte) 19));
        linearLayout2.setVisibility(8);
        kwa kwaVar2 = new kwa(this, context, (byte) 1);
        this.p2 = kwaVar2;
        kwaVar2.setOrientation(1);
        kwaVar2.setPadding(pm.M(4.0f) + this.v0, pm.M(24.0f), pm.M(4.0f) + this.v0, pm.M(66.0f));
        nwaVar.addView(kwaVar2, g2i.e(-1, -1, 55));
        ec[] ecVarArr = {r9, r7, r7};
        this.q2 = ecVarArr;
        ec ecVar = new ec(wueVar, context, false);
        ecVar.a(R.drawable.menu_feature_unique, rf6.M0(2131749731, null), rf6.M0(2131749234, null));
        kwaVar2.addView(ecVarArr[0], g2i.o(-1, -2));
        ec ecVar2 = new ec(wueVar, context, false);
        ecVar2.a(R.drawable.menu_feature_tradable, rf6.M0(2131749725, null), rf6.M0(2131749232, null));
        kwaVar2.addView(ecVarArr[1], g2i.o(-1, -2));
        ec ecVar3 = new ec(wueVar, context, false);
        ecVar3.a(R.drawable.menu_wear, rf6.M0(2131749229, null), rf6.M0(2131749230, null));
        kwaVar2.addView(ecVarArr[2], g2i.o(-1, -2));
        View view3 = new View(context);
        this.r2 = view3;
        int i11 = ave.X6;
        bwe.h(i11, wueVar, view3);
        kwaVar2.addView(view3, g2i.n(1.0f / pm.p, -2, 7, 17, -4, 17, 6));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.s2 = linearLayout3;
        linearLayout3.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(12.0f), pm.M(8.0f));
        linearLayout3.setOrientation(0);
        rq9 W2 = ave.W(ave.u0(i6, wueVar), 6, 6);
        xve M2 = bwe.M(i6);
        linearLayout3.setBackground(W2);
        bwe.j(linearLayout3, W2, null, M2, wueVar);
        xg2 xg2Var2 = new xg2(24, wueVar, context);
        this.t2 = xg2Var2;
        xg2Var2.b(i7, i8, i9);
        xg2Var2.setDrawUnchecked(true);
        xg2Var2.a(false, false);
        xg2Var2.setDrawBackgroundAsArc(10);
        linearLayout3.addView(xg2Var2, g2i.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView4 = new TextView(context);
        this.u2 = textView4;
        bwe.X(textView4, i10, wueVar);
        os2.q(14.0f, 1, 2131750277, textView4, null);
        linearLayout3.addView(textView4, g2i.t(-2, -2, 16, 9, 0, 0, 0));
        kwaVar2.addView(linearLayout3, g2i.t(-2, -2, 1, 0, 0, 0, 4));
        u8i.b(linearLayout3, 0.025f, 1.5f);
        kwa kwaVar3 = new kwa(this, context, (byte) 2);
        this.y2 = kwaVar3;
        kwaVar3.setOrientation(1);
        kwaVar3.setPadding(pm.M(4.0f) + this.v0, pm.M(20.0f), pm.M(4.0f) + this.v0, pm.M(66.0f));
        nwaVar.addView(kwaVar3, g2i.e(-1, -1, 55));
        TextView textView5 = new TextView(context);
        this.z2 = textView5;
        bwe.X(textView5, i10, wueVar);
        textView5.setTextSize(1, 20.0f);
        textView5.setGravity(17);
        textView5.setTypeface(pm.o());
        kwaVar3.addView(textView5, g2i.t(-1, -2, 7, 20, 0, 20, 0));
        TextView textView6 = new TextView(context);
        bwe.X(textView6, i10, wueVar);
        textView6.setTextSize(1, 14.0f);
        dd8.o(textView6, 17, null, 2131749700);
        kwaVar3.addView(textView6, g2i.t(-1, -2, 7, 20, 6, 20, 24));
        ec ecVar4 = new ec(wueVar, context, false);
        ecVar4.a(R.drawable.menu_feature_unique, rf6.M0(2131749706, null), rf6.M0(2131749707, null));
        kwaVar3.addView(r6[0], g2i.o(-1, -2));
        ec ecVar5 = new ec(wueVar, context, false);
        ecVar5.a(R.drawable.menu_feature_cover, rf6.M0(2131749704, null), rf6.M0(2131749705, null));
        kwaVar3.addView(r6[1], g2i.o(-1, -2));
        ec ecVar6 = new ec(wueVar, context, false);
        ec[] ecVarArr2 = {ecVar4, ecVar5, ecVar6};
        ecVar6.a(R.drawable.menu_verification, rf6.M0(2131749702, null), rf6.M0(2131749703, null));
        kwaVar3.addView(ecVarArr2[2], g2i.o(-1, -2));
        kwa kwaVar4 = new kwa(this, context, (byte) 3);
        this.A2 = kwaVar4;
        kwaVar4.setOrientation(1);
        kwaVar4.setPadding(pm.M(4.0f) + this.v0, pm.M(10.0f), pm.M(4.0f) + this.v0, pm.M(92.0f));
        nwaVar.addView(kwaVar4, g2i.e(-1, -1, 55));
        ec ecVar7 = new ec(wueVar, context, false);
        ecVar7.a(R.drawable.menu_feature_unique, rf6.M0(2131749651, null), rf6.M0(2131749652, null));
        kwaVar4.addView(r7[0], g2i.o(-1, -2));
        ec ecVar8 = new ec(wueVar, context, false);
        ecVar8.a(R.drawable.menu_random, rf6.M0(2131749649, null), rf6.M0(2131749650, null));
        kwaVar4.addView(r7[1], g2i.o(-1, -2));
        ec ecVar9 = new ec(wueVar, context, false);
        ec[] ecVarArr3 = {ecVar7, ecVar8, ecVar9};
        ecVar9.a(R.drawable.menu_feature_affect, rf6.M0(2131749647, null), rf6.M0(2131749648, null));
        kwaVar4.addView(ecVarArr3[2], g2i.o(-1, -2));
        kwaVar.setAlpha(1.0f);
        kwaVar2.setAlpha(0.0f);
        kwaVar3.setAlpha(0.0f);
        kwaVar4.setAlpha(0.0f);
        vxa vxaVar = new vxa(context, wueVar, new rua(this, (byte) 14), new mua(this, (byte) 20), new mua(this, (byte) 21), new mua(this, (byte) 22), new mua(this, (byte) 23), new mua(this, (byte) 24), new mua(this, (byte) 25), new mua(this, (byte) 26));
        this.Z1 = vxaVar;
        vxaVar.Q.c.setOnClickListener(new mua(this, (byte) 16));
        int i12 = this.v0;
        vxaVar.setPadding(i12, 0, i12, 0);
        nwaVar.addView(vxaVar, g2i.e(-1, -2, 55));
        nt ntVar = this.l1;
        this.I1 = true;
        ntVar.j1(true);
        FrameLayout frameLayout = new FrameLayout(context);
        this.i2 = frameLayout;
        bwe.h(i2, wueVar, frameLayout);
        View view4 = new View(context);
        this.l2 = view4;
        bwe.h(i11, wueVar, view4);
        view4.setAlpha(0.0f);
        frameLayout.addView(view4, g2i.a(-1.0f, 1.0f / pm.p, 55));
        k61 i13 = loa.i(24, wueVar, context, true);
        this.e2 = i13;
        i13.i(rf6.M0(2131747363, null), false, true);
        i13.g(null, false);
        FrameLayout.LayoutParams d = g2i.d(-1, 48.0f, ws7.D1, 0.0f, 12.0f, 0.0f, 12.0f);
        d.leftMargin = pm.M(14.0f) + this.v0;
        d.rightMargin = pm.M(14.0f) + this.v0;
        frameLayout.addView(i13, d);
        nwaVar.addView(frameLayout, g2i.e(-1, 72, 87));
        k61 k61Var = new k61(wueVar, context, true);
        k61Var.setRoundRadius(24);
        k61Var.e();
        this.f2 = k61Var;
        k61Var.i(rf6.M0(2131749601, null), false, true);
        k61Var.setVisibility(8);
        k61Var.setOnClickListener(new mua(this, (byte) 17));
        FrameLayout.LayoutParams d2 = g2i.d(-1, 48.0f, 55, 0.0f, 68.0f, 0.0f, 8.0f);
        d2.leftMargin = d.leftMargin;
        d2.rightMargin = d.rightMargin;
        frameLayout.addView(k61Var, d2);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.k2 = frameLayout2;
        bwe.h(i2, wueVar, frameLayout2);
        aa6 aa6Var3 = new aa6(context, null);
        this.j2 = aa6Var3;
        aa6Var3.setTextSize(1, 12.0f);
        bwe.X(aa6Var3, i4, wueVar);
        bwe.G(aa6Var3, i4, wueVar);
        aa6Var3.setGravity(17);
        frameLayout2.addView(aa6Var3, g2i.d(-1, -2.0f, 17, 16.0f, 8.0f, 16.0f, 14.0f));
        nwaVar.addView(frameLayout2, g2i.e(-1, -2, 87));
        frameLayout2.setVisibility(8);
        this.m1.setOnScrollListener(new pma(this, (byte) 4));
        linearLayout3.setOnClickListener(new mua(this, (byte) 18));
        zl4 zl4Var = new zl4(context);
        this.U1 = zl4Var;
        nwaVar.addView(zl4Var, g2i.c(-1.0f, -1));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.m2 = frameLayout3;
        frameLayout3.setPadding(pm.M(6.0f) + this.v0, 0, pm.M(6.0f) + this.v0, 0);
        nwaVar.addView(frameLayout3, g2i.d(-1, 200.0f, 87, 0.0f, 0.0f, 0.0f, 60.0f));
        pm.F2(this.n1);
        nwaVar.addView(this.n1, g2i.d(-1, -2.0f, 0, 6.0f, 0.0f, 6.0f, 0.0f));
        lwa lwaVar = new lwa(context);
        this.Y1 = lwaVar;
        nwaVar.addView(lwaVar, g2i.e(-1, -2, 55));
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view);
        }
        pm.o2(new pk9(lwaVar, (byte) 12), 12.0f, 12, arrayList);
    }

    public static boolean E1(int i, fwc fwcVar) {
        if (!mz7.p(fwcVar)) {
            return false;
        }
        us usVar = gg7.w1(i).r4;
        if (((nxc) fwcVar).fixed_sale) {
            return false;
        }
        return !usVar.s.f;
    }

    public static boolean G1(int i, long j) {
        return j >= 0 ? zhf.h(i).e() == j : gd2.w(5, gg7.w1(i).O0(Long.valueOf(-j)));
    }

    public static boolean H1(int i, long j) {
        if (j >= 0) {
            return zhf.h(i).e() == j;
        }
        iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
        return O0 != null && O0.creator;
    }

    public static boolean J1(int i, nxc nxcVar) {
        if (nxcVar == null) {
            return false;
        }
        bnc bncVar = nxcVar.owner_id;
        if (bncVar == null) {
            bncVar = nxcVar.host_id;
        }
        long n = nth.n(bncVar);
        if (n == 0) {
            return false;
        }
        if (n > 0) {
            s8d b2 = gg7.w1(i).b2(Long.valueOf(n));
            if (b2 != null) {
                rwb rwbVar = b2.emoji_status;
                return (rwbVar instanceof twb) && ((twb) rwbVar).collectible_id == nxcVar.id;
            }
        } else {
            iqb O0 = gg7.w1(i).O0(Long.valueOf(-n));
            if (O0 != null) {
                rwb rwbVar2 = O0.emoji_status;
                if ((rwbVar2 instanceof twb) && ((twb) rwbVar2).collectible_id == nxcVar.id) {
                    return true;
                }
            }
        }
        return false;
    }

    public static TableRow V0(mqe mqeVar, String str, String str2, float f, float f2, wue wueVar) {
        if (!WalletEngine2.isValidAddress(str2)) {
            return mqeVar.g(str, str2, null, null);
        }
        float M = pm.M(f);
        TextView gwaVar = new gwa(mqeVar.getContext(), M);
        gwaVar.setTypeface(pm.r1("fonts/rmono.ttf"));
        int i = 0;
        gwaVar.setTextSize(0, M);
        gwaVar.setLineSpacing(pm.O(f2), 1.0f);
        bwe.X(gwaVar, ave.A6, wueVar);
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
                spannableStringBuilder.setSpan(new nq4(ave.s6, wueVar), length, spannableStringBuilder.length(), 33);
            }
            i2++;
            i = i5;
        }
        gwaVar.setText(spannableStringBuilder);
        return mqeVar.d(gwaVar, str);
    }

    public static void X0(mqe mqeVar, hwc hwcVar) {
        String M0;
        if (hwcVar instanceof vwc) {
            M0 = rf6.M0(2131750267, null);
        } else if (hwcVar instanceof zwc) {
            M0 = rf6.M0(2131750260, null);
        } else if (!(hwcVar instanceof twc)) {
            return;
        } else {
            M0 = rf6.M0(2131750268, null);
        }
        String str = M0;
        Integer[] numArr = new Integer[1];
        mqeVar.f(str, hwcVar.name, z1(hwcVar.rarity, numArr), null, numArr[0]);
    }

    public static void i2(e eVar) {
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        uh0 uh0Var = new uh0();
        uh0Var.a = true;
        T.showAsSheet(eVar, uh0Var);
    }

    public static boolean l1(etc etcVar, etc etcVar2) {
        if (etcVar == etcVar2) {
            return true;
        }
        if (etcVar == null) {
            return false;
        }
        fwc fwcVar = etcVar.gift;
        fwc fwcVar2 = etcVar2.gift;
        if (fwcVar != fwcVar2) {
            return ((fwcVar instanceof nxc) && (fwcVar2 instanceof nxc)) ? fwcVar.id == fwcVar2.id : (fwcVar instanceof mxc) && (fwcVar2 instanceof mxc) && fwcVar.id == fwcVar2.id && etcVar.date == etcVar2.date;
        }
        return true;
    }

    public static SpannableStringBuilder l2(String str) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        SpannableString spannableString = new SpannableString("👌");
        spannableString.setSpan(new fn2(R.drawable.filled_understood, 0), 0, spannableString.length(), 33);
        SpannableString spannableString2 = new SpannableString("👍");
        spannableString2.setSpan(new fn2(R.drawable.filled_reactions, 0), 0, spannableString2.length(), 33);
        pm.N2(spannableStringBuilder, spannableString, "👌");
        pm.N2(spannableStringBuilder, spannableString2, "👍");
        return spannableStringBuilder;
    }

    public static boolean m1(nxc nxcVar, nxc nxcVar2) {
        if (nxcVar == nxcVar2) {
            return true;
        }
        if (nxcVar != null) {
            return nxcVar.id == nxcVar2.id || TextUtils.equals(nxcVar.slug, nxcVar2.slug);
        }
        return false;
    }

    public static String o1(int i) {
        Date date = new Date(i * 1000);
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(date);
        rf6 D0 = rf6.D0();
        return rf6.a0(null, null, 2131742092, (calendar.get(1) == calendar2.get(1) ? D0.p0() : D0.r0()).format(date), D0.o0().format(date));
    }

    public static String t1(fwc fwcVar) {
        if (!(fwcVar instanceof nxc)) {
            return (!(fwcVar instanceof mxc) || TextUtils.isEmpty(fwcVar.title)) ? rf6.M0(2131750070, null) : fwcVar.title;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((nxc) fwcVar).title);
        sb.append(" #");
        return zo6.m(r3.num, ',', sb);
    }

    public static String z1(nwc nwcVar, Integer[] numArr) {
        if (nwcVar instanceof swc) {
            numArr[0] = -12539616;
            return rf6.M0(2131749308, null);
        }
        if (nwcVar instanceof rwc) {
            numArr[0] = -15619394;
            return rf6.M0(2131749309, null);
        }
        if (nwcVar instanceof pwc) {
            numArr[0] = -6988581;
            return rf6.M0(2131749311, null);
        }
        if (nwcVar instanceof qwc) {
            numArr[0] = -4229632;
            return rf6.M0(2131749310, null);
        }
        if (!(nwcVar instanceof owc)) {
            return "";
        }
        int i = ((owc) nwcVar).permille;
        return i <= 0 ? "<0.1%" : fc.R0(i);
    }

    @Override // sy0
    public final boolean A() {
        if (this.c3.c(4) && this.Z1.Q.m0) {
            return false;
        }
        return this.f0;
    }

    public final long A1() {
        if (this.G2 != null && this.H2) {
            long j = this.R1;
            if (j != 0) {
                return j;
            }
        }
        return zhf.h(this.a).e();
    }

    public final void A2(int i, Context context, boolean z) {
        LinearLayout j = dd8.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        int M = pm.M(64.0f);
        int i2 = ave.xi;
        ShapeDrawable I = ave.I(M, ave.u0(i2, this.K0));
        xve M2 = bwe.M(i2);
        wue wueVar = this.K0;
        frameLayout.setBackground(I);
        bwe.j(frameLayout, I, M2, null, wueVar);
        j.addView(frameLayout, g2i.t(64, 64, 49, 0, 6, 0, 0));
        d79 d79Var = new d79(context);
        d79Var.setScaleType(ImageView.ScaleType.CENTER);
        d79Var.f(R.raw.timer_3, 42, 42, null);
        frameLayout.addView(d79Var, g2i.r(64, 64, 17));
        d79Var.d();
        TextView b = nci.b(context, 20.0f, ave.A6, true, null);
        b.setGravity(17);
        b.setText(rf6.M0(z ? 2131749871 : 2131749777, null));
        j.addView(b, g2i.t(-1, -2, 48, 24, 14, 24, 0));
        TextView b2 = nci.b(context, 14.0f, ave.z6, false, null);
        b2.setGravity(17);
        b2.setText(rf6.a0(null, null, z ? 2131749872 : 2131749778, rf6.c0(Math.max(10, i))));
        j.addView(b2, g2i.t(-1, -2, 48, 24, 6, 24, 6));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, context);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
        alertDialog$Builder.o();
    }

    @Override // sy0
    public final boolean B(MotionEvent motionEvent) {
        if (this.c3.c(4)) {
            boolean z = this.Z1.Q.m0;
        }
        return false;
    }

    @Override // sz0
    public final qb9 B0(rb9 rb9Var) {
        xc xcVar = new xc(this, (byte) 20);
        this.S2 = xcVar;
        return xcVar;
    }

    public final nxc B1() {
        fwc r1 = r1();
        if (r1 instanceof nxc) {
            return (nxc) r1;
        }
        return null;
    }

    public final boolean B2() {
        byte b = 0;
        if (!mz7.p(B1())) {
            return false;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = rf6.M0(2131749784, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131749376, null);
        if (f1()) {
            alertDialog$Builder.j(rf6.M0(2131750312, null), new nua(this, b));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        } else {
            alertDialog$Builder.j(rf6.M0(2131747363, null), null);
        }
        alertDialog$Builder.o();
        return true;
    }

    public final boolean C1(boolean z) {
        return (x1(z) == null && y1(z) == null) ? false : true;
    }

    public final boolean C2(nxc nxcVar) {
        if (!qp8.B(nxcVar) || TextUtils.isEmpty(nxcVar.gift_address) || TextUtils.isEmpty(nxcVar.owner_address) || mz7.p(nxcVar)) {
            return false;
        }
        c F = c.F(this.a);
        return c.b(nxcVar.owner_address, F.A()) || F.D().c(nxcVar.gift_address);
    }

    @Override // sz0
    public final int D0() {
        return pm.M(12.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D1(byte[] bArr, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, s95 s95Var) {
        bie bieVar;
        y5c u1 = u1();
        if (u1 == null) {
            if (s95Var != null) {
                s95Var.a(Boolean.FALSE);
                return;
            }
            return;
        }
        if (z) {
            gje gjeVar = new gje();
            gjeVar.keep_on_profile = this.B3;
            gjeVar.stargift = u1;
            gjeVar.tmp_password = bArr;
            bieVar = gjeVar;
        } else {
            bie bieVar2 = new bie();
            bieVar2.stargift = u1;
            bieVar2.tmp_password = bArr;
            bieVar = bieVar2;
        }
        ConnectionsManager.getInstance(this.a).sendRequest(bieVar, new tj1(this, s95Var, twoStepVerificationActivity, z));
    }

    public final void D2(boolean z, bf bfVar, t11 t11Var, Runnable runnable) {
        t11Var.d();
        zhf h = zhf.h(this.a);
        lfd lfdVar = h.y;
        if (lfdVar != null && lfdVar.valid_until < ConnectionsManager.getInstance(this.a).getCurrentTime() + 60) {
            h.y = null;
            h.u(false);
        }
        lfd lfdVar2 = h.y;
        if (lfdVar2 == null) {
            a2(z, t11Var, runnable);
        } else {
            D1(lfdVar2.tmp_password, null, z, new s95(this, z, t11Var, runnable, bfVar));
        }
    }

    @Override // sz0
    public final CharSequence E0() {
        return this.U2;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0105  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E2(int i, boolean z, xw7 xw7Var) {
        int i2;
        wj5 wj5Var;
        lxa lxaVar;
        ValueAnimator valueAnimator = this.d3;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.d3 = null;
        }
        vxa vxaVar = this.Z1;
        if (i != 1) {
            pm.r(vxaVar.t0);
        }
        if (!this.f3) {
            this.b3 = Float.valueOf(this.S1.b());
        }
        cxa cxaVar = this.c3;
        this.c3 = new cxa(cxaVar == null ? (byte) 0 : cxaVar.b, i);
        xc xcVar = this.S2;
        int finalHeight = vxaVar.getFinalHeight();
        int p1 = p1();
        if (this.c3.d(1)) {
            FrameLayout frameLayout = this.k2;
            if (frameLayout.getVisibility() == 0) {
                i2 = frameLayout.getMeasuredHeight();
                xcVar.R(finalHeight, p1 + i2);
                if (this.c3.b == 0 && (lxaVar = this.M2) != null) {
                    lxaVar.c();
                }
                cxa cxaVar2 = this.c3;
                kwa kwaVar = this.A2;
                kwa kwaVar2 = this.y2;
                kwa kwaVar3 = this.p2;
                kwa kwaVar4 = this.a2;
                if (z) {
                    cxaVar2.c = 1.0f;
                    P1();
                    kwaVar4.setVisibility(i == 0 ? 0 : 8);
                    kwaVar3.setVisibility(i == 1 ? 0 : 8);
                    kwaVar2.setVisibility(i == 2 ? 0 : 8);
                    kwaVar.setVisibility(i != 3 ? 8 : 0);
                    G2();
                    if (xw7Var != null) {
                        xw7Var.run();
                    }
                } else {
                    kwaVar4.setVisibility(cxaVar2.b(0) ? 0 : 8);
                    kwaVar3.setVisibility(this.c3.b(1) ? 0 : 8);
                    kwaVar2.setVisibility(this.c3.b(2) ? 0 : 8);
                    kwaVar.setVisibility(this.c3.b(3) ? 0 : 8);
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    this.d3 = ofFloat;
                    ofFloat.addUpdateListener(new f2a(this, (byte) 16));
                    this.d3.addListener(new ewa(this, i, xw7Var));
                    this.d3.setInterpolator(t43.h);
                    this.d3.setDuration(320L);
                    this.d3.start();
                    cxa cxaVar3 = this.c3;
                    wf0[] wf0VarArr = vxaVar.d;
                    byte b = cxaVar3.a;
                    byte b2 = cxaVar3.b;
                    if (b != b2) {
                        a79 x = wf0VarArr[b].getImageReceiver().x();
                        a79 x2 = wf0VarArr[b2].getImageReceiver().x();
                        if (x2 != null && x != null) {
                            x2.P(false, x.p());
                        }
                    }
                }
                wj5Var = this.C3;
                if (wj5Var == null) {
                    wj5Var.f(true);
                    this.C3 = null;
                    return;
                }
                return;
            }
        }
        i2 = 0;
        xcVar.R(finalHeight, p1 + i2);
        if (this.c3.b == 0) {
            lxaVar.c();
        }
        cxa cxaVar22 = this.c3;
        kwa kwaVar5 = this.A2;
        kwa kwaVar22 = this.y2;
        kwa kwaVar32 = this.p2;
        kwa kwaVar42 = this.a2;
        if (z) {
        }
        wj5Var = this.C3;
        if (wj5Var == null) {
        }
    }

    public final boolean F1(nxc nxcVar) {
        if (nxcVar != null && !TextUtils.isEmpty(nxcVar.owner_address)) {
            c F = c.F(this.a);
            String A = F.A();
            if (TextUtils.isEmpty(A)) {
                bnc bncVar = nxcVar.host_id;
                return bncVar != null && nth.n(bncVar) == zhf.h(this.a).e();
            }
            if (c.b(nxcVar.owner_address, A) || F.D().c(nxcVar.gift_address)) {
                return true;
            }
        }
        return false;
    }

    public final void F2(boolean z) {
        zxa zxaVar;
        int i;
        int i2;
        nxc B1 = B1();
        if (B1 == null) {
            return;
        }
        gg7.g1().edit().putInt("statusgiftpage", 3).apply();
        boolean J1 = J1(this.a, B1());
        boolean z2 = !J1;
        boolean J12 = J1(this.a, B1());
        k61 k61Var = this.e2;
        if (J12) {
            gg7.w1(this.a).z5(q1(), new uwb(), null, null);
            zxaVar = this;
        } else {
            long q1 = q1();
            if (q1 >= 0) {
                if (!zhf.h(this.a).p()) {
                    c41 P = j().P(R.raw.star_premium_2, pm.S2(rf6.M0(2131750303, null), -1, 2, new rua(this, (byte) 5), null));
                    P.u = true;
                    P.j();
                    return;
                }
            } else if (!z) {
                gg7 w1 = gg7.w1(this.a);
                k61Var.setLoading(true);
                gg7.w1(this.a).I0().j(q1, new qbf((Object) this, (Object) w1, q1, (byte) 8));
                return;
            }
            zxaVar = this;
            wwb wwbVar = new wwb();
            wwbVar.collectible_id = B1.id;
            gg7.w1(zxaVar.a).z5(zxaVar.q1(), wwbVar, B1, null);
        }
        i39 i39Var = zxaVar.Z1.M[1];
        if (J1) {
            i = R.drawable.filled_crown_on;
            i2 = 2131750305;
        } else {
            i = R.drawable.filled_crown_off;
            i2 = 2131750302;
        }
        i39Var.a(i, rf6.M0(i2, null), true);
        if (zxaVar.x2) {
            zxaVar.dismiss();
            return;
        }
        xw7 xw7Var = new xw7((Object) zxaVar, z2, (byte) 16);
        if (zxaVar.c3.c(0)) {
            xw7Var.run();
        } else {
            zxaVar.E2(0, true, xw7Var);
        }
        k61Var.i(rf6.M0(2131747363, null), !zxaVar.f3, true);
        k61Var.g(null, !zxaVar.f3);
        k61Var.setOnClickListener(new mua(zxaVar, (byte) 8));
    }

    public final void G2() {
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

    public final void H2() {
        boolean C1 = C1(false);
        tr1 tr1Var = this.T1;
        tr1Var.setPosition(C1 ? 1 : 0);
        tr1Var.B(false);
        if (this.D2 == null || C1(true) || this.D2.e() >= this.D2.c()) {
            return;
        }
        this.D2.a();
    }

    public final boolean I1(nxc nxcVar) {
        if (!qp8.B(nxcVar) || !mz7.p(nxcVar)) {
            return false;
        }
        if (nxcVar.my_sale || this.g3 != null) {
            return true;
        }
        bnc bncVar = nxcVar.host_id;
        if (bncVar == null || nth.n(bncVar) != zhf.h(this.a).e()) {
            return !TextUtils.isEmpty(nxcVar.owner_address) && c.b(nxcVar.owner_address, c.F(this.a).A());
        }
        return true;
    }

    public final void I2() {
        nxc B1 = B1();
        wud wudVar = this.g3;
        LinearLayout linearLayout = this.v2;
        if (wudVar == null || B1 == null) {
            linearLayout.setVisibility(8);
            return;
        }
        this.b2.setVisibility(8);
        this.d2.setVisibility(8);
        linearLayout.setVisibility(0);
        this.w2.a(B1.host_id != null, linearLayout.isAttachedToWindow());
    }

    public final wud J2() {
        wud wudVar = this.g3;
        if (wudVar != null) {
            return wudVar;
        }
        nxc B1 = B1();
        if (C2(B1)) {
            return c.F(this.a).g(B1);
        }
        return null;
    }

    public final void K1(xrd xrdVar) {
        nxc nxcVar = (nxc) xrdVar.gift;
        this.G2 = nxcVar;
        o2(nxcVar, false, null, null);
        super.show();
    }

    public final void L1(bf bfVar, z77 z77Var) {
        bfVar.dismiss();
        this.J2 = true;
        m2(z77Var, null);
        super.show();
    }

    public final void M1(bf bfVar, etc etcVar) {
        if (etcVar != null) {
            bfVar.dismiss();
            this.L2 = true;
            n2(etcVar, null);
            super.show();
            return;
        }
        bfVar.dismiss();
        e T = LaunchActivity.T();
        if (T != null) {
            c41 Q = j41.b0(T).Q(R.raw.error, 36, rf6.M0(2131748158, null));
            Q.u = true;
            Q.j();
        }
    }

    public final void N1(long j) {
        nxc B1 = B1();
        if (this.e2.U || B1 == null || E1(this.a, B1) || I1(B1)) {
            return;
        }
        if (mz7.p(B1) && !gg7.w1(this.a).r4.D0.f) {
            e T = LaunchActivity.T();
            dismiss();
            if (T != null) {
                T.presentFragment(new zoe());
                return;
            }
            return;
        }
        if (mz7.p(B1)) {
            if (this.G2 == null || !this.H2 || j == zhf.h(this.a).e()) {
                a1(B1, j, null, true, null);
                return;
            }
            q05 q05Var = new q05(getContext(), this.K0, B1, j);
            q05Var.E1 = new bo1((Object) this, (Object) q05Var, (Object) B1, j, (byte) 9);
            q05Var.show();
            return;
        }
        xk xkVar = B1.resale_ton_only ? xk.b : xk.a;
        if (this.G2 == null || !this.H2 || j == zhf.h(this.a).e()) {
            this.e2.setLoading(true);
            l0b.u(this.a, xkVar).E(B1, j, null, true, new bva(this, null, xkVar, B1, j, null, true));
        } else {
            q05 q05Var2 = new q05(getContext(), this.K0, B1, j);
            q05Var2.E1 = new jp1(this, q05Var2, B1, j, xkVar, (byte) 2);
            q05Var2.show();
        }
    }

    public final void O1() {
        v vVar = this.a3;
        if (vVar != null && !vVar.L) {
            vVar.dismiss();
        }
        String v1 = v1();
        v vVar2 = new v(this, getContext(), v1, v1, this.K0);
        this.a3 = vVar2;
        vVar2.m2 = new je8(this, (byte) 21);
        vVar2.show();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0088, code lost:
    
        if (org.telegram.tgnet.TLObject.hasFlag(r8.flags, 65536) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00bb, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00aa, code lost:
    
        if (((ldc) r6).can_craft_at > 0) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b9, code lost:
    
        if (r6.can_craft_at > 0) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P1() {
        nxc B1;
        lwa lwaVar = this.Y1;
        nwa nwaVar = this.S1;
        this.a2.setAlpha(this.c3.a(0));
        this.p2.setAlpha(this.c3.a(1));
        this.y2.setAlpha(this.c3.a(2));
        this.A2.setAlpha(this.c3.a(3));
        FrameLayout frameLayout = this.i2;
        frameLayout.setAlpha(1.0f - this.c3.a(4));
        vxa vxaVar = this.Z1;
        vxaVar.d(this.c3);
        ImageView imageView = vxaVar.V;
        if (this.c3.c(0) && (B1 = B1()) != null && !B1.crafted) {
            if (gg7.w1(this.a).r4.D0.f) {
                wud J2 = J2();
                c[] cVarArr = c.U;
                if (J2 != null) {
                    fwc fwcVar = J2.gift;
                    if (fwcVar instanceof nxc) {
                        if (!fwcVar.crafted) {
                        }
                    }
                }
            }
            if (H1(this.a, nth.n(B1.owner_id))) {
                z77 z77Var = this.E2;
                if (z77Var != null) {
                    fac facVar = z77Var.k;
                    if (facVar != null) {
                        gac gacVar = facVar.action;
                        if (gacVar instanceof ldc) {
                        }
                    }
                } else {
                    etc etcVar = this.C2;
                    if (etcVar != null) {
                        if (etcVar.gift instanceof nxc) {
                        }
                    }
                }
                imageView.setVisibility(r6);
                lwaVar.setAlpha(this.c3.a(0) * Utilities.l(pm.B1(nwaVar.b() - lwaVar.getHeight(), 0.0f, pm.M(32.0f))));
                nwaVar.c();
                nwaVar.invalidate();
                frameLayout.setVisibility(this.c3.c(4) ? 8 : 0);
                G2();
            }
        }
        int i = 8;
        imageView.setVisibility(i);
        lwaVar.setAlpha(this.c3.a(0) * Utilities.l(pm.B1(nwaVar.b() - lwaVar.getHeight(), 0.0f, pm.M(32.0f))));
        nwaVar.c();
        nwaVar.invalidate();
        frameLayout.setVisibility(this.c3.c(4) ? 8 : 0);
        G2();
    }

    @Override // sz0
    public final boolean Q0() {
        return false;
    }

    public final void Q1(jxb jxbVar, TwoStepVerificationActivity twoStepVerificationActivity, boolean z) {
        int i;
        if (getContext() == null) {
            return;
        }
        if (jxbVar == null) {
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.A0();
            }
            j41.d0("NULL_ERROR");
            return;
        }
        byte b = 0;
        if (!"PASSWORD_MISSING".equals(jxbVar.text) && !jxbVar.text.startsWith("PASSWORD_TOO_FRESH_") && !jxbVar.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(jxbVar.text)) {
                ConnectionsManager.getInstance(this.a).sendRequest(new twd(), new oua(this, twoStepVerificationActivity, z, b), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.A0();
                twoStepVerificationActivity.finishFragment();
            }
            if (z && ("WALLET_CREATING".equals(jxbVar.text) || "WALLET_UNAVAILABLE".equals(jxbVar.text))) {
                mz7.w(getContext(), this.a, this.K0, null, jxbVar.text, null);
                return;
            }
            String str = jxbVar.text;
            if (str == null || !str.startsWith("FLOOD_WAIT")) {
                j41.c0(jxbVar);
                return;
            } else {
                loa.v(null, 2131750605, j41.Y(), null);
                return;
            }
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.A0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        String M0 = rf6.M0(2131749766, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setPadding(pm.M(24.0f), pm.M(2.0f), pm.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(getContext());
        int i2 = ave.d5;
        bwe.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((rf6.a0 ? 5 : 3) | 48);
        textView.setText(pm.X2(rf6.M0(2131749770, null)));
        linearLayout.addView(textView, g2i.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(rf6.a0 ? pm.M(11.0f) : 0, pm.M(9.0f), rf6.a0 ? 0 : pm.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        bwe.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(getContext());
        bwe.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((rf6.a0 ? 5 : 3) | 48);
        textView2.setText(pm.X2(rf6.M0(2131749769, null)));
        if (rf6.a0) {
            linearLayout2.addView(textView2, g2i.o(-1, -2));
            linearLayout2.addView(imageView, g2i.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, g2i.o(-2, -2));
            linearLayout2.addView(textView2, g2i.o(-1, -2));
        }
        LinearLayout linearLayout3 = new LinearLayout(getContext());
        linearLayout3.setOrientation(0);
        linearLayout.addView(linearLayout3, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(getContext());
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(rf6.a0 ? pm.M(11.0f) : 0, pm.M(9.0f), rf6.a0 ? 0 : pm.M(11.0f), 0);
        bwe.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(getContext());
        bwe.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((rf6.a0 ? 5 : 3) | 48);
        textView3.setText(pm.X2(rf6.M0(2131749768, null)));
        if (rf6.a0) {
            linearLayout3.addView(textView3, g2i.o(-1, -2));
            i = 5;
            linearLayout3.addView(imageView2, g2i.r(-2, -2, 5));
        } else {
            i = 5;
            linearLayout3.addView(imageView2, g2i.o(-2, -2));
            linearLayout3.addView(textView3, g2i.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(jxbVar.text)) {
            alertDialog$Builder.j(rf6.M0(2131749765, null), new qba(this, (byte) 17));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        } else {
            TextView textView4 = new TextView(getContext());
            bwe.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            dd8.o(textView4, (rf6.a0 ? i : 3) | 48, null, 2131749767);
            linearLayout.addView(textView4, g2i.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(rf6.M0(2131747363, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(bfVar);
        } else {
            alertDialog$Builder.o();
        }
    }

    public final void R1() {
        nxc B1 = B1();
        if (B1 == null) {
            return;
        }
        if (!mz7.B(B1)) {
            n2b.r1(getContext(), this.a, B1, new qua(this, B1, (byte) 0), this.K0);
        } else if (f1()) {
            W1();
        } else {
            mz7.w(getContext(), this.a, this.K0, j(), "STARGIFT_ONCHAIN_SALE_DISABLED", Boolean.valueOf(B1.fixed_sale));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f2 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v18, types: [int] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S1() {
        int i;
        CharSequence V;
        nxc nxcVar;
        long j;
        String str;
        String str2;
        String str3;
        String str4;
        long j2;
        String str5;
        wud wudVar;
        String str6;
        qqf qqfVar = this.h3;
        if (qqfVar != null) {
            i = ((e) ((wzf) qqfVar.d)).currentAccount;
            boolean G = y1g.G(i, ((nxc) qqfVar.b).slug);
            boolean z = false;
            if (!G) {
                qqf qqfVar2 = this.h3;
                y1g y1gVar = ((wzf) qqfVar2.d).s0;
                if (y1gVar == null || (wudVar = (wud) qqfVar2.c) == null || (str6 = wudVar.address) == null || !str6.equals(y1gVar.T0)) {
                    Context context = getContext();
                    int i2 = this.a;
                    j41 j3 = j();
                    wue wueVar = this.K0;
                    nxc B1 = B1();
                    ArrayList arrayList = new ArrayList((Set) gg7.w1(i2).r4.G0.g);
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        int i4 = i3 + 1;
                        String str7 = (String) arrayList.get(i3);
                        String str8 = "[^\\p{L}\\p{N}]";
                        String replaceAll = str7.replaceAll("[^\\p{L}\\p{N}]", "");
                        Locale locale = Locale.ROOT;
                        String lowerCase = replaceAll.toLowerCase(locale);
                        if (B1 == null || (str5 = B1.title) == null || !lowerCase.equals(str5.replaceAll("[^\\p{L}\\p{N}]", "").toLowerCase(locale))) {
                            l0b v = l0b.v(i2, z);
                            v.U();
                            ?? r4 = v.H;
                            int size2 = r4.size();
                            ?? r2 = z;
                            while (r2 < size2) {
                                Object obj = r4.get(r2);
                                int i5 = r2 + 1;
                                nxcVar = B1;
                                fwc fwcVar = (fwc) obj;
                                if (fwcVar == null || (str3 = fwcVar.title) == null) {
                                    str2 = str8;
                                } else {
                                    str2 = str8;
                                    if (lowerCase.equals(str3.replaceAll(str8, "").toLowerCase(Locale.ROOT))) {
                                        str4 = fwcVar.title;
                                        j2 = fwcVar.id;
                                    }
                                }
                                r2 = i5;
                                B1 = nxcVar;
                                str8 = str2;
                            }
                            nxcVar = B1;
                            j = 0;
                            str = null;
                            if (str != null) {
                                str = str7.replaceAll("(?<=[a-z0-9])(?=[A-Z])", " ");
                            }
                            String str9 = str;
                            SpannableString spannableString = new SpannableString(str9);
                            spannableString.setSpan(new fwa(new boolean[1], i2, context, wueVar, j, str9, str7), 0, spannableString.length(), 33);
                            arrayList2.add(spannableString);
                            z = false;
                            i3 = i4;
                            B1 = nxcVar;
                        } else {
                            str4 = B1.title;
                            j2 = B1.gift_id;
                            nxcVar = B1;
                        }
                        str = str4;
                        j = j2;
                        if (str != null) {
                        }
                        String str92 = str;
                        SpannableString spannableString2 = new SpannableString(str92);
                        spannableString2.setSpan(new fwa(new boolean[1], i2, context, wueVar, j, str92, str7), 0, spannableString2.length(), 33);
                        arrayList2.add(spannableString2);
                        z = false;
                        i3 = i4;
                        B1 = nxcVar;
                    }
                    int i6 = z ? 1 : 0;
                    if (arrayList2.size() == 1) {
                        Object[] objArr = new Object[1];
                        objArr[i6] = arrayList2.get(i6);
                        V = rf6.V(null, null, 2131742512, objArr);
                    } else {
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                        int i7 = 0;
                        for (int i8 = 1; i7 < arrayList2.size() - i8; i8 = 1) {
                            if (i7 > 0) {
                                spannableStringBuilder.append((CharSequence) ", ");
                            }
                            spannableStringBuilder.append((CharSequence) arrayList2.get(i7));
                            i7++;
                        }
                        V = rf6.V(null, null, 2131742513, spannableStringBuilder, c50.g(1, arrayList2));
                    }
                    c41 M = j3.M(context.getResources().getDrawable(R.drawable.filled_card_color_28).mutate(), V);
                    h31 h31Var = M.e;
                    if (h31Var instanceof j31) {
                        TextView textView = ((j31) h31Var).b;
                        textView.setMaxLines(ConnectionsManager.DEFAULT_DATACENTER_ID);
                        textView.setEllipsize(null);
                    }
                    M.j();
                    return;
                }
            }
            qqf qqfVar3 = this.h3;
            dismiss();
            Objects.requireNonNull(qqfVar3);
            pm.i3(new jva((Object) qqfVar3, (byte) 0), 250L);
        }
    }

    public final void T1() {
        if (zhf.h(this.a).p() && (J1(this.a, B1()) || this.Z2)) {
            F2(false);
            return;
        }
        nxc B1 = B1();
        if (B1 == null) {
            return;
        }
        bnc bncVar = B1.owner_id;
        if (bncVar == null) {
            bncVar = B1.host_id;
        }
        long n = nth.n(bncVar);
        StringBuilder sb = new StringBuilder();
        sb.append(B1.title);
        sb.append(" #");
        this.z2.setText(rf6.a0(null, null, 2131749699, zo6.m(B1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131749701, null));
        if (!zhf.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            fn2 fn2Var = this.Y2;
            if (fn2Var == null) {
                fn2Var = new fn2(R.drawable.msg_mini_lock3, 0);
                this.Y2 = fn2Var;
            }
            spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        k61 k61Var = this.e2;
        k61Var.i(spannableStringBuilder, true, true);
        k61Var.g(null, true);
        k61Var.setOnClickListener(new mua(this, (byte) 5));
        this.Z1.setWearPreview(gg7.w1(this.a).f2(n));
        E2(2, true, null);
    }

    public final j41 U0() {
        jy0 jy0Var = this.c;
        c41.a(jy0Var, new jwa(this, jy0Var));
        return new j41(jy0Var, this.K0);
    }

    public final void U1(boolean z) {
        int i;
        z77 z77Var = this.E2;
        byte b = 0;
        if (z77Var != null) {
            fac facVar = z77Var.k;
            if (facVar != null) {
                gac gacVar = facVar.action;
                if (gacVar instanceof ldc) {
                    i = ((ldc) gacVar).can_craft_at;
                }
            }
            i = 0;
        } else {
            etc etcVar = this.C2;
            if (etcVar != null) {
                i = etcVar.can_craft_at;
            }
            i = 0;
        }
        byte b2 = 1;
        if (i > ConnectionsManager.getInstance(this.a).getCurrentTime()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            alertDialog$Builder.a.V = rf6.M0(2131749643, null);
            alertDialog$Builder.a.X = rf6.a0(null, null, 2131749644, rf6.x(i, true));
            c50.v(null, 2131747363, alertDialog$Builder, null);
            return;
        }
        nxc B1 = B1();
        if (B1 == null) {
            return;
        }
        if (!TextUtils.isEmpty(B1.gift_address) && !gg7.w1(this.a).r4.z.f) {
            AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, this.K0, getContext());
            alertDialog$Builder2.a.V = rf6.M0(2131749658, null);
            alertDialog$Builder2.a.X = rf6.M0(2131749659, null);
            c50.v(null, 2131747363, alertDialog$Builder2, null);
            return;
        }
        if (z) {
            this.Z1.Q.b(this.a, B1.gift_id, roe.b(B1), B1.title);
            if (c1()) {
                axa axaVar = this.Z1.Q;
                nxc B12 = B1();
                if (B12 == null) {
                    axaVar.getClass();
                } else {
                    int i2 = 0;
                    while (true) {
                        ywa[] ywaVarArr = axaVar.n;
                        if (i2 >= ywaVarArr.length) {
                            break;
                        }
                        ywa ywaVar = ywaVarArr[i2];
                        fwc fwcVar = ywaVar.r;
                        if (fwcVar == null) {
                            fwcVar = null;
                        }
                        if (fwcVar == null) {
                            ywaVar.a(B12, true);
                            break;
                        }
                        i2++;
                    }
                    axaVar.e(true);
                }
            }
        }
        this.Z1.Q.setOnCraft(new ava(this, b2));
        if (this.X2 == null) {
            sh9 sh9Var = new sh9(this.a, B1.gift_id);
            this.X2 = sh9Var;
            sh9Var.a();
        }
        this.Z1.Q.setOnAddGift(new qua(this, B1, (byte) 2));
        this.Z1.Q.setOnClose(new rua(this, (byte) 29));
        this.Z1.Q.setOnPendingTap(new bwa(this, b));
        E2(4, true, null);
    }

    public final void V1(long j) {
        byte b = 0;
        if (j <= 0 || !iif.c(gg7.w1(this.a).c2(j))) {
            new d25(getContext(), this.a, j, null, new uua(this, b)).show();
        } else {
            j().Q(R.raw.error, 36, pm.X2(rf6.a0(null, null, 2131743155, nth.s(j)))).k(false);
        }
    }

    public final void W0(hwc hwcVar) {
        String M0;
        char c;
        lxa lxaVar;
        Runnable runnable;
        Runnable pu8Var;
        byte b = 0;
        byte b2 = 1;
        if (hwcVar instanceof vwc) {
            M0 = rf6.M0(2131750267, null);
            c = 2;
        } else if (hwcVar instanceof zwc) {
            M0 = rf6.M0(2131750260, null);
            c = 1;
        } else {
            if (!(hwcVar instanceof twc)) {
                return;
            }
            M0 = rf6.M0(2131750268, null);
            c = 0;
        }
        if (this.N2 || ((lxaVar = this.M2) != null && lxaVar.o)) {
            qxa qxaVar = new qxa(getContext(), this.K0, new ava(this, b));
            TableRow tableRow = new TableRow(getContext());
            TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
            mqe mqeVar = this.c2;
            tableRow.addView(new lqe(mqeVar, M0), layoutParams);
            tableRow.addView(new jqe(mqeVar, qxaVar, true), new TableRow.LayoutParams(0, -1, 1.0f));
            mqeVar.addView(tableRow);
            lxa lxaVar2 = this.M2;
            if (lxaVar2 != null) {
                if (c == 0) {
                    lxaVar2.d = qxaVar;
                }
                if (c == 1) {
                    lxaVar2.c = qxaVar;
                }
                if (c == 2) {
                    lxaVar2.b = qxaVar;
                    return;
                }
                return;
            }
            return;
        }
        boolean[] zArr = new boolean[1];
        g61[] g61VarArr = new g61[1];
        Integer[] numArr = new Integer[1];
        String z1 = z1(hwcVar.rarity, numArr);
        boolean z = this.Q2 != null && (r1() instanceof nxc);
        if (z) {
            pu8Var = new jua(this, hwcVar, b2);
        } else {
            if (!(hwcVar.rarity instanceof owc)) {
                runnable = null;
                TableRow f = this.c2.f(M0, hwcVar.name, z1, runnable, numArr[0]);
                g61VarArr[0] = (g61) ((jqe) f.getChildAt(1)).getChildAt(0);
                if (z || f.getChildCount() < 2) {
                }
                View childAt = f.getChildAt(1);
                if (childAt instanceof jqe) {
                    jqe jqeVar = (jqe) childAt;
                    if (jqeVar.getChildCount() > 0 && (jqeVar.getChildAt(0) instanceof TextView)) {
                        TextView textView = (TextView) jqeVar.getChildAt(0);
                        if (textView.getText() instanceof Spanned) {
                            for (h61 h61Var : (h61[]) ((Spanned) textView.getText()).getSpans(0, textView.length(), h61.class)) {
                                h61Var.n = pm.M(1.0f);
                                int u0 = ave.u0(ave.C6, this.K0);
                                Integer num = h61Var.f;
                                if (num == null) {
                                    num = Integer.valueOf(u0);
                                    h61Var.f = num;
                                }
                                h61Var.h = num.intValue() == u0 ? 0.12f : 0.14f;
                            }
                            textView.setText(textView.getText());
                        }
                        textView.setSingleLine(true);
                        textView.setMaxLines(1);
                        textView.setEllipsize(null);
                        textView.addOnLayoutChangeListener(new rva(textView, textView.getText(), b));
                    }
                }
                if (childAt instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), pm.M(25.0f) + viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
                    viewGroup.setClipToPadding(false);
                    i91 i91Var = new i91(getContext(), ave.u0(ave.C6, this.K0));
                    i91Var.setContentDescription(rf6.M0(2131749611, null));
                    i91Var.setOnClickListener(new nea(f, (byte) 8));
                    u8i.b(i91Var, 0.15f, 1.5f);
                    viewGroup.addView(i91Var, g2i.d(36, 36.0f, 21, 0.0f, -9.0f, -34.5f, -9.0f));
                }
                f.setBackground(null);
                f.setClickable(true);
                f.setOnClickListener(new sm3(runnable, (byte) 10));
                return;
            }
            pu8Var = new pu8((Object) this, (Object) zArr, (Object) hwcVar, (Object) g61VarArr, (byte) 29);
        }
        runnable = pu8Var;
        TableRow f2 = this.c2.f(M0, hwcVar.name, z1, runnable, numArr[0]);
        g61VarArr[0] = (g61) ((jqe) f2.getChildAt(1)).getChildAt(0);
        if (z) {
        }
    }

    public final void W1() {
        nxc B1 = B1();
        byte b = 1;
        if (B1 == null || !B1.fixed_sale) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
            String M0 = rf6.M0(2131750142, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131749515, null);
            alertDialog$Builder.j(rf6.M0(2131750312, null), new nua(this, b));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            alertDialog$Builder.o();
            return;
        }
        if (f1()) {
            rz7 rz7Var = new rz7(this.a, this.K0, new eva(this, r5, B1, b), getContext());
            rz7[] rz7VarArr = {rz7Var};
            xk xkVar = xk.b;
            long j = roe.c(B1, xkVar).b;
            rz7Var.t1 = true;
            rz7Var.u1 = j;
            rz7Var.q1.setText(rf6.M0(2131750142, null));
            if (j > 0) {
                String b2 = wk.j(j, xkVar).b();
                EditTextBoldCursor editTextBoldCursor = rz7Var.m1;
                InputFilter[] filters = editTextBoldCursor.getFilters();
                editTextBoldCursor.setFilters(new InputFilter[0]);
                rz7Var.v1 = true;
                editTextBoldCursor.setText(b2);
                rz7Var.v1 = false;
                editTextBoldCursor.setFilters(filters);
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
            }
            rz7Var.y0(rz7Var.r1);
            rz7VarArr[0].show();
        }
    }

    public final void X1() {
        nxc B1 = B1();
        if (f1()) {
            rz7[] rz7VarArr = new rz7[1];
            rz7VarArr[0] = new rz7(this.a, this.K0, new eva(this, rz7VarArr, B1, (byte) 0), getContext());
            us usVar = gg7.w1(this.a).r4;
            rz7 rz7Var = rz7VarArr[0];
            boolean z = (B1 == null || !B1.onchain_sale) ? usVar.t.f : B1.fixed_sale;
            rz7Var.w1 = z;
            if (!rz7Var.t1) {
                rz7Var.q1.setText(rf6.M0(z ? 2131749390 : 2131749377, null));
            }
            rz7Var.y0(rz7Var.r1);
            rz7VarArr[0].show();
        }
    }

    public final void Y0(LinearLayout linearLayout, int i, int i2, int i3, String str, boolean z) {
        ImageView imageView = new ImageView(getContext());
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(i);
        wue wueVar = this.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        bwe.s(imageView, i3, wueVar, mode);
        linearLayout.addView(imageView, g2i.t(i2, i2, 16, i2 < 15 ? 1 : 0, 0, i2 < 15 ? 1 : 0, 0));
        TextView textView = new TextView(getContext());
        textView.setTextSize(1, 13.0f);
        int i4 = ave.l5;
        bwe.X(textView, i4, this.K0);
        textView.setText(str);
        linearLayout.addView(textView, g2i.t(-2, -2, 16, 4, 0, 0, 0));
        if (z) {
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setScaleType(scaleType);
            imageView2.setImageResource(R.drawable.msg_mini_topicarrow);
            bwe.s(imageView2, i4, this.K0, mode);
            linearLayout.addView(imageView2, g2i.t(11, 11, 16, 5, 0, 2, 0));
        }
    }

    public final void Y1() {
        nxc B1 = B1();
        if (f1()) {
            Context context = getContext();
            int i = this.a;
            wue wueVar = this.K0;
            k61 k61Var = this.e2;
            Objects.requireNonNull(k61Var);
            i87 i87Var = new i87(k61Var, (byte) 8);
            j41 j = j();
            rua ruaVar = new rua(this, (byte) 6);
            HashMap hashMap = mz7.a;
            if (B1 == null || TextUtils.isEmpty(B1.slug)) {
                return;
            }
            rge rgeVar = new rge();
            rgeVar.slug = B1.slug;
            mz7.s(context, i, rgeVar, Boolean.valueOf(B1.fixed_sale), wueVar, i87Var, j, new ba5(B1, context, i, wueVar, mz7.j(B1), ruaVar), null);
        }
    }

    public final void Z0(y5c y5cVar, g8d g8dVar, Runnable runnable) {
        fac facVar;
        fwc fwcVar;
        if (g8dVar == null) {
            l0b.v(this.a, false).M(q1());
            dismiss();
            return;
        }
        a2d a2dVar = g8dVar.update;
        if (a2dVar instanceof h5d) {
            facVar = ((h5d) a2dVar).message;
        } else {
            if (g8dVar.updates != null) {
                for (int i = 0; i < g8dVar.updates.size(); i++) {
                    a2d a2dVar2 = g8dVar.updates.get(i);
                    if (a2dVar2 instanceof h5d) {
                        facVar = ((h5d) a2dVar2).message;
                        break;
                    }
                }
            }
            facVar = null;
        }
        if (facVar == null) {
            l0b.v(this.a, false).M(q1());
            dismiss();
            return;
        }
        etc etcVar = this.C2;
        if (etcVar != null && (!(y5cVar instanceof b6c) ? !(!(y5cVar instanceof z5c) ? !(y5cVar instanceof a6c) || (fwcVar = etcVar.gift) == null || !TextUtils.equals(fwcVar.slug, ((a6c) y5cVar).slug) : etcVar.saved_id != ((z5c) y5cVar).saved_id) : etcVar.msg_id == ((b6c) y5cVar).msg_id)) {
            gac gacVar = facVar.action;
            if (gacVar instanceof ldc) {
                this.N2 = true;
                ldc ldcVar = (ldc) gacVar;
                etc etcVar2 = this.C2;
                etcVar2.gift = ldcVar.gift;
                int i2 = etcVar2.flags | 8;
                etcVar2.msg_id = facVar.id;
                etcVar2.flags = i2 & (-2049);
                etcVar2.saved_id = 0L;
                etcVar2.unsaved = !ldcVar.saved;
                etcVar2.refunded = ldcVar.refunded;
                etcVar2.can_upgrade = false;
                etcVar2.can_resell_at = ldcVar.can_resell_at;
                etcVar2.can_transfer_at = ldcVar.can_transfer_at;
                etcVar2.can_export_at = ldcVar.can_export_at;
                n2(etcVar2, this.D2);
                this.s3 = null;
                this.N2 = false;
                d0b d0bVar = this.D2;
                if (d0bVar != null) {
                    d0bVar.d();
                } else {
                    l0b.v(this.a, false).M(this.R1);
                }
                pm.h3(runnable);
                return;
            }
        }
        if (this.D2 == null) {
            l0b.v(this.a, false).M(q1());
        }
        this.N2 = true;
        this.C2 = null;
        this.B2 = false;
        z77 z77Var = new z77(this.a, facVar, false, false);
        z77Var.b6();
        m2(z77Var, this.D2);
        this.s3 = null;
        this.N2 = false;
        pm.h3(runnable);
    }

    public final void Z1(long j) {
        wj5 wj5Var = this.C3;
        if (wj5Var != null) {
            wj5Var.f(true);
            this.C3 = null;
        }
        dismiss();
        e T = LaunchActivity.T();
        if (T == null || iif.C(j)) {
            return;
        }
        Bundle bundle = new Bundle();
        if (j > 0) {
            bundle.putLong("user_id", j);
            if (j == zhf.h(this.a).e()) {
                bundle.putBoolean("my_profile", true);
            }
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putBoolean("open_gifts", true);
        T.presentFragment(new ProfileActivity(bundle, null));
    }

    public final void a1(nxc nxcVar, long j, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, q05 q05Var) {
        j41 j2;
        d0b d0bVar = this.D2;
        if (q05Var != null) {
            jy0 jy0Var = q05Var.c;
            pm.x1(jy0Var.findFocus());
            j2 = new j41(jy0Var, this.K0);
        } else {
            j2 = j();
        }
        byte b = 0;
        mz7.d(getContext(), this.a, nxcVar, j, tL_textWithEntities, !z, this.K0, new gva(this, q05Var, b), j2, new hva(this, q05Var, b), new iva(d0bVar, nxcVar, b), null, null);
    }

    public final void a2(boolean z, t11 t11Var, Runnable runnable) {
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        byte b = z ? (byte) 3 : (byte) 2;
        li liVar = new li((Object) this, (Object) twoStepVerificationActivity, z, (byte) 13);
        twoStepVerificationActivity.c0 = b;
        twoStepVerificationActivity.e0 = liVar;
        twoStepVerificationActivity.d0 = s1();
        twoStepVerificationActivity.E0(new lea(this, runnable, t11Var, twoStepVerificationActivity));
    }

    public final boolean b1() {
        bnc bncVar;
        if (u1() == null) {
            return false;
        }
        z77 z77Var = this.E2;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        if (z77Var != null) {
            gac gacVar = z77Var.k.action;
            if (gacVar instanceof hdc) {
                hdc hdcVar = (hdc) gacVar;
                return ((!(hdcVar.peer != null) && (!z77Var.c4() || ((z77.E0(this.E2.k) > zhf.h(this.a).e() ? 1 : (z77.E0(this.E2.k) == zhf.h(this.a).e() ? 0 : -1)) == 0))) || ((bncVar = hdcVar.peer) != null && H1(this.a, nth.n(bncVar)))) && !hdcVar.converted && hdcVar.convert_stars > 0 && ((int) gg7.w1(this.a).r4.N3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.E2.k.date) > 0;
            }
        } else {
            etc etcVar = this.C2;
            if (etcVar != null) {
                int g = ((int) gg7.w1(this.a).r4.N3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - etcVar.date);
                int i = this.a;
                long j = this.R1;
                if (H1(i, j)) {
                    int i2 = this.C2.flags;
                    if (((j < 0 ? 2048 : 8) & i2) != 0 && (i2 & 16) != 0 && (i2 & 2) != 0 && g > 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b2() {
        int i;
        fac facVar;
        nxc nxcVar;
        int i2;
        int i3;
        fac facVar2;
        fac facVar3;
        wj5 wj5Var = this.C3;
        if (wj5Var != null) {
            wj5Var.f(true);
            this.C3 = null;
        }
        if (B2()) {
            return;
        }
        z77 z77Var = this.E2;
        if (z77Var != null && (facVar3 = z77Var.k) != null) {
            gac gacVar = facVar3.action;
            if (gacVar instanceof ldc) {
                i = ((ldc) gacVar).can_transfer_at;
                if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
                    Context context = getContext();
                    z77 z77Var2 = this.E2;
                    if (z77Var2 != null && (facVar2 = z77Var2.k) != null) {
                        gac gacVar2 = facVar2.action;
                        if (gacVar2 instanceof ldc) {
                            i3 = ((ldc) gacVar2).can_transfer_at;
                            A2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
                            return;
                        }
                    }
                    etc etcVar = this.C2;
                    i3 = etcVar != null ? etcVar.can_transfer_at : 0;
                    A2(i3 - ConnectionsManager.getInstance(this.a).getCurrentTime(), context, false);
                    return;
                }
                etc etcVar2 = this.C2;
                if (etcVar2 != null) {
                    fwc fwcVar = etcVar2.gift;
                    if (fwcVar instanceof nxc) {
                        nxcVar = (nxc) fwcVar;
                        i2 = etcVar2.can_export_at;
                        nxc nxcVar2 = nxcVar;
                        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                        int h = currentTime <= i2 ? 0 : loa.h(Math.max(0, i2 - currentTime), 86400.0f, 1);
                        p39 p39Var = new p39();
                        p39Var.d = rf6.M0(2131749780, null);
                        p39Var.b = true;
                        p39Var.c = h;
                        p39Var.e = new bi(this, currentTime, i2, h, r8, nxcVar2);
                        Context context2 = getContext();
                        int i4 = this.a;
                        i15 i15Var = new i15(context2, i4, false, gl0.a(i4).b(), null, p39Var, this.K0);
                        i15[] i15VarArr = {i15Var};
                        i15Var.show();
                        return;
                    }
                }
                z77 z77Var3 = this.E2;
                if (z77Var3 == null || (facVar = z77Var3.k) == null) {
                    return;
                }
                gac gacVar3 = facVar.action;
                if (gacVar3 instanceof ldc) {
                    ldc ldcVar = (ldc) gacVar3;
                    fwc fwcVar2 = ldcVar.gift;
                    if (fwcVar2 instanceof nxc) {
                        nxcVar = (nxc) fwcVar2;
                        i2 = ldcVar.can_export_at;
                        nxc nxcVar22 = nxcVar;
                        int currentTime2 = ConnectionsManager.getInstance(this.a).getCurrentTime();
                        if (currentTime2 <= i2) {
                        }
                        p39 p39Var2 = new p39();
                        p39Var2.d = rf6.M0(2131749780, null);
                        p39Var2.b = true;
                        p39Var2.c = h;
                        p39Var2.e = new bi(this, currentTime2, i2, h, i15VarArr, nxcVar22);
                        Context context22 = getContext();
                        int i42 = this.a;
                        i15 i15Var2 = new i15(context22, i42, false, gl0.a(i42).b(), null, p39Var2, this.K0);
                        i15[] i15VarArr2 = {i15Var2};
                        i15Var2.show();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        etc etcVar3 = this.C2;
        i = etcVar3 != null ? etcVar3.can_transfer_at : 0;
        if (i <= ConnectionsManager.getInstance(this.a).getCurrentTime()) {
        }
    }

    public final boolean c1() {
        int i;
        nxc B1 = B1();
        if (B1 == null || B1.crafted || mz7.p(B1)) {
            return false;
        }
        if (gg7.w1(this.a).r4.D0.f) {
            wud J2 = J2();
            c[] cVarArr = c.U;
            if (J2 != null) {
                fwc fwcVar = J2.gift;
                if ((fwcVar instanceof nxc) && !fwcVar.crafted && TLObject.hasFlag(fwcVar.flags, 65536)) {
                    return true;
                }
            }
        }
        if (!H1(this.a, nth.n(B1.owner_id))) {
            return false;
        }
        z77 z77Var = this.E2;
        if (z77Var != null) {
            fac facVar = z77Var.k;
            if (facVar == null) {
                return false;
            }
            gac gacVar = facVar.action;
            if (!(gacVar instanceof ldc)) {
                return false;
            }
            i = ((ldc) gacVar).can_craft_at;
        } else {
            etc etcVar = this.C2;
            if (etcVar == null || !(etcVar.gift instanceof nxc)) {
                return false;
            }
            i = etcVar.can_craft_at;
        }
        return i > 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c2(long j, long j2, SpannableStringBuilder spannableStringBuilder, boolean z, yjf yjfVar) {
        String str;
        iqb iqbVar;
        SpannableStringBuilder X2;
        nxc B1 = B1();
        if (B1 == null) {
            return;
        }
        int i = this.a;
        if (j >= 0) {
            s8d b2 = gg7.w1(i).b2(Long.valueOf(j));
            str = iif.l(b2);
            iqbVar = b2;
        } else {
            iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
            if (O0 == null) {
                str = "";
                iqbVar = O0;
            } else {
                str = O0.title;
                iqbVar = O0;
            }
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.addView(new bxa(getContext(), B1, iqbVar), g2i.t(-1, -2, 48, 0, -4, 0, 0));
        TextView textView = new TextView(getContext());
        bwe.X(textView, ave.d5, this.K0);
        textView.setTextSize(1, 16.0f);
        if (spannableStringBuilder != null) {
            X2 = spannableStringBuilder;
        } else {
            X2 = pm.X2(j2 > 0 ? rf6.K("Gift2TransferPriceText", (int) j2, ',', s1(), nth.s(j)) : rf6.a0(null, null, 2131749779, s1(), str));
        }
        textView.setText(X2);
        linearLayout.addView(textView, g2i.t(-1, -2, 48, 24, 4, 24, 4));
        mqe mqeVar = new mqe(getContext(), this.K0);
        X0(mqeVar, l0b.i(B1.attributes, vwc.class));
        X0(mqeVar, l0b.i(B1.attributes, twc.class));
        X0(mqeVar, l0b.i(B1.attributes, zwc.class));
        if (!TextUtils.isEmpty(B1.slug) && (B1.flags & 256) != 0) {
            wj0.h();
            mqeVar.g(rf6.M0(2131749251, null), c50.i("~", wj0.f(B1.value_currency, wj0.h().g(B1.value_currency), B1.value_amount, true)), null, null);
        }
        linearLayout.addView(mqeVar, g2i.t(-1, -2, 48, 23, 16, 23, 4));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        alertDialog$Builder.n(linearLayout);
        alertDialog$Builder.j(j2 > 0 ? n2b.c1(rf6.a0(null, null, 2131749786, Integer.valueOf((int) j2))) : rf6.M0(2131749787, null), new o62(yjfVar, (byte) 3));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.Y0 = z;
        bfVar.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d1() {
        if (this.g3 == null && u1() != null) {
            z77 z77Var = this.E2;
            if (z77Var != null) {
                fac facVar = z77Var.k;
                if (facVar != null) {
                    gac gacVar = facVar.action;
                    if (gacVar instanceof hdc) {
                        hdc hdcVar = (hdc) gacVar;
                        fwc fwcVar = hdcVar.gift;
                        if ((fwcVar instanceof mxc) && !fwcVar.limited && fwcVar.availability_total <= 0 && !fwcVar.auction && !hdcVar.converted && !hdcVar.upgraded && !hdcVar.refunded && hdcVar.convert_stars > 0) {
                            boolean c4 = z77Var.c4();
                            boolean z = z77.E0(this.E2.k) == zhf.h(this.a).e();
                            bnc bncVar = hdcVar.peer;
                            if (bncVar != null) {
                                return H1(this.a, nth.n(bncVar));
                            }
                            if (!c4 || z) {
                                return true;
                            }
                        }
                    }
                }
            } else {
                etc etcVar = this.C2;
                if (etcVar != null) {
                    fwc fwcVar2 = etcVar.gift;
                    if (!(fwcVar2 instanceof mxc) || fwcVar2.limited || fwcVar2.availability_total > 0 || fwcVar2.auction || etcVar.refunded || !H1(this.a, this.R1)) {
                    }
                }
            }
        }
        return false;
    }

    public final void d2(long j, yjf yjfVar) {
        fac facVar;
        long j2;
        etc etcVar = this.C2;
        if (etcVar == null || !(etcVar.gift instanceof nxc)) {
            z77 z77Var = this.E2;
            if (z77Var == null || (facVar = z77Var.k) == null) {
                return;
            }
            gac gacVar = facVar.action;
            if (!(gacVar instanceof ldc)) {
                return;
            }
            ldc ldcVar = (ldc) gacVar;
            if (!(ldcVar.gift instanceof nxc)) {
                return;
            } else {
                j2 = ldcVar.transfer_stars;
            }
        } else {
            j2 = etcVar.transfer_stars;
        }
        c2(j, j2, null, true, yjfVar);
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ws7.M3;
        vxa vxaVar = this.Z1;
        if (i != i3) {
            if (i == ws7.i4) {
                vxaVar.setInWallet(this.j3 == null && this.g3 == null && C2(B1()));
                return;
            }
            return;
        }
        if (this.D2 == ((c0b) objArr[1])) {
            axa axaVar = vxaVar.Q;
            if (axaVar == null || !axaVar.m0) {
                H2();
            }
        }
    }

    @Override // sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        if (this.c3.c(4) && this.Z1.Q.m0) {
            return;
        }
        sh9 sh9Var = this.X2;
        if (sh9Var != null) {
            sh9Var.b();
            this.X2 = null;
        }
        c41.h(this.c);
        lxa lxaVar = this.M2;
        if (lxaVar != null) {
            lxaVar.a();
        }
        super.dismiss();
    }

    public final boolean e1() {
        ArrayList<xxc> arrayList;
        String A;
        nxc B1;
        bnc bncVar;
        if (this.j3 == null) {
            int i = this.a;
            nxc B12 = B1();
            boolean z = (this.g3 == null && !F1(B1()) && ((B1 = B1()) == null || (bncVar = B1.host_id) == null || nth.n(bncVar) != zhf.h(this.a).e())) ? false : true;
            HashMap hashMap = uy7.a;
            if (B12 != null && !TextUtils.isEmpty(B12.gift_address) && !TextUtils.isEmpty(B12.owner_address) && !TextUtils.isEmpty(B12.slug) && !z && B12.offer_min_amount > 0 && (((arrayList = B12.resell_amount) == null || arrayList.isEmpty()) && gg7.w1(i).r4.D0.f)) {
                long n = nth.n(B12.owner_id);
                if ((n == 0 || n != zhf.h(i).e()) && (TextUtils.isEmpty(B12.owner_address) || (A = c.F(i).A()) == null || !c.b(B12.owner_address, A))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e2() {
        y5c u1;
        long j;
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        boolean z4;
        wj5 wj5Var = this.C3;
        if (wj5Var != null) {
            wj5Var.f(true);
            this.C3 = null;
        }
        if (this.d3 != null || (u1 = u1()) == null) {
            return;
        }
        z77 z77Var = this.E2;
        long j4 = this.R1;
        if (z77Var != null) {
            gac gacVar = z77Var.k.action;
            if (!(gacVar instanceof hdc)) {
                return;
            }
            hdc hdcVar = (hdc) gacVar;
            j2 = hdcVar.gift.id;
            j3 = hdcVar.upgrade_stars;
            z = hdcVar.name_hidden;
            TLRPC.TL_textWithEntities tL_textWithEntities = hdcVar.message;
            z2 = (tL_textWithEntities == null || TextUtils.isEmpty(tL_textWithEntities.text)) ? false : true;
            j = 0;
            z3 = hdcVar.peer instanceof snc;
            str = hdcVar.prepaid_upgrade_hash;
            z4 = hdcVar.prepaid_upgrade ? nth.n(hdcVar.from_id) != this.E2.d1() : hdcVar.upgrade_separate;
        } else {
            j = 0;
            etc etcVar = this.C2;
            if (etcVar == null) {
                return;
            }
            fwc fwcVar = etcVar.gift;
            j2 = fwcVar.id;
            j3 = etcVar.upgrade_stars;
            z = (fwcVar instanceof mxc) && etcVar.name_hidden;
            TLRPC.TL_textWithEntities tL_textWithEntities2 = etcVar.message;
            z2 = (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? false : true;
            z3 = j4 < 0;
            etc etcVar2 = this.C2;
            str = etcVar2.prepaid_upgrade_hash;
            z4 = etcVar2.upgrade_separate;
        }
        TextView textView = this.u2;
        if (z) {
            textView.setText(rf6.M0(z3 ? 2131750278 : 2131750279, null));
        } else if (z2) {
            textView.setText(rf6.M0(2131750276, null));
        } else {
            textView.setText(rf6.M0(2131750277, null));
        }
        boolean z5 = (z || j3 <= j || z4) ? false : true;
        xg2 xg2Var = this.t2;
        xg2Var.a(z5, false);
        if (this.s3 == null) {
            l0b.v(this.a, false).H(j2, new uua(this, (byte) 2));
        } else if (j3 > j || this.w3 != null) {
            f2();
            return;
        }
        if (j3 > j || this.w3 != null) {
            return;
        }
        this.v3 = true;
        ohe oheVar = new ohe();
        if (TextUtils.isEmpty(str)) {
            t2c t2cVar = new t2c();
            t2cVar.keep_original_details = xg2Var.a.q;
            t2cVar.stargift = u1;
            oheVar.invoice = t2cVar;
        } else {
            q2c q2cVar = new q2c();
            q2cVar.hash = str;
            q2cVar.peer = gg7.w1(this.a).n1(j4);
            oheVar.invoice = q2cVar;
        }
        JSONObject u = cy0.u(this.K0, false);
        if (u != null) {
            nub nubVar = new nub();
            oheVar.theme_params = nubVar;
            nubVar.data = u.toString();
        }
        ConnectionsManager.getInstance(this.a).sendRequest(oheVar, new cwa(this, (byte) 0));
    }

    public final boolean f1() {
        nxc B1 = B1();
        if (B1 == null || TextUtils.isEmpty(B1.slug)) {
            return false;
        }
        if (this.g3 == null && !I1(B1) && !F1(B1) && (!mz7.B(B1) || !G1(this.a, nth.n(B1.owner_id)))) {
            return false;
        }
        us usVar = gg7.w1(this.a).r4;
        if (usVar.D0.f) {
            return usVar.s.f || usVar.t.f || I1(B1);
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
    public final void f2() {
        long j;
        boolean z;
        boolean z2;
        int i;
        char c;
        String M0;
        String M02;
        lxc lxcVar;
        z77 z77Var = this.E2;
        if (z77Var != null) {
            gac gacVar = z77Var.k.action;
            if (!(gacVar instanceof hdc)) {
                return;
            }
            hdc hdcVar = (hdc) gacVar;
            j = hdcVar.upgrade_stars;
            if (j <= 0) {
            }
            z = false;
        } else {
            etc etcVar = this.C2;
            if (etcVar == null) {
                return;
            }
            j = etcVar.upgrade_stars;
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
                lxa lxaVar = this.M2;
                vxa vxaVar = this.Z1;
                if (lxaVar == null) {
                    lxaVar = new lxa(vxaVar);
                    this.M2 = lxaVar;
                }
                ArrayList arrayList = this.s3;
                vxa vxaVar2 = lxaVar.a;
                ArrayList arrayList2 = lxaVar.g;
                ArrayList arrayList3 = lxaVar.f;
                ArrayList arrayList4 = lxaVar.e;
                int size = arrayList4.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList4.get(i3);
                    i3++;
                    ((jxa) obj).a();
                }
                arrayList4.clear();
                arrayList3.clear();
                arrayList2.clear();
                ArrayList j3 = l0b.j(arrayList, vwc.class);
                int size2 = j3.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = j3.get(i4);
                    i4++;
                    jxa jxaVar = new jxa(vxaVar2.c, (vwc) obj2);
                    if (vxaVar2.isAttachedToWindow() && jxaVar.c) {
                        jxaVar.d.H();
                    }
                    arrayList4.add(jxaVar);
                }
                ArrayList j4 = l0b.j(arrayList, twc.class);
                int size3 = j4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = j4.get(i5);
                    i5++;
                    arrayList3.add(new ixa((twc) obj3));
                }
                ArrayList j5 = l0b.j(arrayList, zwc.class);
                int size4 = j5.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj4 = j5.get(i6);
                    i6++;
                    arrayList2.add(new kxa((zwc) obj4));
                }
                vxaVar.setPreviewingAttributes(this.s3);
                long j6 = this.R1;
                if (z) {
                    z2 = true;
                    vxaVar.i(1, rf6.M0(2131749939, null), rf6.a0(null, null, 2131749940, nth.r(this.a, j6)), null);
                } else {
                    z2 = true;
                    vxaVar.i(1, rf6.M0(2131749717, null), rf6.M0(2131749718, null), null);
                }
                k61 k61Var = this.e2;
                k61Var.setFilled(z2);
                k61Var.g(null, z2);
                if (j2 > 0) {
                    int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
                    if (this.u3 != null) {
                        for (int i7 = 0; i7 < this.u3.size(); i7++) {
                            lxcVar = (lxc) this.u3.get(i7);
                            if (lxcVar.date >= currentTime) {
                                break;
                            }
                        }
                    }
                    lxcVar = null;
                    ArrayList arrayList5 = this.t3;
                    FrameLayout frameLayout = this.k2;
                    if (arrayList5 == null || lxcVar == null || arrayList5.isEmpty()) {
                        frameLayout.setVisibility(8);
                    } else {
                        frameLayout.setVisibility(0);
                        this.j2.setText(pm.J2(pm.S2("**" + rf6.M0(2131749736, null) + "**", -1, 0, new rua(this, (byte) 3), null), false, pm.M(0.6666667f), pm.M(0.66f)));
                    }
                    G2();
                    fn2[] fn2VarArr = this.x3;
                    if (z) {
                        k61Var.i(n2b.d1(rf6.a0(null, null, 2131749944, Long.valueOf(j2)), 1.13f, fn2VarArr), true, true);
                    } else {
                        k61Var.i(n2b.d1(rf6.a0(null, null, 2131749743, Long.valueOf(j2)), 1.13f, fn2VarArr), true, true);
                    }
                } else {
                    k61Var.i(rf6.M0(2131751740, null), true, true);
                }
                k61Var.setOnClickListener(new mua(this, (byte) 7));
                View view = this.r2;
                ec[] ecVarArr = this.q2;
                LinearLayout linearLayout = this.s2;
                if (z) {
                    linearLayout.setVisibility(8);
                    view.setVisibility(8);
                    ec ecVar = ecVarArr[0];
                    String M03 = rf6.M0(2131749731, null);
                    if (z) {
                        i = 1;
                        c = 2;
                        M0 = rf6.a0(null, null, 2131749943, nth.r(this.a, j6));
                    } else {
                        i = 1;
                        c = 2;
                        M0 = rf6.M0(2131749733, null);
                    }
                    ecVar.a(R.drawable.menu_feature_unique, M03, M0);
                    ec ecVar2 = ecVarArr[i];
                    String M04 = rf6.M0(2131749728, null);
                    if (z) {
                        Object[] objArr = new Object[i];
                        objArr[0] = nth.r(this.a, j6);
                        M02 = rf6.a0(null, null, 2131749942, objArr);
                    } else {
                        M02 = rf6.M0(2131749730, null);
                    }
                    ecVar2.a(R.drawable.menu_feature_transfer, M04, M02);
                    ecVarArr[c].a(R.drawable.menu_feature_tradable, rf6.M0(2131749725, null), z ? rf6.a0(null, null, 2131749941, nth.r(this.a, j6)) : rf6.M0(2131749727, null));
                } else {
                    linearLayout.setVisibility(0);
                    view.setVisibility(0);
                    ecVarArr[0].a(R.drawable.menu_feature_unique, rf6.M0(2131749731, null), rf6.M0(2131749234, null));
                    ecVarArr[1].a(R.drawable.menu_feature_tradable, rf6.M0(2131749725, null), rf6.M0(2131749232, null));
                    ecVarArr[2].a(R.drawable.menu_wear, rf6.M0(2131749229, null), rf6.M0(2131749230, null));
                }
                pm.h3(new kua(this, j2, (byte) 4));
            }
        }
    }

    public final boolean g1() {
        nxc B1 = B1();
        return (!this.g2 || !this.H2 || this.G2 == null || B1 == null || B1.resell_amount == null || A1() != zhf.h(this.a).e() || E1(this.a, B1) || I1(B1)) ? false : true;
    }

    public final void g2() {
        nxc B1 = B1();
        if (B2() || J2() == null || B1 == null || TextUtils.isEmpty(B1.slug)) {
            return;
        }
        p39 p39Var = new p39();
        p39Var.d = rf6.M0(2131749780, null);
        p39Var.a = true;
        p39Var.e = new zva(this, r1, (byte) 1);
        Context context = getContext();
        int i = this.a;
        i15 i15Var = new i15(context, i, false, gl0.a(i).b(), null, p39Var, this.K0);
        i15[] i15VarArr = {i15Var};
        i15Var.show();
    }

    public final void h1() {
        byte b = 0;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.K0, getContext());
        String M0 = rf6.M0(2131750144, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131750145, null);
        nxc B1 = B1();
        if (B1 != null && !TextUtils.isEmpty(B1.slug)) {
            alertDialog$Builder.j(rf6.M0(2131747337, null), new pua(this, B1, b));
        }
        qp8.z(null, 2131752532, alertDialog$Builder, null);
    }

    public final void h2(ArrayList arrayList, int i, av6 av6Var) {
        if (i >= arrayList.size()) {
            return;
        }
        nxc nxcVar = (nxc) arrayList.get(i);
        hp2 hp2Var = new hp2((sy0) this, (Object) arrayList, i, (Object) av6Var, (byte) 7);
        av6 av6Var2 = new av6((Object) this, (Object) nxcVar, (Object) av6Var, (byte) 15);
        int i2 = this.a;
        c F = c.F(i2);
        long e = zhf.h(i2).e();
        jua juaVar = new jua((Object) hp2Var, (Object) av6Var2, (byte) 9);
        ehe eheVar = new ehe();
        eheVar.peer = gg7.w1(i2).n1(e);
        eheVar.slug = nxcVar.slug;
        ConnectionsManager.getInstance(i2).sendRequestTyped(eheVar, new mc((byte) 0), new q95(this, juaVar, F, i2, e, nxcVar, hp2Var, av6Var2));
    }

    public final void i1(long j, drd drdVar, long j2, t11 t11Var, i15 i15Var) {
        wud J2 = J2();
        nxc B1 = B1();
        if (J2 == null || B1 == null || TextUtils.isEmpty(B1.slug)) {
            return;
        }
        byte b = 0;
        boolean z = this.g3 != null;
        String s1 = s1();
        t11Var.d();
        kva kvaVar = new kva(this, j2, t11Var, j, B1, J2, i15Var, z, s1);
        if (drdVar != null) {
            kvaVar.a(drdVar);
            return;
        }
        ehe eheVar = new ehe();
        eheVar.peer = gg7.w1(this.a).n1(j);
        eheVar.slug = B1.slug;
        ConnectionsManager.getInstance(this.a).sendRequestTyped(eheVar, new mc(b), new tv0((Object) this, (Object) t11Var, (Object) i15Var, (Object) kvaVar, (byte) 15));
    }

    @Override // sy0, th0
    public j41 j() {
        return new j41(this.m2, this.K0);
    }

    public final void j1(long j, yjf yjfVar) {
        fac facVar;
        long n;
        long j2;
        y5c u1 = u1();
        if (u1 != null) {
            etc etcVar = this.C2;
            if (etcVar == null || !(etcVar.gift instanceof nxc)) {
                z77 z77Var = this.E2;
                if (z77Var == null || (facVar = z77Var.k) == null) {
                    return;
                }
                gac gacVar = facVar.action;
                if (!(gacVar instanceof ldc)) {
                    return;
                }
                ldc ldcVar = (ldc) gacVar;
                n = nth.n(ldcVar.gift.owner_id);
                j2 = ldcVar.transfer_stars;
            } else {
                j2 = etcVar.transfer_stars;
                n = this.R1;
            }
            long j3 = n;
            if (j2 <= 0) {
                aje ajeVar = new aje();
                ajeVar.stargift = u1;
                ajeVar.to_id = gg7.w1(this.a).n1(j);
                ConnectionsManager.getInstance(this.a).sendRequest(ajeVar, new ws6(this, yjfVar, j, j3, (byte) 2));
                return;
            }
            l0b v = l0b.v(this.a, false);
            if (!v.e) {
                v.o(new a69((Object) this, (Object) v, j, (Object) yjfVar, (byte) 3));
                return;
            }
            s2c s2cVar = new s2c();
            s2cVar.stargift = u1;
            s2cVar.to_id = gg7.w1(this.a).n1(j);
            ohe oheVar = new ohe();
            oheVar.invoice = s2cVar;
            JSONObject u = cy0.u(this.K0, false);
            if (u != null) {
                nub nubVar = new nub();
                oheVar.theme_params = nubVar;
                nubVar.data = u.toString();
            }
            ConnectionsManager.getInstance(this.a).sendRequest(oheVar, new fe5(this, s2cVar, j, j3, yjfVar));
        }
    }

    public final SpannableStringBuilder j2(bnc bncVar) {
        if (bncVar != null) {
            String q = nth.q(gg7.w1(this.a).f2(nth.n(bncVar)));
            if (!TextUtils.isEmpty(q)) {
                return pm.S2(rf6.a0(null, null, 2131749920, c50.i("@", q)), -1, 0, new tua(this, q, (byte) 2), null);
            }
        }
        return null;
    }

    @Override // sy0
    public final void k0() {
        wj5 wj5Var = this.C3;
        if (wj5Var != null) {
            wj5Var.f(true);
            this.C3 = null;
        }
    }

    public final void k1() {
        y5c u1;
        long j;
        k61 k61Var = this.e2;
        if (k61Var.U || (u1 = u1()) == null) {
            return;
        }
        z77 z77Var = this.E2;
        String str = null;
        long j2 = 0;
        if (z77Var != null) {
            gac gacVar = z77Var.k.action;
            if (!(gacVar instanceof hdc)) {
                return;
            }
            hdc hdcVar = (hdc) gacVar;
            j = hdcVar.upgrade_stars;
            if (j <= 0) {
                str = hdcVar.prepaid_upgrade_hash;
            }
        } else {
            etc etcVar = this.C2;
            if (etcVar == null) {
                return;
            }
            j = etcVar.upgrade_stars;
            if (j <= 0) {
                str = etcVar.prepaid_upgrade_hash;
            }
        }
        if (j > 0 || this.w3 != null) {
            k61Var.setLoading(true);
            xg2 xg2Var = this.t2;
            if (j > 0) {
                eje ejeVar = new eje();
                ejeVar.keep_original_details = xg2Var.a.q;
                ejeVar.stargift = u1;
                ConnectionsManager.getInstance(this.a).sendRequest(ejeVar, new boa(this, u1, (byte) 4));
                return;
            }
            int i = 0;
            l0b v = l0b.v(this.a, false);
            if (!v.e) {
                v.o(new jua((Object) this, (Object) v, (byte) 5));
                return;
            }
            xie xieVar = new xie();
            xieVar.form_id = this.w3.form_id;
            if (TextUtils.isEmpty(str)) {
                t2c t2cVar = new t2c();
                t2cVar.keep_original_details = xg2Var.a.q;
                t2cVar.stargift = u1;
                xieVar.invoice = t2cVar;
            } else {
                q2c q2cVar = new q2c();
                q2cVar.hash = str;
                q2cVar.peer = gg7.w1(this.a).n1(this.R1);
                xieVar.invoice = q2cVar;
            }
            ArrayList<i9c> arrayList = this.w3.invoice.prices;
            int size = arrayList.size();
            while (i < size) {
                i9c i9cVar = arrayList.get(i);
                i++;
                j2 += i9cVar.amount;
            }
            ConnectionsManager.getInstance(this.a).sendRequest(xieVar, new lu0((Object) this, (Object) str, (Object) u1, j2, (byte) 6));
        }
    }

    public final SpannableStringBuilder k2(fwc fwcVar) {
        if (fwcVar == null || (fwcVar instanceof nxc)) {
            return null;
        }
        return j2(fwcVar.released_by);
    }

    @Override // sy0
    public final void l0() {
        super.l0();
        try {
            F(ave.b5);
            vxa vxaVar = this.Z1;
            if (vxaVar != null) {
                vxaVar.l();
            }
            fn2 fn2Var = this.e3;
            if (fn2Var != null) {
                Drawable drawable = fn2Var.c;
                if (drawable instanceof wxa) {
                    ((wxa) drawable).d.setColor(ave.u0(ave.xi, this.K0));
                    k61 k61Var = this.e2;
                    if (k61Var != null) {
                        k61Var.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:318:0x0361, code lost:
    
        if (H1(r59.a, nth.n(r8)) != false) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x0374, code lost:
    
        if (r45 > 0) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x03be, code lost:
    
        if (r43 == false) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x03c0, code lost:
    
        if (r25 == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x03c4, code lost:
    
        if (r27 <= 0) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x03c6, code lost:
    
        r12 = null;
        r6 = rf6.a0(null, null, 2131750043, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x03d7, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x03db, code lost:
    
        if (r36 == false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x03dd, code lost:
    
        if (r26 != false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x03df, code lost:
    
        r6 = rf6.a0(null, null, 2131750021, r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x03ec, code lost:
    
        if (r26 == false) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x03ee, code lost:
    
        r6 = "Gift2InfoOutConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x03f3, code lost:
    
        r6 = rf6.K(r6, (int) r9, ',', r35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x0401, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x03f1, code lost:
    
        r6 = "Gift2InfoOut";
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x0403, code lost:
    
        if (r26 == false) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x0405, code lost:
    
        if (r39 == false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x0407, code lost:
    
        r6 = "Gift2InfoChannelConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x0414, code lost:
    
        r6 = rf6.H(',', r6, (int) r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x040a, code lost:
    
        r6 = "Gift2InfoConverted";
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x040d, code lost:
    
        if (r39 == false) goto L198;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x040f, code lost:
    
        r6 = "Gift2Info3Channel";
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x0412, code lost:
    
        r6 = "Gift2Info3";
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x03bc, code lost:
    
        if (r7 > 0) goto L178;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x07a0  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x05f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x05fd  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0612 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x079d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x07a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x07b5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0882  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0954  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x08b7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x07d3  */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24, types: [fn2[], g61[], lqe[]] */
    /* JADX WARN: Type inference failed for: r12v25 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2(z77 z77Var, d0b d0bVar) {
        long j;
        bnc bncVar;
        boolean z;
        boolean z2;
        fwc fwcVar;
        bnc bncVar2;
        long j2;
        long j3;
        int i;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        boolean z3;
        boolean z4;
        boolean z5;
        bnc bncVar3;
        boolean z6;
        String str;
        boolean z7;
        boolean z8;
        String M0;
        boolean z9;
        TLRPC.TL_textWithEntities tL_textWithEntities2;
        String str2;
        String str3;
        char c;
        CharSequence charSequence;
        int i2;
        CharSequence concat;
        int i3;
        TLRPC.TL_textWithEntities tL_textWithEntities3;
        String str4;
        boolean z10;
        int i4;
        boolean z11;
        fwc fwcVar2;
        TLRPC.Document b;
        TLRPC.TL_textWithEntities tL_textWithEntities4;
        boolean z12;
        boolean z13;
        boolean z14;
        int i5;
        CharSequence charSequence2;
        String M02;
        ?? r12;
        String str5;
        String M03;
        lxa lxaVar;
        String str6;
        String str7;
        boolean z15;
        float f;
        float f2;
        String M04;
        aa6 aa6Var;
        int i6;
        TLObject f22;
        boolean z16;
        lxa lxaVar2;
        nxc nxcVar;
        y5c u1;
        if (z77Var == null || z77Var.k == null) {
            return;
        }
        this.B2 = false;
        this.C2 = null;
        this.E2 = z77Var;
        this.D2 = d0bVar;
        this.Y1.set(z77Var);
        long e = zhf.h(this.a).e();
        boolean z17 = z77.E0(z77Var.k) == e;
        gac gacVar = z77Var.k.action;
        boolean z18 = gacVar instanceof hdc;
        byte b2 = 3;
        vxa vxaVar = this.Z1;
        k61 k61Var = this.e2;
        if (!z18) {
            if (!(gacVar instanceof ldc)) {
                return;
            }
            if (!(((ldc) gacVar).gift instanceof mxc)) {
                ldc ldcVar = (ldc) gacVar;
                if (ldcVar.gift instanceof nxc) {
                    if (ldcVar.name_hidden) {
                        f22 = null;
                    } else {
                        gg7 w1 = gg7.w1(this.a);
                        bnc bncVar4 = ldcVar.from_id;
                        f22 = w1.f2(bncVar4 != null ? nth.n(bncVar4) : z77Var.d1());
                    }
                    nxc nxcVar2 = (nxc) ldcVar.gift;
                    z14 = ldcVar.refunded;
                    o2(nxcVar2, z14, f22, ldcVar.message);
                    z12 = ldcVar.saved;
                    fwcVar = ldcVar.gift;
                    boolean z19 = (ldcVar.upgrade ^ true) == z77Var.c4();
                    if (z77.E0(z77Var.k) == e) {
                        z19 = false;
                    }
                    if (!this.K2 && !this.L2 && this.E2 != null && (u1 = u1()) != null) {
                        this.K2 = true;
                        l0b.v(this.a, false).J(u1, new uua(this, b2));
                    }
                    if (this.N2 || (lxaVar2 = this.M2) == null || !lxaVar2.o || (nxcVar = lxaVar2.l) == null) {
                        z16 = z19;
                    } else {
                        z16 = z19;
                        if (fwcVar == null || nxcVar.id != fwcVar.id) {
                            lxaVar2.a();
                            this.M2 = null;
                            vxaVar.b.setAlpha(1.0f);
                            vxaVar.c.setAlpha(0.0f);
                        }
                    }
                    z7 = z17;
                    z13 = z16;
                    tL_textWithEntities4 = null;
                    str4 = null;
                    z10 = true;
                    z4 = false;
                    z5 = false;
                    bncVar3 = null;
                    if (this.p3) {
                        k61Var.setFilled(z10);
                        k61Var.i(rf6.M0(2131749660, str4), false, z10);
                        k61Var.setOnClickListener(new mua(this, (byte) 13));
                    }
                    if (fwcVar == null) {
                        str6 = null;
                        str7 = null;
                    } else {
                        str6 = fwcVar.owner_address;
                        str7 = fwcVar.gift_address;
                    }
                    z15 = fwcVar == null && fwcVar.host_id != null;
                    aa6 aa6Var2 = this.b2;
                    if (z14) {
                        f = 0.66f;
                        aa6Var2.setVisibility(0);
                        aa6Var2.setText(rf6.M0(2131749922, null));
                        bwe.X(aa6Var2, ave.k7, this.K0);
                        f2 = 2.6666667f;
                    } else {
                        f = 0.66f;
                        if (!z15 || TextUtils.isEmpty(str6) || TextUtils.isEmpty(str7)) {
                            f2 = 2.6666667f;
                            if (TextUtils.isEmpty(str6) && TextUtils.isEmpty(str7) && z5 && !z7) {
                                aa6Var2.setVisibility(0);
                                if (z13) {
                                    M04 = rf6.a0(null, null, (tL_textWithEntities4 == null || TextUtils.isEmpty(tL_textWithEntities4.text)) ? 2131749965 : 2131749964, nth.s(z77.E0(z77Var.k)));
                                } else {
                                    M04 = rf6.M0((tL_textWithEntities4 == null || TextUtils.isEmpty(tL_textWithEntities4.text)) ? 2131750058 : 2131750057, null);
                                }
                                aa6Var2.setText(M04);
                                bwe.X(aa6Var2, ave.k5, this.K0);
                            } else {
                                aa6Var2.setVisibility(8);
                            }
                        } else {
                            aa6Var2.setVisibility(0);
                            f2 = 2.6666667f;
                            aa6Var2.setText(pm.J2(pm.S2(rf6.M0(2131750059, null), -1, 0, new tua(this, str7, (byte) 5), null), true, pm.M(2.6666667f), pm.M(0.66f)));
                            bwe.X(aa6Var2, ave.k5, this.K0);
                        }
                    }
                    aa6Var = this.d2;
                    if (z15 && !TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str7)) {
                        aa6Var.setVisibility(0);
                        aa6Var.setText(pm.J2(pm.S2(rf6.M0(2131750059, null), -1, 0, new tua(this, str7, (byte) 6), null), true, pm.M(f2), pm.M(f)));
                    } else if (z4 && !z14 && fwcVar != null && G1(this.a, q1()) && bncVar3 == null) {
                        aa6Var.setVisibility(0);
                        if (q1() >= 0) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            if (z12) {
                                i6 = 2131749932;
                            } else {
                                spannableStringBuilder.append((CharSequence) ". ");
                                spannableStringBuilder.setSpan(new fn2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                                i6 = 2131749935;
                            }
                            spannableStringBuilder.append((CharSequence) pm.S2(rf6.M0(i6, null), -1, 0, new rua(this, (byte) 11), null));
                            aa6Var.setText(pm.J2(spannableStringBuilder, true, pm.M(f2), pm.M(f)));
                        } else {
                            aa6Var.setText(pm.J2(pm.S2(rf6.M0(z12 ? 2131750131 : 2131750132, null), -1, 0, new rua(this, (byte) 11), null), true, pm.M(f2), pm.M(f)));
                        }
                    } else {
                        aa6Var.setVisibility(8);
                    }
                    if (this.f3) {
                        E2(0, false, null);
                        this.l1.m0(1);
                        this.f3 = false;
                    }
                    this.n1.setTitle(this.U2);
                    H2();
                }
                return;
            }
        }
        if (!this.N2 && (lxaVar = this.M2) != null && lxaVar.o && lxaVar.l != null) {
            lxaVar.a();
            this.M2 = null;
            vxaVar.b.setVisibility(0);
            vxaVar.c.setVisibility(4);
        }
        boolean c4 = z17 ? false : z77Var.c4();
        fac facVar = z77Var.k;
        int i7 = facVar.date;
        gac gacVar2 = facVar.action;
        if (gacVar2 instanceof hdc) {
            hdc hdcVar = (hdc) gacVar2;
            boolean z20 = hdcVar.converted;
            boolean z21 = hdcVar.saved;
            boolean z22 = hdcVar.refunded;
            boolean z23 = hdcVar.name_hidden;
            fwc fwcVar3 = hdcVar.gift;
            boolean z24 = hdcVar.can_upgrade;
            j = e;
            long j4 = hdcVar.convert_stars;
            j3 = hdcVar.upgrade_stars;
            TLRPC.TL_textWithEntities tL_textWithEntities5 = hdcVar.message;
            bnc bncVar5 = hdcVar.from_id;
            bnc bncVar6 = hdcVar.peer;
            z6 = hdcVar.prepaid_upgrade;
            str = hdcVar.prepaid_upgrade_hash;
            z2 = z22;
            fwcVar = fwcVar3;
            tL_textWithEntities = tL_textWithEntities5;
            z5 = z23;
            bncVar2 = bncVar5;
            bncVar = bncVar6;
            bncVar3 = hdcVar.auction_acquired ? hdcVar.to_id : null;
            i = hdcVar.gift_num;
            z = z21;
            z4 = z20;
            z3 = z24;
            j2 = j4;
        } else {
            j = e;
            ldc ldcVar2 = (ldc) gacVar2;
            boolean z25 = ldcVar2.saved;
            boolean z26 = ldcVar2.refunded;
            fwc fwcVar4 = ldcVar2.gift;
            bnc bncVar7 = ldcVar2.from_id;
            bncVar = ldcVar2.peer;
            z = z25;
            z2 = z26;
            fwcVar = fwcVar4;
            bncVar2 = bncVar7;
            j2 = 0;
            j3 = 0;
            i = 0;
            tL_textWithEntities = null;
            z3 = false;
            z4 = false;
            z5 = false;
            bncVar3 = null;
            z6 = false;
            str = null;
        }
        long j5 = this.R1;
        String s = nth.s(j5);
        boolean z27 = z;
        z7 = z17;
        boolean v = iif.v(gg7.w1(this.a).b2(Long.valueOf(j5)));
        boolean z28 = bncVar != null && nth.n(bncVar) < 0;
        boolean J1 = J1(this.a, B1());
        v1();
        vxaVar.f(fwcVar, false, false, J1);
        vxaVar.setShowOptions(d1());
        CharSequence charSequence3 = "";
        byte b3 = 2;
        if (z7) {
            if (i == 0 || fwcVar.title == null) {
                z8 = c4;
                str5 = null;
                M03 = rf6.M0(2131749806, null);
            } else {
                StringBuilder sb = new StringBuilder();
                z8 = c4;
                sb.append(fwcVar.title);
                sb.append(" #");
                M03 = zo6.m(i, ',', sb);
                str5 = null;
            }
            this.U2 = M03;
            CharSequence charSequence4 = str5;
            if (!z2) {
                if (z3) {
                    charSequence4 = pm.X2(rf6.M0(2131749863, str5));
                } else if (j2 > 0) {
                    charSequence4 = pm.X2(rf6.H(',', z4 ? "Gift2SelfInfoConverted" : "Gift2SelfInfoConvert", (int) j2));
                } else {
                    charSequence4 = pm.X2(rf6.M0(2131749870, null));
                }
            }
            vxaVar.i(0, M03, charSequence4, k2(fwcVar));
        } else {
            z8 = c4;
            if (z28 && !this.B2) {
                vxaVar.i(0, rf6.M0(2131749808, null), null, k2(fwcVar));
            } else {
                if ((!z8 && !z3) || j3 <= 0) {
                    if (i == 0 || fwcVar.title == null) {
                        M0 = rf6.M0(z8 ? 2131749803 : 2131749807, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(fwcVar.title);
                        sb2.append(" #");
                        M0 = zo6.m(i, ',', sb2);
                    }
                    this.U2 = M0;
                    if (z2) {
                        z9 = z2;
                        tL_textWithEntities2 = tL_textWithEntities;
                        concat = null;
                        i2 = 0;
                    } else {
                        if (!v && u1() != null) {
                            z77 z77Var2 = this.E2;
                            TimeUnit timeUnit = TimeUnit.SECONDS;
                            if (z77Var2 != null) {
                                gac gacVar3 = z77Var2.k.action;
                                if (gacVar3 instanceof hdc) {
                                    hdc hdcVar2 = (hdc) gacVar3;
                                    boolean z29 = hdcVar2.peer != null;
                                    z77Var2.c4();
                                    boolean z30 = z29;
                                    z77.E0(this.E2.k);
                                    zhf.h(this.a).e();
                                    int g = ((int) gg7.w1(this.a).r4.N3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - this.E2.k.date);
                                    if (z30) {
                                        bnc bncVar8 = hdcVar2.peer;
                                        if (bncVar8 != null) {
                                            i3 = g;
                                            z9 = z2;
                                            tL_textWithEntities2 = tL_textWithEntities;
                                        }
                                    } else {
                                        i3 = g;
                                        z9 = z2;
                                        tL_textWithEntities2 = tL_textWithEntities;
                                    }
                                    if (!hdcVar2.converted) {
                                        if (hdcVar2.convert_stars > 0) {
                                        }
                                    }
                                    if (z8) {
                                        str2 = null;
                                        str3 = rf6.a0(null, null, (!z3 || j3 <= 0) ? 2131750044 : 2131750043, s);
                                    } else {
                                        str2 = null;
                                        str3 = rf6.M0(!z27 ? z28 ? 2131750051 : 2131750056 : z28 ? 2131750050 : 2131750055, null);
                                    }
                                }
                            } else {
                                z9 = z2;
                                tL_textWithEntities2 = tL_textWithEntities;
                                etc etcVar = this.C2;
                                if (etcVar != null) {
                                    int g2 = ((int) gg7.w1(this.a).r4.N3.g(timeUnit)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - etcVar.date);
                                    if (H1(this.a, j5)) {
                                        int i8 = this.C2.flags;
                                        if (((j5 < 0 ? 2048 : 8) & i8) != 0) {
                                            if ((i8 & 16) != 0) {
                                                if ((i8 & 2) != 0) {
                                                }
                                            }
                                        }
                                    }
                                }
                                if (z8) {
                                }
                            }
                            SpannableStringBuilder X2 = pm.X2(str3);
                            if (v && b1()) {
                                c = 1;
                                charSequence = pm.I2(pm.U2(rf6.M0(2131749988, str2).replace(' ', (char) 160), new rua(this, (byte) 9)), true);
                            } else {
                                c = 1;
                                charSequence = "";
                            }
                            CharSequence[] charSequenceArr = new CharSequence[3];
                            i2 = 0;
                            charSequenceArr[0] = X2;
                            charSequenceArr[c] = " ";
                            charSequenceArr[2] = charSequence;
                            concat = TextUtils.concat(charSequenceArr);
                        }
                        z9 = z2;
                        tL_textWithEntities2 = tL_textWithEntities;
                        if (z8) {
                        }
                        SpannableStringBuilder X22 = pm.X2(str3);
                        if (v) {
                        }
                        c = 1;
                        charSequence = "";
                        CharSequence[] charSequenceArr2 = new CharSequence[3];
                        i2 = 0;
                        charSequenceArr2[0] = X22;
                        charSequenceArr2[c] = " ";
                        charSequenceArr2[2] = charSequence;
                        concat = TextUtils.concat(charSequenceArr2);
                    }
                    vxaVar.i(i2, M0, concat, k2(fwcVar));
                    mqe mqeVar = this.c2;
                    mqeVar.removeAllViews();
                    long n = bncVar2 == null ? nth.n(bncVar2) : z8 ? j : j5;
                    if (bncVar == null) {
                        j5 = nth.n(bncVar);
                    } else if (!z8) {
                        j5 = j;
                    }
                    s8d b22 = gg7.w1(this.a).b2(Long.valueOf(n));
                    if (bncVar3 == null) {
                        long n2 = nth.n(bncVar3);
                        this.c2.n(rf6.M0(2131749802, null), this.a, n2, new kua(this, n2, (byte) 7), null, z28 ? null : new kua(this, n2, (byte) 8));
                    } else {
                        if (n != j || z6 || z28) {
                            this.c2.n(rf6.M0(2131750071, null), this.a, n, new kua(this, n, (byte) 9), (n == j || n == 2666000 || iif.z(b22) || v || z28) ? null : rf6.M0(2131750162, null), z28 ? null : new kua(this, n, (byte) 10));
                        }
                        if (j5 != j || z28) {
                            tL_textWithEntities3 = tL_textWithEntities2;
                            this.c2.n(rf6.M0(2131749802, null), this.a, j5, new kua(this, j5, (byte) 11), null, z28 ? null : new kua(this, j5, (byte) 12));
                            mqeVar.h(i7, rf6.M0(2131744378, null));
                            if (fwcVar.stars > 0) {
                                String M05 = rf6.M0(2131749713, null);
                                String concat2 = "⭐️ ".concat(rf6.E(fwcVar.stars + j3, ','));
                                if (!b1() || z9) {
                                    r12 = 0;
                                } else {
                                    r12 = 0;
                                    charSequence3 = h61.b(rf6.H(',', "Gift2ButtonSell", (int) j2), new rua(this, (byte) 12), this.K0, null);
                                }
                                mqeVar.g(M05, n2b.j1(false, TextUtils.concat(concat2, " ", charSequence3), 0.8f, r12), r12, r12);
                            }
                            if (fwcVar.limited && !z9) {
                                n2b.K0(mqeVar, this.a, fwcVar, this.K0);
                            }
                            if (tL_textWithEntities3 != null && !TextUtils.isEmpty(tL_textWithEntities3.text) && !z9) {
                                mqeVar.c(tL_textWithEntities3.text, tL_textWithEntities3.entities);
                            }
                            if (z8 && z3 && !z9) {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                                fn2 fn2Var = this.e3;
                                if (fn2Var == null) {
                                    i5 = 0;
                                    fn2Var = new fn2(0, new wxa(k61Var, ave.u0(ave.xi, this.K0)));
                                    this.e3 = fn2Var;
                                } else {
                                    i5 = 0;
                                }
                                spannableStringBuilder2.setSpan(fn2Var, i5, 1, 33);
                                if (j3 > 0) {
                                    charSequence2 = null;
                                    M02 = rf6.M0(2131749741, null);
                                } else {
                                    charSequence2 = null;
                                    M02 = rf6.M0(2131749740, null);
                                }
                                spannableStringBuilder2.append((CharSequence) M02);
                                k61Var.setFilled(true);
                                k61Var.i(spannableStringBuilder2, !this.f3, true);
                                k61Var.g(charSequence2, !this.f3);
                                k61Var.setOnClickListener(new mua(this, (byte) 15));
                            } else {
                                if (this.o2 || this.T1 == null || this.D2 == null || w1() < 0 || this.D2.b(w1()) < 0) {
                                    if ((fwcVar instanceof mxc) || TextUtils.isEmpty(str)) {
                                        str4 = null;
                                        z10 = true;
                                        k61Var.setFilled(true);
                                        k61Var.i(rf6.M0(2131747363, null), !this.f3, true);
                                        k61Var.g(null, !this.f3);
                                        k61Var.setOnClickListener(new mua(this, (byte) 12));
                                    } else {
                                        SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("^  ");
                                        fn2 fn2Var2 = this.e3;
                                        if (fn2Var2 == null) {
                                            i4 = 0;
                                            fn2Var2 = new fn2(0, new wxa(k61Var, ave.u0(ave.xi, this.K0)));
                                            this.e3 = fn2Var2;
                                        } else {
                                            i4 = 0;
                                        }
                                        z10 = true;
                                        spannableStringBuilder3.setSpan(fn2Var2, i4, 1, 33);
                                        str4 = null;
                                        spannableStringBuilder3.append((CharSequence) rf6.M0(2131750069, null));
                                        k61Var.setFilled(true);
                                        k61Var.i(spannableStringBuilder3, !this.f3, true);
                                        k61Var.g(null, !this.f3);
                                        k61Var.setOnClickListener(new mua(this, (byte) 11));
                                    }
                                    tL_textWithEntities4 = tL_textWithEntities3;
                                    z12 = z27;
                                    z13 = z8;
                                    z14 = z9;
                                    if (this.p3) {
                                    }
                                    if (fwcVar == null) {
                                    }
                                    if (fwcVar == null) {
                                    }
                                    aa6 aa6Var22 = this.b2;
                                    if (z14) {
                                    }
                                    aa6Var = this.d2;
                                    if (z15) {
                                    }
                                    if (z4) {
                                    }
                                    aa6Var.setVisibility(8);
                                    if (this.f3) {
                                    }
                                    this.n1.setTitle(this.U2);
                                    H2();
                                }
                                k61Var.setFilled(false);
                                int b4 = this.D2.b(w1());
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                                spannableStringBuilder4.append((CharSequence) rf6.M0(2131749721, null));
                                Object obj = this.D2.get(b4);
                                if (!(obj instanceof etc) || (fwcVar2 = ((etc) obj).gift) == null || (b = roe.b(fwcVar2)) == null) {
                                    z11 = true;
                                } else {
                                    spannableStringBuilder4.append((CharSequence) " e");
                                    z11 = true;
                                    spannableStringBuilder4.setSpan(new pn(b, k61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                                }
                                k61Var.i(spannableStringBuilder4, this.f3 ^ z11, z11);
                                k61Var.g(null, this.f3 ^ z11);
                                k61Var.setOnClickListener(new sua(this, b4, b3));
                            }
                            str4 = null;
                            z10 = true;
                            tL_textWithEntities4 = tL_textWithEntities3;
                            z12 = z27;
                            z13 = z8;
                            z14 = z9;
                            if (this.p3) {
                            }
                            if (fwcVar == null) {
                            }
                            if (fwcVar == null) {
                            }
                            aa6 aa6Var222 = this.b2;
                            if (z14) {
                            }
                            aa6Var = this.d2;
                            if (z15) {
                            }
                            if (z4) {
                            }
                            aa6Var.setVisibility(8);
                            if (this.f3) {
                            }
                            this.n1.setTitle(this.U2);
                            H2();
                        }
                    }
                    tL_textWithEntities3 = tL_textWithEntities2;
                    mqeVar.h(i7, rf6.M0(2131744378, null));
                    if (fwcVar.stars > 0) {
                    }
                    if (fwcVar.limited) {
                        n2b.K0(mqeVar, this.a, fwcVar, this.K0);
                    }
                    if (tL_textWithEntities3 != null) {
                        mqeVar.c(tL_textWithEntities3.text, tL_textWithEntities3.entities);
                    }
                    if (z8) {
                    }
                    if (this.o2) {
                    }
                    if (fwcVar instanceof mxc) {
                    }
                    str4 = null;
                    z10 = true;
                    k61Var.setFilled(true);
                    k61Var.i(rf6.M0(2131747363, null), !this.f3, true);
                    k61Var.g(null, !this.f3);
                    k61Var.setOnClickListener(new mua(this, (byte) 12));
                    tL_textWithEntities4 = tL_textWithEntities3;
                    z12 = z27;
                    z13 = z8;
                    z14 = z9;
                    if (this.p3) {
                    }
                    if (fwcVar == null) {
                    }
                    if (fwcVar == null) {
                    }
                    aa6 aa6Var2222 = this.b2;
                    if (z14) {
                    }
                    aa6Var = this.d2;
                    if (z15) {
                    }
                    if (z4) {
                    }
                    aa6Var.setVisibility(8);
                    if (this.f3) {
                    }
                    this.n1.setTitle(this.U2);
                    H2();
                }
                String M06 = rf6.M0(z8 ? 2131749803 : 2131749807, null);
                this.U2 = M06;
                vxaVar.i(0, M06, z2 ? null : !z8 ? rf6.M0(2131750026, null) : rf6.a0(null, null, 2131750027, s), k2(fwcVar));
            }
        }
        z9 = z2;
        tL_textWithEntities2 = tL_textWithEntities;
        mqe mqeVar2 = this.c2;
        mqeVar2.removeAllViews();
        if (bncVar2 == null) {
        }
        if (bncVar == null) {
        }
        s8d b222 = gg7.w1(this.a).b2(Long.valueOf(n));
        if (bncVar3 == null) {
        }
        tL_textWithEntities3 = tL_textWithEntities2;
        mqeVar2.h(i7, rf6.M0(2131744378, null));
        if (fwcVar.stars > 0) {
        }
        if (fwcVar.limited) {
        }
        if (tL_textWithEntities3 != null) {
        }
        if (z8) {
        }
        if (this.o2) {
        }
        if (fwcVar instanceof mxc) {
        }
        str4 = null;
        z10 = true;
        k61Var.setFilled(true);
        k61Var.i(rf6.M0(2131747363, null), !this.f3, true);
        k61Var.g(null, !this.f3);
        k61Var.setOnClickListener(new mua(this, (byte) 12));
        tL_textWithEntities4 = tL_textWithEntities3;
        z12 = z27;
        z13 = z8;
        z14 = z9;
        if (this.p3) {
        }
        if (fwcVar == null) {
        }
        if (fwcVar == null) {
        }
        aa6 aa6Var22222 = this.b2;
        if (z14) {
        }
        aa6Var = this.d2;
        if (z15) {
        }
        if (z4) {
        }
        aa6Var.setVisibility(8);
        if (this.f3) {
        }
        this.n1.setTitle(this.U2);
        H2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [g61[], java.lang.String, lqe[]] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [g61[], java.lang.String, lqe[]] */
    /* JADX WARN: Type inference failed for: r10v9 */
    public final void n1() {
        ?? r10;
        mqe mqeVar;
        ?? r102;
        mqe mqeVar2;
        int i;
        this.n3 = null;
        mqe mqeVar3 = this.c2;
        mqeVar3.removeAllViews();
        nz7 c = nz7.c(this.j3);
        int i2 = c != null ? 0 : 8;
        LinearLayout linearLayout = this.k3;
        linearLayout.setVisibility(i2);
        byte b = 1;
        if (c == null) {
            long e = zhf.h(this.a).e();
            this.c2.o(rf6.M0(this.j3.incoming ? 2131742400 : 2131742425, null), this.a, e, new kua(this, e, (byte) 5));
            long abs = Math.abs(this.j3.fee);
            if (abs > 0) {
                TextView textView = new TextView(getContext());
                textView.setGravity(16);
                textView.setIncludeFontPadding(false);
                textView.setTextSize(1, 14.0f);
                bwe.X(textView, ave.A6, this.K0);
                textView.setText(wzf.w0(this.a, abs, this.K0));
                r10 = 0;
                mqeVar3.d(textView, rf6.M0(2131742526, null));
            } else {
                r10 = 0;
            }
            if (this.j3.date != 0) {
                mqeVar3.g(rf6.M0(2131742550, r10), rf6.Q(this.j3.date), r10, r10);
                return;
            }
            return;
        }
        long j = c.e;
        int i3 = c.j;
        byte b2 = c.a;
        long j2 = c.g;
        long j3 = c.f;
        long abs2 = Math.abs(j);
        SpannableStringBuilder w = c.w(c.u(abs2, false), 0.75f);
        if (abs2 != 0) {
            w.insert(0, (CharSequence) (j > 0 ? "+" : "–"));
        }
        w.setSpan(new ForegroundColorSpan(ave.u0(j > 0 ? ave.dk : ave.A6, this.K0)), 0, w.length(), 33);
        linearLayout.setVisibility((abs2 == 0 || (b2 == 9 || b2 == 4)) ? 8 : 0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c.r("GramCapital", w, 2131749178));
        int indexOf = TextUtils.indexOf(spannableStringBuilder, w);
        int length = w.length() + indexOf;
        if (indexOf > 0) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.75f), 0, indexOf, 33);
        }
        if (indexOf >= 0 && length < spannableStringBuilder.length()) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(0.75f), length, spannableStringBuilder.length(), 33);
        }
        this.l3.setText(spannableStringBuilder);
        this.m3.setText(c.F(this.a).s(abs2, false));
        boolean z = b2 == 0 || b2 == 1 || b2 == 2;
        if (b2 != 0 || j3 <= 0 || j2 <= 0) {
            mqe mqeVar4 = mqeVar3;
            mqeVar = mqeVar4;
            if (z) {
                mqeVar = mqeVar4;
                if (j3 > 0) {
                    mqeVar4.g(rf6.M0(2131749396, null), mz7.l(j3), null, null);
                    mqeVar = mqeVar4;
                }
            }
        } else {
            mqe mqeVar5 = mqeVar3;
            mqeVar5.g(rf6.M0(2131749394, null), mz7.l(j3), null, null);
            mqeVar = mqeVar5;
        }
        if (z && j2 > 0) {
            CharSequence l = mz7.l(j2);
            if (j3 > 0) {
                double d = (j2 * 100.0d) / j3;
                SpannableString spannableString = new SpannableString(zo6.o("(", c50.k(new StringBuilder(), Math.abs(d - ((double) Math.round(d))) < 0.05d ? String.valueOf(Math.round(d)) : String.format(Locale.US, "%.1f", Double.valueOf(d)), "%"), ")"));
                spannableString.setSpan(new nq4(ave.t6, this.K0), 0, spannableString.length(), 33);
                l = TextUtils.concat(l, " ", spannableString);
            }
            mqeVar.g(rf6.M0(2131749436, null), l, null, null);
        }
        long j4 = this.j3.fee;
        if (j4 != 0) {
            long abs3 = Math.abs(j4);
            StringBuilder sb = new StringBuilder("⭐️ ");
            BigDecimal movePointLeft = new BigDecimal(abs3).movePointLeft(9);
            sb.append((movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(n2b.j1(true, sb.toString(), 0.8f, null));
            CharSequence s = c.F(this.a).s(abs3, true);
            if (!TextUtils.isEmpty(s)) {
                int length2 = spannableStringBuilder2.length();
                spannableStringBuilder2.append((CharSequence) " ~").append(s);
                spannableStringBuilder2.setSpan(new nq4(ave.t6, this.K0), length2, spannableStringBuilder2.length(), 33);
            }
            mqeVar.g(rf6.M0(2131749399, null), spannableStringBuilder2, null, null);
        }
        boolean z2 = b2 == 9;
        if ((b2 == 3 || z2) && j3 > 0) {
            r102 = 0;
            mqeVar.g(rf6.M0(z2 ? 2131749398 : 2131749396, null), mz7.l(j3), null, null);
        } else {
            r102 = 0;
        }
        if (z2 && c.i > 0) {
            mqeVar.g(rf6.M0(2131749397, r102), mz7.m(c.i), r102, r102);
        }
        if (b2 == 5 && i3 > 0) {
            mqeVar.g(rf6.M0(2131749400, r102), o1(i3), r102, r102);
        }
        if (b2 == 6 && c.k) {
            mqeVar.g(rf6.M0(2131749402, r102), mz7.l(c.h), r102, r102);
        }
        String str = c.l;
        if (str == null || (i = c.m) == 0) {
            mqeVar2 = mqeVar;
        } else {
            mqeVar2 = mqeVar;
            V0(mqeVar2, rf6.M0(i, r102), str, 14.0f, 2.0f, this.K0).setOnClickListener(new lua(this, str, b));
        }
        if (this.j3.date != 0) {
            mqeVar2.g(rf6.M0(2131742550, null), o1(this.j3.date), null, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02f2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03b1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x047c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0317  */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29, types: [fn2[], g61[], lqe[]] */
    /* JADX WARN: Type inference failed for: r13v40 */
    /* JADX WARN: Type inference failed for: r14v45 */
    /* JADX WARN: Type inference failed for: r14v51, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v52 */
    /* JADX WARN: Type inference failed for: r14v54 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.view.ViewGroup, mqe] */
    /* JADX WARN: Type inference failed for: r34v0 */
    /* JADX WARN: Type inference failed for: r35v0, types: [sy0, sz0, zxa] */
    /* JADX WARN: Type inference failed for: r7v15, types: [android.view.View, k61] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void n2(etc etcVar, d0b d0bVar) {
        long j;
        int i;
        String M0;
        byte b;
        CharSequence charSequence;
        String str;
        String a0;
        int i2;
        boolean z;
        byte b2;
        SpannableStringBuilder spannableStringBuilder;
        fwc fwcVar;
        ?? r13;
        SpannableString spannableString;
        fwc fwcVar2;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        boolean z2;
        ?? r7;
        int i3;
        boolean z3;
        fwc fwcVar3;
        TLRPC.Document b3;
        String str2;
        String str3;
        boolean z4;
        int i4;
        CharSequence charSequence2;
        String M02;
        String str4;
        String M03;
        fwc fwcVar4;
        float f;
        float f2;
        ?? r14;
        boolean z5;
        lxa lxaVar;
        if (etcVar == null) {
            return;
        }
        int i5 = this.a;
        long j2 = this.R1;
        this.B2 = G1(i5, j2);
        this.C2 = etcVar;
        this.D2 = d0bVar;
        this.E2 = null;
        boolean z6 = this.N2;
        vxa vxaVar = this.Z1;
        if (!z6 && (lxaVar = this.M2) != null && lxaVar.o && lxaVar.l != null) {
            lxaVar.a();
            this.M2 = null;
            vxaVar.b.setVisibility(0);
            vxaVar.c.setVisibility(4);
        }
        this.Y1.a(this.a, etcVar);
        String s = nth.s(j2);
        long n = nth.n(etcVar.from_id);
        boolean v = iif.v(gg7.w1(this.a).b2(Long.valueOf(n)));
        int g = ((int) gg7.w1(this.a).r4.N3.g(TimeUnit.SECONDS)) - (ConnectionsManager.getInstance(this.a).getCurrentTime() - etcVar.date);
        long e = zhf.h(this.a).e();
        byte b4 = 2;
        if ((etcVar.flags & 2) == 0) {
            n = 2666000;
        }
        int i6 = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
        boolean z7 = i6 < 0;
        TLRPC.TL_textWithEntities tL_textWithEntities2 = etcVar.message;
        boolean z8 = etcVar.refunded;
        fwc fwcVar5 = etcVar.gift;
        if (fwcVar5 instanceof nxc) {
            str2 = fwcVar5.owner_address;
            str3 = fwcVar5.gift_address;
            z4 = fwcVar5.host_id != null;
            o2((nxc) fwcVar5, z8, !etcVar.name_hidden ? gg7.w1(this.a).f2(nth.n(etcVar.from_id)) : null, etcVar.message);
            i = i6;
        } else {
            boolean z9 = this.B2 && e == n && i6 >= 0;
            boolean J1 = J1(this.a, B1());
            v1();
            vxaVar.f(fwcVar5, false, false, J1);
            vxaVar.setShowOptions(d1());
            ?? r2 = this.c2;
            r2.removeAllViews();
            ?? r34 = "";
            if (z9) {
                if (etcVar.gift_num == 0 || (fwcVar4 = etcVar.gift) == null || fwcVar4.title == null) {
                    j = e;
                    str4 = null;
                    M03 = rf6.M0(2131749806, null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(etcVar.gift.title);
                    sb.append(" #");
                    j = e;
                    M03 = zo6.m(etcVar.gift_num, ',', sb);
                    str4 = null;
                }
                this.U2 = M03;
                CharSequence charSequence3 = str4;
                if (!z8) {
                    if (etcVar.can_upgrade) {
                        charSequence3 = pm.X2(rf6.M0(2131749863, str4));
                    } else {
                        long j3 = etcVar.convert_stars;
                        charSequence3 = j3 > 0 ? pm.X2(rf6.H(',', "Gift2SelfInfoConvert", (int) j3)) : pm.X2(rf6.M0(2131749870, null));
                    }
                }
                vxaVar.i(0, M03, charSequence3, k2(etcVar.gift));
            } else {
                j = e;
                if (!z7 || this.B2) {
                    boolean z10 = this.B2;
                    if (!z10 || etcVar.can_upgrade) {
                        i = i6;
                        if (etcVar.upgrade_stars > 0) {
                            String M04 = rf6.M0(z10 ? 2131749807 : 2131749808, null);
                            this.U2 = M04;
                            vxaVar.i(0, M04, z8 ? null : this.B2 ? rf6.M0(2131750026, null) : null, k2(etcVar.gift));
                            if (j == n || z7) {
                                this.c2.n(rf6.M0(2131750071, null), this.a, n, new kua(this, n, b4), (n != j || n == 2666000 || v || iif.z(gg7.w1(this.a).b2(Long.valueOf(n))) || z7) ? null : rf6.M0(2131750162, null), new kua(this, n, (byte) 3));
                            }
                            r2.g(rf6.M0(2131744378, null), rf6.a0(null, null, 2131742092, rf6.D0().r0().format(new Date(etcVar.date * 1000)), rf6.D0().o0().format(new Date(etcVar.date * 1000))), null, null);
                            String M05 = rf6.M0(2131749713, null);
                            String concat = "⭐️ ".concat(rf6.E(etcVar.gift.stars + etcVar.upgrade_stars, ','));
                            if (b1() || z8) {
                                r13 = 0;
                                spannableString = r34;
                            } else {
                                r13 = 0;
                                spannableString = h61.b(rf6.H(',', "Gift2ButtonSell", (int) etcVar.convert_stars), new rua(this, (byte) 12), this.K0, null);
                            }
                            r2.g(M05, n2b.j1(false, TextUtils.concat(concat, " ", spannableString), 0.8f, r13), r13, r13);
                            fwcVar2 = etcVar.gift;
                            if (fwcVar2.limited && !z8) {
                                n2b.K0(r2, this.a, fwcVar2, this.K0);
                            }
                            tL_textWithEntities = etcVar.message;
                            if (tL_textWithEntities != null && !TextUtils.isEmpty(tL_textWithEntities.text) && !z8) {
                                TLRPC.TL_textWithEntities tL_textWithEntities3 = etcVar.message;
                                r2.c(tL_textWithEntities3.text, tL_textWithEntities3.entities);
                            }
                            z2 = this.B2;
                            r7 = this.e2;
                            if (!z2 && etcVar.can_upgrade) {
                                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("^  ");
                                fn2 fn2Var = this.e3;
                                if (fn2Var == null) {
                                    i4 = 0;
                                    fn2Var = new fn2(0, new wxa(r7, ave.u0(ave.xi, this.K0)));
                                    this.e3 = fn2Var;
                                } else {
                                    i4 = 0;
                                }
                                spannableStringBuilder2.setSpan(fn2Var, i4, 1, 33);
                                if (etcVar.upgrade_stars > 0) {
                                    charSequence2 = null;
                                    M02 = rf6.M0(2131749741, null);
                                } else {
                                    charSequence2 = null;
                                    M02 = rf6.M0(2131749740, null);
                                }
                                spannableStringBuilder2.append((CharSequence) M02);
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder2, !this.f3, true);
                                r7.g(charSequence2, !this.f3);
                                r7.setOnClickListener(new mua(this, (byte) 2));
                            } else if (!this.o2 && z2 && this.T1 != null && this.D2 != null && w1() >= 0 && this.D2.b(w1()) >= 0) {
                                r7.setFilled(false);
                                int b5 = this.D2.b(w1());
                                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                                spannableStringBuilder3.append((CharSequence) rf6.M0(2131749721, null));
                                Object obj = this.D2.get(b5);
                                if (!(obj instanceof etc) || (fwcVar3 = ((etc) obj).gift) == null || (b3 = roe.b(fwcVar3)) == null) {
                                    z3 = true;
                                } else {
                                    spannableStringBuilder3.append((CharSequence) " e");
                                    z3 = true;
                                    spannableStringBuilder3.setSpan(new pn(b3, r7.getTextPaint().getFontMetricsInt()), spannableStringBuilder3.length() - 1, spannableStringBuilder3.length(), 33);
                                }
                                r7.i(spannableStringBuilder3, this.f3 ^ z3, z3);
                                r7.g(null, this.f3 ^ z3);
                                r7.setOnClickListener(new sua(this, b5, (byte) 0));
                            } else if ((etcVar.gift instanceof mxc) || TextUtils.isEmpty(etcVar.prepaid_upgrade_hash)) {
                                r7.setFilled(true);
                                r7.i(rf6.M0(2131747363, null), !this.f3, true);
                                r7.g(null, !this.f3);
                                r7.setOnClickListener(new mua(this, (byte) 4));
                            } else {
                                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder("^  ");
                                fn2 fn2Var2 = this.e3;
                                if (fn2Var2 == null) {
                                    i3 = 0;
                                    fn2Var2 = new fn2(0, new wxa(r7, ave.u0(ave.xi, this.K0)));
                                    this.e3 = fn2Var2;
                                } else {
                                    i3 = 0;
                                }
                                spannableStringBuilder4.setSpan(fn2Var2, i3, 1, 33);
                                spannableStringBuilder4.append((CharSequence) rf6.M0(2131750069, null));
                                r7.setFilled(true);
                                r7.i(spannableStringBuilder4, !this.f3, true);
                                r7.g(null, !this.f3);
                                r7.setOnClickListener(new mua(this, (byte) 3));
                            }
                            str2 = null;
                            str3 = null;
                            z4 = false;
                        }
                    } else {
                        i = i6;
                    }
                    if (etcVar.gift_num == 0 || (fwcVar = etcVar.gift) == null || fwcVar.title == null) {
                        M0 = rf6.M0(z10 ? 2131749807 : 2131749808, null);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(etcVar.gift.title);
                        sb2.append(" #");
                        M0 = zo6.m(etcVar.gift_num, ',', sb2);
                    }
                    this.U2 = M0;
                    if (z8 || !this.B2) {
                        b = 0;
                        charSequence = null;
                    } else {
                        if (!v && b1()) {
                            if (this.B2) {
                                a0 = rf6.H(',', g <= 0 ? z7 ? "Gift2Info2ChannelExpired" : "Gift2Info2Expired" : z7 ? "Gift2Info3Channel" : "Gift2Info3", (int) etcVar.convert_stars);
                            } else {
                                a0 = rf6.K("Gift2Info2Out", (int) etcVar.convert_stars, ',', s);
                            }
                            str = null;
                        } else if (this.B2) {
                            if (etcVar.unsaved) {
                                i2 = z7 ? 2131750051 : 2131750056;
                                str = null;
                            } else {
                                str = null;
                                i2 = z7 ? 2131750050 : 2131750055;
                            }
                            a0 = rf6.M0(i2, str);
                        } else {
                            str = null;
                            a0 = rf6.a0(null, null, (!etcVar.can_upgrade || etcVar.upgrade_stars <= 0) ? 2131750044 : 2131750043, s);
                        }
                        SpannableStringBuilder X2 = pm.X2(a0);
                        if (v || !b1()) {
                            z = true;
                            b2 = 0;
                            spannableStringBuilder = r34;
                        } else {
                            b2 = 0;
                            z = true;
                            spannableStringBuilder = pm.I2(pm.U2(rf6.M0(2131749988, str).replace(' ', (char) 160), new rua(this, b2)), true);
                        }
                        boolean z11 = z;
                        b = b2;
                        CharSequence[] charSequenceArr = new CharSequence[3];
                        charSequenceArr[b] = X2;
                        charSequenceArr[z11 ? 1 : 0] = " ";
                        charSequenceArr[2] = spannableStringBuilder;
                        charSequence = TextUtils.concat(charSequenceArr);
                    }
                    vxaVar.i(b, M0, charSequence, k2(etcVar.gift));
                    if (j == n) {
                    }
                    this.c2.n(rf6.M0(2131750071, null), this.a, n, new kua(this, n, b4), (n != j || n == 2666000 || v || iif.z(gg7.w1(this.a).b2(Long.valueOf(n))) || z7) ? null : rf6.M0(2131750162, null), new kua(this, n, (byte) 3));
                    r2.g(rf6.M0(2131744378, null), rf6.a0(null, null, 2131742092, rf6.D0().r0().format(new Date(etcVar.date * 1000)), rf6.D0().o0().format(new Date(etcVar.date * 1000))), null, null);
                    String M052 = rf6.M0(2131749713, null);
                    String concat2 = "⭐️ ".concat(rf6.E(etcVar.gift.stars + etcVar.upgrade_stars, ','));
                    if (b1()) {
                    }
                    r13 = 0;
                    spannableString = r34;
                    r2.g(M052, n2b.j1(false, TextUtils.concat(concat2, " ", spannableString), 0.8f, r13), r13, r13);
                    fwcVar2 = etcVar.gift;
                    if (fwcVar2.limited) {
                        n2b.K0(r2, this.a, fwcVar2, this.K0);
                    }
                    tL_textWithEntities = etcVar.message;
                    if (tL_textWithEntities != null) {
                        TLRPC.TL_textWithEntities tL_textWithEntities32 = etcVar.message;
                        r2.c(tL_textWithEntities32.text, tL_textWithEntities32.entities);
                    }
                    z2 = this.B2;
                    r7 = this.e2;
                    if (!z2) {
                    }
                    if (!this.o2) {
                    }
                    if (etcVar.gift instanceof mxc) {
                    }
                    r7.setFilled(true);
                    r7.i(rf6.M0(2131747363, null), !this.f3, true);
                    r7.g(null, !this.f3);
                    r7.setOnClickListener(new mua(this, (byte) 4));
                    str2 = null;
                    str3 = null;
                    z4 = false;
                } else {
                    String M06 = rf6.M0(2131749808, null);
                    this.U2 = M06;
                    vxaVar.i(0, M06, null, j2(etcVar.gift.released_by));
                }
            }
            i = i6;
            if (j == n) {
            }
            this.c2.n(rf6.M0(2131750071, null), this.a, n, new kua(this, n, b4), (n != j || n == 2666000 || v || iif.z(gg7.w1(this.a).b2(Long.valueOf(n))) || z7) ? null : rf6.M0(2131750162, null), new kua(this, n, (byte) 3));
            r2.g(rf6.M0(2131744378, null), rf6.a0(null, null, 2131742092, rf6.D0().r0().format(new Date(etcVar.date * 1000)), rf6.D0().o0().format(new Date(etcVar.date * 1000))), null, null);
            String M0522 = rf6.M0(2131749713, null);
            String concat22 = "⭐️ ".concat(rf6.E(etcVar.gift.stars + etcVar.upgrade_stars, ','));
            if (b1()) {
            }
            r13 = 0;
            spannableString = r34;
            r2.g(M0522, n2b.j1(false, TextUtils.concat(concat22, " ", spannableString), 0.8f, r13), r13, r13);
            fwcVar2 = etcVar.gift;
            if (fwcVar2.limited) {
            }
            tL_textWithEntities = etcVar.message;
            if (tL_textWithEntities != null) {
            }
            z2 = this.B2;
            r7 = this.e2;
            if (!z2) {
            }
            if (!this.o2) {
            }
            if (etcVar.gift instanceof mxc) {
            }
            r7.setFilled(true);
            r7.i(rf6.M0(2131747363, null), !this.f3, true);
            r7.g(null, !this.f3);
            r7.setOnClickListener(new mua(this, (byte) 4));
            str2 = null;
            str3 = null;
            z4 = false;
        }
        boolean z12 = etcVar.refunded;
        aa6 aa6Var = this.b2;
        if (z12) {
            aa6Var.setVisibility(0);
            aa6Var.setText(rf6.M0(2131749922, null));
            bwe.X(aa6Var, ave.k7, this.K0);
            f = 0.66f;
            f2 = 2.6666667f;
        } else if (!z4 || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            f2 = 2.6666667f;
            if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3) && this.B2 && (etcVar.gift instanceof mxc) && etcVar.name_hidden) {
                aa6Var.setVisibility(0);
                aa6Var.setText(rf6.M0((tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) ? 2131750058 : 2131750057, null));
                bwe.X(aa6Var, ave.k5, this.K0);
            } else {
                aa6Var.setVisibility(8);
            }
        } else {
            f = 0.66f;
            f2 = 2.6666667f;
            aa6Var.setText(pm.J2(pm.S2(rf6.M0(2131750059, null), -1, 0, new tua(this, str3, (byte) 0), null), true, pm.M(2.6666667f), pm.M(0.66f)));
            aa6Var.setVisibility(0);
            bwe.X(aa6Var, ave.k5, this.K0);
        }
        aa6 aa6Var2 = this.d2;
        if (!z4 && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            r14 = 0;
            aa6Var2.setText(pm.J2(pm.S2(rf6.M0(2131750059, null), -1, 0, new tua(this, str3, (byte) 1), null), true, pm.M(f2), pm.M(f)));
            aa6Var2.setVisibility(0);
        } else if (this.B2 && G1(this.a, j2)) {
            byte b6 = 11;
            if (i >= 0) {
                SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder();
                if (etcVar.unsaved) {
                    spannableStringBuilder5.append((CharSequence) ". ");
                    spannableStringBuilder5.setSpan(new fn2(R.drawable.mini_gift_hidden, 0), 0, 1, 33);
                }
                spannableStringBuilder5.append((CharSequence) pm.S2(rf6.M0(!etcVar.unsaved ? 2131749932 : 2131749935, null), -1, 0, new rua(this, b6), null));
                aa6Var2.setText(pm.J2(spannableStringBuilder5, true, pm.M(f2), pm.M(f)));
                z5 = false;
            } else {
                z5 = false;
                aa6Var2.setText(pm.J2(pm.S2(rf6.M0(!etcVar.unsaved ? 2131750131 : 2131750132, null), -1, 0, new rua(this, b6), null), true, pm.M(f2), pm.M(f)));
            }
            aa6Var2.setVisibility(z5 ? 1 : 0);
            r14 = z5;
        } else {
            r14 = 0;
            aa6Var2.setVisibility(8);
        }
        if (this.f3) {
            E2(r14, r14, null);
            this.l1.m0(1);
            this.f3 = r14;
        }
        this.n1.setTitle(this.U2);
        H2();
    }

    /* JADX WARN: Code restructure failed: missing block: B:173:0x06a1, code lost:
    
        if (((ldc) r7).drop_original_details_stars >= 0) goto L227;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x083f, code lost:
    
        if (r45.owner_id != null) goto L262;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0794  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x079d  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0931  */
    /* JADX WARN: Removed duplicated region for block: B:243:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x07ac  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x07cb  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0256 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02ac  */
    /* JADX WARN: Type inference failed for: r11v11, types: [android.view.ViewGroup, mqe] */
    /* JADX WARN: Type inference failed for: r11v34 */
    /* JADX WARN: Type inference failed for: r11v59 */
    /* JADX WARN: Type inference failed for: r11v60 */
    /* JADX WARN: Type inference failed for: r11v61 */
    /* JADX WARN: Type inference failed for: r13v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v37 */
    /* JADX WARN: Type inference failed for: r13v39 */
    /* JADX WARN: Type inference failed for: r13v40 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v37 */
    /* JADX WARN: Type inference failed for: r14v38 */
    /* JADX WARN: Type inference failed for: r14v4, types: [g61[], java.lang.String, lqe[]] */
    /* JADX WARN: Type inference failed for: r14v40 */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r4v48, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r9v38, types: [android.text.SpannableString] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o2(nxc nxcVar, boolean z, TLObject tLObject, TLRPC.TL_textWithEntities tL_textWithEntities) {
        vxa vxaVar;
        int i;
        byte b;
        CharSequence charSequence;
        CharSequence charSequence2;
        Spannable spannable;
        mqe mqeVar;
        byte b2;
        byte b3;
        ?? r14;
        int i2;
        ?? r11;
        xwc xwcVar;
        lxa lxaVar;
        final byte b4;
        boolean z2;
        fwc fwcVar;
        TLRPC.Document b5;
        lxa lxaVar2;
        float f;
        boolean z3;
        SpannableString spannableString;
        int i3;
        Spannable spannable2;
        CharSequence V;
        CharSequence V2;
        fac facVar;
        String str;
        String str2;
        z77 z77Var;
        mqe mqeVar2;
        mqe mqeVar3;
        View.OnClickListener onClickListener;
        int i4;
        wud wudVar;
        String str3;
        wud wudVar2;
        String str4;
        x1g x1gVar;
        lxa lxaVar3;
        nxc nxcVar2;
        long n = nth.n(nxcVar.owner_id);
        long n2 = nth.n(nxcVar.host_id);
        StringBuilder sb = new StringBuilder();
        sb.append(nxcVar.title);
        sb.append(" #");
        this.U2 = zo6.m(nxcVar.num, ',', sb);
        boolean z4 = this.N2;
        vxa vxaVar2 = this.Z1;
        if (!z4 && (lxaVar3 = this.M2) != null && lxaVar3.o && (nxcVar2 = lxaVar3.l) != null && nxcVar2.id != nxcVar.id) {
            lxaVar3.a();
            this.M2 = null;
            vxaVar2.b.setAlpha(1.0f);
            vxaVar2.c.setAlpha(0.0f);
        } else if (z4 && this.M2 == null) {
            this.M2 = new lxa(vxaVar2);
        }
        boolean z5 = this.j3 == null;
        vxaVar2.setInWallet(z5 && this.g3 == null && C2(nxcVar));
        TextPaint textPaint = vxaVar2.K;
        boolean z6 = z5 && H1(this.a, n);
        boolean z7 = z5 && H1(this.a, n2);
        boolean J1 = J1(this.a, B1());
        v1();
        vxaVar2.f(nxcVar, z6, z7, J1);
        vxaVar2.setShowOptions(false);
        final byte b6 = 5;
        final byte b7 = 6;
        final byte b8 = 3;
        if (this.g3 != null) {
            if (this.i3 != null) {
                vxaVar2.j(new mua(this, (byte) 27), this.h3 == null ? null : new View.OnClickListener(this) { // from class: dwa
                    public final /* synthetic */ zxa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b9 = b8;
                        zxa zxaVar = this.b;
                        switch (b9) {
                            case 0:
                                zxaVar.N1(zxaVar.A1());
                                break;
                            case 1:
                                if (!zxaVar.e1()) {
                                    zxaVar.x2();
                                    break;
                                } else {
                                    zxaVar.z2();
                                    break;
                                }
                            case 2:
                                zxaVar.onBackPressed();
                                break;
                            case 3:
                                zxaVar.S1();
                                break;
                            case 4:
                                lxa lxaVar4 = zxaVar.M2;
                                lxaVar4.h.e();
                                lxaVar4.i.e();
                                lxaVar4.j.e();
                                lxaVar4.k.e();
                                break;
                            case 5:
                                k49 k49Var = zxaVar.i3;
                                if (k49Var != null) {
                                    zxaVar.dismiss();
                                    pm.i3(new jva(k49Var, (byte) 1), 250L);
                                    break;
                                }
                                break;
                            case 6:
                                zxaVar.g2();
                                break;
                            case 7:
                                zxaVar.S1();
                                break;
                            default:
                                if (zxaVar.B1() != null && zxaVar.B1().host_id != null) {
                                    zxaVar.T1();
                                    break;
                                } else {
                                    os2.v(null, 2131749698, zxaVar.j(), R.raw.info, 36);
                                    break;
                                }
                        }
                    }
                }, new View.OnClickListener(this) { // from class: dwa
                    public final /* synthetic */ zxa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b9 = b6;
                        zxa zxaVar = this.b;
                        switch (b9) {
                            case 0:
                                zxaVar.N1(zxaVar.A1());
                                break;
                            case 1:
                                if (!zxaVar.e1()) {
                                    zxaVar.x2();
                                    break;
                                } else {
                                    zxaVar.z2();
                                    break;
                                }
                            case 2:
                                zxaVar.onBackPressed();
                                break;
                            case 3:
                                zxaVar.S1();
                                break;
                            case 4:
                                lxa lxaVar4 = zxaVar.M2;
                                lxaVar4.h.e();
                                lxaVar4.i.e();
                                lxaVar4.j.e();
                                lxaVar4.k.e();
                                break;
                            case 5:
                                k49 k49Var = zxaVar.i3;
                                if (k49Var != null) {
                                    zxaVar.dismiss();
                                    pm.i3(new jva(k49Var, (byte) 1), 250L);
                                    break;
                                }
                                break;
                            case 6:
                                zxaVar.g2();
                                break;
                            case 7:
                                zxaVar.S1();
                                break;
                            default:
                                if (zxaVar.B1() != null && zxaVar.B1().host_id != null) {
                                    zxaVar.T1();
                                    break;
                                } else {
                                    os2.v(null, 2131749698, zxaVar.j(), R.raw.info, 36);
                                    break;
                                }
                        }
                    }
                }, true);
                k49 k49Var = this.i3;
                y1g y1gVar = ((wzf) k49Var.c).s0;
                vxaVar2.setWalletCard((y1gVar == null || (wudVar2 = (wud) k49Var.b) == null || (str4 = wudVar2.address) == null || (x1gVar = (x1g) y1gVar.f.get(str4)) == null || !x1gVar.b()) ? false : true);
            } else {
                View.OnClickListener onClickListener2 = new View.OnClickListener(this) { // from class: dwa
                    public final /* synthetic */ zxa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b9 = b7;
                        zxa zxaVar = this.b;
                        switch (b9) {
                            case 0:
                                zxaVar.N1(zxaVar.A1());
                                break;
                            case 1:
                                if (!zxaVar.e1()) {
                                    zxaVar.x2();
                                    break;
                                } else {
                                    zxaVar.z2();
                                    break;
                                }
                            case 2:
                                zxaVar.onBackPressed();
                                break;
                            case 3:
                                zxaVar.S1();
                                break;
                            case 4:
                                lxa lxaVar4 = zxaVar.M2;
                                lxaVar4.h.e();
                                lxaVar4.i.e();
                                lxaVar4.j.e();
                                lxaVar4.k.e();
                                break;
                            case 5:
                                k49 k49Var2 = zxaVar.i3;
                                if (k49Var2 != null) {
                                    zxaVar.dismiss();
                                    pm.i3(new jva(k49Var2, (byte) 1), 250L);
                                    break;
                                }
                                break;
                            case 6:
                                zxaVar.g2();
                                break;
                            case 7:
                                zxaVar.S1();
                                break;
                            default:
                                if (zxaVar.B1() != null && zxaVar.B1().host_id != null) {
                                    zxaVar.T1();
                                    break;
                                } else {
                                    os2.v(null, 2131749698, zxaVar.j(), R.raw.info, 36);
                                    break;
                                }
                        }
                    }
                };
                if (this.h3 == null) {
                    onClickListener = null;
                } else {
                    final byte b9 = 7;
                    onClickListener = new View.OnClickListener(this) { // from class: dwa
                        public final /* synthetic */ zxa b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            byte b92 = b9;
                            zxa zxaVar = this.b;
                            switch (b92) {
                                case 0:
                                    zxaVar.N1(zxaVar.A1());
                                    break;
                                case 1:
                                    if (!zxaVar.e1()) {
                                        zxaVar.x2();
                                        break;
                                    } else {
                                        zxaVar.z2();
                                        break;
                                    }
                                case 2:
                                    zxaVar.onBackPressed();
                                    break;
                                case 3:
                                    zxaVar.S1();
                                    break;
                                case 4:
                                    lxa lxaVar4 = zxaVar.M2;
                                    lxaVar4.h.e();
                                    lxaVar4.i.e();
                                    lxaVar4.j.e();
                                    lxaVar4.k.e();
                                    break;
                                case 5:
                                    k49 k49Var2 = zxaVar.i3;
                                    if (k49Var2 != null) {
                                        zxaVar.dismiss();
                                        pm.i3(new jva(k49Var2, (byte) 1), 250L);
                                        break;
                                    }
                                    break;
                                case 6:
                                    zxaVar.g2();
                                    break;
                                case 7:
                                    zxaVar.S1();
                                    break;
                                default:
                                    if (zxaVar.B1() != null && zxaVar.B1().host_id != null) {
                                        zxaVar.T1();
                                        break;
                                    } else {
                                        os2.v(null, 2131749698, zxaVar.j(), R.raw.info, 36);
                                        break;
                                    }
                            }
                        }
                    };
                }
                final byte b10 = 8;
                vxaVar2.j(onClickListener2, onClickListener, new View.OnClickListener(this) { // from class: dwa
                    public final /* synthetic */ zxa b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        byte b92 = b10;
                        zxa zxaVar = this.b;
                        switch (b92) {
                            case 0:
                                zxaVar.N1(zxaVar.A1());
                                break;
                            case 1:
                                if (!zxaVar.e1()) {
                                    zxaVar.x2();
                                    break;
                                } else {
                                    zxaVar.z2();
                                    break;
                                }
                            case 2:
                                zxaVar.onBackPressed();
                                break;
                            case 3:
                                zxaVar.S1();
                                break;
                            case 4:
                                lxa lxaVar4 = zxaVar.M2;
                                lxaVar4.h.e();
                                lxaVar4.i.e();
                                lxaVar4.j.e();
                                lxaVar4.k.e();
                                break;
                            case 5:
                                k49 k49Var2 = zxaVar.i3;
                                if (k49Var2 != null) {
                                    zxaVar.dismiss();
                                    pm.i3(new jva(k49Var2, (byte) 1), 250L);
                                    break;
                                }
                                break;
                            case 6:
                                zxaVar.g2();
                                break;
                            case 7:
                                zxaVar.S1();
                                break;
                            default:
                                if (zxaVar.B1() != null && zxaVar.B1().host_id != null) {
                                    zxaVar.T1();
                                    break;
                                } else {
                                    os2.v(null, 2131749698, zxaVar.j(), R.raw.info, 36);
                                    break;
                                }
                        }
                    }
                }, nxcVar.host_id != null);
            }
            qqf qqfVar = this.h3;
            if (qqfVar != null) {
                i4 = ((e) ((wzf) qqfVar.d)).currentAccount;
                boolean G = y1g.G(i4, ((nxc) qqfVar.b).slug);
                qqf qqfVar2 = this.h3;
                y1g y1gVar2 = ((wzf) qqfVar2.d).s0;
                boolean z8 = (y1gVar2 == null || (wudVar = (wud) qqfVar2.c) == null || (str3 = wudVar.address) == null || !str3.equals(y1gVar2.T0)) ? false : true;
                i39 i39Var = vxaVar2.N;
                i39Var.a(R.drawable.filled_card_color, rf6.M0(z8 ? 2131742508 : 2131742514, null), false);
                i39Var.setAlpha((G || z8) ? 1.0f : 0.5f);
            }
        }
        vwc vwcVar = (vwc) l0b.i(nxcVar.attributes, vwc.class);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) nxcVar.title);
        spannableStringBuilder.append((CharSequence) " ");
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "#".concat(rf6.E(nxcVar.num, ',')));
        spannableStringBuilder.setSpan(new RelativeSizeSpan(0.85f), length, spannableStringBuilder.length(), 33);
        Class<twc> cls = twc.class;
        twc twcVar = (twc) l0b.i(nxcVar.attributes, cls);
        if (!vxaVar2.S || twcVar == null) {
            vxaVar = vxaVar2;
            i = 33;
            spannableStringBuilder.setSpan(new am((byte) 2, ws7.T2, false), length, spannableStringBuilder.length(), 33);
        } else {
            i = 33;
            spannableStringBuilder.setSpan(new ForegroundColorSpan(twcVar.text_color | (-16777216)), length, spannableStringBuilder.length(), 33);
            vxaVar = vxaVar2;
        }
        TL_wallet.walletTransaction wallettransaction = this.j3;
        if (wallettransaction == null || nz7.c(wallettransaction) == null) {
            TL_wallet.walletTransaction wallettransaction2 = this.j3;
            if (wallettransaction2 != null) {
                charSequence = rf6.M0(wallettransaction2.incoming ? 2131742480 : 2131742479, null);
            } else {
                if (tLObject != null) {
                    b = 1;
                    charSequence2 = pm.X2(rf6.a0(null, null, 2131743295, nth.t(tLObject)));
                } else {
                    b = 1;
                    if (nxcVar.released_by != null || vwcVar == null) {
                        charSequence = null;
                        if (tL_textWithEntities != null || textPaint == null) {
                            spannable = null;
                        } else {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                            z77.b(spannableStringBuilder2, tL_textWithEntities.entities, false, false, false, false, 0);
                            spannable = z77.Q5(wx3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0), tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                        }
                        vxa vxaVar3 = vxaVar;
                        vxaVar3.h(0, spannableStringBuilder, charSequence, j2(nxcVar.released_by), null, tLObject, spannable);
                        this.n3 = null;
                        mqe mqeVar4 = this.c2;
                        mqeVar4.removeAllViews();
                        if (z) {
                            mqeVar = mqeVar4;
                            b2 = b;
                            b3 = 0;
                        } else {
                            bnc bncVar = nxcVar.host_id;
                            String str5 = nxcVar.owner_address;
                            if (bncVar != null) {
                                if (TextUtils.isEmpty(str5)) {
                                    mqeVar3 = mqeVar4;
                                } else {
                                    String str6 = nxcVar.owner_address;
                                    mqeVar3 = mqeVar4;
                                    V0(mqeVar3, rf6.M0(2131750060, null), str6, 14.0f, 2.0f, this.K0).setOnClickListener(new lua(this, str6, (byte) 2));
                                }
                                if (n2 != 0) {
                                    b3 = 0;
                                    this.n3 = ((jqe) this.c2.p(rf6.M0(2131750061, null), this.a, n2, new kua(this, n2, (byte) 0)).getChildAt(b)).getChildAt(0);
                                    r14 = 0;
                                    i2 = b;
                                    cls = cls;
                                    r11 = mqeVar3;
                                } else {
                                    b3 = 0;
                                    b2 = b;
                                    mqeVar = mqeVar3;
                                }
                            } else {
                                b3 = 0;
                                if (TextUtils.isEmpty(str5)) {
                                    mqe mqeVar5 = mqeVar4;
                                    if (n == 0) {
                                        mqeVar2 = mqeVar5;
                                        if (nxcVar.owner_name != null) {
                                            mqeVar5.g(rf6.M0(2131749963, null), nxcVar.owner_name, null, null);
                                            mqeVar2 = mqeVar5;
                                        }
                                    } else {
                                        byte b11 = b;
                                        r14 = 0;
                                        this.n3 = ((jqe) this.c2.p(rf6.M0(2131749963, null), this.a, n, new kua(this, n, b)).getChildAt(b11)).getChildAt(0);
                                        r11 = mqeVar5;
                                        i2 = b11;
                                    }
                                } else {
                                    String str7 = nxcVar.owner_address;
                                    mqeVar2 = mqeVar4;
                                    V0(mqeVar4, rf6.M0(2131749963, null), str7, 14.0f, 2.0f, this.K0).setOnClickListener(new lua(this, str7, b3));
                                }
                                r14 = 0;
                                i2 = b;
                                r11 = mqeVar2;
                            }
                            W0(l0b.i(nxcVar.attributes, vwc.class));
                            W0(l0b.i(nxcVar.attributes, zwc.class));
                            W0(l0b.i(nxcVar.attributes, cls));
                            if (!z) {
                                if (this.E2 == null) {
                                    r11.g(rf6.M0(2131749931, r14), rf6.H(',', "Gift2QuantityIssued1", nxcVar.availability_issued).concat(rf6.H(',', "Gift2QuantityIssued2", nxcVar.availability_total)), r14, r14);
                                } else if (this.J2) {
                                    r11.g(rf6.M0(2131749931, r14), rf6.H(',', "Gift2QuantityIssued1", nxcVar.availability_issued).concat(rf6.H(',', "Gift2QuantityIssued2", nxcVar.availability_total)), r14, r14);
                                } else {
                                    ?? r4 = (TextView) ((jqe) r11.g(rf6.M0(2131749931, r14), "", r14, r14).getChildAt(i2)).getChildAt(b3);
                                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder("x ");
                                    je6 je6Var = new je6(r4, pm.M(90.0f), b3, this.K0);
                                    int i5 = ave.A6;
                                    je6Var.a(ave.q1(0.21f, ave.u0(i5, this.K0)), ave.q1(0.08f, ave.u0(i5, this.K0)));
                                    spannableStringBuilder3.setSpan(je6Var, b3, i2, i);
                                    r4.setText(spannableStringBuilder3, TextView.BufferType.SPANNABLE);
                                    if (!this.I2 && !this.J2 && (z77Var = this.E2) != null) {
                                        this.I2 = i2;
                                        int j1 = z77Var.j1();
                                        zae zaeVar = new zae();
                                        zaeVar.id.add(gg7.l1(j1));
                                        ConnectionsManager.getInstance(this.a).sendRequest(zaeVar, new f22(this, j1, (byte) 5));
                                    }
                                }
                                if (!TextUtils.isEmpty(nxcVar.slug) && (nxcVar.flags & 256) != 0) {
                                    wj0.h();
                                    String f2 = wj0.f(nxcVar.value_currency, wj0.h().g(nxcVar.value_currency), nxcVar.value_amount, i2);
                                    String e = wj0.h().e(nxcVar.value_amount, nxcVar.value_currency);
                                    if (TLObject.hasFlag(nxcVar.flags, TLObject.FLAG_22)) {
                                        long j = nxcVar.value_week_ago_usd_amount;
                                        if (j > 0) {
                                            byte b12 = b3;
                                            str = f2;
                                            long round = Math.round(((nxcVar.value_usd_amount - j) * 100.0d) / j);
                                            if (round != 0) {
                                                Object[] objArr = new Object[i2];
                                                objArr[b12] = (round > 0 ? "+" : "-") + rf6.E(Math.abs(round), ' ') + "%";
                                                ?? spannableString2 = new SpannableString(rf6.a0(null, null, 2131749236, objArr));
                                                spannableString2.setSpan(new ForegroundColorSpan(ave.u0(round > 0 ? ave.dk : ave.k7, this.K0)), b12, spannableString2.length(), i);
                                                str2 = spannableString2;
                                                String M0 = rf6.M0(2131749251, null);
                                                String str8 = str2;
                                                if (str2 == null) {
                                                    str8 = c50.i("~", str);
                                                }
                                                this.c2.f(M0, str8, rf6.M0(2131749250, null), new lea((Object) this, (Object) nxcVar, (Object) e, (byte) 19), null);
                                            }
                                            str2 = null;
                                            String M02 = rf6.M0(2131749251, null);
                                            String str82 = str2;
                                            if (str2 == null) {
                                            }
                                            this.c2.f(M02, str82, rf6.M0(2131749250, null), new lea((Object) this, (Object) nxcVar, (Object) e, (byte) 19), null);
                                        }
                                    }
                                    str = f2;
                                    str2 = null;
                                    String M022 = rf6.M0(2131749251, null);
                                    String str822 = str2;
                                    if (str2 == null) {
                                    }
                                    this.c2.f(M022, str822, rf6.M0(2131749250, null), new lea((Object) this, (Object) nxcVar, (Object) e, (byte) 19), null);
                                }
                            }
                            xwcVar = (xwc) l0b.i(nxcVar.attributes, xwc.class);
                            if (xwcVar != null) {
                                if ((xwcVar.flags & i2) != 0) {
                                    long n3 = nth.n(xwcVar.sender_id);
                                    spannableString = new SpannableString(nth.k(zhf.w0, n3));
                                    spannableString.setSpan(new hwa(this, n3), 0, spannableString.length(), i);
                                } else {
                                    spannableString = null;
                                }
                                long n4 = nth.n(xwcVar.recipient_id);
                                SpannableString spannableString3 = new SpannableString(nth.k(zhf.w0, n4));
                                spannableString3.setSpan(new iwa(this, n4), 0, spannableString3.length(), i);
                                if (xwcVar.message != null) {
                                    TextPaint textPaint2 = new TextPaint((int) i2);
                                    textPaint2.setTextSize(pm.M(14.0f));
                                    SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder(xwcVar.message.text);
                                    z77.b(spannableStringBuilder4, xwcVar.message.entities, false, false, false, false, 0);
                                    i3 = i2;
                                    spannable2 = z77.Q5(wx3.m(spannableStringBuilder4, textPaint2.getFontMetricsInt(), false, null, 0), xwcVar.message.entities, textPaint2.getFontMetricsInt(), false);
                                } else {
                                    i3 = i2;
                                    spannable2 = null;
                                }
                                String replaceAll = rf6.D0().B0().format(xwcVar.date * 1000).replaceAll("\\.", "/");
                                if (xwcVar.sender_id != xwcVar.recipient_id) {
                                    if (spannableString != null) {
                                        if (spannable2 == null) {
                                            Object[] objArr2 = new Object[3];
                                            objArr2[0] = spannableString;
                                            objArr2[i3] = spannableString3;
                                            objArr2[2] = replaceAll;
                                            V2 = rf6.V(null, null, 2131750266, objArr2);
                                        } else {
                                            Object[] objArr3 = new Object[4];
                                            objArr3[0] = spannableString;
                                            objArr3[i3] = spannableString3;
                                            objArr3[2] = replaceAll;
                                            objArr3[3] = spannable2;
                                            V2 = rf6.V(null, null, 2131750265, objArr3);
                                        }
                                    } else if (spannable2 == null) {
                                        Object[] objArr4 = new Object[2];
                                        objArr4[0] = spannableString3;
                                        objArr4[i3] = replaceAll;
                                        V2 = rf6.V(null, null, 2131750264, objArr4);
                                    } else {
                                        Object[] objArr5 = new Object[3];
                                        objArr5[0] = spannableString3;
                                        objArr5[i3] = replaceAll;
                                        objArr5[2] = spannable2;
                                        V = rf6.V(null, null, 2131750263, objArr5);
                                        if (G1(this.a, nth.n(nxcVar.owner_id))) {
                                        }
                                        boolean z9 = i3;
                                        kqe b13 = r11.b(V);
                                        b13.setFilled(z9);
                                        ysa ysaVar = (ysa) b13.getChildAt(0);
                                        ysaVar.setTextSize(z9 ? 1 : 0, 12.0f);
                                        ysaVar.setGravity(17);
                                    }
                                    V = V2;
                                    if (G1(this.a, nth.n(nxcVar.owner_id))) {
                                    }
                                    boolean z92 = i3;
                                    kqe b132 = r11.b(V);
                                    b132.setFilled(z92);
                                    ysa ysaVar2 = (ysa) b132.getChildAt(0);
                                    ysaVar2.setTextSize(z92 ? 1 : 0, 12.0f);
                                    ysaVar2.setGravity(17);
                                } else if (spannable2 == null) {
                                    Object[] objArr6 = new Object[2];
                                    objArr6[0] = spannableString;
                                    objArr6[i3] = replaceAll;
                                    V = rf6.V(null, null, 2131750262, objArr6);
                                    if (G1(this.a, nth.n(nxcVar.owner_id))) {
                                        etc etcVar = this.C2;
                                        if (etcVar == null || etcVar.drop_original_details_stars < 0) {
                                            z77 z77Var2 = this.E2;
                                            if (z77Var2 != null && (facVar = z77Var2.k) != null) {
                                                gac gacVar = facVar.action;
                                                if (gacVar instanceof ldc) {
                                                }
                                            }
                                        }
                                        LinearLayout linearLayout = new LinearLayout(getContext());
                                        linearLayout.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
                                        linearLayout.setOrientation(0);
                                        ysa ysaVar3 = new ysa(getContext());
                                        bwe.X(ysaVar3, ave.A6, this.K0);
                                        bwe.G(ysaVar3, ave.Rc, this.K0);
                                        ysaVar3.setTextSize(i3, 12.0f);
                                        ysaVar3.setGravity(3);
                                        ysaVar3.setText(V);
                                        linearLayout.addView(ysaVar3, g2i.p(-1, -2, 1.0f, 19));
                                        ImageView imageView = new ImageView(getContext());
                                        imageView.setScaleType(ImageView.ScaleType.CENTER);
                                        int i6 = ave.xi;
                                        rq9 W = ave.W(ave.q1(0.1f, ave.u0(i6, this.K0)), 6, 6);
                                        xve K = bwe.K(0.1f, i6);
                                        wue wueVar = this.K0;
                                        imageView.setBackground(W);
                                        bwe.j(imageView, W, null, K, wueVar);
                                        imageView.setImageResource(R.drawable.menu_delete_old);
                                        bwe.s(imageView, i6, this.K0, PorterDuff.Mode.SRC_IN);
                                        u8i.a(imageView);
                                        imageView.setOnClickListener(new su8(this, V, (byte) 21));
                                        linearLayout.addView(imageView, g2i.q(32, 32, 0.0f, 21, 8, 0, 0, 0));
                                        TableRow tableRow = new TableRow(getContext());
                                        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
                                        layoutParams.span = 2;
                                        tableRow.addView(new kqe(r11, linearLayout, true), layoutParams);
                                        r11.addView(tableRow);
                                    }
                                    boolean z922 = i3;
                                    kqe b1322 = r11.b(V);
                                    b1322.setFilled(z922);
                                    ysa ysaVar22 = (ysa) b1322.getChildAt(0);
                                    ysaVar22.setTextSize(z922 ? 1 : 0, 12.0f);
                                    ysaVar22.setGravity(17);
                                } else {
                                    Object[] objArr7 = new Object[3];
                                    objArr7[0] = spannableString;
                                    objArr7[i3] = replaceAll;
                                    objArr7[2] = spannable2;
                                    V2 = rf6.V(null, null, 2131750261, objArr7);
                                    V = V2;
                                    if (G1(this.a, nth.n(nxcVar.owner_id))) {
                                    }
                                    boolean z9222 = i3;
                                    kqe b13222 = r11.b(V);
                                    b13222.setFilled(z9222);
                                    ysa ysaVar222 = (ysa) b13222.getChildAt(0);
                                    ysaVar222.setTextSize(z9222 ? 1 : 0, 12.0f);
                                    ysaVar222.setGravity(17);
                                }
                            }
                            if (this.j3 != null) {
                                n1();
                            }
                            lxaVar = this.M2;
                            k61 k61Var = this.e2;
                            if (lxaVar != null || !lxaVar.o) {
                                if (this.j3 == null) {
                                    k61Var.setFilled(true);
                                    k61Var.i(rf6.M0(2131747363, null), !this.f3, true);
                                    k61Var.g(null, !this.f3);
                                    k61Var.setOnClickListener(new mua(this, (byte) 28));
                                } else if (I1(nxcVar) && f1()) {
                                    k61Var.setFilled(true);
                                    k61Var.i(rf6.M0(2131750312, null), !this.f3, true);
                                    k61Var.g(null, !this.f3);
                                    k61Var.setOnClickListener(new mua(this, (byte) 29));
                                } else if (G1(this.a, nth.n(nxcVar.owner_id)) || nxcVar.resell_amount == null || E1(this.a, nxcVar)) {
                                    if (this.P2) {
                                        if (!e1()) {
                                            HashMap hashMap = uy7.a;
                                            if (TextUtils.isEmpty(nxcVar.owner_address)) {
                                                if (nxcVar.offer_min_stars > 0) {
                                                }
                                            }
                                        }
                                        final byte b14 = 1;
                                        k61Var.setFilled(true);
                                        SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder("$ ");
                                        spannableStringBuilder5.setSpan(new fn2(R.drawable.settings_dollar_circle, 0), 0, 1, 33);
                                        spannableStringBuilder5.append((CharSequence) rf6.M0(2131749535, null));
                                        k61Var.i(spannableStringBuilder5, !this.f3, true);
                                        k61Var.g(null, !this.f3);
                                        k61Var.setOnClickListener(new View.OnClickListener(this) { // from class: dwa
                                            public final /* synthetic */ zxa b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                byte b92 = b14;
                                                zxa zxaVar = this.b;
                                                switch (b92) {
                                                    case 0:
                                                        zxaVar.N1(zxaVar.A1());
                                                        break;
                                                    case 1:
                                                        if (!zxaVar.e1()) {
                                                            zxaVar.x2();
                                                            break;
                                                        } else {
                                                            zxaVar.z2();
                                                            break;
                                                        }
                                                    case 2:
                                                        zxaVar.onBackPressed();
                                                        break;
                                                    case 3:
                                                        zxaVar.S1();
                                                        break;
                                                    case 4:
                                                        lxa lxaVar4 = zxaVar.M2;
                                                        lxaVar4.h.e();
                                                        lxaVar4.i.e();
                                                        lxaVar4.j.e();
                                                        lxaVar4.k.e();
                                                        break;
                                                    case 5:
                                                        k49 k49Var2 = zxaVar.i3;
                                                        if (k49Var2 != null) {
                                                            zxaVar.dismiss();
                                                            pm.i3(new jva(k49Var2, (byte) 1), 250L);
                                                            break;
                                                        }
                                                        break;
                                                    case 6:
                                                        zxaVar.g2();
                                                        break;
                                                    case 7:
                                                        zxaVar.S1();
                                                        break;
                                                    default:
                                                        if (zxaVar.B1() != null && zxaVar.B1().host_id != null) {
                                                            zxaVar.T1();
                                                            break;
                                                        } else {
                                                            os2.v(null, 2131749698, zxaVar.j(), R.raw.info, 36);
                                                            break;
                                                        }
                                                }
                                            }
                                        });
                                    }
                                    if (!this.o2 || this.T1 == null || this.D2 == null || w1() < 0 || this.D2.b(w1()) < 0) {
                                        k61Var.setFilled(true);
                                        k61Var.i(rf6.M0(2131747363, null), !this.f3, true);
                                        k61Var.g(null, !this.f3);
                                        b4 = 2;
                                        k61Var.setOnClickListener(new View.OnClickListener(this) { // from class: dwa
                                            public final /* synthetic */ zxa b;

                                            {
                                                this.b = this;
                                            }

                                            @Override // android.view.View.OnClickListener
                                            public final void onClick(View view) {
                                                byte b92 = b4;
                                                zxa zxaVar = this.b;
                                                switch (b92) {
                                                    case 0:
                                                        zxaVar.N1(zxaVar.A1());
                                                        break;
                                                    case 1:
                                                        if (!zxaVar.e1()) {
                                                            zxaVar.x2();
                                                            break;
                                                        } else {
                                                            zxaVar.z2();
                                                            break;
                                                        }
                                                    case 2:
                                                        zxaVar.onBackPressed();
                                                        break;
                                                    case 3:
                                                        zxaVar.S1();
                                                        break;
                                                    case 4:
                                                        lxa lxaVar4 = zxaVar.M2;
                                                        lxaVar4.h.e();
                                                        lxaVar4.i.e();
                                                        lxaVar4.j.e();
                                                        lxaVar4.k.e();
                                                        break;
                                                    case 5:
                                                        k49 k49Var2 = zxaVar.i3;
                                                        if (k49Var2 != null) {
                                                            zxaVar.dismiss();
                                                            pm.i3(new jva(k49Var2, (byte) 1), 250L);
                                                            break;
                                                        }
                                                        break;
                                                    case 6:
                                                        zxaVar.g2();
                                                        break;
                                                    case 7:
                                                        zxaVar.S1();
                                                        break;
                                                    default:
                                                        if (zxaVar.B1() != null && zxaVar.B1().host_id != null) {
                                                            zxaVar.T1();
                                                            break;
                                                        } else {
                                                            os2.v(null, 2131749698, zxaVar.j(), R.raw.info, 36);
                                                            break;
                                                        }
                                                }
                                            }
                                        });
                                        this.n1.setTitle(this.U2);
                                        lxaVar2 = this.M2;
                                        if (lxaVar2 != null) {
                                            boolean z10 = this.N2;
                                            bwa bwaVar = new bwa(this, b4);
                                            bwa bwaVar2 = new bwa(this, (byte) 3);
                                            ArrayList arrayList = lxaVar2.f;
                                            vxa vxaVar4 = lxaVar2.a;
                                            nxc nxcVar3 = lxaVar2.l;
                                            if (nxcVar3 != null && nxcVar3.id == nxcVar.id) {
                                                z3 = lxaVar2.o;
                                                f = 0.0f;
                                            } else if (z10) {
                                                wf0 upgradeImageView = vxaVar4.getUpgradeImageView();
                                                oxa oxaVar = vxaVar4.c;
                                                vwc upgradeImageViewAttribute = vxaVar4.getUpgradeImageViewAttribute();
                                                zwc upgradePatternAttribute = vxaVar4.getUpgradePatternAttribute();
                                                twc upgradeBackdropAttribute = vxaVar4.getUpgradeBackdropAttribute();
                                                vwc vwcVar2 = (vwc) l0b.i(nxcVar.attributes, vwc.class);
                                                zwc zwcVar = (zwc) l0b.i(nxcVar.attributes, zwc.class);
                                                twc twcVar2 = (twc) l0b.i(nxcVar.attributes, cls);
                                                lxaVar2.o = true;
                                                lxaVar2.l = nxcVar;
                                                lxaVar2.r = bwaVar;
                                                lxaVar2.s = bwaVar2;
                                                lxaVar2.t = (float) Math.random();
                                                lxaVar2.m = System.currentTimeMillis();
                                                f = 0.0f;
                                                lxaVar2.n = 0.0f;
                                                lxaVar2.p = false;
                                                lxaVar2.q = false;
                                                lxaVar2.o = true;
                                                hxa hxaVar = lxaVar2.h;
                                                if (hxaVar != null) {
                                                    hxaVar.a();
                                                }
                                                jxa jxaVar = new jxa(oxaVar, vwcVar2);
                                                if (oxaVar.isAttachedToWindow() && jxaVar.c) {
                                                    jxaVar.d.H();
                                                }
                                                lxaVar2.h = new hxa(new fxa(lxaVar2, (byte) 0), lxaVar2.e, new jxa(upgradeImageView, upgradeImageViewAttribute), jxaVar, 0.9f, lxaVar2.t > 0.5f ? 3 : 2);
                                                hxa hxaVar2 = lxaVar2.i;
                                                if (hxaVar2 != null) {
                                                    hxaVar2.a();
                                                }
                                                lxaVar2.i = new hxa(new fxa(lxaVar2, (byte) 0), lxaVar2.g, new kxa(upgradePatternAttribute), new kxa(zwcVar), 1.0f, lxaVar2.t > 0.5f ? 2 : 1);
                                                hxa hxaVar3 = lxaVar2.j;
                                                if (hxaVar3 != null) {
                                                    hxaVar3.a();
                                                }
                                                lxaVar2.j = new hxa(new fxa(lxaVar2, (byte) 0), arrayList, new ixa(upgradeBackdropAttribute), new ixa(twcVar2), 0.5f, lxaVar2.t > 0.5f ? 2 : 1);
                                                hxa hxaVar4 = lxaVar2.k;
                                                if (hxaVar4 != null) {
                                                    hxaVar4.a();
                                                }
                                                lxaVar2.k = new hxa(new fxa(lxaVar2, (byte) 0), arrayList, new ixa(upgradeBackdropAttribute), new ixa(twcVar2), 1.25f, lxaVar2.t > 0.5f ? 2 : 1);
                                                lxaVar2.b();
                                                z3 = true;
                                            } else {
                                                f = 0.0f;
                                                z3 = false;
                                            }
                                            if (z3) {
                                                vxaVar3.b.setAlpha(f);
                                                vxaVar3.c.setAlpha(1.0f);
                                                k61Var.i(rf6.M0(2131749296, null), true, true);
                                                k61Var.setFilled(true);
                                                final byte b15 = 4;
                                                k61Var.setOnClickListener(new View.OnClickListener(this) { // from class: dwa
                                                    public final /* synthetic */ zxa b;

                                                    {
                                                        this.b = this;
                                                    }

                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        byte b92 = b15;
                                                        zxa zxaVar = this.b;
                                                        switch (b92) {
                                                            case 0:
                                                                zxaVar.N1(zxaVar.A1());
                                                                break;
                                                            case 1:
                                                                if (!zxaVar.e1()) {
                                                                    zxaVar.x2();
                                                                    break;
                                                                } else {
                                                                    zxaVar.z2();
                                                                    break;
                                                                }
                                                            case 2:
                                                                zxaVar.onBackPressed();
                                                                break;
                                                            case 3:
                                                                zxaVar.S1();
                                                                break;
                                                            case 4:
                                                                lxa lxaVar4 = zxaVar.M2;
                                                                lxaVar4.h.e();
                                                                lxaVar4.i.e();
                                                                lxaVar4.j.e();
                                                                lxaVar4.k.e();
                                                                break;
                                                            case 5:
                                                                k49 k49Var2 = zxaVar.i3;
                                                                if (k49Var2 != null) {
                                                                    zxaVar.dismiss();
                                                                    pm.i3(new jva(k49Var2, (byte) 1), 250L);
                                                                    break;
                                                                }
                                                                break;
                                                            case 6:
                                                                zxaVar.g2();
                                                                break;
                                                            case 7:
                                                                zxaVar.S1();
                                                                break;
                                                            default:
                                                                if (zxaVar.B1() != null && zxaVar.B1().host_id != null) {
                                                                    zxaVar.T1();
                                                                    break;
                                                                } else {
                                                                    os2.v(null, 2131749698, zxaVar.j(), R.raw.info, 36);
                                                                    break;
                                                                }
                                                        }
                                                    }
                                                });
                                                int length2 = ((zxa) this.S2.d).R2.length - 1;
                                                rb9 rb9Var = this.m1;
                                                rb9Var.B0(length2);
                                                rb9Var.post(new bwa(this, b15));
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    k61Var.setFilled(false);
                                    int b16 = this.D2.b(w1());
                                    SpannableStringBuilder spannableStringBuilder6 = new SpannableStringBuilder();
                                    spannableStringBuilder6.append((CharSequence) rf6.M0(2131749721, null));
                                    Object obj = this.D2.get(b16);
                                    if (!(obj instanceof etc) || (fwcVar = ((etc) obj).gift) == null || (b5 = roe.b(fwcVar)) == null) {
                                        z2 = true;
                                    } else {
                                        spannableStringBuilder6.append((CharSequence) " e");
                                        z2 = true;
                                        spannableStringBuilder6.setSpan(new pn(b5, k61Var.getTextPaint().getFontMetricsInt()), spannableStringBuilder6.length() - 1, spannableStringBuilder6.length(), 33);
                                    }
                                    k61Var.i(spannableStringBuilder6, this.f3 ^ z2, z2);
                                    k61Var.g(null, this.f3 ^ z2);
                                    k61Var.setOnClickListener(new sua(this, b16, (byte) 3));
                                } else {
                                    k61Var.setFilled(true);
                                    q2(nxcVar);
                                    final byte b17 = 0;
                                    k61Var.setOnClickListener(new View.OnClickListener(this) { // from class: dwa
                                        public final /* synthetic */ zxa b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view) {
                                            byte b92 = b17;
                                            zxa zxaVar = this.b;
                                            switch (b92) {
                                                case 0:
                                                    zxaVar.N1(zxaVar.A1());
                                                    break;
                                                case 1:
                                                    if (!zxaVar.e1()) {
                                                        zxaVar.x2();
                                                        break;
                                                    } else {
                                                        zxaVar.z2();
                                                        break;
                                                    }
                                                case 2:
                                                    zxaVar.onBackPressed();
                                                    break;
                                                case 3:
                                                    zxaVar.S1();
                                                    break;
                                                case 4:
                                                    lxa lxaVar4 = zxaVar.M2;
                                                    lxaVar4.h.e();
                                                    lxaVar4.i.e();
                                                    lxaVar4.j.e();
                                                    lxaVar4.k.e();
                                                    break;
                                                case 5:
                                                    k49 k49Var2 = zxaVar.i3;
                                                    if (k49Var2 != null) {
                                                        zxaVar.dismiss();
                                                        pm.i3(new jva(k49Var2, (byte) 1), 250L);
                                                        break;
                                                    }
                                                    break;
                                                case 6:
                                                    zxaVar.g2();
                                                    break;
                                                case 7:
                                                    zxaVar.S1();
                                                    break;
                                                default:
                                                    if (zxaVar.B1() != null && zxaVar.B1().host_id != null) {
                                                        zxaVar.T1();
                                                        break;
                                                    } else {
                                                        os2.v(null, 2131749698, zxaVar.j(), R.raw.info, 36);
                                                        break;
                                                    }
                                            }
                                        }
                                    });
                                }
                            }
                            b4 = 2;
                            this.n1.setTitle(this.U2);
                            lxaVar2 = this.M2;
                            if (lxaVar2 != null) {
                            }
                        }
                        r14 = 0;
                        r11 = mqeVar;
                        i2 = b2;
                        W0(l0b.i(nxcVar.attributes, vwc.class));
                        W0(l0b.i(nxcVar.attributes, zwc.class));
                        W0(l0b.i(nxcVar.attributes, cls));
                        if (!z) {
                        }
                        xwcVar = (xwc) l0b.i(nxcVar.attributes, xwc.class);
                        if (xwcVar != null) {
                        }
                        if (this.j3 != null) {
                        }
                        lxaVar = this.M2;
                        k61 k61Var2 = this.e2;
                        if (lxaVar != null) {
                        }
                        if (this.j3 == null) {
                        }
                        b4 = 2;
                        this.n1.setTitle(this.U2);
                        lxaVar2 = this.M2;
                        if (lxaVar2 != null) {
                        }
                    } else {
                        charSequence2 = vwcVar.name;
                    }
                }
                charSequence = charSequence2;
                if (tL_textWithEntities != null) {
                }
                spannable = null;
                vxa vxaVar32 = vxaVar;
                vxaVar32.h(0, spannableStringBuilder, charSequence, j2(nxcVar.released_by), null, tLObject, spannable);
                this.n3 = null;
                mqe mqeVar42 = this.c2;
                mqeVar42.removeAllViews();
                if (z) {
                }
                r14 = 0;
                r11 = mqeVar;
                i2 = b2;
                W0(l0b.i(nxcVar.attributes, vwc.class));
                W0(l0b.i(nxcVar.attributes, zwc.class));
                W0(l0b.i(nxcVar.attributes, cls));
                if (!z) {
                }
                xwcVar = (xwc) l0b.i(nxcVar.attributes, xwc.class);
                if (xwcVar != null) {
                }
                if (this.j3 != null) {
                }
                lxaVar = this.M2;
                k61 k61Var22 = this.e2;
                if (lxaVar != null) {
                }
                if (this.j3 == null) {
                }
                b4 = 2;
                this.n1.setTitle(this.U2);
                lxaVar2 = this.M2;
                if (lxaVar2 != null) {
                }
            }
        } else {
            charSequence = nz7.c(this.j3).e();
        }
        b = 1;
        if (tL_textWithEntities != null) {
        }
        spannable = null;
        vxa vxaVar322 = vxaVar;
        vxaVar322.h(0, spannableStringBuilder, charSequence, j2(nxcVar.released_by), null, tLObject, spannable);
        this.n3 = null;
        mqe mqeVar422 = this.c2;
        mqeVar422.removeAllViews();
        if (z) {
        }
        r14 = 0;
        r11 = mqeVar;
        i2 = b2;
        W0(l0b.i(nxcVar.attributes, vwc.class));
        W0(l0b.i(nxcVar.attributes, zwc.class));
        W0(l0b.i(nxcVar.attributes, cls));
        if (!z) {
        }
        xwcVar = (xwc) l0b.i(nxcVar.attributes, xwc.class);
        if (xwcVar != null) {
        }
        if (this.j3 != null) {
        }
        lxaVar = this.M2;
        k61 k61Var222 = this.e2;
        if (lxaVar != null) {
        }
        if (this.j3 == null) {
        }
        b4 = 2;
        this.n1.setTitle(this.U2);
        lxaVar2 = this.M2;
        if (lxaVar2 != null) {
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(this.a).b(this, ws7.M3);
        ws7.f(this.a).b(this, ws7.i4);
    }

    @Override // sy0, android.app.Dialog
    public final void onBackPressed() {
        vxa vxaVar;
        axa axaVar;
        if (this.c3.c(4) && (vxaVar = this.Z1) != null && (axaVar = vxaVar.Q) != null) {
            if (axaVar.m0) {
                return;
            }
            if (axaVar.n0) {
                super.onBackPressed();
                return;
            }
        }
        if (this.x2 || this.c3.b <= 0 || this.e2.U || this.r3) {
            super.onBackPressed();
            return;
        }
        z77 z77Var = this.E2;
        if (z77Var != null) {
            m2(z77Var, null);
        } else {
            etc etcVar = this.C2;
            if (etcVar != null) {
                n2(etcVar, this.D2);
            } else {
                nxc nxcVar = this.G2;
                if (nxcVar != null) {
                    p2(this.F2, nxcVar, this.D2);
                }
            }
        }
        E2(0, true, null);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.a).n(this, ws7.M3);
        ws7.f(this.a).n(this, ws7.i4);
    }

    public final int p1() {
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

    public final void p2(String str, nxc nxcVar, d0b d0bVar) {
        float f;
        lxa lxaVar;
        nxc nxcVar2;
        this.F2 = str;
        this.G2 = nxcVar;
        this.D2 = d0bVar;
        this.H2 = (this.j3 != null || nxcVar.resell_amount == null || G1(this.a, nth.n(nxcVar.owner_id)) || E1(this.a, nxcVar) || I1(nxcVar)) ? false : true;
        if (!this.N2 && (lxaVar = this.M2) != null && lxaVar.o && (nxcVar2 = lxaVar.l) != null && nxcVar2.id != nxcVar.id) {
            lxaVar.a();
            this.M2 = null;
            vxa vxaVar = this.Z1;
            vxaVar.b.setAlpha(1.0f);
            vxaVar.c.setAlpha(0.0f);
        }
        this.Y1.a(this.a, this.C2);
        o2(nxcVar, false, null, null);
        String str2 = nxcVar.owner_address;
        String str3 = nxcVar.gift_address;
        boolean z = nxcVar.host_id != null;
        TL_wallet.walletTransaction wallettransaction = this.j3;
        aa6 aa6Var = this.b2;
        if (wallettransaction != null || !z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            f = 0.66f;
            aa6Var.setVisibility(8);
        } else {
            f = 0.66f;
            aa6Var.setText(pm.J2(pm.S2(rf6.M0(2131750059, null), -1, 0, new tua(this, str3, (byte) 3), null), true, pm.M(2.6666667f), pm.M(0.66f)));
            aa6Var.setVisibility(0);
            bwe.X(aa6Var, ave.k5, this.K0);
        }
        TL_wallet.walletTransaction wallettransaction2 = this.j3;
        aa6 aa6Var2 = this.d2;
        if (wallettransaction2 != null || z || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            aa6Var2.setVisibility(8);
        } else {
            aa6Var2.setText(pm.J2(pm.S2(rf6.M0(2131750059, null), -1, 0, new tua(this, str3, (byte) 4), null), true, pm.M(2.6666667f), pm.M(f)));
            aa6Var2.setVisibility(0);
        }
        I2();
        if (this.H2) {
            q2(nxcVar);
            this.e2.setOnClickListener(new mua(this, (byte) 9));
        }
        boolean g1 = g1();
        k61 k61Var = this.f2;
        if ((k61Var.getVisibility() == 0) != g1) {
            k61Var.setVisibility(g1 ? 0 : 8);
            kwa kwaVar = this.a2;
            kwaVar.setPadding(kwaVar.getPaddingLeft(), kwaVar.getPaddingTop(), kwaVar.getPaddingRight(), pm.M(g1 ? 124.0f : 68.0f));
        }
        if (this.f3) {
            E2(0, false, null);
            this.l1.m0(1);
            this.f3 = false;
        }
        H2();
    }

    public final long q1() {
        bnc bncVar;
        z77 z77Var = this.E2;
        if (z77Var == null) {
            etc etcVar = this.C2;
            if (etcVar != null) {
                fwc fwcVar = etcVar.gift;
                return fwcVar instanceof nxc ? nth.n(((nxc) fwcVar).owner_id) : this.R1;
            }
            nxc nxcVar = this.G2;
            if (nxcVar != null) {
                return nth.n(nxcVar.owner_id);
            }
            return 0L;
        }
        fac facVar = z77Var.k;
        if (facVar == null) {
            return 0L;
        }
        gac gacVar = facVar.action;
        if (gacVar instanceof hdc) {
            bnc bncVar2 = ((hdc) gacVar).peer;
            return bncVar2 != null ? nth.n(bncVar2) : z77Var.c4() ? z77.E0(this.E2.k) : zhf.h(this.a).e();
        }
        if (!(gacVar instanceof ldc)) {
            return 0L;
        }
        ldc ldcVar = (ldc) gacVar;
        fwc fwcVar2 = ldcVar.gift;
        if ((fwcVar2 instanceof nxc) && (bncVar = fwcVar2.owner_id) != null) {
            return nth.n(bncVar);
        }
        bnc bncVar3 = ldcVar.peer;
        if (bncVar3 != null) {
            return nth.n(bncVar3);
        }
        return 0L;
    }

    public final void q2(nxc nxcVar) {
        wk c = roe.c(nxcVar, xk.a);
        boolean z = nxcVar.resale_ton_only;
        xk xkVar = xk.b;
        k61 k61Var = this.e2;
        if (z) {
            k61Var.i(n2b.B1(n2b.e1(rf6.a0(null, null, 2131745674, roe.c(nxcVar, xkVar).d()), true), true), !this.f3, true);
            k61Var.g(mz7.p(nxcVar) ? null : n2b.c1(rf6.H(',', "ResellGiftBuyEq", (int) c.a())), !this.f3);
            return;
        }
        k61Var.i(n2b.c1(rf6.H(',', "ResellGiftBuy", (int) c.a())), !this.f3, true);
        wk c2 = roe.c(nxcVar, xkVar);
        if (c2 != null && c2.b > 0 && mz7.g(this.a, nxcVar, A1())) {
            r4 = n2b.B1(n2b.e1(rf6.a0(null, null, 2131745675, c2.d()), true), true);
        }
        k61Var.g(r4, !this.f3);
    }

    public final fwc r1() {
        z77 z77Var = this.E2;
        if (z77Var != null) {
            fac facVar = z77Var.k;
            if (facVar == null) {
                return null;
            }
            gac gacVar = facVar.action;
            if (gacVar instanceof hdc) {
                return ((hdc) gacVar).gift;
            }
            if (gacVar instanceof ldc) {
                return ((ldc) gacVar).gift;
            }
        } else {
            etc etcVar = this.C2;
            if (etcVar != null) {
                return etcVar.gift;
            }
            nxc nxcVar = this.G2;
            if (nxcVar != null) {
                return nxcVar;
            }
        }
        return null;
    }

    public final void r2() {
        vxa vxaVar = this.Z1;
        vxaVar.S = true;
        kwa kwaVar = this.a2;
        kwaVar.setPadding(kwaVar.getPaddingLeft(), pm.M(18.0f), kwaVar.getPaddingRight(), kwaVar.getPaddingBottom());
        mqe mqeVar = this.c2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mqeVar.getLayoutParams();
        marginLayoutParams.bottomMargin = pm.M(9.33f);
        mqeVar.setLayoutParams(marginLayoutParams);
        vxaVar.d[0].setOnClickListener(new mua(this, (byte) 0));
        aa6 aa6Var = vxaVar.H[0];
        if (aa6Var != null) {
            aa6Var.setTypeface(Typeface.DEFAULT);
        }
    }

    public final String s1() {
        fwc r1 = r1();
        if (!(r1 instanceof nxc)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(((nxc) r1).title);
        sb.append(" #");
        return zo6.m(r3.num, ',', sb);
    }

    public final void s2(nxc nxcVar, boolean z) {
        if (z) {
            wnc wncVar = new wnc();
            wncVar.user_id = zhf.h(this.a).e();
            nxcVar.host_id = wncVar;
            nxcVar.flags |= TLObject.FLAG_12;
        } else {
            nxcVar.host_id = null;
            nxcVar.flags &= -4097;
        }
        this.Z1.setWalletDisplayed(z);
        I2();
    }

    @Override // sy0, android.app.Dialog
    public final void show() {
        z77 z77Var;
        fac facVar;
        String str;
        if (gg7.w1(this.a).B2()) {
            rzg.b(this.a);
            return;
        }
        wud wudVar = this.g3;
        if (wudVar != null && (str = this.F2) != null && this.G2 != null) {
            nie nieVar = new nie();
            nieVar.slug = str;
            ConnectionsManager.getInstance(this.a).sendRequest(nieVar, new z78((ss7) this, (Object) wudVar, str, (byte) 21));
        }
        byte b = 3;
        if (this.F2 != null && this.G2 == null) {
            bf bfVar = new bf(3, null, getContext());
            bfVar.r(500L);
            nie nieVar2 = new nie();
            nieVar2.slug = this.F2;
            ConnectionsManager.getInstance(this.a).sendRequest(nieVar2, new boa(this, bfVar, b));
        } else if (this.C2 == null && (z77Var = this.E2) != null && (facVar = z77Var.k) != null) {
            gac gacVar = facVar.action;
            if (gacVar instanceof hdc) {
                hdc hdcVar = (hdc) gacVar;
                if (hdcVar.upgraded) {
                    if (hdcVar.upgrade_msg_id != 0) {
                        bf bfVar2 = new bf(3, null, getContext());
                        bfVar2.r(500L);
                        zae zaeVar = new zae();
                        zaeVar.id.add(gg7.l1(hdcVar.upgrade_msg_id));
                        ConnectionsManager.getInstance(this.a).sendRequest(zaeVar, new z78((Object) this, (Object) hdcVar, (Object) bfVar2, (byte) 20));
                        return;
                    }
                    if (u1() != null) {
                        bf bfVar3 = new bf(3, null, getContext());
                        bfVar3.r(500L);
                        l0b.v(this.a, false).J(u1(), new li9(this, bfVar3, (byte) 14));
                        return;
                    }
                }
            }
        }
        super.show();
    }

    @Override // sy0
    public final void t0(int i) {
        super.t0(i);
        pm.t3(this, 0, false, null);
    }

    public final void t2(boolean z) {
        int w1 = w1();
        if (w1 >= 0) {
            int i = (z ? 1 : -1) + w1;
            int i2 = this.T2;
            if (i2 >= 0 && (!z ? i2 < w1 : i2 > w1)) {
                i = i2;
            }
            d0b d0bVar = this.D2;
            Object obj = (d0bVar == null || i < 0 || i >= d0bVar.e()) ? null : this.D2.get(i);
            if (obj != null) {
                if ((z ? this.X1 : this.W1) != null) {
                    if (obj instanceof etc) {
                        if (l1((z ? this.X1 : this.W1).C2, (etc) obj)) {
                            return;
                        }
                    }
                    if (obj instanceof nxc) {
                        if (m1((z ? this.X1 : this.W1).G2, (nxc) obj)) {
                            return;
                        }
                    }
                }
                r15 r15Var = new r15(this, getContext(), this.a, this.R1, this.K0, this.S1.getRootView());
                if (this.Z1.S) {
                    r15Var.r2();
                }
                sg9 sg9Var = this.Q2;
                if (sg9Var != null) {
                    r15Var.Q2 = sg9Var;
                }
                if (this.g2) {
                    r15Var.g2 = true;
                }
                if (obj instanceof etc) {
                    r15Var.n2((etc) obj, this.D2);
                } else if (obj instanceof nxc) {
                    nxc nxcVar = (nxc) obj;
                    r15Var.p2(nxcVar.slug, nxcVar, this.D2);
                }
                pm.F2(r15Var.b);
                if (z) {
                    this.X1 = r15Var;
                } else {
                    this.W1 = r15Var;
                }
            }
        }
    }

    public final y5c u1() {
        fac facVar;
        fac facVar2;
        fac facVar3;
        long j = this.R1;
        if (j < 0) {
            z5c z5cVar = new z5c();
            z5cVar.peer = gg7.w1(this.a).n1(j);
            z77 z77Var = this.E2;
            if (z77Var == null || (facVar3 = z77Var.k) == null) {
                etc etcVar = this.C2;
                if (etcVar != null) {
                    if ((etcVar.flags & 2048) == 0) {
                        return null;
                    }
                    z5cVar.saved_id = etcVar.saved_id;
                    return z5cVar;
                }
                if (this.G2 == null || TextUtils.isEmpty(this.F2)) {
                    return z5cVar;
                }
                a6c a6cVar = new a6c();
                a6cVar.slug = this.F2;
                return a6cVar;
            }
            gac gacVar = facVar3.action;
            if (gacVar instanceof hdc) {
                hdc hdcVar = (hdc) gacVar;
                if ((hdcVar.flags & TLObject.FLAG_12) == 0) {
                    return null;
                }
                z5cVar.saved_id = hdcVar.saved_id;
                return z5cVar;
            }
            if (!(gacVar instanceof ldc)) {
                return null;
            }
            ldc ldcVar = (ldc) gacVar;
            if ((ldcVar.flags & 128) == 0) {
                return null;
            }
            z5cVar.saved_id = ldcVar.saved_id;
            return z5cVar;
        }
        z77 z77Var2 = this.E2;
        if (z77Var2 != null && (facVar2 = z77Var2.k) != null) {
            gac gacVar2 = facVar2.action;
            if ((gacVar2 instanceof hdc) && (gacVar2.flags & TLObject.FLAG_12) != 0) {
                hdc hdcVar2 = (hdc) gacVar2;
                z5c z5cVar2 = new z5c();
                gg7 w1 = gg7.w1(this.a);
                bnc bncVar = hdcVar2.peer;
                z5cVar2.peer = w1.n1(bncVar != null ? nth.n(bncVar) : z77.E0(this.E2.k));
                z5cVar2.saved_id = hdcVar2.saved_id;
                return z5cVar2;
            }
        }
        if (z77Var2 != null && (facVar = z77Var2.k) != null) {
            gac gacVar3 = facVar.action;
            if ((gacVar3 instanceof ldc) && (gacVar3.flags & 128) != 0) {
                ldc ldcVar2 = (ldc) gacVar3;
                z5c z5cVar3 = new z5c();
                gg7 w12 = gg7.w1(this.a);
                bnc bncVar2 = ldcVar2.peer;
                z5cVar3.peer = w12.n1(bncVar2 != null ? nth.n(bncVar2) : z77.E0(this.E2.k));
                z5cVar3.saved_id = ldcVar2.saved_id;
                return z5cVar3;
            }
        }
        b6c b6cVar = new b6c();
        z77 z77Var3 = this.E2;
        if (z77Var3 != null) {
            fac facVar4 = z77Var3.k;
            if (facVar4 != null) {
                gac gacVar4 = facVar4.action;
                if ((gacVar4 instanceof hdc) && (gacVar4.flags & 32768) != 0) {
                    b6cVar.msg_id = ((hdc) gacVar4).gift_msg_id;
                    return b6cVar;
                }
            }
            b6cVar.msg_id = z77Var3.j1();
            return b6cVar;
        }
        etc etcVar2 = this.C2;
        if (etcVar2 != null) {
            b6cVar.msg_id = etcVar2.msg_id;
            return b6cVar;
        }
        if (this.G2 == null || TextUtils.isEmpty(this.F2)) {
            return b6cVar;
        }
        a6c a6cVar2 = new a6c();
        a6cVar2.slug = this.F2;
        return a6cVar2;
    }

    public final void u2() {
        nxc B1 = B1();
        if (B1 == null) {
            return;
        }
        bnc bncVar = B1.owner_id;
        if (bncVar == null) {
            bncVar = B1.host_id;
        }
        long n = nth.n(bncVar);
        StringBuilder sb = new StringBuilder();
        sb.append(B1.title);
        sb.append(" #");
        this.z2.setText(rf6.a0(null, null, 2131749699, zo6.m(B1.num, ',', sb)));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131749701, null));
        if (n == zhf.h(this.a).e() && !zhf.h(this.a).p()) {
            spannableStringBuilder.append((CharSequence) " l");
            fn2 fn2Var = this.Y2;
            if (fn2Var == null) {
                fn2Var = new fn2(R.drawable.msg_mini_lock3, 0);
                this.Y2 = fn2Var;
            }
            spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        }
        k61 k61Var = this.e2;
        k61Var.i(spannableStringBuilder, true, true);
        k61Var.g(null, true);
        k61Var.setOnClickListener(new mua(this, (byte) 6));
        this.Z1.setWearPreview(gg7.w1(this.a).f2(n));
        E2(2, false, null);
        this.x2 = true;
    }

    public final String v1() {
        fwc r1 = r1();
        if (!(r1 instanceof nxc) || r1.slug == null) {
            return null;
        }
        return gg7.w1(this.a).S2 + "/nft/" + r1.slug;
    }

    public final void v2() {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, new j63(), getContext());
        String M0 = rf6.M0(2131749618, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = pm.X2(rf6.M0(2131749620, null));
        c50.v(null, 2131747363, alertDialog$Builder, null);
    }

    public final int w1() {
        int indexOf;
        d0b d0bVar = this.D2;
        if (d0bVar == null) {
            return -1;
        }
        etc etcVar = this.C2;
        if (etcVar != null) {
            indexOf = d0bVar.indexOf(etcVar);
        } else {
            nxc nxcVar = this.G2;
            if (nxcVar == null) {
                return -1;
            }
            indexOf = d0bVar.indexOf(nxcVar);
        }
        if (indexOf >= 0) {
            return indexOf;
        }
        fwc r1 = r1();
        for (int i = 0; i < this.D2.e(); i++) {
            Object obj = this.D2.get(i);
            if (obj instanceof etc) {
                etc etcVar2 = this.C2;
                if (etcVar2 != null) {
                    if (l1(etcVar2, (etc) obj)) {
                        return i;
                    }
                }
                if (r1 != null) {
                    fwc fwcVar = ((etc) obj).gift;
                    if (r1 != fwcVar) {
                        if ((r1 instanceof nxc) && (fwcVar instanceof nxc) && r1.id == fwcVar.id) {
                        }
                    }
                    return i;
                }
                continue;
            } else {
                if ((obj instanceof nxc) && m1(this.G2, (nxc) obj)) {
                    return i;
                }
            }
        }
        return -1;
    }

    public final void w2(CharSequence charSequence) {
        nxc B1 = B1();
        y5c u1 = u1();
        if (u1 == null || B1 == null) {
            return;
        }
        p2c p2cVar = new p2c();
        p2cVar.stargift = u1;
        ohe oheVar = new ohe();
        oheVar.invoice = p2cVar;
        JSONObject u = cy0.u(this.K0, false);
        if (u != null) {
            nub nubVar = new nub();
            oheVar.theme_params = nubVar;
            nubVar.data = u.toString();
        }
        ConnectionsManager.getInstance(this.a).sendRequest(oheVar, new gv0((Object) this, (Object) charSequence, (Object) B1, (Object) p2cVar, (byte) 21));
    }

    public final etc x1(boolean z) {
        int w1 = w1();
        if (w1 >= 0) {
            int i = (z ? 1 : -1) + w1;
            int i2 = this.T2;
            if (i2 >= 0 && (!z ? i2 < w1 : i2 > w1)) {
                i = i2;
            }
            d0b d0bVar = this.D2;
            Object obj = (d0bVar == null || i < 0 || i >= d0bVar.e()) ? null : this.D2.get(i);
            if (obj instanceof etc) {
                return (etc) obj;
            }
        }
        return null;
    }

    public final void x2() {
        nxc B1 = B1();
        Context context = getContext();
        new x05(this.a, nth.n(B1.owner_id), new rua(this, (byte) 4), B1, this.K0, context).show();
    }

    public final nxc y1(boolean z) {
        int w1 = w1();
        if (w1 >= 0) {
            int i = (z ? 1 : -1) + w1;
            int i2 = this.T2;
            if (i2 >= 0 && (!z ? i2 < w1 : i2 > w1)) {
                i = i2;
            }
            d0b d0bVar = this.D2;
            Object obj = (d0bVar == null || i < 0 || i >= d0bVar.e()) ? null : this.D2.get(i);
            if (obj instanceof nxc) {
                return (nxc) obj;
            }
        }
        return null;
    }

    public final void y2(View view, CharSequence charSequence, boolean z) {
        Layout layout;
        float primaryHorizontal;
        wj5 wj5Var = this.C3;
        if ((wj5Var != null && wj5Var.c0 && this.D3 == view) || view == null) {
            return;
        }
        if (!z) {
            if (view instanceof TextView) {
                layout = ((TextView) view).getLayout();
            } else if (!(view instanceof kpa)) {
                return;
            } else {
                layout = ((kpa) view).getLayout();
            }
            if (layout == null) {
                return;
            }
            CharSequence text = layout.getText();
            if (!(text instanceof Spanned)) {
                return;
            }
            Spanned spanned = (Spanned) text;
            h61[] h61VarArr = (h61[]) spanned.getSpans(0, spanned.length(), h61.class);
            if (h61VarArr == null || h61VarArr.length <= 0) {
                return;
            }
            primaryHorizontal = layout.getPrimaryHorizontal(spanned.getSpanStart(h61VarArr[h61VarArr.length - 1])) + view.getPaddingLeft() + (r5.a() / 2.0f);
        } else {
            if (!(view instanceof kpa)) {
                return;
            }
            kpa kpaVar = (kpa) view;
            primaryHorizontal = (kpaVar.getRightDrawableWidth() / 2.0f) + kpaVar.getRightDrawableX();
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        view.getLocationOnScreen(iArr);
        nwa nwaVar = this.S1;
        nwaVar.getLocationOnScreen(iArr2);
        iArr[0] = iArr[0] - iArr2[0];
        iArr[1] = iArr[1] - iArr2[1];
        wj5 wj5Var2 = this.C3;
        if (wj5Var2 != null) {
            wj5Var2.f(true);
            this.C3 = null;
        }
        wj5 wj5Var3 = new wj5(getContext(), 3);
        wj5Var3.r(!z);
        wj5Var3.v(charSequence);
        wj5Var3.q(0.0f, (iArr[0] + primaryHorizontal) - (pm.M(16.0f) + this.v0));
        wj5Var3.setTranslationY(((iArr[1] - pm.M(100.0f)) - (view.getHeight() / 2.0f)) + pm.M((z ? 18 : 0) + 4.33f));
        wj5Var3.d = 3000L;
        wj5Var3.setPadding(pm.M(16.0f) + this.v0, 0, pm.M(16.0f) + this.v0, 0);
        wj5Var3.u0 = new pi(wj5Var3, (byte) 8);
        wj5Var3.y();
        nwaVar.addView(wj5Var3, g2i.c(100.0f, -1));
        this.C3 = wj5Var3;
        this.D3 = view;
    }

    @Override // sz0, sy0
    public final boolean z() {
        if (this.c3.c(4)) {
            boolean z = this.Z1.Q.m0;
        }
        return false;
    }

    public final void z2() {
        nxc B1 = B1();
        Context context = getContext();
        new qz7(this.a, nth.n(B1.owner_id), new rua(this, (byte) 2), B1, this.K0, context).show();
    }
}
