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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xu0 extends e implements r18 {
    public final ol1 H;
    public final ol1 I;
    public final ol1 J;
    public final ol1 K;
    public final ol1 L;
    public final ol1 M;
    public final SpannableStringBuilder N;
    public ehb O;
    public FrameLayout P;
    public FrameLayout Q;
    public p3d R;
    public boolean S;
    public int T;
    public t1 U;
    public LinearLayout V;
    public RelativeSizeSpan W;
    public ko X;
    public ko Y;
    public tu0 Z;
    public final boolean a;
    public boolean a0;
    public final long b;
    public boolean b0;
    public final boolean c;
    public long c0;
    public db2 d;
    public uu0 d0;
    public qsc e;
    public xb e0;
    public e2b f;
    public f71 f0;
    public final mq2[] g0;
    public l69 h;
    public t1 h0;
    public RelativeSizeSpan i0;
    public ko j0;
    public ko k0;
    public f71 l0;
    public double m0;
    public int n;
    public w41 n0;
    public SpannableStringBuilder o0;
    public SpannableStringBuilder p0;
    public SpannableStringBuilder q0;
    public View r;
    public boolean r0;
    public fo0 s;
    public ajb s0;
    public ajb t0;
    public DecimalFormat u0;
    public SpannableStringBuilder v0;
    public TLRPC.TL_payments_starsRevenueStats w;
    public final ju0 w0;
    public TLRPC.TL_starsRevenueStatus x;
    public final int x0;
    public ajb y;

    /* JADX WARN: Multi-variable type inference failed */
    public xu0(int i, long j) {
        super(null);
        this.n = -1;
        this.H = ol1.a("XTR", on6.M0(2131752936, null));
        this.I = ol1.a("XTR", on6.M0(2131752934, null));
        this.J = ol1.a("XTR", on6.M0(2131752933, null));
        this.K = ol1.a("TON", on6.M0(2131753011, null));
        this.L = ol1.a("TON", on6.M0(2131753010, null));
        this.M = ol1.a("TON", on6.M0(2131753009, null));
        this.a0 = false;
        this.b0 = true;
        this.g0 = new mq2[1];
        this.w0 = new ju0(this, (byte) 0);
        this.x0 = -1;
        this.a = i;
        this.b = j;
        boolean z = j == getUserConfig().e();
        this.c = z;
        if (i == 0) {
            hv0.g(this.currentAccount).r(j);
            if (!z) {
                hv0.g(this.currentAccount).l(j);
            }
        } else if (i == 1) {
            hv0 g = hv0.g(this.currentAccount);
            Long l = (Long) g.d.get(Long.valueOf(j));
            g.j(j, l == null || System.currentTimeMillis() - l.longValue() > 30000);
        }
        this.N = cm.G2(cm.Q2(z ? on6.H(',', "SelfStarsWithdrawInfo", (int) getMessagesController().q4.A2.f()) : on6.M0(2131752932, null), -1, 0, new ju0(this, (byte) 2), null), true);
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
        return on6.a0(null, null, 2131746928, String.format(locale, "%02d", Integer.valueOf(i2)), String.format(locale, "%02d", Integer.valueOf(i4)), String.format(locale, "%02d", Integer.valueOf(i6)));
    }

    public final void A0() {
        showDialog(rl1.J(this.resourceProvider, getParentActivity(), true));
    }

    public final void B0(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        int i;
        if (tL_error == null) {
            twoStepVerificationActivity.B0();
            twoStepVerificationActivity.finishFragment();
            if (tLObject instanceof TL_stats.TL_broadcastRevenueWithdrawalUrl) {
                l21.w(getParentActivity(), ((TL_stats.TL_broadcastRevenueWithdrawalUrl) tLObject).url, false);
                return;
            } else {
                if (tLObject instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
                    this.b0 = true;
                    l21.w(getParentActivity(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject).url, false);
                    return;
                }
                return;
            }
        }
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new jk7((byte) 1, j, this, twoStepVerificationActivity, z), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.B0();
                twoStepVerificationActivity.finishFragment();
            }
            d51.e0(tL_error);
            return;
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.B0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = on6.M0(2131751256, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(cm.M(24.0f), cm.M(2.0f), cm.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(activity);
        int i2 = j6c.d5;
        m7c.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((on6.a0 ? 5 : 3) | 48);
        textView.setText(cm.V2(on6.M0(2131742283, null)));
        linearLayout.addView(textView, zdf.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, zdf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(on6.a0 ? cm.M(11.0f) : 0, cm.M(9.0f), on6.a0 ? 0 : cm.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m7c.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(activity);
        m7c.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((on6.a0 ? 5 : 3) | 48);
        textView2.setText(cm.V2(on6.M0(2131751259, null)));
        if (on6.a0) {
            linearLayout2.addView(textView2, zdf.o(-1, -2));
            linearLayout2.addView(imageView, zdf.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, zdf.o(-2, -2));
            linearLayout2.addView(textView2, zdf.o(-1, -2));
        }
        LinearLayout m = nk4.m(activity, 0);
        linearLayout.addView(m, zdf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(on6.a0 ? cm.M(11.0f) : 0, cm.M(9.0f), on6.a0 ? 0 : cm.M(11.0f), 0);
        m7c.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(activity);
        m7c.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((on6.a0 ? 5 : 3) | 48);
        textView3.setText(cm.V2(on6.M0(2131751258, null)));
        if (on6.a0) {
            m.addView(textView3, zdf.o(-1, -2));
            i = 5;
            m.addView(imageView2, zdf.r(-2, -2, 5));
        } else {
            i = 5;
            m.addView(imageView2, zdf.o(-2, -2));
            m.addView(textView3, zdf.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(on6.M0(2131751250, null), new ku0(this));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
        } else {
            TextView textView4 = new TextView(activity);
            m7c.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            le9.q(textView4, (on6.a0 ? i : 3) | 48, null, 2131751257);
            linearLayout.addView(textView4, zdf.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(on6.M0(2131747437, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(eeVar);
        } else {
            showDialog(eeVar);
        }
    }

    public final void C0() {
        w41.e();
        TLRPC.TL_payments_starsRevenueStats h = hv0.g(this.currentAccount).h(this.b, false);
        long j = h == null ? 0L : h.status.available_balance.amount;
        if (j < getMessagesController().q4.A2.f()) {
            this.b0 = true;
            this.c0 = j;
        } else {
            this.b0 = false;
            j = getMessagesController().q4.A2.f();
            this.c0 = j;
        }
        this.a0 = true;
        this.d0.setText(Long.toString(j));
        uu0 uu0Var = this.d0;
        uu0Var.setSelection(uu0Var.getText().length());
        this.a0 = false;
        ju0 ju0Var = this.w0;
        cm.r(ju0Var);
        ju0Var.run();
    }

    public final void D0(zqc zqcVar) {
        boolean J = zqcVar.J(ygb.class);
        Object obj = zqcVar.H;
        if (J) {
            Activity parentActivity = getParentActivity();
            int i = this.currentAccount;
            f6c resourceProvider = getResourceProvider();
            fhb.t1(parentActivity, true, this.b, i, (TL_stars.StarsTransaction) obj, resourceProvider);
            return;
        }
        if (obj instanceof TL_stats.BroadcastRevenueTransaction) {
            rl1.N(getParentActivity(), this.currentAccount, (TL_stats.BroadcastRevenueTransaction) zqcVar.H, this.b, this.resourceProvider);
        } else if (zqcVar.d == 2) {
            presentFragment(new ti1(this.b));
        }
    }

    public final void E0(TL_stars.StarsAmount starsAmount, int i) {
        if (this.X == null || this.Y == null) {
            return;
        }
        long j = (long) (this.m0 * starsAmount.amount * 100.0d);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(fhb.j1(false, TextUtils.concat("XTR ", fhb.P0(starsAmount, 0.8f, ' ')), 1.0f, null));
        int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(this.W, indexOf, spannableStringBuilder.length(), 33);
        }
        this.X.setText(spannableStringBuilder);
        this.Y.setText("≈" + yj0.h().e(j, "USD"));
        this.Z.setVisibility(j > 0 ? 0 : 8);
        if (this.b0) {
            this.a0 = true;
            uu0 uu0Var = this.d0;
            long j2 = starsAmount.amount;
            this.c0 = j2;
            uu0Var.setText(Long.toString(j2));
            uu0 uu0Var2 = this.d0;
            uu0Var2.setSelection(uu0Var2.getText().length());
            this.a0 = false;
            this.e0.setEnabled(this.c0 > 0);
        }
        this.T = i;
        ju0 ju0Var = this.w0;
        cm.r(ju0Var);
        ju0Var.run();
    }

    public final void G0() {
        View view = this.r;
        if (view == null) {
            return;
        }
        fo0 fo0Var = this.s;
        view.setTranslationY(this.f != null ? (-(1.0f - (fo0Var == null ? 0.0f : fo0Var.e))) * cm.M(44.0f) : 0.0f);
    }

    public final void H0() {
        xb xbVar = this.e0;
        if (!xbVar.h0 || xbVar.U) {
            return;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        byte b = 1;
        if (this.T > currentTime) {
            this.n0 = d51.b0(this).Q(R.raw.timer_3, 36, cm.V2(on6.a0(null, null, 2131752927, F0(this.T - currentTime)))).j();
            return;
        }
        if (this.c0 < getMessagesController().q4.A2.f()) {
            d51.b0(this).M(getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate(), cm.Q2(on6.G((int) getMessagesController().q4.A2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new ju0(this, b), null)).j();
            return;
        }
        long j = this.c0;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        mu0 mu0Var = new mu0((Object) this, j, (Object) twoStepVerificationActivity, (byte) 0);
        twoStepVerificationActivity.c0 = (byte) 1;
        twoStepVerificationActivity.e0 = mu0Var;
        this.e0.setLoading(true);
        twoStepVerificationActivity.F0(new lu0(this, twoStepVerificationActivity, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v131, types: [android.widget.FrameLayout] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        e2b e2bVar;
        byte b = 1;
        if (this.a || !this.c) {
            e2b e2bVar2 = new e2b(context);
            this.f = e2bVar2;
            e2bVar2.setCommonInsetsManagedExternally(true);
            this.f.setGeometry(new ha5(this));
            e2b e2bVar3 = this.f;
            e2bVar3.getClass();
            this.h = new l69((byte) 9, context, e2bVar3);
            e2bVar = this.f;
        } else {
            this.f = null;
            this.h = null;
            e2bVar = new FrameLayout(context);
        }
        FrameLayout frameLayout = e2bVar;
        frameLayout.setBackgroundColor(getThemedColor(j6c.U6));
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        this.d = new db2(context, null, false, getResourceProvider());
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.b));
        this.d.k(X1, true);
        this.simpleActionBar.setTitle(muc.r(X1));
        boolean z7 = this.a;
        z2b z2bVar = this.simpleActionBar;
        if (z7) {
            z2bVar.setSubtitle(on6.M0(2131752923, null));
        } else {
            z2bVar.setSubtitle(on6.M0(2131752924, null));
        }
        this.simpleActionBar.setBackButtonDrawable(new af0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new u8(this, (byte) 11));
        this.simpleActionBar.setBackground(null);
        ehb ehbVar = (this.a || this.f == null) ? null : new ehb(context, this.currentAccount, false, this.b, getClassGuid(), getResourceProvider(), this.f);
        this.O = ehbVar;
        if (this.a) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.P = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.P.setClipToPadding(false);
            en9 en9Var = new en9(context, this.resourceProvider, this.f);
            this.R = en9Var;
            en9Var.setAdapter(new vu0(this, context, en9Var));
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.Q = frameLayout3;
            frameLayout3.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
            this.Q.addView(en9Var.n(-2, true), zdf.e(-1, 48, 48));
            this.P.addView(en9Var, zdf.c(-1.0f, -1));
        } else if (ehbVar != null) {
            this.R = ehbVar.getViewPager();
            this.Q = this.O.getTabsContainer();
        }
        t1 t1Var = new t1(b, context, z);
        this.U = t1Var;
        t1Var.setOrientation(1);
        t1 t1Var2 = this.U;
        int i = j6c.X5;
        m7c.h(i, getResourceProvider(), t1Var2);
        this.U.setPadding(0, 0, 0, cm.M(17.0f));
        ko koVar = new ko(context, false, true, true);
        this.X = koVar;
        koVar.setTypeface(cm.o());
        ko koVar2 = this.X;
        int i2 = j6c.A6;
        m7c.U(koVar2, i2, getResourceProvider());
        this.X.setTextSize(cm.M(32.0f));
        this.X.setGravity(17);
        this.W = new RelativeSizeSpan(0.6770833f);
        this.U.addView(this.X, zdf.t(-1, 38, 49, 22, 15, 22, 0));
        ko koVar3 = new ko(context, true, true, true);
        this.Y = koVar3;
        koVar3.setGravity(17);
        ko koVar4 = this.Y;
        int i3 = j6c.s6;
        m7c.U(koVar4, i3, getResourceProvider());
        this.Y.setTextSize(cm.M(14.0f));
        this.U.addView(this.Y, zdf.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        tu0 tu0Var = new tu0(z6 ? 1 : 0, context, this);
        this.Z = tu0Var;
        tu0Var.setText(on6.M0(2131752928, null));
        this.Z.setLeftPadding(cm.M(36.0f));
        uu0 uu0Var = new uu0(context, (byte) (z5 ? 1 : 0));
        this.d0 = uu0Var;
        uu0Var.setFocusable(false);
        m7c.X(this.d0, i2, getResourceProvider());
        this.d0.setCursorSize(cm.M(20.0f));
        this.d0.setCursorWidth(1.5f);
        this.d0.setBackground(null);
        this.d0.setTextSize(1, 18.0f);
        this.d0.setMaxLines(1);
        int M = cm.M(16.0f);
        this.d0.setPadding(cm.M(6.0f), M, M, M);
        byte b2 = 2;
        this.d0.setInputType(2);
        this.d0.setTypeface(Typeface.DEFAULT);
        m7c.C(this.d0, j6c.fg, getResourceProvider());
        m7c.y(this.d0, j6c.gg, getResourceProvider());
        this.d0.setGravity(on6.a0 ? 5 : 3);
        this.d0.setOnFocusChangeListener(new qu0(this, z4 ? 1 : 0));
        this.d0.addTextChangedListener(new d7(this, b2));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout.addView(imageView, zdf.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(this.d0, zdf.p(-1, -2, 1.0f, v18.D1));
        this.Z.e(this.d0);
        this.Z.addView(linearLayout, zdf.e(-1, -2, 48));
        this.d0.setOnEditorActionListener(new t6(this, b2));
        this.U.addView(this.Z, zdf.t(-1, -2, 1, 18, 14, 18, 2));
        this.Z.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.V = linearLayout2;
        linearLayout2.setOrientation(0);
        xb xbVar = new xb(context, true, getResourceProvider(), (byte) 3);
        xbVar.setRoundRadius(24);
        this.e0 = xbVar;
        xbVar.setEnabled(ep7.s1(this.currentAccount).q4.d3.f);
        this.e0.i(on6.M0(2131752944, null), false, true);
        xb xbVar2 = this.e0;
        final boolean z8 = z3 ? 1 : 0;
        xbVar2.setOnClickListener(new View.OnClickListener(this) { // from class: su0
            public final /* synthetic */ xu0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = z8;
                xu0 xu0Var = this.b;
                switch (b3) {
                    case 0:
                        xu0Var.H0();
                        break;
                    default:
                        xu0Var.x0(view);
                        break;
                }
            }
        });
        f71 f71Var = new f71(getResourceProvider(), context, true);
        f71Var.setRoundRadius(24);
        this.f0 = f71Var;
        f71Var.setEnabled(true);
        this.f0.i(on6.M0(2131748049, null), false, true);
        this.f0.setOnClickListener(new s(this, context, (byte) 24));
        this.V.addView(this.e0, zdf.p(-1, 48, 1.0f, v18.D1));
        if (!this.c) {
            this.V.addView(new Space(context), zdf.p(8, 48, 0.0f, v18.D1));
            this.V.addView(this.f0, zdf.p(-1, 48, 1.0f, v18.D1));
        }
        this.U.addView(this.V, zdf.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        t1 t1Var3 = new t1((byte) 2, context, z2 ? 1 : 0);
        this.h0 = t1Var3;
        t1Var3.setOrientation(1);
        m7c.h(i, this.resourceProvider, this.h0);
        this.h0.setPadding(0, 0, 0, cm.M(17.0f));
        ko koVar5 = new ko(context, false, true, true);
        this.j0 = koVar5;
        koVar5.setTypeface(cm.o());
        m7c.U(this.j0, i2, this.resourceProvider);
        this.j0.setTextSize(cm.M(32.0f));
        this.j0.setGravity(17);
        this.i0 = new RelativeSizeSpan(0.6770833f);
        this.h0.addView(this.j0, zdf.t(-1, 38, 49, 22, 15, 22, 0));
        ko koVar6 = new ko(context, true, true, true);
        this.k0 = koVar6;
        koVar6.setGravity(17);
        m7c.U(this.k0, i3, this.resourceProvider);
        this.k0.setTextSize(cm.M(14.0f));
        this.h0.addView(this.k0, zdf.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        f71 f71Var2 = new f71(this.resourceProvider, context, true);
        f71Var2.setRoundRadius(24);
        this.l0 = f71Var2;
        f71Var2.setEnabled(ep7.s1(this.currentAccount).q4.d3.f);
        final byte b3 = 1;
        this.l0.i(on6.M0(this.c ? 2131748050 : 2131748026, null), false, true);
        this.l0.setVisibility(8);
        this.l0.setOnClickListener(new View.OnClickListener(this) { // from class: su0
            public final /* synthetic */ xu0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                xu0 xu0Var = this.b;
                switch (b32) {
                    case 0:
                        xu0Var.H0();
                        break;
                    default:
                        xu0Var.x0(view);
                        break;
                }
            }
        });
        this.h0.addView(this.l0, zdf.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        qsc qscVar = new qsc(this, new nu0(this, (byte) 1), new ku0(this), new pn0(this, (byte) 7));
        this.e = qscVar;
        qscVar.y1();
        qsc qscVar2 = this.e;
        qscVar2.k3.r = false;
        qscVar2.setCaptureSectionsDecoratorAllowed(true);
        this.e.setClipToPadding(false);
        this.e.setOverScrollMode(0);
        e2b e2bVar4 = this.f;
        qsc qscVar3 = this.e;
        if (e2bVar4 != null) {
            getParentActivity();
            zi2 zi2Var = new zi2((Object) e2bVar4, (byte) 5);
            qscVar3.j3 = zi2Var;
            qscVar3.setLayoutManager(zi2Var);
            this.f.v(this.e, new ku0(this));
            this.f.y(this.a ? this.P : this.O, this.R, new ku0(this));
            FrameLayout frameLayout4 = this.Q;
            this.f.z(frameLayout4);
            frameLayout4.setLayoutParams(zdf.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        } else {
            frameLayout.addView(qscVar3, zdf.c(-1.0f, -1));
        }
        this.fragmentView = frameLayout;
        getBaseSimpleGlass().j(frameLayout, this.e, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.r = new View(getParentActivity());
        frameLayout.addView(this.r, frameLayout.indexOfChild(this.f != null ? this.Q : this.simpleActionBar), zdf.e(-1, 0, 48));
        this.r.setBackground(getBaseSimpleGlass().b(this.r));
        fo0 fo0Var = new fo0(0, new ku0(this), i83.h, 380L, false);
        this.s = fo0Var;
        e2b e2bVar5 = this.f;
        fo0Var.a(e2bVar5 != null && e2bVar5.i0, false);
        if (this.f != null) {
            getBaseSimpleGlass().o = this.f;
            ehb ehbVar2 = this.O;
            b95 b95Var = this.glassEngine;
            if (ehbVar2 != null) {
                ehbVar2.setGlassEngine(b95Var);
            } else {
                b95Var.c(this.R);
            }
            getBaseSimpleGlass().p = new yh0(this, new ge(frameLayout, (byte) 1), (byte) 2);
            View view = this.Q;
            hn0 c = getBaseSimpleGlass().c.c(view, null, false);
            c.q(pfe.l(this.resourceProvider));
            c.r(cm.M(9.66f));
            c.s(cm.M(18.0f));
            view.setBackground(c);
        }
        cm.E2(this.d.e);
        frameLayout.addView(this.d.e, zdf.e(42, 42, 53));
        t0();
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.F3 && ((Long) objArr[0]).longValue() == this.b) {
            u0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return cm.B(j6c.v0(null, j6c.X5, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        p3d p3dVar = this.R;
        if (p3dVar == null || !p3dVar.canScrollHorizontally(-1)) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        v18.f(this.currentAccount).b(this, v18.F3);
        u0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.S = true;
        v18.f(this.currentAccount).n(this, v18.F3);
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
            db2 db2Var = this.d;
            if (db2Var != null) {
                db2Var.i(j6c.v0(null, j6c.xj, false), j6c.v0(null, j6c.yj, false));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void t0() {
        if (this.e != null) {
            cm.y3(this.d.e, 0, ((a.getCurrentActionBarHeight() - cm.M(42.0f)) / 2) + this.mSystemInsets.b, cm.M(6.0f), 0);
            qsc qscVar = this.e;
            u16 u16Var = this.mSystemInsets;
            zh0.i(qscVar, u16Var.b, u16Var.d, a.getCurrentActionBarHeight(), 0);
            if (this.f != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
                this.f.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                e2b e2bVar = this.f;
                e2bVar.C();
                e2bVar.requestLayout();
                e2bVar.invalidate();
            }
            if (this.r != null) {
                int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b + (this.f != null ? cm.M(44.0f) : 0);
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
        wm1 wm1Var;
        ArrayList arrayList;
        TLRPC.TL_payments_starsRevenueStats h = hv0.g(this.currentAccount).h(this.b, false);
        if (h == this.w) {
            if ((h == null ? null : h.status) == this.x) {
                return;
            }
        }
        this.w = h;
        this.x = h == null ? null : h.status;
        if (h != null) {
            this.m0 = h.usd_rate;
            ajb n0 = njb.n0(h.revenue_graph, on6.M0(2131752938, null), 2, false);
            this.y = n0;
            if (n0 != null && (wm1Var = n0.d) != null && (arrayList = wm1Var.d) != null && !arrayList.isEmpty() && this.y.d.d.get(0) != null) {
                ajb ajbVar = this.y;
                ajbVar.h = true;
                ((vm1) ajbVar.d.d.get(0)).g = j6c.hk;
                this.y.d.h = (float) ((1.0d / this.m0) / 100.0d);
            }
            TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = h.status;
            E0(tL_starsRevenueStatus.available_balance, tL_starsRevenueStatus.next_withdrawal_at);
            qsc qscVar = this.e;
            if (qscVar != null) {
                e2b e2bVar = this.f;
                boolean z = e2bVar != null && e2bVar.i0;
                qscVar.k3.O(e2bVar == null);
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

    public final void v0(ArrayList arrayList) {
        int i;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i2;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus2;
        this.n = -1;
        hv0 g = hv0.g(this.currentAccount);
        boolean z = this.a;
        if (!z) {
            arrayList.add(zqc.h(2, this.x0, this.y));
            arrayList.add(zqc.D(-1, null));
            arrayList.add(zqc.b(on6.M0(2131752937, null)));
            TLRPC.TL_payments_starsRevenueStats h = g.h(this.b, false);
            if (h != null && (tL_starsRevenueStatus2 = h.status) != null) {
                ol1 ol1Var = this.H;
                ol1Var.a = false;
                ol1Var.g = true;
                TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus2.available_balance;
                ol1Var.i = starsAmount;
                ol1Var.h = "XTR";
                ol1Var.f = "USD";
                double d = starsAmount.amount;
                double d2 = this.m0;
                ol1Var.j = (long) (d * d2 * 100.0d);
                ol1 ol1Var2 = this.I;
                ol1Var2.a = false;
                ol1Var2.g = true;
                ol1Var2.i = tL_starsRevenueStatus2.current_balance;
                ol1Var2.h = "XTR";
                ol1Var2.j = (long) (r5.amount * d2 * 100.0d);
                ol1Var2.f = "USD";
                ol1 ol1Var3 = this.J;
                ol1Var3.a = false;
                ol1Var3.g = true;
                ol1Var3.i = tL_starsRevenueStatus2.overall_revenue;
                ol1Var3.h = "XTR";
                ol1Var3.j = (long) (r5.amount * d2 * 100.0d);
                ol1Var3.f = "USD";
                E0(starsAmount, tL_starsRevenueStatus2.next_withdrawal_at);
                this.V.setVisibility(h.status.withdrawal_enabled ? 0 : 8);
            }
            arrayList.add(zqc.w(this.H));
            arrayList.add(zqc.w(this.I));
            arrayList.add(zqc.w(this.J));
            arrayList.add(zqc.D(-2, on6.M0(this.c ? 2131745243 : 2131752935, null)));
            arrayList.add(zqc.b(on6.M0(2131752947, null)));
            arrayList.add(zqc.j(1, this.U));
            arrayList.add(zqc.D(-3, this.N));
            if (this.c) {
                return;
            }
            if (getMessagesController().q4.M2.f) {
                arrayList.add(bc.i(2, j6c.u0(j6c.dk, this.resourceProvider), ic2.i0(on6.M0(2131753132, null)), on6.M0(2131753133, null)));
                arrayList.add(zqc.D(-4, null));
            }
            this.n = arrayList.size();
            arrayList.add(zqc.n(this.h, -2));
            return;
        }
        if (z) {
            TLRPC.TL_payments_starsRevenueStats j = g.j(this.b, true);
            byte b = 3;
            if (!this.c) {
                SpannableStringBuilder spannableStringBuilder = this.o0;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = cm.G2(cm.Q2(on6.a0(null, null, 2131753023, 50), -1, 3, new ju0(this, b), this.resourceProvider), true);
                    this.o0 = spannableStringBuilder;
                }
                arrayList.add(zqc.g(spannableStringBuilder));
            }
            ajb ajbVar = this.s0;
            if (ajbVar == null && j != null) {
                ajbVar = njb.n0(j.top_hours_graph, on6.M0(2131753025, null), 0, false);
                this.s0 = ajbVar;
                if (ajbVar != null) {
                    ajbVar.n = true;
                }
            }
            if (ajbVar != null && !ajbVar.l) {
                arrayList.add(zqc.h(5, this.x0, ajbVar));
                arrayList.add(zqc.D(-1, null));
            }
            ajb ajbVar2 = this.t0;
            if (ajbVar2 != null || j == null) {
                i = 2;
            } else {
                TL_stats.StatsGraph statsGraph = j.revenue_graph;
                if (statsGraph != null) {
                    statsGraph.rate = (float) (1.0E7d / j.usd_rate);
                }
                i = 2;
                ajbVar2 = njb.n0(statsGraph, on6.M0(2131753024, null), 2, false);
                this.t0 = ajbVar2;
            }
            if (ajbVar2 != null && !ajbVar2.l) {
                arrayList.add(zqc.h(i, this.x0, ajbVar2));
                arrayList.add(zqc.D(-2, null));
            }
            if (!this.r0 && j != null && (tL_starsRevenueStatus = j.status) != null) {
                double d3 = j.usd_rate;
                ol1 ol1Var4 = this.K;
                long j2 = tL_starsRevenueStatus.available_balance.amount;
                ol1Var4.d = j2;
                double d4 = j2 / 1.0E9d;
                long j3 = (long) (d4 * d3 * 100.0d);
                ol1Var4.e = j3;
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
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(rl1.L("TON " + this.u0.format(d4), this.j0.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder2, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder2.setSpan(this.i0, indexOf, spannableStringBuilder2.length(), 33);
                }
                this.j0.setText(spannableStringBuilder2);
                this.k0.setText("≈" + yj0.h().e(j3, "USD"));
                this.K.f = "USD";
                ol1 ol1Var5 = this.L;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = j.status;
                long j4 = tL_starsRevenueStatus3.current_balance.amount;
                ol1Var5.d = j4;
                ol1Var5.e = (long) ((j4 / 1.0E9d) * d3 * 100.0d);
                ol1Var5.f = "USD";
                ol1 ol1Var6 = this.M;
                ol1Var6.a = true;
                long j5 = tL_starsRevenueStatus3.overall_revenue.amount;
                ol1Var6.d = j5;
                ol1Var6.e = (long) ((j5 / 1.0E9d) * d3 * 100.0d);
                ol1Var6.f = "USD";
                this.r0 = true;
                this.l0.setVisibility((tL_starsRevenueStatus3.available_balance.amount <= 0 || !tL_starsRevenueStatus3.withdrawal_enabled) ? 8 : 0);
            }
            if (this.r0) {
                arrayList.add(zqc.b(on6.M0(2131753012, null)));
                arrayList.add(zqc.w(this.K));
                arrayList.add(zqc.w(this.L));
                arrayList.add(zqc.w(this.M));
                SpannableStringBuilder spannableStringBuilder3 = this.p0;
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = cm.G2(cm.Q2(on6.M0(2131753008, null), -1, 3, new ju0(this, (byte) 4), this.resourceProvider), true);
                    this.p0 = spannableStringBuilder3;
                }
                arrayList.add(zqc.D(-4, spannableStringBuilder3));
            }
            arrayList.add(zqc.b(on6.M0(2131753029, null)));
            arrayList.add(zqc.k(this.h0));
            SpannableStringBuilder spannableStringBuilder4 = this.q0;
            if (spannableStringBuilder4 == null) {
                spannableStringBuilder4 = cm.G2(cm.Q2(on6.M0(ep7.s1(this.currentAccount).q4.d3.f ? 2131753028 : 2131753026, null), -1, 3, new ju0(this, (byte) 5), null), true);
                this.q0 = spannableStringBuilder4;
            }
            arrayList.add(zqc.D(-5, spannableStringBuilder4));
            this.n = arrayList.size();
            arrayList.add(zqc.n(this.h, -2));
        }
    }

    public final void w0(boolean z, long j, TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.TL_payments_getStarsRevenueWithdrawalUrl tL_payments_getStarsRevenueWithdrawalUrl;
        Activity parentActivity = getParentActivity();
        TLRPC.User f = ztc.h(this.currentAccount).f();
        if (parentActivity == null || f == null) {
            return;
        }
        long j2 = this.b;
        if (z) {
            tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
            tL_payments_getStarsRevenueWithdrawalUrl.ton = false;
            tL_payments_getStarsRevenueWithdrawalUrl.peer = ep7.s1(this.currentAccount).j1(j2);
            if (inputCheckPasswordSRP == null) {
                inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
            tL_payments_getStarsRevenueWithdrawalUrl.flags |= 2;
            tL_payments_getStarsRevenueWithdrawalUrl.amount = j;
        } else {
            tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
            tL_payments_getStarsRevenueWithdrawalUrl.ton = true;
            tL_payments_getStarsRevenueWithdrawalUrl.peer = ep7.s1(this.currentAccount).j1(j2);
            if (inputCheckPasswordSRP == null) {
                inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueWithdrawalUrl, new ou0(this, twoStepVerificationActivity, parentActivity, z, j));
    }

    public final void x0(View view) {
        if (!view.isEnabled() || this.l0.U) {
            return;
        }
        if (this.c && lc5.c(this.currentAccount)) {
            lc5.g(this, this.K.d, new nu0(this, (byte) 0));
            return;
        }
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        n nVar = new n(this, twoStepVerificationActivity, (byte) 24);
        twoStepVerificationActivity.c0 = (byte) 1;
        twoStepVerificationActivity.e0 = nVar;
        this.l0.setLoading(true);
        twoStepVerificationActivity.F0(new lu0(this, twoStepVerificationActivity, (byte) 0));
    }

    public final void y0(Context context, View view) {
        if (view.isEnabled()) {
            f71 f71Var = this.f0;
            if (f71Var.U) {
                return;
            }
            f71Var.setLoading(true);
            TLRPC.TL_payments_getStarsRevenueAdsAccountUrl tL_payments_getStarsRevenueAdsAccountUrl = new TLRPC.TL_payments_getStarsRevenueAdsAccountUrl();
            tL_payments_getStarsRevenueAdsAccountUrl.peer = ep7.s1(this.currentAccount).j1(this.b);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueAdsAccountUrl, new lm(this, context, (byte) 5));
        }
    }
}
