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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vk1 extends hua implements vxb {
    public static vk1 t1;
    public static HashMap u1;
    public final o61 A0;
    public int B0;
    public final u1 C0;
    public TL_stars.StarsAmount D0;
    public final jo E0;
    public final jo F0;
    public final kk1 G0;
    public final ip2[] H0;
    public final LinearLayout I0;
    public final o61 J0;
    public final fu0 K0;
    public boolean L0;
    public boolean M0;
    public long N0;
    public final gu0 O0;
    public e41 P0;
    public boolean Q0;
    public int R0;
    public Runnable S0;
    public final pz8 T0;
    public int U0;
    public int V0;
    public int W0;
    public final wjc X0;
    public final FrameLayout Y0;
    public DecimalFormat Z0;
    public final rk1 a1;
    public final boolean b1;
    public final boolean c1;
    public final l45 d1;
    public SpannableStringBuilder e1;
    public final ak1 f1;
    public double g1;
    public double h1;
    public a i1;
    public boolean j1;
    public boolean k1;
    public ebb l1;
    public final sbb m0;
    public ebb m1;
    public final yxb n0;
    public ebb n1;
    public final int o0;
    public boolean o1;
    public final long p0;
    public final sk1 p1;
    public TL_stories.TL_premium_boostsStatus q0;
    public final sk1 q1;
    public int r0;
    public final sk1 r1;
    public final SpannableStringBuilder s0;
    public final zj1 s1;
    public final SpannableStringBuilder t0;
    public final SpannableStringBuilder u0;
    public final SpannableStringBuilder v0;
    public final u1 w0;
    public final RelativeSizeSpan x0;
    public final jo y0;
    public final jo z0;

    public vk1(Activity activity, sbb sbbVar, int i, long j, yxb yxbVar, l45 l45Var, boolean z, boolean z2) {
        super(activity);
        this.D0 = TL_stars.StarsAmount.ofStars(0L);
        this.H0 = new ip2[1];
        this.L0 = false;
        this.M0 = true;
        this.Q0 = true;
        this.R0 = -1;
        this.j1 = false;
        this.k1 = false;
        this.o1 = false;
        String M0 = hi6.M0(2131748095, null);
        sk1 sk1Var = new sk1();
        sk1Var.a = false;
        sk1Var.b = "TON";
        sk1Var.h = "XTR";
        sk1Var.c = M0;
        this.p1 = sk1Var;
        String M02 = hi6.M0(2131748094, null);
        sk1 sk1Var2 = new sk1();
        sk1Var2.a = false;
        sk1Var2.b = "TON";
        sk1Var2.h = "XTR";
        sk1Var2.c = M02;
        this.q1 = sk1Var2;
        String M03 = hi6.M0(2131748093, null);
        sk1 sk1Var3 = new sk1();
        sk1Var3.a = false;
        sk1Var3.b = "TON";
        sk1Var3.h = "XTR";
        sk1Var3.c = M03;
        this.r1 = sk1Var3;
        this.s1 = new zj1(this, (byte) 7);
        this.d1 = l45Var;
        this.b1 = z;
        this.c1 = z2;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        this.Z0 = decimalFormat;
        decimalFormat.setMinimumFractionDigits(2);
        this.Z0.setMaximumFractionDigits(12);
        this.Z0.setGroupingUsed(false);
        this.m0 = sbbVar;
        this.n0 = yxbVar;
        this.o0 = i;
        this.p0 = j;
        long j2 = -j;
        TLRPC.Chat M04 = lj7.s1(i).M0(Long.valueOf(j2));
        if (M04 != null) {
            this.r0 = M04.level;
        }
        lj7.s1(i).G0().a(j, new ah2(this, (byte) 15));
        I(false);
        if (z) {
            TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
            tL_payments_getStarsRevenueStats.dark = cyb.I.o();
            tL_payments_getStarsRevenueStats.ton = true;
            tL_payments_getStarsRevenueStats.peer = lj7.s1(i).j1(j);
            TLRPC.ChatFull N0 = lj7.s1(i).N0(j2);
            if (N0 != null) {
                boolean z3 = N0.restricted_sponsored;
                this.j1 = z3;
                this.k1 = z3;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new dk1(this, (byte) 1), null, null, 0, ConnectionsManager.DEFAULT_DATACENTER_ID, 1, true);
        }
        TLRPC.Chat M05 = lj7.s1(i).M0(Long.valueOf(j2));
        byte b = 3;
        this.s0 = bm.G2(bm.Q2(hi6.a0(null, null, 2131748110, 50), -1, 3, new xw0(sbbVar, activity, yxbVar, (byte) 20), yxbVar), true);
        this.t0 = bm.G2(bm.Q2(hi6.M0(lj7.s1(i).n4.c3.f ? 2131748116 : 2131748114, null), -1, 3, new zj1(this, (byte) 0), null), true);
        byte b2 = 1;
        this.u0 = bm.G2(bm.Q2(hi6.M0(z2 ? z ? 2131748090 : 2131748092 : 2131748088, null), -1, 3, new ak1(this, z2 ? z ? 2131748089 : 2131748091 : 2131748087, (byte) 0), yxbVar), true);
        this.v0 = bm.G2(bm.Q2(hi6.M0(bf2.V(M05) ? 2131748083 : 2131748082, null), -1, 0, new zj1(this, b2), null), true);
        setCommonInsetsManagedExternally(true);
        setGeometry(new xi9(this));
        this.T0 = new pz8((byte) 9, activity, this);
        rk1 rk1Var = new rk1(this, activity, i, j, sbbVar.getClassGuid(), new zj1(this, (byte) 2), yxbVar);
        this.a1 = rk1Var;
        u1 u1Var = new u1(b, activity, false);
        this.w0 = u1Var;
        u1Var.setOrientation(1);
        int i2 = cyb.X5;
        ezb.h(i2, yxbVar, u1Var);
        u1Var.setPadding(0, 0, 0, bm.M(17.0f));
        jo joVar = new jo(activity, false, true, true);
        this.y0 = joVar;
        joVar.setTypeface(bm.o());
        int i3 = cyb.A6;
        ezb.U(joVar, i3, yxbVar);
        joVar.setTextSize(bm.M(32.0f));
        joVar.setGravity(17);
        this.x0 = new RelativeSizeSpan(0.6770833f);
        u1Var.addView(joVar, h3f.t(-1, 38, 49, 22, 15, 22, 0));
        jo joVar2 = new jo(activity, true, true, true);
        this.z0 = joVar2;
        joVar2.setGravity(17);
        int i4 = cyb.s6;
        ezb.U(joVar2, i4, yxbVar);
        joVar2.setTextSize(bm.M(14.0f));
        u1Var.addView(joVar2, h3f.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        o61 o61Var = new o61(yxbVar, activity, true);
        o61Var.setRoundRadius(24);
        this.A0 = o61Var;
        o61Var.setEnabled(lj7.s1(i).n4.c3.f);
        o61Var.i(hi6.M0(2131748062, null), false, true);
        o61Var.setVisibility(8);
        o61Var.setOnClickListener(new fd1((Object) this, (Object) sbbVar, (byte) 3));
        u1Var.addView(o61Var, h3f.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        u1 u1Var2 = new u1((byte) 4, activity, false);
        this.C0 = u1Var2;
        u1Var2.setOrientation(1);
        ezb.h(i2, yxbVar, u1Var2);
        u1Var2.setPadding(0, 0, 0, bm.M(17.0f));
        jo joVar3 = new jo(activity, false, true, true);
        this.E0 = joVar3;
        joVar3.setTypeface(bm.o());
        ezb.U(joVar3, i3, yxbVar);
        joVar3.setTextSize(bm.M(32.0f));
        joVar3.setGravity(17);
        new RelativeSizeSpan(0.6770833f);
        u1Var2.addView(joVar3, h3f.t(-1, 38, 49, 22, 15, 22, 0));
        jo joVar4 = new jo(activity, true, true, true);
        this.F0 = joVar4;
        joVar4.setGravity(17);
        ezb.U(joVar4, i4, yxbVar);
        joVar4.setTextSize(bm.M(14.0f));
        u1Var2.addView(joVar4, h3f.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        byte b3 = 1;
        fu0 fu0Var = new fu0(b3, activity, this);
        this.K0 = fu0Var;
        fu0Var.setVisibility(8);
        fu0Var.setText(hi6.M0(2131752928, null));
        fu0Var.setLeftPadding(bm.M(36.0f));
        gu0 gu0Var = new gu0(activity, b3);
        this.O0 = gu0Var;
        gu0Var.setFocusable(false);
        ezb.X(gu0Var, i3, yxbVar);
        gu0Var.setCursorSize(bm.M(20.0f));
        gu0Var.setCursorWidth(1.5f);
        gu0Var.setBackground(null);
        gu0Var.setTextSize(1, 18.0f);
        gu0Var.setMaxLines(1);
        int M = bm.M(16.0f);
        gu0Var.setPadding(bm.M(6.0f), M, M, M);
        gu0Var.setInputType(2);
        gu0Var.setTypeface(Typeface.DEFAULT);
        ezb.C(gu0Var, cyb.fg, yxbVar);
        ezb.l(gu0Var, 36, cyb.gg, yxbVar);
        gu0Var.setGravity(hi6.a0 ? 5 : 3);
        gu0Var.setOnFocusChangeListener(new cu0(this, (byte) 1));
        gu0Var.addTextChangedListener(new jk1(this));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout.addView(imageView, h3f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(gu0Var, h3f.p(-1, -2, 1.0f, rv7.D1));
        fu0Var.e(gu0Var);
        fu0Var.addView(linearLayout, h3f.e(-1, -2, 48));
        u1Var2.addView(fu0Var, h3f.t(-1, -2, 1, 18, 14, 18, 2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        this.I0 = linearLayout2;
        linearLayout2.setOrientation(0);
        kk1 kk1Var = new kk1(yxbVar, activity, true);
        kk1Var.setRoundRadius(24);
        this.G0 = kk1Var;
        kk1Var.setEnabled(false);
        kk1Var.i(hi6.G(0, "MonetizationStarsWithdraw", new Object[0]), false, true);
        kk1Var.setVisibility(0);
        kk1Var.setOnClickListener(new ue((Object) this, i, (Object) sbbVar, (byte) 1));
        o61 o61Var2 = new o61(yxbVar, activity, true);
        o61Var2.setRoundRadius(24);
        this.J0 = o61Var2;
        o61Var2.setEnabled(false);
        o61Var2.i(hi6.M0(2131748085, null), false, true);
        o61Var2.setOnClickListener(new di(this, i, j, activity));
        linearLayout2.addView(kk1Var, h3f.p(-1, 48, 1.0f, rv7.D1));
        if (bf2.V(M05)) {
            linearLayout2.addView(new Space(activity), h3f.p(8, 48, 0.0f, rv7.D1));
            linearLayout2.addView(o61Var2, h3f.p(-1, 48, 1.0f, rv7.D1));
        }
        u1Var2.addView(linearLayout2, h3f.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        gu0Var.setOnEditorActionListener(new cg(this, sbbVar, (byte) 1));
        this.f1 = new ak1(this, i, (byte) 2);
        wjc wjcVar = new wjc(sbbVar, new c(this, (byte) 24), new yj1(this), new ao0(this, (byte) 22));
        this.X0 = wjcVar;
        wh2 wh2Var = new wh2((Object) this, (byte) 5);
        wjcVar.g3 = wh2Var;
        wjcVar.setLayoutManager(wh2Var);
        wjcVar.setClipToPadding(false);
        wjcVar.y1();
        wjcVar.setCaptureSectionsDecoratorAllowed(true);
        wjcVar.h3.r = false;
        v(wjcVar, new yj1(this));
        y(rk1Var, rk1Var.b, new ao0((byte) 21));
        z(rk1Var.d);
        rk1Var.d.setLayoutParams(h3f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        if (l45Var != null) {
            l45Var.b(wjcVar);
        }
        LinearLayout k = zu2.k(activity, 1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.Y0 = frameLayout;
        ezb.h(cyb.U6, yxbVar, frameLayout);
        frameLayout.addView(k, h3f.e(-2, -2, 17));
        gb9 gb9Var = new gb9(activity);
        gb9Var.setAutoRepeat(true);
        gb9Var.f(R.raw.statistic_preload, rv7.E1, rv7.E1, null);
        gb9Var.d();
        TextView textView = new TextView(activity);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        int i5 = cyb.xj;
        ezb.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(hi6.M0(2131748495, "LoadingStats"));
        textView.setGravity(1);
        TextView textView2 = new TextView(activity);
        textView2.setTextSize(1, 15.0f);
        int i6 = cyb.yj;
        ezb.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(hi6.M0(2131748494, null));
        textView2.setGravity(1);
        k.addView(gb9Var, h3f.t(rv7.E1, rv7.E1, 1, 0, 0, 0, 20));
        k.addView(textView, h3f.t(-2, -2, 1, 0, 0, 0, 10));
        k.addView(textView2, h3f.r(-2, -2, 1));
        addView(frameLayout, h3f.e(-1, -1, rv7.D1));
    }

    public static vy0 J(yxb yxbVar, Context context, boolean z) {
        vy0 g = ps9.g(1, yxbVar, context, false);
        LinearLayout i = ps9.i(context, 1);
        i.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
        gb9 gb9Var = new gb9(context);
        gb9Var.setScaleType(ImageView.ScaleType.CENTER);
        gb9Var.setImageResource(R.drawable.large_monetize);
        gb9Var.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        int M = bm.M(80.0f);
        int i2 = cyb.xi;
        ShapeDrawable H = cyb.H(M, cyb.u0(i2, yxbVar));
        azb M2 = ezb.M(i2);
        gb9Var.setBackground(H);
        ezb.j(gb9Var, H, M2, null, yxbVar);
        i.addView(gb9Var, h3f.t(80, 80, 1, 0, 16, 0, 16));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        zu2.r(textView, 1, 20.0f);
        int i3 = cyb.A6;
        ezb.X(textView, i3, yxbVar);
        textView.setText(hi6.M0(z ? 2131753013 : 2131748100, null));
        i.addView(textView, h3f.k(8.0f, 0.0f, 8.0f, 25.0f, -1, -2));
        i.addView(new b6(context, R.drawable.msg_channel, hi6.M0(z ? 2131753022 : 2131748109, null), hi6.M0(z ? 2131753021 : 2131748108, null), yxbVar), h3f.t(-1, -2, 49, 8, 0, 8, 16));
        i.addView(new b6(context, R.drawable.menu_feature_split, hi6.M0(z ? 2131753020 : 2131748107, null), hi6.M0(z ? 2131753019 : 2131748106, null), yxbVar), h3f.t(-1, -2, 49, 8, 0, 8, 16));
        i.addView(new b6(context, R.drawable.menu_feature_withdrawals, hi6.M0(z ? 2131753018 : 2131748105, null), hi6.M0(z ? 2131753017 : 2131748104, null), yxbVar), h3f.t(-1, -2, 49, 8, 0, 8, 16));
        View view = new View(context);
        ezb.h(cyb.X6, yxbVar, view);
        i.addView(view, h3f.n(1.0f / bm.p, -1, 55, 12, 0, 12, 0));
        an anVar = new an(context);
        anVar.setGravity(17);
        anVar.setTextSize(1, 20.0f);
        anVar.setTypeface(bm.o());
        ezb.X(anVar, i3, yxbVar);
        SpannableString spannableString = new SpannableString("💎");
        ip2 ip2Var = new ip2(R.drawable.mini_gram_72, 0);
        ip2Var.d = false;
        ip2Var.I = 0.9f;
        ip2Var.J = 0.9f;
        ip2Var.b(anVar.getPaint().getFontMetricsInt());
        ip2Var.H = 0.9f;
        spannableString.setSpan(ip2Var, 0, spannableString.length(), 33);
        anVar.setText(bm.J2(hi6.M0(z ? 2131753014 : 2131748101, null), spannableString, "💎"));
        i.addView(anVar, h3f.k(8.0f, 20.0f, 8.0f, 0.0f, -1, -2));
        fd6 fd6Var = new fd6(context, yxbVar);
        fd6Var.setGravity(17);
        fd6Var.setTextSize(1, 14.0f);
        ezb.X(fd6Var, i3, yxbVar);
        ezb.G(fd6Var, cyb.Rc, yxbVar);
        fd6Var.setText(bm.a4(bm.V2(hi6.M0(z ? 2131753015 : 2131748102, null)), new clc((byte) 8, context, z)));
        i.addView(fd6Var, h3f.k(28.0f, 9.0f, 28.0f, 0.0f, -1, -2));
        o61 i4 = j4c.i(24, yxbVar, context, true);
        i4.i(hi6.M0(2131749269, null), false, true);
        i4.setOnClickListener(new lh(g, (byte) 2));
        i.addView(i4, h3f.t(-1, 48, 55, 10, 25, 10, 14));
        g.N = i;
        return g;
    }

    public static SpannableStringBuilder L(CharSequence charSequence, TextPaint textPaint, float f, float f2, boolean z) {
        if (u1 == null) {
            u1 = new HashMap();
        }
        int i = ((textPaint.getFontMetricsInt().bottom * (z ? 1 : -1)) * ((int) (f * 100.0f))) - ((int) (100.0f * f2));
        SpannableString spannableString = (SpannableString) u1.get(Integer.valueOf(i));
        if (spannableString == null) {
            spannableString = new SpannableString("T");
            if (z) {
                ip2 ip2Var = new ip2(R.drawable.mini_gram_72, 0);
                ip2Var.d = false;
                ip2Var.I = f;
                ip2Var.J = f;
                ip2Var.a(cyb.i6);
                ip2Var.b(textPaint.getFontMetricsInt());
                ip2Var.H = 0.9f;
                spannableString.setSpan(ip2Var, 0, spannableString.length(), 33);
            } else {
                ip2 ip2Var2 = new ip2(R.drawable.mini_gram_16, 0);
                ip2Var2.d = false;
                ip2Var2.I = f;
                ip2Var2.J = f;
                ip2Var2.s = f2;
                ip2Var2.H = 0.95f;
                spannableString.setSpan(ip2Var2, 0, spannableString.length(), 33);
            }
            u1.put(Integer.valueOf(i), spannableString);
        }
        return bm.L2(charSequence, spannableString, "TON");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void N(Context context, int i, TL_stats.BroadcastRevenueTransaction broadcastRevenueTransaction, long j, yxb yxbVar) {
        long j2;
        String M0;
        long j3;
        long j4;
        long j5;
        char c;
        boolean z;
        boolean z2;
        String r;
        TLRPC.User user;
        vy0 g = ps9.g(1, yxbVar, context, false);
        LinearLayout i2 = ps9.i(context, 1);
        boolean z3 = broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionWithdrawal;
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            M0 = hi6.M0(2131748072, null);
            j2 = 0;
            j3 = tL_broadcastRevenueTransactionWithdrawal.date;
            j4 = tL_broadcastRevenueTransactionWithdrawal.amount;
            boolean z4 = tL_broadcastRevenueTransactionWithdrawal.pending;
            z2 = tL_broadcastRevenueTransactionWithdrawal.failed;
            z = z4;
            j5 = 0;
            c = 65535;
        } else {
            j2 = 0;
            if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds) {
                TL_stats.TL_broadcastRevenueTransactionProceeds tL_broadcastRevenueTransactionProceeds = (TL_stats.TL_broadcastRevenueTransactionProceeds) broadcastRevenueTransaction;
                M0 = hi6.M0(2131748074, null);
                j3 = tL_broadcastRevenueTransactionProceeds.from_date;
                j5 = tL_broadcastRevenueTransactionProceeds.to_date;
                j4 = tL_broadcastRevenueTransactionProceeds.amount;
            } else {
                if (!(broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionRefund)) {
                    return;
                }
                TL_stats.TL_broadcastRevenueTransactionRefund tL_broadcastRevenueTransactionRefund = (TL_stats.TL_broadcastRevenueTransactionRefund) broadcastRevenueTransaction;
                M0 = hi6.M0(2131748073, null);
                j3 = tL_broadcastRevenueTransactionRefund.from_date;
                j4 = tL_broadcastRevenueTransactionRefund.amount;
                j5 = 0;
            }
            c = 1;
            z = false;
            z2 = false;
        }
        long j6 = j4;
        DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
        decimalFormatSymbols.setDecimalSeparator('.');
        DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
        decimalFormat.setMinimumFractionDigits(2);
        decimalFormat.setMaximumFractionDigits(12);
        decimalFormat.setGroupingUsed(false);
        TextView textView = new TextView(context);
        textView.setGravity(17);
        ct8.w(textView, 1, 18.0f);
        ezb.X(textView, c < 0 ? cyb.k7 : cyb.f8, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) (c < 0 ? "-" : "+"));
        long j7 = j3;
        spannableStringBuilder.append((CharSequence) decimalFormat.format(Math.round((Math.abs(j6) / 1.0E9d) * 100000.0d) / 100000.0d));
        spannableStringBuilder.append((CharSequence) " TON");
        int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(new RelativeSizeSpan(1.3333334f), 0, indexOf, 33);
        }
        textView.setText(spannableStringBuilder);
        i2.addView(textView, h3f.t(-1, -2, 49, 0, 24, 0, 6));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        ezb.X(textView2, cyb.s6, yxbVar);
        if (z) {
            textView2.setText(hi6.M0(2131748069, null));
        } else if (j7 == j2) {
            textView2.setText(hi6.Q(j5));
        } else if (j5 == j2) {
            textView2.setText(hi6.Q(j7));
        } else {
            textView2.setText(hi6.Q(j7) + " - " + hi6.Q(j5));
        }
        byte b = 3;
        if (z2) {
            ezb.X(textView2, cyb.k7, yxbVar);
            textView2.setText(TextUtils.concat(textView2.getText(), " — ", hi6.M0(2131748070, null)));
        }
        i2.addView(textView2, h3f.t(-1, -2, 49, 0, 0, 0, 0));
        TextView textView3 = new TextView(context);
        textView3.setGravity(17);
        ct8.w(textView3, 1, 14.0f);
        ezb.X(textView3, cyb.A6, yxbVar);
        textView3.setText(M0);
        i2.addView(textView3, h3f.t(-1, -2, 49, 0, 27, 0, 0));
        if (broadcastRevenueTransaction instanceof TL_stats.TL_broadcastRevenueTransactionProceeds) {
            FrameLayout frameLayout = new FrameLayout(context);
            int M = bm.M(28.0f);
            int M2 = bm.M(28.0f);
            int i3 = cyb.Li;
            ShapeDrawable Z = cyb.Z(M, M2, cyb.u0(i3, yxbVar));
            azb M3 = ezb.M(i3);
            frameLayout.setBackground(Z);
            ezb.j(frameLayout, Z, M3, null, yxbVar);
            if (j < j2) {
                TLRPC.Chat M02 = lj7.s1(i).M0(Long.valueOf(-j));
                if (M02 == 0) {
                    r = "";
                    user = M02;
                } else {
                    r = M02.title;
                    user = M02;
                }
            } else {
                TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(j));
                r = rlc.r(X1);
                user = X1;
            }
            mf0 mf0Var = new mf0(context);
            mf0Var.setRoundRadius(bm.M(28.0f));
            ad0 ad0Var = new ad0((yxb) null);
            ad0Var.k(user);
            mf0Var.g(user, ad0Var);
            frameLayout.addView(mf0Var, h3f.e(28, 28, 51));
            TextView textView4 = new TextView(context);
            ezb.X(textView4, cyb.d5, yxbVar);
            textView4.setTextSize(1, 13.0f);
            textView4.setSingleLine();
            textView4.setText(r);
            frameLayout.addView(textView4, h3f.d(-2, -2.0f, 19, 37.0f, 0.0f, 10.0f, 0.0f));
            i2.addView(frameLayout, h3f.t(-2, 28, 1, 42, 10, 42, 0));
        }
        o61 i4 = j4c.i(24, yxbVar, context, true);
        if (z3) {
            TL_stats.TL_broadcastRevenueTransactionWithdrawal tL_broadcastRevenueTransactionWithdrawal2 = (TL_stats.TL_broadcastRevenueTransactionWithdrawal) broadcastRevenueTransaction;
            if ((tL_broadcastRevenueTransactionWithdrawal2.flags & 2) != 0) {
                i4.i(hi6.M0(2131748071, null), false, true);
                i4.setOnClickListener(new fd1((Object) context, (Object) tL_broadcastRevenueTransactionWithdrawal2, (byte) 4));
                i2.addView(i4, h3f.t(-1, 48, 55, 18, 30, 18, 14));
                g.N = i2;
                g.show();
            }
        }
        i4.i(hi6.M0(2131747473, null), false, true);
        i4.setOnClickListener(new lh(g, b));
        i2.addView(i4, h3f.t(-1, 48, 55, 18, 30, 18, 14));
        g.N = i2;
        g.show();
    }

    public final void E(TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats) {
        FrameLayout frameLayout;
        am1 am1Var;
        ArrayList arrayList;
        boolean z = this.n1 == null;
        this.h1 = tL_payments_starsRevenueStats.usd_rate;
        ebb h0 = sbb.h0(tL_payments_starsRevenueStats.revenue_graph, hi6.M0(2131748111, null), 2, false);
        this.n1 = h0;
        if (h0 != null && (am1Var = h0.d) != null && (arrayList = am1Var.d) != null && !arrayList.isEmpty() && this.n1.d.d.get(0) != null) {
            ((zl1) this.n1.d.d.get(0)).g = cyb.Tj;
            this.n1.d.h = (float) ((1.0d / this.h1) / 100.0d);
        }
        M(false, tL_payments_starsRevenueStats.status);
        if (!this.b1 && (frameLayout = this.Y0) != null) {
            frameLayout.animate().alpha(0.0f).setDuration(380L).setInterpolator(f73.h).withEndAction(new zj1(this, (byte) 6)).start();
        }
        wjc wjcVar = this.X0;
        if (wjcVar != null) {
            wjcVar.h3.O(!z);
            if (z) {
                wjcVar.A0(0);
            }
        }
    }

    public final void F() {
        if (isAttachedToWindow() && this.b1 && this.o1 && lj7.e1().getBoolean("monetizationadshint", true)) {
            this.m0.showDialog(J(this.n0, getContext(), false));
            lj7.e1().edit().putBoolean("monetizationadshint", false).apply();
        }
    }

    public final void G(boolean z, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.TL_payments_getStarsRevenueWithdrawalUrl tL_payments_getStarsRevenueWithdrawalUrl;
        sbb sbbVar = this.m0;
        if (sbbVar != null) {
            Activity parentActivity = sbbVar.getParentActivity();
            int i = this.o0;
            TLRPC.User f = dlc.h(i).f();
            if (parentActivity == null || f == null) {
                return;
            }
            long j = this.p0;
            if (z) {
                tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                tL_payments_getStarsRevenueWithdrawalUrl.ton = false;
                tL_payments_getStarsRevenueWithdrawalUrl.peer = lj7.s1(i).j1(j);
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP = tL_inputCheckPasswordSRP;
                if (tL_inputCheckPasswordSRP == null) {
                    inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
                }
                tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
                tL_payments_getStarsRevenueWithdrawalUrl.flags |= 2;
                tL_payments_getStarsRevenueWithdrawalUrl.amount = this.N0;
            } else {
                tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
                tL_payments_getStarsRevenueWithdrawalUrl.ton = true;
                tL_payments_getStarsRevenueWithdrawalUrl.peer = lj7.s1(i).j1(j);
                TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP2 = tL_inputCheckPasswordSRP;
                if (tL_inputCheckPasswordSRP == null) {
                    inputCheckPasswordSRP2 = new TLRPC.TL_inputCheckPasswordEmpty();
                }
                tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP2;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueWithdrawalUrl, new ek1((Object) this, (Object) twoStepVerificationActivity, (Object) parentActivity, z, (byte) 0));
        }
    }

    public final boolean H(float f, float f2) {
        return this.Y0.getVisibility() != 0 && c() && f >= 0.0f && f < ((float) getWidth()) && f2 >= getTabsTop() && f2 < ((float) getHeight());
    }

    public final void I(boolean z) {
        if (this.c1) {
            int i = this.o0;
            tu0 g = tu0.g(i);
            long j = this.p0;
            TLRPC.TL_payments_starsRevenueStats h = g.h(j, z);
            if (h != null) {
                bm.f3(new hk1(this, h, (byte) 0));
                return;
            }
            TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
            tL_payments_getStarsRevenueStats.peer = lj7.s1(i).j1(j);
            tL_payments_getStarsRevenueStats.dark = cyb.I.o();
            ConnectionsManager.getInstance(i).sendRequest(tL_payments_getStarsRevenueStats, new dk1(this, (byte) 2));
        }
    }

    public final void K() {
        rk1 rk1Var = this.a1;
        zj1 zj1Var = rk1Var.h;
        boolean[] zArr = rk1Var.x;
        boolean a = rk1Var.a();
        for (int i = 0; i < 2; i++) {
            if (!zArr[i]) {
                if (i == 1) {
                    rk1Var.r.clear();
                    rk1Var.n = "";
                } else {
                    rk1Var.s.clear();
                    rk1Var.w = "";
                }
                zArr[i] = false;
                rk1Var.c(i);
            }
        }
        if (rk1Var.a() == a || zj1Var == null) {
            return;
        }
        rk1Var.e();
        zj1Var.run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M(boolean z, TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus) {
        sk1 sk1Var;
        int i;
        int i2;
        rjc rjcVar;
        sk1 sk1Var2;
        int i3;
        vk1 vk1Var = this;
        sk1 sk1Var3 = vk1Var.r1;
        sk1 sk1Var4 = vk1Var.q1;
        jo joVar = vk1Var.z0;
        RelativeSizeSpan relativeSizeSpan = vk1Var.x0;
        jo joVar2 = vk1Var.y0;
        sk1 sk1Var5 = vk1Var.p1;
        if (!z) {
            double d = vk1Var.h1;
            if (d == 0.0d) {
                return;
            }
            sk1Var5.g = true;
            TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus.available_balance;
            sk1Var5.i = starsAmount;
            sk1Var5.j = (long) (starsAmount.amount * d * 100.0d);
            int i4 = tL_starsRevenueStatus.next_withdrawal_at;
            kk1 kk1Var = vk1Var.G0;
            if (joVar2 == null || joVar == null) {
                sk1Var = sk1Var3;
                i = 0;
            } else {
                sk1Var = sk1Var3;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(j9b.c1(false, TextUtils.concat("XTR ", j9b.I0(starsAmount, 0.8f, ' ')), 1.0f, null));
                int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder.setSpan(relativeSizeSpan, indexOf, spannableStringBuilder.length(), 33);
                }
                vk1Var.D0 = starsAmount;
                vk1Var.E0.setText(spannableStringBuilder);
                vk1Var.F0.setText("≈" + mj0.h().e((long) (vk1Var.h1 * starsAmount.amount * 100.0d), "USD"));
                vk1Var.K0.setVisibility(starsAmount.amount > 0 ? 0 : 8);
                if (vk1Var.M0) {
                    vk1Var.L0 = true;
                    long j = starsAmount.amount;
                    vk1Var.N0 = j;
                    String l = Long.toString(j);
                    gu0 gu0Var = vk1Var.O0;
                    gu0Var.setText(l);
                    gu0Var.setSelection(gu0Var.getText().length());
                    i = 0;
                    vk1Var.L0 = false;
                    kk1Var.setEnabled(vk1Var.N0 > 0);
                } else {
                    i = 0;
                }
                o61 o61Var = vk1Var.J0;
                if (o61Var != null) {
                    o61Var.setEnabled(starsAmount.amount > 0 ? 1 : i);
                }
                vk1Var.B0 = i4;
                ak1 ak1Var = vk1Var.f1;
                bm.r(ak1Var);
                ak1Var.run();
            }
            sk1Var5.f = "USD";
            sk1Var4.g = true;
            TL_stars.StarsAmount starsAmount2 = tL_starsRevenueStatus.current_balance;
            sk1Var4.i = starsAmount2;
            double d2 = starsAmount2.amount;
            double d3 = vk1Var.h1;
            sk1Var4.j = (long) (d2 * d3 * 100.0d);
            sk1Var4.f = "USD";
            sk1 sk1Var6 = sk1Var;
            sk1Var6.g = true;
            sk1Var6.i = tL_starsRevenueStatus.overall_revenue;
            sk1Var6.j = (long) (r4.amount * d3 * 100.0d);
            sk1Var6.f = "USD";
            vk1Var.o1 = true;
            LinearLayout linearLayout = vk1Var.I0;
            if (linearLayout != null) {
                linearLayout.setVisibility(tL_starsRevenueStatus.withdrawal_enabled ? i : 8);
            }
            if (kk1Var != null) {
                if (tL_starsRevenueStatus.available_balance.amount <= 0) {
                    boolean z2 = o21.a;
                    i2 = 8;
                } else {
                    i2 = i;
                }
                kk1Var.setVisibility(i2);
            }
        } else {
            if (!vk1Var.b1) {
                return;
            }
            sk1Var5.a = true;
            long j2 = tL_starsRevenueStatus.available_balance.amount;
            sk1Var5.d = j2;
            double d4 = j2 / 1.0E9d;
            long j3 = (long) (vk1Var.g1 * d4 * 100.0d);
            sk1Var5.e = j3;
            if (vk1Var.Z0 == null) {
                DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                decimalFormatSymbols.setDecimalSeparator('.');
                sk1Var2 = sk1Var3;
                DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                vk1Var.Z0 = decimalFormat;
                decimalFormat.setMinimumFractionDigits(2);
                i3 = 6;
                vk1Var.Z0.setMaximumFractionDigits(6);
                vk1Var.Z0.setGroupingUsed(false);
            } else {
                sk1Var2 = sk1Var3;
                i3 = 6;
            }
            DecimalFormat decimalFormat2 = vk1Var.Z0;
            if (d4 > 1.5d) {
                i3 = 2;
            }
            decimalFormat2.setMaximumFractionDigits(i3);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(L("TON " + vk1Var.Z0.format(d4), joVar2.getPaint(), 0.9f, 0.0f, true));
            int indexOf2 = TextUtils.indexOf(spannableStringBuilder2, ".");
            if (indexOf2 >= 0) {
                spannableStringBuilder2.setSpan(relativeSizeSpan, indexOf2, spannableStringBuilder2.length(), 33);
            }
            joVar2.setText(spannableStringBuilder2);
            joVar.setText("≈" + mj0.h().e(j3, "USD"));
            sk1Var5.f = "USD";
            sk1Var4.a = true;
            long j4 = tL_starsRevenueStatus.current_balance.amount;
            sk1Var4.d = j4;
            vk1Var = this;
            double d5 = vk1Var.g1;
            sk1Var4.e = (long) ((j4 / 1.0E9d) * d5 * 100.0d);
            sk1Var4.f = "USD";
            sk1 sk1Var7 = sk1Var2;
            sk1Var7.a = true;
            long j5 = tL_starsRevenueStatus.overall_revenue.amount;
            sk1Var7.d = j5;
            sk1Var7.e = (long) ((j5 / 1.0E9d) * d5 * 100.0d);
            sk1Var7.f = "USD";
            vk1Var.o1 = true;
            vk1Var.A0.setVisibility((tL_starsRevenueStatus.available_balance.amount <= 0 || !tL_starsRevenueStatus.withdrawal_enabled) ? 8 : 0);
        }
        wjc wjcVar = vk1Var.X0;
        if (wjcVar == null || (rjcVar = wjcVar.h3) == null) {
            return;
        }
        rjcVar.O(true);
    }

    public View getTransactionTabs() {
        return this.a1.d;
    }

    @Override // hua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        t1 = this;
        super.onAttachedToWindow();
        F();
    }

    @Override // hua, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        t1 = null;
        super.onDetachedFromWindow();
        a aVar = this.i1;
        if (aVar != null) {
            aVar.setCastShadows(true);
        }
    }

    public void setActionBar(a aVar) {
        this.i1 = aVar;
    }

    public void setTabsPinnedChangedListener(Runnable runnable) {
        this.S0 = runnable;
    }

    @Override // vxb
    public final void updateColors() {
        try {
            gu0 gu0Var = this.O0;
            if (gu0Var != null) {
                gu0Var.setHandlesColor(cyb.u0(cyb.gg, this.n0));
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
