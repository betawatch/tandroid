// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tlgen.TLMethod_account_getPassword;
import org.telegram.tlgen.TLMethod_payments_getStarsRevenueAdsAccountUrl;
import org.telegram.tlgen.TLMethod_payments_getStarsRevenueWithdrawalUrl;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wv0 extends e implements f38 {
    public final mm1 H;
    public final mm1 I;
    public final mm1 J;
    public final mm1 K;
    public final mm1 L;
    public final mm1 M;
    public final SpannableStringBuilder N;
    public cjb O;
    public FrameLayout P;
    public FrameLayout Q;
    public z5d R;
    public boolean S;
    public int T;
    public t1 U;
    public LinearLayout V;
    public RelativeSizeSpan W;
    public kp X;
    public kp Y;
    public tv0 Z;
    public final boolean a;
    public boolean a0;
    public final long b;
    public boolean b0;
    public final boolean c;
    public long c0;
    public ec2 d;
    public ad d0;
    public yuc e;
    public xb e0;
    public s3b f;
    public f81 f0;
    public final pr2[] g0;
    public x79 h;
    public t1 h0;
    public RelativeSizeSpan i0;
    public kp j0;
    public kp k0;
    public f81 l0;
    public double m0;
    public int n;
    public w51 n0;
    public SpannableStringBuilder o0;
    public SpannableStringBuilder p0;
    public SpannableStringBuilder q0;
    public View r;
    public boolean r0;
    public fp0 s;
    public ykb s0;
    public ykb t0;
    public DecimalFormat u0;
    public SpannableStringBuilder v0;
    public TLRPC.TL_payments_starsRevenueStats w;
    public final jv0 w0;
    public TLRPC.TL_starsRevenueStatus x;
    public final int x0;
    public ykb y;

    /* JADX WARN: Multi-variable type inference failed */
    public wv0(int i, long j) {
        super(null);
        this.n = -1;
        this.H = mm1.a("XTR", xo6.M0(2131752904, null));
        this.I = mm1.a("XTR", xo6.M0(2131752902, null));
        this.J = mm1.a("XTR", xo6.M0(2131752901, null));
        this.K = mm1.a("TON", xo6.M0(2131752979, null));
        this.L = mm1.a("TON", xo6.M0(2131752978, null));
        this.M = mm1.a("TON", xo6.M0(2131752977, null));
        this.a0 = false;
        this.b0 = true;
        this.g0 = new pr2[1];
        this.w0 = new jv0(this, (byte) 0);
        this.x0 = -1;
        this.a = i;
        this.b = j;
        boolean z = j == getUserConfig().e();
        this.c = z;
        if (i == 0) {
            gw0.g(this.currentAccount).r(j);
            if (!z) {
                gw0.g(this.currentAccount).l(j);
            }
        } else if (i == 1) {
            gw0 g = gw0.g(this.currentAccount);
            Long l = (Long) g.d.get(Long.valueOf(j));
            g.j(j, l == null || System.currentTimeMillis() - l.longValue() > 30000);
        }
        this.N = cn.H2(cn.R2(z ? xo6.H(',', "SelfStarsWithdrawInfo", (int) getMessagesController().r4.F2.f()) : xo6.M0(2131752900, null), -1, 0, new jv0(this, (byte) 2), null), true);
    }

    public static String F0(int i) {
        int i2 = i / 86400;
        int i3 = i - (86400 * i2);
        int i4 = i3 / 3600;
        int i5 = i3 - (i4 * 3600);
        int i6 = i5 / 60;
        int i7 = i5 - (i6 * 60);
        if (i2 == 0) {
            return i4 == 0 ? String.format(Locale.ENGLISH, "%02d:%02d", Integer.valueOf(i6), Integer.valueOf(i7)) : String.format(Locale.ENGLISH, "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i6), Integer.valueOf(i7));
        }
        Locale locale = Locale.ENGLISH;
        return xo6.a0(null, null, 2131746884, String.format(locale, "%02d", Integer.valueOf(i2)), String.format(locale, "%02d", Integer.valueOf(i4)), String.format(locale, "%02d", Integer.valueOf(i6)));
    }

    public final void A0() {
        showDialog(pm1.J(this.resourceProvider, getParentActivity(), true));
    }

    public final void B0(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        int i;
        if (tL_error == null) {
            twoStepVerificationActivity.B0();
            twoStepVerificationActivity.finishFragment();
            if (tLObject instanceof TL_stats.TL_broadcastRevenueWithdrawalUrl) {
                m31.w(getParentActivity(), ((TL_stats.TL_broadcastRevenueWithdrawalUrl) tLObject).url, false);
                return;
            } else {
                if (tLObject instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
                    this.b0 = true;
                    m31.w(getParentActivity(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject).url, false);
                    return;
                }
                return;
            }
        }
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_account_getPassword(), new wl7((byte) 1, j, this, twoStepVerificationActivity, z), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
                twoStepVerificationActivity.finishFragment();
            }
            d61.e0(tL_error);
            return;
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.B0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = xo6.M0(2131751220, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(cn.M(24.0f), cn.M(2.0f), cn.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(activity);
        int i2 = l8c.d5;
        n9c.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((xo6.a0 ? 5 : 3) | 48);
        textView.setText(cn.W2(xo6.M0(2131742207, null)));
        linearLayout.addView(textView, mgf.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, mgf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(xo6.a0 ? cn.M(11.0f) : 0, cn.M(9.0f), xo6.a0 ? 0 : cn.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        n9c.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(activity);
        n9c.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((xo6.a0 ? 5 : 3) | 48);
        textView2.setText(cn.W2(xo6.M0(2131751223, null)));
        if (xo6.a0) {
            linearLayout2.addView(textView2, mgf.o(-1, -2));
            linearLayout2.addView(imageView, mgf.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, mgf.o(-2, -2));
            linearLayout2.addView(textView2, mgf.o(-1, -2));
        }
        LinearLayout m = rl4.m(activity, 0);
        linearLayout.addView(m, mgf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(xo6.a0 ? cn.M(11.0f) : 0, cn.M(9.0f), xo6.a0 ? 0 : cn.M(11.0f), 0);
        n9c.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(activity);
        n9c.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((xo6.a0 ? 5 : 3) | 48);
        textView3.setText(cn.W2(xo6.M0(2131751222, null)));
        if (xo6.a0) {
            m.addView(textView3, mgf.o(-1, -2));
            i = 5;
            m.addView(imageView2, mgf.r(-2, -2, 5));
        } else {
            i = 5;
            m.addView(imageView2, mgf.o(-2, -2));
            m.addView(textView3, mgf.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(xo6.M0(2131751214, null), new kv0(this));
            alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        } else {
            TextView textView4 = new TextView(activity);
            n9c.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            dg9.q(textView4, (xo6.a0 ? i : 3) | 48, null, 2131751221);
            linearLayout.addView(textView4, mgf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(xo6.M0(2131747393, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(efVar);
        } else {
            showDialog(efVar);
        }
    }

    public final void C0() {
        w51.e();
        TLRPC.TL_payments_starsRevenueStats h = gw0.g(this.currentAccount).h(this.b, false);
        long j = h == null ? 0L : h.status.available_balance.amount;
        if (j < getMessagesController().r4.F2.f()) {
            this.b0 = true;
            this.c0 = j;
        } else {
            this.b0 = false;
            j = getMessagesController().r4.F2.f();
            this.c0 = j;
        }
        this.a0 = true;
        this.d0.setText(Long.toString(j));
        ad adVar = this.d0;
        adVar.setSelection(adVar.getText().length());
        this.a0 = false;
        jv0 jv0Var = this.w0;
        cn.r(jv0Var);
        jv0Var.run();
    }

    public final void D0(htc htcVar) {
        boolean J = htcVar.J(wib.class);
        Object obj = htcVar.H;
        if (J) {
            Activity parentActivity = getParentActivity();
            int i = this.currentAccount;
            h8c resourceProvider = getResourceProvider();
            djb.t1(parentActivity, true, this.b, i, (TL_stars.StarsTransaction) obj, resourceProvider);
            return;
        }
        if (obj instanceof TL_stats.BroadcastRevenueTransaction) {
            pm1.N(getParentActivity(), this.currentAccount, (TL_stats.BroadcastRevenueTransaction) htcVar.H, this.b, this.resourceProvider);
        } else if (htcVar.d == 2) {
            presentFragment(new rj1(this.b));
        }
    }

    public final void E0(TL_stars.StarsAmount starsAmount, int i) {
        if (this.X == null || this.Y == null) {
            return;
        }
        long j = (long) (this.m0 * starsAmount.amount * 100.0d);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(djb.j1(false, TextUtils.concat("XTR ", djb.P0(starsAmount, 0.8f, ' ')), 1.0f, null));
        int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(this.W, indexOf, spannableStringBuilder.length(), 33);
        }
        this.X.setText(spannableStringBuilder);
        this.Y.setText("≈" + yk0.h().e(j, "USD"));
        this.Z.setVisibility(j > 0 ? 0 : 8);
        if (this.b0) {
            this.a0 = true;
            ad adVar = this.d0;
            long j2 = starsAmount.amount;
            this.c0 = j2;
            adVar.setText(Long.toString(j2));
            ad adVar2 = this.d0;
            adVar2.setSelection(adVar2.getText().length());
            this.a0 = false;
            this.e0.setEnabled(this.c0 > 0);
        }
        this.T = i;
        jv0 jv0Var = this.w0;
        cn.r(jv0Var);
        jv0Var.run();
    }

    public final void G0() {
        View view = this.r;
        if (view == null) {
            return;
        }
        fp0 fp0Var = this.s;
        view.setTranslationY(this.f != null ? (-(1.0f - (fp0Var == null ? 0.0f : fp0Var.e))) * cn.M(44.0f) : 0.0f);
    }

    public final void H0() {
        xb xbVar = this.e0;
        if (!xbVar.h0 || xbVar.U) {
            return;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        byte b = 1;
        if (this.T > currentTime) {
            this.n0 = d61.b0(this).Q(R.raw.timer_3, 36, cn.W2(xo6.a0(null, null, 2131752895, F0(this.T - currentTime)))).j();
            return;
        }
        if (this.c0 < getMessagesController().r4.F2.f()) {
            d61.b0(this).M(getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate(), cn.R2(xo6.G((int) getMessagesController().r4.F2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new jv0(this, b), null)).j();
            return;
        }
        long j = this.c0;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        mv0 mv0Var = new mv0((Object) this, j, (Object) twoStepVerificationActivity, (byte) 0);
        twoStepVerificationActivity.c0 = (byte) 1;
        twoStepVerificationActivity.e0 = mv0Var;
        this.e0.setLoading(true);
        twoStepVerificationActivity.F0(new lv0(this, twoStepVerificationActivity, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v131, types: [android.widget.FrameLayout] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        s3b s3bVar;
        byte b = 1;
        if (this.a || !this.c) {
            s3b s3bVar2 = new s3b(context);
            this.f = s3bVar2;
            s3bVar2.setCommonInsetsManagedExternally(true);
            this.f.setGeometry(new qb5(this));
            s3b s3bVar3 = this.f;
            s3bVar3.getClass();
            this.h = new x79((byte) 9, context, s3bVar3);
            s3bVar = this.f;
        } else {
            this.f = null;
            this.h = null;
            s3bVar = new FrameLayout(context);
        }
        FrameLayout frameLayout = s3bVar;
        frameLayout.setBackgroundColor(getThemedColor(l8c.U6));
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        this.d = new ec2(context, null, false, getResourceProvider());
        TLRPC.User a2 = getMessagesController().a2(Long.valueOf(this.b));
        this.d.k(a2, true);
        this.simpleActionBar.setTitle(uwc.r(a2));
        boolean z6 = this.a;
        v4b v4bVar = this.simpleActionBar;
        if (z6) {
            v4bVar.setSubtitle(xo6.M0(2131752891, null));
        } else {
            v4bVar.setSubtitle(xo6.M0(2131752892, null));
        }
        this.simpleActionBar.setBackButtonDrawable(new ag0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 11));
        this.simpleActionBar.setBackground(null);
        cjb cjbVar = (this.a || this.f == null) ? null : new cjb(context, this.currentAccount, false, this.b, getClassGuid(), getResourceProvider(), this.f);
        this.O = cjbVar;
        if (this.a) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.P = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.P.setClipToPadding(false);
            xo9 xo9Var = new xo9(context, this.resourceProvider, this.f);
            this.R = xo9Var;
            xo9Var.setAdapter(new uv0(this, context, xo9Var));
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.Q = frameLayout3;
            frameLayout3.setPadding(cn.M(4.0f), cn.M(4.0f), cn.M(4.0f), cn.M(4.0f));
            this.Q.addView(xo9Var.m(-2, true), mgf.e(-1, 48, 48));
            this.P.addView(xo9Var, mgf.c(-1.0f, -1));
        } else if (cjbVar != null) {
            this.R = cjbVar.getViewPager();
            this.Q = this.O.getTabsContainer();
        }
        t1 t1Var = new t1(b, context, z);
        this.U = t1Var;
        t1Var.setOrientation(1);
        t1 t1Var2 = this.U;
        int i = l8c.X5;
        n9c.h(i, getResourceProvider(), t1Var2);
        this.U.setPadding(0, 0, 0, cn.M(17.0f));
        kp kpVar = new kp(context, false, true, true);
        this.X = kpVar;
        kpVar.setTypeface(cn.o());
        kp kpVar2 = this.X;
        int i2 = l8c.A6;
        n9c.U(kpVar2, i2, getResourceProvider());
        this.X.setTextSize(cn.M(32.0f));
        this.X.setGravity(17);
        this.W = new RelativeSizeSpan(0.6770833f);
        this.U.addView(this.X, mgf.t(-1, 38, 49, 22, 15, 22, 0));
        kp kpVar3 = new kp(context, true, true, true);
        this.Y = kpVar3;
        kpVar3.setGravity(17);
        kp kpVar4 = this.Y;
        int i3 = l8c.s6;
        n9c.U(kpVar4, i3, getResourceProvider());
        this.Y.setTextSize(cn.M(14.0f));
        this.U.addView(this.Y, mgf.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        tv0 tv0Var = new tv0(z5 ? 1 : 0, context, this);
        this.Z = tv0Var;
        tv0Var.setText(xo6.M0(2131752896, null));
        this.Z.setLeftPadding(cn.M(36.0f));
        ad adVar = new ad(context, b);
        this.d0 = adVar;
        adVar.setFocusable(false);
        n9c.X(this.d0, i2, getResourceProvider());
        this.d0.setCursorSize(cn.M(20.0f));
        this.d0.setCursorWidth(1.5f);
        this.d0.setBackground(null);
        this.d0.setTextSize(1, 18.0f);
        this.d0.setMaxLines(1);
        int M = cn.M(16.0f);
        this.d0.setPadding(cn.M(6.0f), M, M, M);
        this.d0.setInputType(2);
        this.d0.setTypeface(Typeface.DEFAULT);
        n9c.C(this.d0, l8c.fg, getResourceProvider());
        n9c.y(this.d0, l8c.gg, getResourceProvider());
        byte b2 = 3;
        this.d0.setGravity(xo6.a0 ? 5 : 3);
        this.d0.setOnFocusChangeListener(new qv0(this, z4 ? 1 : 0));
        this.d0.addTextChangedListener(new d7(this, b2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout.addView(imageView, mgf.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(this.d0, mgf.p(-1, -2, 1.0f, j38.D1));
        this.Z.e(this.d0);
        this.Z.addView(linearLayout, mgf.e(-1, -2, 48));
        this.d0.setOnEditorActionListener(new t6(this, b2));
        this.U.addView(this.Z, mgf.t(-1, -2, 1, 18, 14, 18, 2));
        this.Z.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.V = linearLayout2;
        linearLayout2.setOrientation(0);
        xb xbVar = new xb(context, true, getResourceProvider(), b2);
        xbVar.setRoundRadius(24);
        this.e0 = xbVar;
        xbVar.setEnabled(pq7.v1(this.currentAccount).r4.i3.f);
        this.e0.i(xo6.M0(2131752912, null), false, true);
        xb xbVar2 = this.e0;
        final boolean z7 = z3 ? 1 : 0;
        xbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: sv0
            public final /* synthetic */ wv0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = z7;
                wv0 wv0Var = this.b;
                switch (b3) {
                    case 0:
                        wv0Var.H0();
                        break;
                    default:
                        wv0Var.y0(view);
                        break;
                }
            }
        });
        f81 f81Var = new f81(getResourceProvider(), context, true);
        f81Var.setRoundRadius(24);
        this.f0 = f81Var;
        f81Var.setEnabled(true);
        this.f0.i(xo6.M0(2131748005, null), false, true);
        this.f0.setOnClickListener(new s(this, context, (byte) 24));
        this.V.addView(this.e0, mgf.p(-1, 48, 1.0f, j38.D1));
        if (!this.c) {
            this.V.addView(new Space(context), mgf.p(8, 48, 0.0f, j38.D1));
            this.V.addView(this.f0, mgf.p(-1, 48, 1.0f, j38.D1));
        }
        this.U.addView(this.V, mgf.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        t1 t1Var3 = new t1((byte) 2, context, z2 ? 1 : 0);
        this.h0 = t1Var3;
        t1Var3.setOrientation(1);
        n9c.h(i, this.resourceProvider, this.h0);
        this.h0.setPadding(0, 0, 0, cn.M(17.0f));
        kp kpVar5 = new kp(context, false, true, true);
        this.j0 = kpVar5;
        kpVar5.setTypeface(cn.o());
        n9c.U(this.j0, i2, this.resourceProvider);
        this.j0.setTextSize(cn.M(32.0f));
        this.j0.setGravity(17);
        this.i0 = new RelativeSizeSpan(0.6770833f);
        this.h0.addView(this.j0, mgf.t(-1, 38, 49, 22, 15, 22, 0));
        kp kpVar6 = new kp(context, true, true, true);
        this.k0 = kpVar6;
        kpVar6.setGravity(17);
        n9c.U(this.k0, i3, this.resourceProvider);
        this.k0.setTextSize(cn.M(14.0f));
        this.h0.addView(this.k0, mgf.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        f81 f81Var2 = new f81(this.resourceProvider, context, true);
        f81Var2.setRoundRadius(24);
        this.l0 = f81Var2;
        f81Var2.setEnabled(pq7.v1(this.currentAccount).r4.i3.f);
        final byte b3 = 1;
        this.l0.i(xo6.M0(this.c ? 2131748006 : 2131747982, null), false, true);
        this.l0.setVisibility(8);
        this.l0.setOnClickListener(new View.OnClickListener(this) { // from class: sv0
            public final /* synthetic */ wv0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                wv0 wv0Var = this.b;
                switch (b32) {
                    case 0:
                        wv0Var.H0();
                        break;
                    default:
                        wv0Var.y0(view);
                        break;
                }
            }
        });
        this.h0.addView(this.l0, mgf.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        yuc yucVar = new yuc(this, new nv0(this, (byte) 1), new kv0(this), new po0(this, (byte) 7));
        this.e = yucVar;
        yucVar.z1();
        yuc yucVar2 = this.e;
        yucVar2.j3.r = false;
        yucVar2.setCaptureSectionsDecoratorAllowed(true);
        this.e.setClipToPadding(false);
        this.e.setOverScrollMode(0);
        s3b s3bVar4 = this.f;
        yuc yucVar3 = this.e;
        if (s3bVar4 != null) {
            getParentActivity();
            dk2 dk2Var = new dk2((Object) s3bVar4, (byte) 5);
            yucVar3.i3 = dk2Var;
            yucVar3.setLayoutManager(dk2Var);
            this.f.v(this.e, new kv0(this));
            this.f.y(this.a ? this.P : this.O, this.R, new kv0(this));
            FrameLayout frameLayout4 = this.Q;
            this.f.z(frameLayout4);
            frameLayout4.setLayoutParams(mgf.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        } else {
            frameLayout.addView(yucVar3, mgf.c(-1.0f, -1));
        }
        this.fragmentView = frameLayout;
        getBaseSimpleGlass().j(frameLayout, this.e, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.r = new View(getParentActivity());
        frameLayout.addView(this.r, frameLayout.indexOfChild(this.f != null ? this.Q : this.simpleActionBar), mgf.e(-1, 0, 48));
        this.r.setBackground(getBaseSimpleGlass().b(this.r));
        fp0 fp0Var = new fp0(0, new kv0(this), m93.h, 380L, false);
        this.s = fp0Var;
        s3b s3bVar5 = this.f;
        fp0Var.a(s3bVar5 != null && s3bVar5.i0, false);
        if (this.f != null) {
            getBaseSimpleGlass().o = this.f;
            cjb cjbVar2 = this.O;
            ka5 ka5Var = this.glassEngine;
            if (cjbVar2 != null) {
                cjbVar2.setGlassEngine(ka5Var);
            } else {
                ka5Var.c(this.R);
            }
            getBaseSimpleGlass().p = new yi0(this, new gf(frameLayout, (byte) 1), (byte) 2);
            View view = this.Q;
            io0 c = getBaseSimpleGlass().c.c(view, null, false);
            c.q(fie.m(this.resourceProvider));
            c.r(cn.M(9.66f));
            c.s(cn.M(18.0f));
            view.setBackground(c);
        }
        cn.F2(this.d.e);
        frameLayout.addView(this.d.e, mgf.e(42, 42, 53));
        t0();
        return this.fragmentView;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.I3 && ((Long) objArr[0]).longValue() == this.b) {
            u0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return cn.B(l8c.v0(null, l8c.X5, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        z5d z5dVar = this.R;
        if (z5dVar == null || !z5dVar.canScrollHorizontally(-1)) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        j38.f(this.currentAccount).b(this, j38.I3);
        u0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.S = true;
        j38.f(this.currentAccount).n(this, j38.I3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        t0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            ec2 ec2Var = this.d;
            if (ec2Var != null) {
                ec2Var.i(l8c.v0(null, l8c.xj, false), l8c.v0(null, l8c.yj, false));
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public final void t0() {
        if (this.e != null) {
            cn.z3(this.d.e, 0, ((a.getCurrentActionBarHeight() - cn.M(42.0f)) / 2) + this.mSystemInsets.b, cn.M(6.0f), 0);
            yuc yucVar = this.e;
            b36 b36Var = this.mSystemInsets;
            zi0.i(yucVar, b36Var.b, b36Var.d, a.getCurrentActionBarHeight(), 0);
            if (this.f != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
                this.f.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                s3b s3bVar = this.f;
                s3bVar.C();
                s3bVar.requestLayout();
                s3bVar.invalidate();
            }
            if (this.r != null) {
                int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b + (this.f != null ? cn.M(44.0f) : 0);
                ViewGroup.LayoutParams layoutParams = this.r.getLayoutParams();
                if (layoutParams.height != currentActionBarHeight) {
                    layoutParams.height = currentActionBarHeight;
                    this.r.setLayoutParams(layoutParams);
                }
                G0();
            }
        }
    }

    public final void u0() {
        un1 un1Var;
        ArrayList arrayList;
        TLRPC.TL_payments_starsRevenueStats h = gw0.g(this.currentAccount).h(this.b, false);
        if (h == this.w) {
            if ((h == null ? null : h.status) == this.x) {
                return;
            }
        }
        this.w = h;
        this.x = h == null ? null : h.status;
        if (h != null) {
            this.m0 = h.usd_rate;
            ykb n0 = llb.n0(h.revenue_graph, xo6.M0(2131752906, null), 2, false);
            this.y = n0;
            if (n0 != null && (un1Var = n0.d) != null && (arrayList = un1Var.d) != null && !arrayList.isEmpty() && this.y.d.d.get(0) != null) {
                ykb ykbVar = this.y;
                ykbVar.h = true;
                ((tn1) ykbVar.d.d.get(0)).g = l8c.hk;
                this.y.d.h = (float) ((1.0d / this.m0) / 100.0d);
            }
            TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = h.status;
            E0(tL_starsRevenueStatus.available_balance, tL_starsRevenueStatus.next_withdrawal_at);
            yuc yucVar = this.e;
            if (yucVar != null) {
                s3b s3bVar = this.f;
                boolean z = s3bVar != null && s3bVar.i0;
                yucVar.j3.O(s3bVar == null);
                if (z) {
                    this.f.a();
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0(ArrayList arrayList) {
        int i;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i2;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus2;
        this.n = -1;
        gw0 g = gw0.g(this.currentAccount);
        boolean z = this.a;
        if (!z) {
            arrayList.add(htc.h(2, this.x0, this.y));
            arrayList.add(htc.D(-1, null));
            arrayList.add(htc.b(xo6.M0(2131752905, null)));
            TLRPC.TL_payments_starsRevenueStats h = g.h(this.b, false);
            if (h != null && (tL_starsRevenueStatus2 = h.status) != null) {
                mm1 mm1Var = this.H;
                mm1Var.a = false;
                mm1Var.g = true;
                TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus2.available_balance;
                mm1Var.i = starsAmount;
                mm1Var.h = "XTR";
                mm1Var.f = "USD";
                double d = starsAmount.amount;
                double d2 = this.m0;
                mm1Var.j = (long) (d * d2 * 100.0d);
                mm1 mm1Var2 = this.I;
                mm1Var2.a = false;
                mm1Var2.g = true;
                mm1Var2.i = tL_starsRevenueStatus2.current_balance;
                mm1Var2.h = "XTR";
                mm1Var2.j = (long) (r5.amount * d2 * 100.0d);
                mm1Var2.f = "USD";
                mm1 mm1Var3 = this.J;
                mm1Var3.a = false;
                mm1Var3.g = true;
                mm1Var3.i = tL_starsRevenueStatus2.overall_revenue;
                mm1Var3.h = "XTR";
                mm1Var3.j = (long) (r5.amount * d2 * 100.0d);
                mm1Var3.f = "USD";
                E0(starsAmount, tL_starsRevenueStatus2.next_withdrawal_at);
                this.V.setVisibility(h.status.withdrawal_enabled ? 0 : 8);
            }
            arrayList.add(htc.w(this.H));
            arrayList.add(htc.w(this.I));
            arrayList.add(htc.w(this.J));
            arrayList.add(htc.D(-2, xo6.M0(this.c ? 2131745198 : 2131752903, null)));
            arrayList.add(htc.b(xo6.M0(2131752915, null)));
            arrayList.add(htc.j(1, this.U));
            arrayList.add(htc.D(-3, this.N));
            if (this.c) {
                return;
            }
            if (getMessagesController().r4.R2.f) {
                arrayList.add(bc.i(2, l8c.u0(l8c.dk, this.resourceProvider), jd2.i0(xo6.M0(2131753100, null)), xo6.M0(2131753101, null)));
                arrayList.add(htc.D(-4, null));
            }
            this.n = arrayList.size();
            arrayList.add(htc.n(this.h, -2));
            return;
        }
        if (z) {
            TLRPC.TL_payments_starsRevenueStats j = g.j(this.b, true);
            byte b = 3;
            if (!this.c) {
                SpannableStringBuilder spannableStringBuilder = this.o0;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = cn.H2(cn.R2(xo6.a0(null, null, 2131752991, 50), -1, 3, new jv0(this, b), this.resourceProvider), true);
                    this.o0 = spannableStringBuilder;
                }
                arrayList.add(htc.g(spannableStringBuilder));
            }
            ykb ykbVar = this.s0;
            if (ykbVar == null && j != null) {
                ykbVar = llb.n0(j.top_hours_graph, xo6.M0(2131752993, null), 0, false);
                this.s0 = ykbVar;
                if (ykbVar != null) {
                    ykbVar.n = true;
                }
            }
            if (ykbVar != null && !ykbVar.l) {
                arrayList.add(htc.h(5, this.x0, ykbVar));
                arrayList.add(htc.D(-1, null));
            }
            ykb ykbVar2 = this.t0;
            if (ykbVar2 != null || j == null) {
                i = 2;
            } else {
                TL_stats.StatsGraph statsGraph = j.revenue_graph;
                if (statsGraph != null) {
                    statsGraph.rate = (float) (1.0E7d / j.usd_rate);
                }
                i = 2;
                ykbVar2 = llb.n0(statsGraph, xo6.M0(2131752992, null), 2, false);
                this.t0 = ykbVar2;
            }
            if (ykbVar2 != null && !ykbVar2.l) {
                arrayList.add(htc.h(i, this.x0, ykbVar2));
                arrayList.add(htc.D(-2, null));
            }
            if (!this.r0 && j != null && (tL_starsRevenueStatus = j.status) != null) {
                double d3 = j.usd_rate;
                mm1 mm1Var4 = this.K;
                long j2 = tL_starsRevenueStatus.available_balance.amount;
                mm1Var4.d = j2;
                double d4 = j2 / 1.0E9d;
                long j3 = (long) (d4 * d3 * 100.0d);
                mm1Var4.e = j3;
                if (this.u0 == null) {
                    DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                    decimalFormatSymbols.setDecimalSeparator('.');
                    DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                    this.u0 = decimalFormat;
                    i2 = 2;
                    decimalFormat.setMinimumFractionDigits(2);
                    this.u0.setMaximumFractionDigits(6);
                    this.u0.setGroupingUsed(false);
                } else {
                    i2 = 2;
                }
                DecimalFormat decimalFormat2 = this.u0;
                if (d4 <= 1.5d) {
                    i2 = 6;
                }
                decimalFormat2.setMaximumFractionDigits(i2);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(pm1.L("TON " + this.u0.format(d4), this.j0.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder2, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder2.setSpan(this.i0, indexOf, spannableStringBuilder2.length(), 33);
                }
                this.j0.setText(spannableStringBuilder2);
                this.k0.setText("≈" + yk0.h().e(j3, "USD"));
                this.K.f = "USD";
                mm1 mm1Var5 = this.L;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = j.status;
                long j4 = tL_starsRevenueStatus3.current_balance.amount;
                mm1Var5.d = j4;
                mm1Var5.e = (long) ((j4 / 1.0E9d) * d3 * 100.0d);
                mm1Var5.f = "USD";
                mm1 mm1Var6 = this.M;
                mm1Var6.a = true;
                long j5 = tL_starsRevenueStatus3.overall_revenue.amount;
                mm1Var6.d = j5;
                mm1Var6.e = (long) ((j5 / 1.0E9d) * d3 * 100.0d);
                mm1Var6.f = "USD";
                this.r0 = true;
                this.l0.setVisibility((tL_starsRevenueStatus3.available_balance.amount <= 0 || !tL_starsRevenueStatus3.withdrawal_enabled) ? 8 : 0);
            }
            if (this.r0) {
                arrayList.add(htc.b(xo6.M0(2131752980, null)));
                arrayList.add(htc.w(this.K));
                arrayList.add(htc.w(this.L));
                arrayList.add(htc.w(this.M));
                SpannableStringBuilder spannableStringBuilder3 = this.p0;
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = cn.H2(cn.R2(xo6.M0(2131752976, null), -1, 3, new jv0(this, (byte) 4), this.resourceProvider), true);
                    this.p0 = spannableStringBuilder3;
                }
                arrayList.add(htc.D(-4, spannableStringBuilder3));
            }
            arrayList.add(htc.b(xo6.M0(2131752997, null)));
            arrayList.add(htc.k(this.h0));
            SpannableStringBuilder spannableStringBuilder4 = this.q0;
            if (spannableStringBuilder4 == null) {
                spannableStringBuilder4 = cn.H2(cn.R2(xo6.M0(pq7.v1(this.currentAccount).r4.i3.f ? 2131752996 : 2131752994, null), -1, 3, new jv0(this, (byte) 5), null), true);
                this.q0 = spannableStringBuilder4;
            }
            arrayList.add(htc.D(-5, spannableStringBuilder4));
            this.n = arrayList.size();
            arrayList.add(htc.n(this.h, -2));
        }
    }

    public final void x0(boolean z, long j, TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLMethod_payments_getStarsRevenueWithdrawalUrl tLMethod_payments_getStarsRevenueWithdrawalUrl;
        Activity parentActivity = getParentActivity();
        TLRPC.User f = hwc.h(this.currentAccount).f();
        if (parentActivity == null || f == null) {
            return;
        }
        long j2 = this.b;
        if (z) {
            tLMethod_payments_getStarsRevenueWithdrawalUrl = new TLMethod_payments_getStarsRevenueWithdrawalUrl();
            tLMethod_payments_getStarsRevenueWithdrawalUrl.ton = false;
            tLMethod_payments_getStarsRevenueWithdrawalUrl.peer = pq7.v1(this.currentAccount).m1(j2);
            if (inputCheckPasswordSRP == null) {
                inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tLMethod_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
            tLMethod_payments_getStarsRevenueWithdrawalUrl.flags |= 2;
            tLMethod_payments_getStarsRevenueWithdrawalUrl.amount = j;
        } else {
            tLMethod_payments_getStarsRevenueWithdrawalUrl = new TLMethod_payments_getStarsRevenueWithdrawalUrl();
            tLMethod_payments_getStarsRevenueWithdrawalUrl.ton = true;
            tLMethod_payments_getStarsRevenueWithdrawalUrl.peer = pq7.v1(this.currentAccount).m1(j2);
            if (inputCheckPasswordSRP == null) {
                inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tLMethod_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_payments_getStarsRevenueWithdrawalUrl, new ov0(this, twoStepVerificationActivity, parentActivity, z, j));
    }

    public final void y0(View view) {
        if (!view.isEnabled() || this.l0.U) {
            return;
        }
        if (this.c && ud5.c(this.currentAccount)) {
            ud5.g(this, this.K.d, new nv0(this, (byte) 0));
            return;
        }
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        n nVar = new n(this, twoStepVerificationActivity, (byte) 24);
        twoStepVerificationActivity.c0 = (byte) 1;
        twoStepVerificationActivity.e0 = nVar;
        this.l0.setLoading(true);
        twoStepVerificationActivity.F0(new lv0(this, twoStepVerificationActivity, (byte) 0));
    }

    public final void z0(Context context, View view) {
        if (view.isEnabled()) {
            f81 f81Var = this.f0;
            if (f81Var.U) {
                return;
            }
            f81Var.setLoading(true);
            TLMethod_payments_getStarsRevenueAdsAccountUrl tLMethod_payments_getStarsRevenueAdsAccountUrl = new TLMethod_payments_getStarsRevenueAdsAccountUrl();
            tLMethod_payments_getStarsRevenueAdsAccountUrl.peer = pq7.v1(this.currentAccount).m1(this.b);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_payments_getStarsRevenueAdsAccountUrl, new ln(this, context, (byte) 5));
        }
    }
}
