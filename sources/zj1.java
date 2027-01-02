// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zj1 extends ria implements xue {
    public static zj1 w1;
    public static HashMap x1;
    public final RelativeSizeSpan A0;
    public final xo B0;
    public final xo C0;
    public final e61 D0;
    public int E0;
    public final t1 F0;
    public ayc G0;
    public final xo H0;
    public final xo I0;
    public final pj1 J0;
    public final jm2[] K0;
    public final LinearLayout L0;
    public final e61 M0;
    public final au0 N0;
    public boolean O0;
    public boolean P0;
    public long Q0;
    public final yc R0;
    public w31 S0;
    public boolean T0;
    public int U0;
    public Runnable V0;
    public final zf8 W0;
    public int X0;
    public int Y0;
    public int Z0;
    public final ogf a1;
    public final FrameLayout b1;
    public DecimalFormat c1;
    public final wj1 d1;
    public final boolean e1;
    public final boolean f1;
    public final n15 g1;
    public SpannableStringBuilder h1;
    public final gj1 i1;
    public double j1;
    public double k1;
    public a l1;
    public boolean m1;
    public boolean n1;
    public hza o1;
    public final tza p0;
    public hza p1;
    public final ave q0;
    public hza q1;
    public final int r0;
    public boolean r1;
    public final long s0;
    public final xj1 s1;
    public usd t0;
    public final xj1 t1;
    public int u0;
    public final xj1 u1;
    public final SpannableStringBuilder v0;
    public final fj1 v1;
    public final SpannableStringBuilder w0;
    public final SpannableStringBuilder x0;
    public final SpannableStringBuilder y0;
    public final t1 z0;

    public zj1(Activity activity, tza tzaVar, int i, long j, ave aveVar, n15 n15Var, boolean z, boolean z2) {
        super(activity);
        this.G0 = xci.b(0L);
        this.K0 = new jm2[1];
        this.O0 = false;
        this.P0 = true;
        this.T0 = true;
        this.U0 = -1;
        this.m1 = false;
        this.n1 = false;
        this.r1 = false;
        String M0 = md6.M0(2131747985, null);
        xj1 xj1Var = new xj1();
        xj1Var.a = false;
        xj1Var.b = "TON";
        xj1Var.h = "XTR";
        xj1Var.c = M0;
        this.s1 = xj1Var;
        String M02 = md6.M0(2131747984, null);
        xj1 xj1Var2 = new xj1();
        xj1Var2.a = false;
        xj1Var2.b = "TON";
        xj1Var2.h = "XTR";
        xj1Var2.c = M02;
        this.t1 = xj1Var2;
        String M03 = md6.M0(2131747983, null);
        xj1 xj1Var3 = new xj1();
        xj1Var3.a = false;
        xj1Var3.b = "TON";
        xj1Var3.h = "XTR";
        xj1Var3.c = M03;
        this.u1 = xj1Var3;
        this.v1 = new fj1(this, (byte) 3);
        this.g1 = n15Var;
        this.e1 = z;
        this.f1 = z2;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        this.c1 = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        this.c1.setMaximumFractionDigits(12);
        this.c1.setGroupingUsed(false);
        this.p0 = tzaVar;
        this.q0 = aveVar;
        this.r0 = i;
        this.s0 = j;
        long j2 = -j;
        jlb O0 = rd7.w1(i).O0(Long.valueOf(j2));
        if (O0 != null) {
            this.u0 = O0.level;
        }
        rd7.w1(i).I0().B(j, new fe2(this, (byte) 14));
        I(false);
        if (z) {
            oie oieVar = new oie();
            oieVar.dark = eve.I.o();
            oieVar.ton = true;
            oieVar.peer = rd7.w1(i).n1(j);
            nlb P0 = rd7.w1(i).P0(j2);
            if (P0 != null) {
                boolean z3 = P0.restricted_sponsored;
                this.m1 = z3;
                this.n1 = z3;
            }
            ConnectionsManager.getInstance(i).sendRequest(oieVar, new jj1(this, (byte) 1), null, null, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
        }
        jlb O02 = rd7.w1(i).O0(Long.valueOf(j2));
        this.v0 = pm.I2(pm.S2(md6.a0(null, null, 2131748000, 50), -1, 3, new vv0(tzaVar, activity, aveVar, (byte) 21), aveVar), true);
        this.w0 = pm.I2(pm.S2(md6.M0(rd7.w1(i).r4.l3.f ? 2131748006 : 2131748004, null), -1, 3, new fj1(this, (byte) 0), null), true);
        byte b = 1;
        this.x0 = pm.I2(pm.S2(md6.M0(z2 ? z ? 2131747980 : 2131747982 : 2131747978, null), -1, 3, new gj1(this, z2 ? z ? 2131747979 : 2131747981 : 2131747977, (byte) 0), aveVar), true);
        this.y0 = pm.I2(pm.S2(md6.M0(lc2.V(O02) ? 2131747973 : 2131747972, null), -1, 0, new fj1(this, b), null), true);
        setCommonInsetsManagedExternally(true);
        setGeometry(new yhg(this, (byte) 16));
        this.W0 = new zf8((byte) 13, activity, this);
        wj1 wj1Var = new wj1(this, activity, i, j, tzaVar.getClassGuid(), new fj1(this, (byte) 2), aveVar);
        this.d1 = wj1Var;
        t1 t1Var = new t1((byte) 4, activity, false);
        this.z0 = t1Var;
        t1Var.setOrientation(1);
        int i2 = eve.X5;
        fwe.h(i2, aveVar, t1Var);
        t1Var.setPadding(0, 0, 0, pm.M(17.0f));
        xo xoVar = new xo(activity, false, true, true);
        this.B0 = xoVar;
        xoVar.setTypeface(pm.o());
        int i3 = eve.A6;
        fwe.U(xoVar, i3, aveVar);
        xoVar.setTextSize(pm.M(32.0f));
        xoVar.setGravity(17);
        this.A0 = new RelativeSizeSpan(0.6770833f);
        t1Var.addView(xoVar, f2i.t(-1, 38, 49, 22, 15, 22, 0));
        xo xoVar2 = new xo(activity, true, true, true);
        this.C0 = xoVar2;
        xoVar2.setGravity(17);
        int i4 = eve.s6;
        fwe.U(xoVar2, i4, aveVar);
        xoVar2.setTextSize(pm.M(14.0f));
        t1Var.addView(xoVar2, f2i.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        e61 e61Var = new e61(aveVar, activity, true);
        e61Var.setRoundRadius(24);
        this.D0 = e61Var;
        e61Var.setEnabled(rd7.w1(i).r4.l3.f);
        e61Var.i(md6.M0(2131747952, null), false, true);
        e61Var.setVisibility(8);
        e61Var.setOnClickListener(new mc1((Object) this, (Object) tzaVar, (byte) 3));
        t1Var.addView(e61Var, f2i.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        t1 t1Var2 = new t1((byte) 5, activity, false);
        this.F0 = t1Var2;
        t1Var2.setOrientation(1);
        fwe.h(i2, aveVar, t1Var2);
        t1Var2.setPadding(0, 0, 0, pm.M(17.0f));
        xo xoVar3 = new xo(activity, false, true, true);
        this.H0 = xoVar3;
        xoVar3.setTypeface(pm.o());
        fwe.U(xoVar3, i3, aveVar);
        xoVar3.setTextSize(pm.M(32.0f));
        xoVar3.setGravity(17);
        new RelativeSizeSpan(0.6770833f);
        t1Var2.addView(xoVar3, f2i.t(-1, 38, 49, 22, 15, 22, 0));
        xo xoVar4 = new xo(activity, true, true, true);
        this.I0 = xoVar4;
        xoVar4.setGravity(17);
        fwe.U(xoVar4, i4, aveVar);
        xoVar4.setTextSize(pm.M(14.0f));
        t1Var2.addView(xoVar4, f2i.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        au0 au0Var = new au0((byte) 1, activity, this);
        this.N0 = au0Var;
        au0Var.setVisibility(8);
        au0Var.setText(md6.M0(2131752896, null));
        au0Var.setLeftPadding(pm.M(36.0f));
        yc ycVar = new yc(activity, (byte) 2);
        this.R0 = ycVar;
        ycVar.setFocusable(false);
        fwe.X(ycVar, i3, aveVar);
        ycVar.setCursorSize(pm.M(20.0f));
        ycVar.setCursorWidth(1.5f);
        ycVar.setBackground(null);
        ycVar.setTextSize(1, 18.0f);
        ycVar.setMaxLines(1);
        int M = pm.M(16.0f);
        ycVar.setPadding(pm.M(6.0f), M, M, M);
        ycVar.setInputType(2);
        ycVar.setTypeface(Typeface.DEFAULT);
        fwe.C(ycVar, eve.fg, aveVar);
        fwe.l(ycVar, 36, eve.gg, aveVar);
        ycVar.setGravity(md6.a0 ? 5 : 3);
        ycVar.setOnFocusChangeListener(new xt0(this, (byte) 1));
        ycVar.addTextChangedListener(new u(this, (byte) 9));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout.addView(imageView, f2i.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(ycVar, f2i.p(-1, -2, 1.0f, jq7.D1));
        au0Var.e(ycVar);
        au0Var.addView(linearLayout, f2i.e(-1, -2, 48));
        t1Var2.addView(au0Var, f2i.t(-1, -2, 1, 18, 14, 18, 2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.L0 = linearLayout2;
        linearLayout2.setOrientation(0);
        pj1 pj1Var = new pj1(aveVar, activity, true);
        pj1Var.setRoundRadius(24);
        this.J0 = pj1Var;
        pj1Var.setEnabled(false);
        pj1Var.i(md6.G(0, "MonetizationStarsWithdraw", new Object[0]), false, true);
        pj1Var.setVisibility(0);
        pj1Var.setOnClickListener(new ag((Object) this, i, (Object) tzaVar, (byte) 1));
        e61 e61Var2 = new e61(aveVar, activity, true);
        e61Var2.setRoundRadius(24);
        this.M0 = e61Var2;
        e61Var2.setEnabled(false);
        e61Var2.i(md6.M0(2131747975, null), false, true);
        e61Var2.setOnClickListener(new yi(this, i, j, activity));
        linearLayout2.addView(pj1Var, f2i.p(-1, 48, 1.0f, jq7.D1));
        if (lc2.V(O02)) {
            linearLayout2.addView(new Space(activity), f2i.p(8, 48, 0.0f, jq7.D1));
            linearLayout2.addView(e61Var2, f2i.p(-1, 48, 1.0f, jq7.D1));
        }
        t1Var2.addView(linearLayout2, f2i.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        ycVar.setOnEditorActionListener(new dh(this, tzaVar, (byte) 1));
        this.i1 = new gj1(this, i, (byte) 2);
        ogf ogfVar = new ogf(tzaVar, new d(this, (byte) 24), new nj1(this), new gn0(this, (byte) 23));
        this.a1 = ogfVar;
        bf2 bf2Var = new bf2((Object) this, (byte) 5);
        ogfVar.i3 = bf2Var;
        ogfVar.setLayoutManager(bf2Var);
        ogfVar.setClipToPadding(false);
        ogfVar.z1();
        ogfVar.setCaptureSectionsDecoratorAllowed(true);
        ogfVar.j3.r = false;
        v(ogfVar, new nj1(this));
        y(wj1Var, wj1Var.b, new gn0((byte) 24));
        z(wj1Var.d);
        wj1Var.d.setLayoutParams(f2i.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        if (n15Var != null) {
            n15Var.b(ogfVar);
        }
        LinearLayout n = vd4.n(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b1 = frameLayout;
        fwe.h(eve.U6, aveVar, frameLayout);
        frameLayout.addView(n, f2i.e(-2, -2, 17));
        p39 p39Var = new p39(activity);
        p39Var.setAutoRepeat(true);
        p39Var.f(R.raw.statistic_preload, jq7.E1, jq7.E1, null);
        p39Var.d();
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pm.o());
        int i5 = eve.xj;
        fwe.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(md6.M0(2131748413, "LoadingStats"));
        textView.setGravity(1);
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        int i6 = eve.yj;
        fwe.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(md6.M0(2131748412, null));
        textView2.setGravity(1);
        n.addView(p39Var, f2i.t(jq7.E1, jq7.E1, 1, 0, 0, 0, 20));
        n.addView(textView, f2i.t(-2, -2, 1, 0, 0, 0, 10));
        n.addView(textView2, f2i.r(-2, -2, 1));
        addView(frameLayout, f2i.e(-1, -1, jq7.D1));
    }

    public static ny0 J(ave aveVar, Context context, boolean z) {
        ny0 g = s98.g(1, aveVar, context, false);
        LinearLayout j = s98.j(context, 1);
        j.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
        p39 p39Var = new p39(context);
        p39Var.setScaleType(ImageView.ScaleType.CENTER);
        p39Var.setImageResource(R.drawable.large_monetize);
        p39Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = pm.M(80.0f);
        int i = eve.xi;
        ShapeDrawable I = eve.I(M, eve.u0(i, aveVar));
        bwe M2 = fwe.M(i);
        p39Var.setBackground(I);
        fwe.j(p39Var, I, M2, null, aveVar);
        j.addView(p39Var, f2i.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        sr2.s(textView, 1, 20.0f);
        int i2 = eve.A6;
        fwe.X(textView, i2, aveVar);
        textView.setText(md6.M0(z ? 2131752981 : 2131747990, null));
        j.addView(textView, f2i.k(8.0f, 0.0f, 8.0f, 25.0f, -1, -2));
        j.addView(new c6(context, R.drawable.msg_channel, md6.M0(z ? 2131752990 : 2131747999, null), md6.M0(z ? 2131752989 : 2131747998, null), aveVar), f2i.t(-1, -2, 49, 8, 0, 8, 16));
        j.addView(new c6(context, R.drawable.menu_feature_split, md6.M0(z ? 2131752988 : 2131747997, null), md6.M0(z ? 2131752987 : 2131747996, null), aveVar), f2i.t(-1, -2, 49, 8, 0, 8, 16));
        j.addView(new c6(context, R.drawable.menu_feature_withdrawals, md6.M0(z ? 2131752986 : 2131747995, null), md6.M0(z ? 2131752985 : 2131747994, null), aveVar), f2i.t(-1, -2, 49, 8, 0, 8, 16));
        View view = new View(context);
        fwe.h(eve.X6, aveVar, view);
        j.addView(view, f2i.n(1.0f / pm.p, -1, 55, 12, 0, 12, 0));
        on onVar = new on(context);
        onVar.setGravity(17);
        onVar.setTextSize(1, 20.0f);
        onVar.setTypeface(pm.o());
        fwe.X(onVar, i2, aveVar);
        SpannableString spannableString = new SpannableString("💎");
        jm2 jm2Var = new jm2(R.drawable.mini_gram_72, 0);
        jm2Var.d = false;
        jm2Var.L = 0.9f;
        jm2Var.M = 0.9f;
        jm2Var.b(onVar.getPaint().getFontMetricsInt());
        jm2Var.K = 0.9f;
        spannableString.setSpan(jm2Var, 0, spannableString.length(), 33);
        onVar.setText(pm.L2(md6.M0(z ? 2131752982 : 2131747991, null), spannableString, "💎"));
        j.addView(onVar, f2i.k(8.0f, 20.0f, 8.0f, 0.0f, -1, -2));
        x76 x76Var = new x76(context, aveVar);
        x76Var.setGravity(17);
        x76Var.setTextSize(1, 14.0f);
        fwe.X(x76Var, i2, aveVar);
        fwe.G(x76Var, eve.Rc, aveVar);
        x76Var.setText(pm.d4(pm.X2(md6.M0(z ? 2131752983 : 2131747992, null)), new xhf(context, z, (byte) 8)));
        j.addView(x76Var, f2i.k(28.0f, 9.0f, 28.0f, 0.0f, -1, -2));
        e61 g2 = dja.g(24, aveVar, context, true);
        g2.i(md6.M0(2131749190, null), false, true);
        g2.setOnClickListener(new ni(g, (byte) 2));
        j.addView(g2, f2i.t(-1, 48, 55, 10, 25, 10, 14));
        g.Q = j;
        return g;
    }

    public static SpannableStringBuilder L(CharSequence charSequence, TextPaint textPaint, float f, float f2, boolean z) {
        if (x1 == null) {
            x1 = new HashMap();
        }
        int i = ((textPaint.getFontMetricsInt().bottom * (z ? 1 : -1)) * ((int) (f * 100.0f))) - ((int) (100.0f * f2));
        SpannableString spannableString = (SpannableString) x1.get(Integer.valueOf(i));
        if (spannableString == null) {
            spannableString = new SpannableString("T");
            if (z) {
                jm2 jm2Var = new jm2(R.drawable.mini_gram_72, 0);
                jm2Var.d = false;
                jm2Var.L = f;
                jm2Var.M = f;
                jm2Var.a(eve.i6);
                jm2Var.b(textPaint.getFontMetricsInt());
                jm2Var.K = 0.9f;
                spannableString.setSpan(jm2Var, 0, spannableString.length(), 33);
            } else {
                jm2 jm2Var2 = new jm2(R.drawable.mini_gram_16, 0);
                jm2Var2.d = false;
                jm2Var2.L = f;
                jm2Var2.M = f;
                jm2Var2.s = f2;
                jm2Var2.K = 0.95f;
                spannableString.setSpan(jm2Var2, 0, spannableString.length(), 33);
            }
            x1.put(Integer.valueOf(i), spannableString);
        }
        return pm.N2(charSequence, spannableString, "TON");
    }

    public final void E(wrd wrdVar) {
        FrameLayout frameLayout;
        el1 el1Var;
        ArrayList arrayList;
        boolean z = this.q1 == null;
        this.k1 = wrdVar.usd_rate;
        hza m0 = tza.m0(wrdVar.revenue_graph, md6.M0(2131748001, null), 2, false);
        this.q1 = m0;
        if (m0 != null && (el1Var = m0.d) != null && (arrayList = el1Var.d) != null && !arrayList.isEmpty() && this.q1.d.d.get(0) != null) {
            ((dl1) this.q1.d.d.get(0)).g = eve.Tj;
            this.q1.d.h = (float) ((1.0d / this.k1) / 100.0d);
        }
        M(false, wrdVar.status);
        if (!this.e1 && (frameLayout = this.b1) != null) {
            frameLayout.animate().alpha(0.0f).setDuration(380L).setInterpolator(q33.h).withEndAction(new fj1(this, (byte) 5)).start();
        }
        ogf ogfVar = this.a1;
        if (ogfVar != null) {
            ogfVar.j3.O(!z);
            if (z) {
                ogfVar.B0(0);
            }
        }
    }

    public final void F() {
        if (isAttachedToWindow() && this.e1 && this.r1 && rd7.g1().getBoolean("monetizationadshint", true)) {
            this.p0.showDialog(J(this.q0, getContext(), false));
            rd7.g1().edit().putBoolean("monetizationadshint", false).apply();
        }
    }

    public final void G(boolean z, yyb yybVar, TwoStepVerificationActivity twoStepVerificationActivity) {
        pie pieVar;
        tza tzaVar = this.p0;
        if (tzaVar != null) {
            Activity parentActivity = tzaVar.getParentActivity();
            int i = this.r0;
            w8d f = yhf.h(i).f();
            if (parentActivity == null || f == null) {
                return;
            }
            long j = this.s0;
            if (z) {
                pieVar = new pie();
                pieVar.ton = false;
                pieVar.peer = rd7.w1(i).n1(j);
                wyb wybVar = yybVar;
                if (yybVar == null) {
                    wybVar = new xyb();
                }
                pieVar.password = wybVar;
                pieVar.flags |= 2;
                pieVar.amount = this.Q0;
            } else {
                pieVar = new pie();
                pieVar.ton = true;
                pieVar.peer = rd7.w1(i).n1(j);
                wyb wybVar2 = yybVar;
                if (yybVar == null) {
                    wybVar2 = new xyb();
                }
                pieVar.password = wybVar2;
            }
            ConnectionsManager.getInstance(i).sendRequest(pieVar, new mj1((Object) this, (Object) twoStepVerificationActivity, (Object) parentActivity, z, (byte) 0));
        }
    }

    public final boolean H(float f, float f2) {
        return this.b1.getVisibility() != 0 && c() && f >= 0.0f && f < ((float) getWidth()) && f2 >= getTabsTop() && f2 < ((float) getHeight());
    }

    public final void I(boolean z) {
        if (this.f1) {
            int i = this.r0;
            nu0 g = nu0.g(i);
            long j = this.s0;
            wrd h = g.h(j, z);
            byte b = 2;
            if (h != null) {
                pm.h3(new qi1(this, h, b));
                return;
            }
            oie oieVar = new oie();
            oieVar.peer = rd7.w1(i).n1(j);
            oieVar.dark = eve.I.o();
            ConnectionsManager.getInstance(i).sendRequest(oieVar, new jj1(this, b));
        }
    }

    public final void K() {
        wj1 wj1Var = this.d1;
        fj1 fj1Var = wj1Var.h;
        boolean[] zArr = wj1Var.x;
        boolean a = wj1Var.a();
        for (int i = 0; i < 2; i++) {
            if (!zArr[i]) {
                if (i == 1) {
                    wj1Var.r.clear();
                    wj1Var.n = "";
                } else {
                    wj1Var.s.clear();
                    wj1Var.w = "";
                }
                zArr[i] = false;
                wj1Var.c(i);
            }
        }
        if (wj1Var.a() == a || fj1Var == null) {
            return;
        }
        wj1Var.e();
        fj1Var.run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M(boolean z, hyc hycVar) {
        xj1 xj1Var;
        int i;
        int i2;
        jgf jgfVar;
        xj1 xj1Var2;
        int i3;
        zj1 zj1Var = this;
        xj1 xj1Var3 = zj1Var.u1;
        xj1 xj1Var4 = zj1Var.t1;
        xo xoVar = zj1Var.C0;
        RelativeSizeSpan relativeSizeSpan = zj1Var.A0;
        xo xoVar2 = zj1Var.B0;
        xj1 xj1Var5 = zj1Var.s1;
        if (!z) {
            double d = zj1Var.k1;
            if (d == 0.0d) {
                return;
            }
            xj1Var5.g = true;
            ayc aycVar = hycVar.available_balance;
            xj1Var5.i = aycVar;
            xj1Var5.j = (long) (aycVar.amount * d * 100.0d);
            int i4 = hycVar.next_withdrawal_at;
            pj1 pj1Var = zj1Var.J0;
            if (xoVar2 == null || xoVar == null) {
                xj1Var = xj1Var3;
                i = 0;
            } else {
                xj1Var = xj1Var3;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(oxa.j1(false, TextUtils.concat("XTR ", oxa.P0(aycVar, 0.8f, ' ')), 1.0f, null));
                int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder.setSpan(relativeSizeSpan, indexOf, spannableStringBuilder.length(), 33);
                }
                zj1Var.G0 = aycVar;
                zj1Var.H0.setText(spannableStringBuilder);
                zj1Var.I0.setText("≈" + vj0.h().e((long) (zj1Var.k1 * aycVar.amount * 100.0d), "USD"));
                zj1Var.N0.setVisibility(aycVar.amount > 0 ? 0 : 8);
                if (zj1Var.P0) {
                    zj1Var.O0 = true;
                    long j = aycVar.amount;
                    zj1Var.Q0 = j;
                    String l = Long.toString(j);
                    yc ycVar = zj1Var.R0;
                    ycVar.setText(l);
                    ycVar.setSelection(ycVar.getText().length());
                    i = 0;
                    zj1Var.O0 = false;
                    pj1Var.setEnabled(zj1Var.Q0 > 0);
                } else {
                    i = 0;
                }
                e61 e61Var = zj1Var.M0;
                if (e61Var != null) {
                    e61Var.setEnabled(aycVar.amount > 0 ? 1 : i);
                }
                zj1Var.E0 = i4;
                gj1 gj1Var = zj1Var.i1;
                pm.r(gj1Var);
                gj1Var.run();
            }
            xj1Var5.f = "USD";
            xj1Var4.g = true;
            ayc aycVar2 = hycVar.current_balance;
            xj1Var4.i = aycVar2;
            double d2 = aycVar2.amount;
            double d3 = zj1Var.k1;
            xj1Var4.j = (long) (d2 * d3 * 100.0d);
            xj1Var4.f = "USD";
            xj1 xj1Var6 = xj1Var;
            xj1Var6.g = true;
            xj1Var6.i = hycVar.overall_revenue;
            xj1Var6.j = (long) (r4.amount * d3 * 100.0d);
            xj1Var6.f = "USD";
            zj1Var.r1 = true;
            LinearLayout linearLayout = zj1Var.L0;
            if (linearLayout != null) {
                linearLayout.setVisibility(hycVar.withdrawal_enabled ? i : 8);
            }
            if (pj1Var != null) {
                if (hycVar.available_balance.amount <= 0) {
                    boolean z2 = i21.a;
                    i2 = 8;
                } else {
                    i2 = i;
                }
                pj1Var.setVisibility(i2);
            }
        } else {
            if (!zj1Var.e1) {
                return;
            }
            xj1Var5.a = true;
            long j2 = hycVar.available_balance.amount;
            xj1Var5.d = j2;
            double d4 = j2 / 1.0E9d;
            long j3 = (long) (zj1Var.j1 * d4 * 100.0d);
            xj1Var5.e = j3;
            if (zj1Var.c1 == null) {
                DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                decimalFormatSymbols.setDecimalSeparator('.');
                xj1Var2 = xj1Var3;
                DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                zj1Var.c1 = decimalFormat;
                decimalFormat.setMinimumFractionDigits(2);
                i3 = 6;
                zj1Var.c1.setMaximumFractionDigits(6);
                zj1Var.c1.setGroupingUsed(false);
            } else {
                xj1Var2 = xj1Var3;
                i3 = 6;
            }
            DecimalFormat decimalFormat2 = zj1Var.c1;
            if (d4 > 1.5d) {
                i3 = 2;
            }
            decimalFormat2.setMaximumFractionDigits(i3);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(L("TON " + zj1Var.c1.format(d4), xoVar2.getPaint(), 0.9f, 0.0f, true));
            int indexOf2 = TextUtils.indexOf(spannableStringBuilder2, ".");
            if (indexOf2 >= 0) {
                spannableStringBuilder2.setSpan(relativeSizeSpan, indexOf2, spannableStringBuilder2.length(), 33);
            }
            xoVar2.setText(spannableStringBuilder2);
            xoVar.setText("≈" + vj0.h().e(j3, "USD"));
            xj1Var5.f = "USD";
            xj1Var4.a = true;
            long j4 = hycVar.current_balance.amount;
            xj1Var4.d = j4;
            zj1Var = this;
            double d5 = zj1Var.j1;
            xj1Var4.e = (long) ((j4 / 1.0E9d) * d5 * 100.0d);
            xj1Var4.f = "USD";
            xj1 xj1Var7 = xj1Var2;
            xj1Var7.a = true;
            long j5 = hycVar.overall_revenue.amount;
            xj1Var7.d = j5;
            xj1Var7.e = (long) ((j5 / 1.0E9d) * d5 * 100.0d);
            xj1Var7.f = "USD";
            zj1Var.r1 = true;
            zj1Var.D0.setVisibility((hycVar.available_balance.amount <= 0 || !hycVar.withdrawal_enabled) ? 8 : 0);
        }
        ogf ogfVar = zj1Var.a1;
        if (ogfVar == null || (jgfVar = ogfVar.j3) == null) {
            return;
        }
        jgfVar.O(true);
    }

    public View getTransactionTabs() {
        return this.d1.d;
    }

    @Override // ria, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        w1 = this;
        super.onAttachedToWindow();
        F();
    }

    @Override // ria, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        w1 = null;
        super.onDetachedFromWindow();
        a aVar = this.l1;
        if (aVar != null) {
            aVar.setCastShadows(true);
        }
    }

    public void setActionBar(a aVar) {
        this.l1 = aVar;
    }

    public void setTabsPinnedChangedListener(Runnable runnable) {
        this.V0 = runnable;
    }

    @Override // xue
    public final void updateColors() {
        try {
            yc ycVar = this.R0;
            if (ycVar != null) {
                ycVar.setHandlesColor(eve.u0(eve.gg, this.q0));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
