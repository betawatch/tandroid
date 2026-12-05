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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class zt0 extends e implements nt7 {
    public final gk1 E;
    public final gk1 F;
    public final gk1 G;
    public final gk1 H;
    public final gk1 I;
    public final gk1 J;
    public final SpannableStringBuilder K;
    public s6b L;
    public FrameLayout M;
    public FrameLayout N;
    public mqc O;
    public boolean P;
    public int Q;
    public u1 R;
    public LinearLayout S;
    public RelativeSizeSpan T;
    public vn U;
    public vn V;
    public vt0 W;
    public boolean X;
    public boolean Y;
    public long Z;
    public final boolean a;
    public wt0 a0;
    public final long b;
    public ub b0;
    public final boolean c;
    public b61 c0;
    public t92 d;
    public final no2[] d0;
    public fhc e;
    public u1 e0;
    public tra f;
    public RelativeSizeSpan f0;
    public vn g0;
    public fx8 h;
    public vn h0;
    public b61 i0;
    public double j0;
    public u31 k0;
    public SpannableStringBuilder l0;
    public SpannableStringBuilder m0;
    public int n;
    public SpannableStringBuilder n0;
    public boolean o0;
    public o8b p0;
    public o8b q0;
    public View r;
    public DecimalFormat r0;
    public dn0 s;
    public SpannableStringBuilder s0;
    public final lt0 t0;
    public final int u0;
    public TLRPC.TL_payments_starsRevenueStats w;
    public TLRPC.TL_starsRevenueStatus x;
    public o8b y;

    /* JADX WARN: Multi-variable type inference failed */
    public zt0(int i, long j) {
        super(null);
        this.n = -1;
        this.E = gk1.a("XTR", ag6.M0(2131752934, null));
        this.F = gk1.a("XTR", ag6.M0(2131752932, null));
        this.G = gk1.a("XTR", ag6.M0(2131752931, null));
        this.H = gk1.a("TON", ag6.M0(2131753009, null));
        this.I = gk1.a("TON", ag6.M0(2131753008, null));
        this.J = gk1.a("TON", ag6.M0(2131753007, null));
        this.X = false;
        this.Y = true;
        this.d0 = new no2[1];
        this.t0 = new lt0(this, (byte) 0);
        this.u0 = -1;
        this.a = i;
        this.b = j;
        boolean z = j == getUserConfig().e();
        this.c = z;
        if (i == 0) {
            ju0.g(this.currentAccount).r(j);
            if (!z) {
                ju0.g(this.currentAccount).l(j);
            }
        } else if (i == 1) {
            ju0 g = ju0.g(this.currentAccount);
            Long l = (Long) g.d.get(Long.valueOf(j));
            g.j(j, l == null || System.currentTimeMillis() - l.longValue() > 30000);
        }
        this.K = pl.F2(pl.P2(z ? ag6.H(',', "SelfStarsWithdrawInfo", (int) getMessagesController().n4.B2.f()) : ag6.M0(2131752930, null), -1, 0, new lt0(this, (byte) 2), null), true);
    }

    public static String x0(int i) {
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
        return ag6.a0(null, null, 2131746996, String.format(locale, "%02d", Integer.valueOf(i2)), String.format(locale, "%02d", Integer.valueOf(i4)), String.format(locale, "%02d", Integer.valueOf(i6)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v131, types: [android.widget.FrameLayout] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        tra traVar;
        byte b = 8;
        byte b2 = 1;
        if (this.a || !this.c) {
            tra traVar2 = new tra(context);
            this.f = traVar2;
            traVar2.setCommonInsetsManagedExternally(true);
            this.f.setGeometry(new p35(this));
            tra traVar3 = this.f;
            traVar3.getClass();
            this.h = new fx8(b, context, traVar3);
            traVar = this.f;
        } else {
            this.f = null;
            this.h = null;
            traVar = new FrameLayout(context);
        }
        FrameLayout frameLayout = traVar;
        frameLayout.setBackgroundColor(getThemedColor(lvb.a7));
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        this.d = new t92(context, null, false, getResourceProvider());
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.b));
        this.d.k(X1, true);
        this.simpleActionBar.setTitle(bjc.r(X1));
        boolean z7 = this.a;
        nsa nsaVar = this.simpleActionBar;
        if (z7) {
            nsaVar.setSubtitle(ag6.M0(2131752921, null));
        } else {
            nsaVar.setSubtitle(ag6.M0(2131752922, null));
        }
        this.simpleActionBar.setBackButtonDrawable(new ee0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, (byte) 10));
        this.simpleActionBar.setBackground(null);
        s6b s6bVar = (this.a || this.f == null) ? null : new s6b(context, this.currentAccount, false, this.b, getClassGuid(), getResourceProvider(), this.f);
        this.L = s6bVar;
        if (this.a) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.M = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.M.setClipToPadding(false);
            wd9 wd9Var = new wd9(context, this.resourceProvider, this.f);
            this.O = wd9Var;
            wd9Var.setAdapter(new xt0(this, context, wd9Var));
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.N = frameLayout3;
            frameLayout3.setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
            this.N.addView(wd9Var.k(-2, true), j0f.e(-1, 48, 48));
            this.M.addView(wd9Var, j0f.c(-1.0f, -1));
        } else if (s6bVar != null) {
            this.O = s6bVar.getViewPager();
            this.N = this.L.getTabsContainer();
        }
        u1 u1Var = new u1(b2, context, z);
        this.R = u1Var;
        u1Var.setOrientation(1);
        u1 u1Var2 = this.R;
        int i = lvb.d6;
        jwb.h(i, getResourceProvider(), u1Var2);
        this.R.setPadding(0, 0, 0, pl.M(17.0f));
        vn vnVar = new vn(context, false, true, true);
        this.U = vnVar;
        vnVar.setTypeface(pl.o());
        vn vnVar2 = this.U;
        int i2 = lvb.G6;
        jwb.U(vnVar2, i2, getResourceProvider());
        this.U.setTextSize(pl.M(32.0f));
        this.U.setGravity(17);
        this.T = new RelativeSizeSpan(0.6770833f);
        this.R.addView(this.U, j0f.t(-1, 38, 49, 22, 15, 22, 0));
        vn vnVar3 = new vn(context, true, true, true);
        this.V = vnVar3;
        vnVar3.setGravity(17);
        vn vnVar4 = this.V;
        int i3 = lvb.y6;
        jwb.U(vnVar4, i3, getResourceProvider());
        this.V.setTextSize(pl.M(14.0f));
        this.R.addView(this.V, j0f.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        vt0 vt0Var = new vt0(z6 ? 1 : 0, context, this);
        this.W = vt0Var;
        vt0Var.setText(ag6.M0(2131752926, null));
        this.W.setLeftPadding(pl.M(36.0f));
        wt0 wt0Var = new wt0(context, (byte) (z5 ? 1 : 0));
        this.a0 = wt0Var;
        wt0Var.setFocusable(false);
        jwb.X(this.a0, i2, getResourceProvider());
        this.a0.setCursorSize(pl.M(20.0f));
        this.a0.setCursorWidth(1.5f);
        this.a0.setBackground(null);
        this.a0.setTextSize(1, 18.0f);
        this.a0.setMaxLines(1);
        int M = pl.M(16.0f);
        this.a0.setPadding(pl.M(6.0f), M, M, M);
        byte b3 = 2;
        this.a0.setInputType(2);
        this.a0.setTypeface(Typeface.DEFAULT);
        jwb.C(this.a0, lvb.lg, getResourceProvider());
        jwb.y(this.a0, lvb.mg, getResourceProvider());
        this.a0.setGravity(ag6.a0 ? 5 : 3);
        this.a0.setOnFocusChangeListener(new st0(this, z4 ? 1 : 0));
        this.a0.addTextChangedListener(new c7(this, b3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout.addView(imageView, j0f.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(this.a0, j0f.p(-1, -2, 1.0f, rt7.D1));
        this.W.e(this.a0);
        this.W.addView(linearLayout, j0f.e(-1, -2, 48));
        this.a0.setOnEditorActionListener(new s6(this, b3));
        this.R.addView(this.W, j0f.t(-1, -2, 1, 18, 14, 18, 2));
        this.W.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.S = linearLayout2;
        linearLayout2.setOrientation(0);
        ub ubVar = new ub(context, true, getResourceProvider(), (byte) 3);
        ubVar.setRoundRadius(24);
        this.b0 = ubVar;
        ubVar.setEnabled(kh7.s1(this.currentAccount).n4.e3.f);
        this.b0.i(ag6.M0(2131752942, null), false, true);
        ub ubVar2 = this.b0;
        final boolean z8 = z3 ? 1 : 0;
        ubVar2.setOnClickListener(new View.OnClickListener(this) { // from class: ut0
            public final /* synthetic */ zt0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = z8;
                zt0 zt0Var = this.b;
                switch (b4) {
                    case 0:
                        zt0Var.z0();
                        break;
                    default:
                        zt0Var.q0(view);
                        break;
                }
            }
        });
        b61 b61Var = new b61(getResourceProvider(), context, true);
        b61Var.setRoundRadius(24);
        this.c0 = b61Var;
        b61Var.setEnabled(true);
        this.c0.i(ag6.M0(2131748117, null), false, true);
        this.c0.setOnClickListener(new t(this, context, (byte) 24));
        this.S.addView(this.b0, j0f.p(-1, 48, 1.0f, rt7.D1));
        if (!this.c) {
            this.S.addView(new Space(context), j0f.p(8, 48, 0.0f, rt7.D1));
            this.S.addView(this.c0, j0f.p(-1, 48, 1.0f, rt7.D1));
        }
        this.R.addView(this.S, j0f.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        u1 u1Var3 = new u1((byte) 2, context, z2 ? 1 : 0);
        this.e0 = u1Var3;
        u1Var3.setOrientation(1);
        jwb.h(i, this.resourceProvider, this.e0);
        this.e0.setPadding(0, 0, 0, pl.M(17.0f));
        vn vnVar5 = new vn(context, false, true, true);
        this.g0 = vnVar5;
        vnVar5.setTypeface(pl.o());
        jwb.U(this.g0, i2, this.resourceProvider);
        this.g0.setTextSize(pl.M(32.0f));
        this.g0.setGravity(17);
        this.f0 = new RelativeSizeSpan(0.6770833f);
        this.e0.addView(this.g0, j0f.t(-1, 38, 49, 22, 15, 22, 0));
        vn vnVar6 = new vn(context, true, true, true);
        this.h0 = vnVar6;
        vnVar6.setGravity(17);
        jwb.U(this.h0, i3, this.resourceProvider);
        this.h0.setTextSize(pl.M(14.0f));
        this.e0.addView(this.h0, j0f.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        b61 b61Var2 = new b61(this.resourceProvider, context, true);
        b61Var2.setRoundRadius(24);
        this.i0 = b61Var2;
        b61Var2.setEnabled(kh7.s1(this.currentAccount).n4.e3.f);
        final byte b4 = 1;
        this.i0.i(ag6.M0(this.c ? 2131748118 : 2131748094, null), false, true);
        this.i0.setVisibility(8);
        this.i0.setOnClickListener(new View.OnClickListener(this) { // from class: ut0
            public final /* synthetic */ zt0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b4;
                zt0 zt0Var = this.b;
                switch (b42) {
                    case 0:
                        zt0Var.z0();
                        break;
                    default:
                        zt0Var.q0(view);
                        break;
                }
            }
        });
        this.e0.addView(this.i0, j0f.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        fhc fhcVar = new fhc(this, new pt0(this, (byte) 1), new mt0(this), new pn0(this, (byte) 5));
        this.e = fhcVar;
        fhcVar.x1();
        fhc fhcVar2 = this.e;
        fhcVar2.g3.r = false;
        fhcVar2.setCaptureSectionsDecoratorAllowed(true);
        this.e.setClipToPadding(false);
        this.e.setOverScrollMode(0);
        tra traVar4 = this.f;
        fhc fhcVar3 = this.e;
        if (traVar4 != null) {
            getParentActivity();
            eh2 eh2Var = new eh2((Object) traVar4, (byte) 5);
            fhcVar3.f3 = eh2Var;
            fhcVar3.setLayoutManager(eh2Var);
            this.f.v(this.e, new mt0(this));
            this.f.y(this.a ? this.M : this.L, this.O, new mt0(this));
            FrameLayout frameLayout4 = this.N;
            this.f.z(frameLayout4);
            frameLayout4.setLayoutParams(j0f.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        } else {
            frameLayout.addView(fhcVar3, j0f.c(-1.0f, -1));
        }
        this.fragmentView = frameLayout;
        getBaseSimpleGlass().j(frameLayout, this.e, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.r = new View(getParentActivity());
        frameLayout.addView(this.r, frameLayout.indexOfChild(this.f != null ? this.N : this.simpleActionBar), j0f.e(-1, 0, 48));
        this.r.setBackground(getBaseSimpleGlass().b(this.r));
        dn0 dn0Var = new dn0(0, new mt0(this), j63.h, 380L, false);
        this.s = dn0Var;
        tra traVar5 = this.f;
        dn0Var.a(traVar5 != null && traVar5.f0, false);
        if (this.f != null) {
            getBaseSimpleGlass().n = this.f;
            s6b s6bVar2 = this.L;
            n25 n25Var = this.glassEngine;
            if (s6bVar2 != null) {
                s6bVar2.setGlassEngine(n25Var);
            } else {
                n25Var.c(this.O);
            }
            getBaseSimpleGlass().o = new ch0(this, new sd(frameLayout, (byte) 1), (byte) 2);
            View view = this.N;
            hm0 c = getBaseSimpleGlass().c.c(view, null, false);
            c.q(x1e.l(this.resourceProvider));
            c.r(pl.M(9.66f));
            c.s(pl.M(18.0f));
            view.setBackground(c);
        }
        pl.D2(this.d.e);
        frameLayout.addView(this.d.e, j0f.e(42, 42, 53));
        m0();
        return this.fragmentView;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.F3 && ((Long) objArr[0]).longValue() == this.b) {
            n0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return pl.B(lvb.w0(null, lvb.d6, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        mqc mqcVar = this.O;
        if (mqcVar == null || !mqcVar.canScrollHorizontally(-1)) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void m0() {
        if (this.e != null) {
            pl.x3(this.d.e, 0, ((a.getCurrentActionBarHeight() - pl.M(42.0f)) / 2) + this.mSystemInsets.b, pl.M(6.0f), 0);
            fhc fhcVar = this.e;
            nu5 nu5Var = this.mSystemInsets;
            dh0.i(fhcVar, nu5Var.b, nu5Var.d, a.getCurrentActionBarHeight(), 0);
            if (this.f != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
                this.f.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                tra traVar = this.f;
                traVar.C();
                traVar.requestLayout();
                traVar.invalidate();
            }
            if (this.r != null) {
                int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b + (this.f != null ? pl.M(44.0f) : 0);
                ViewGroup.LayoutParams layoutParams = this.r.getLayoutParams();
                if (layoutParams.height != currentActionBarHeight) {
                    layoutParams.height = currentActionBarHeight;
                    this.r.setLayoutParams(layoutParams);
                }
                y0();
            }
        }
    }

    public final void n0() {
        pl1 pl1Var;
        ArrayList arrayList;
        TLRPC.TL_payments_starsRevenueStats h = ju0.g(this.currentAccount).h(this.b, false);
        if (h == this.w) {
            if ((h == null ? null : h.status) == this.x) {
                return;
            }
        }
        this.w = h;
        this.x = h == null ? null : h.status;
        if (h != null) {
            this.j0 = h.usd_rate;
            o8b g0 = c9b.g0(h.revenue_graph, ag6.M0(2131752936, null), 2, false);
            this.y = g0;
            if (g0 != null && (pl1Var = g0.d) != null && (arrayList = pl1Var.d) != null && !arrayList.isEmpty() && this.y.d.d.get(0) != null) {
                o8b o8bVar = this.y;
                o8bVar.h = true;
                ((ol1) o8bVar.d.d.get(0)).g = lvb.pk;
                this.y.d.h = (float) ((1.0d / this.j0) / 100.0d);
            }
            TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = h.status;
            w0(tL_starsRevenueStatus.available_balance, tL_starsRevenueStatus.next_withdrawal_at);
            fhc fhcVar = this.e;
            if (fhcVar != null) {
                tra traVar = this.f;
                boolean z = traVar != null && traVar.f0;
                fhcVar.g3.O(traVar == null);
                if (z) {
                    this.f.a();
                }
            }
        }
    }

    public final void o0(ArrayList arrayList) {
        int i;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        int i2;
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus2;
        this.n = -1;
        ju0 g = ju0.g(this.currentAccount);
        boolean z = this.a;
        if (!z) {
            arrayList.add(rfc.h(2, this.u0, this.y));
            arrayList.add(rfc.C(-1, null));
            arrayList.add(rfc.b(ag6.M0(2131752935, null)));
            TLRPC.TL_payments_starsRevenueStats h = g.h(this.b, false);
            if (h != null && (tL_starsRevenueStatus2 = h.status) != null) {
                gk1 gk1Var = this.E;
                gk1Var.a = false;
                gk1Var.g = true;
                TL_stars.StarsAmount starsAmount = tL_starsRevenueStatus2.available_balance;
                gk1Var.i = starsAmount;
                gk1Var.h = "XTR";
                gk1Var.f = "USD";
                double d = starsAmount.amount;
                double d2 = this.j0;
                gk1Var.j = (long) (d * d2 * 100.0d);
                gk1 gk1Var2 = this.F;
                gk1Var2.a = false;
                gk1Var2.g = true;
                gk1Var2.i = tL_starsRevenueStatus2.current_balance;
                gk1Var2.h = "XTR";
                gk1Var2.j = (long) (r5.amount * d2 * 100.0d);
                gk1Var2.f = "USD";
                gk1 gk1Var3 = this.G;
                gk1Var3.a = false;
                gk1Var3.g = true;
                gk1Var3.i = tL_starsRevenueStatus2.overall_revenue;
                gk1Var3.h = "XTR";
                gk1Var3.j = (long) (r5.amount * d2 * 100.0d);
                gk1Var3.f = "USD";
                w0(starsAmount, tL_starsRevenueStatus2.next_withdrawal_at);
                this.S.setVisibility(h.status.withdrawal_enabled ? 0 : 8);
            }
            arrayList.add(rfc.w(this.E));
            arrayList.add(rfc.w(this.F));
            arrayList.add(rfc.w(this.G));
            arrayList.add(rfc.C(-2, ag6.M0(this.c ? 2131745317 : 2131752933, null)));
            arrayList.add(rfc.b(ag6.M0(2131752945, null)));
            arrayList.add(rfc.j(1, this.R));
            arrayList.add(rfc.C(-3, this.K));
            if (this.c) {
                return;
            }
            if (getMessagesController().n4.N2.f) {
                arrayList.add(yb.i(2, lvb.v0(lvb.lk, this.resourceProvider), ua2.b0(ag6.M0(2131753130, null)), ag6.M0(2131753131, null)));
                arrayList.add(rfc.C(-4, null));
            }
            this.n = arrayList.size();
            arrayList.add(rfc.n(this.h, -2));
            return;
        }
        if (z) {
            TLRPC.TL_payments_starsRevenueStats j = g.j(this.b, true);
            byte b = 3;
            if (!this.c) {
                SpannableStringBuilder spannableStringBuilder = this.l0;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = pl.F2(pl.P2(ag6.a0(null, null, 2131753021, 50), -1, 3, new lt0(this, b), this.resourceProvider), true);
                    this.l0 = spannableStringBuilder;
                }
                arrayList.add(rfc.g(spannableStringBuilder));
            }
            o8b o8bVar = this.p0;
            if (o8bVar == null && j != null) {
                o8bVar = c9b.g0(j.top_hours_graph, ag6.M0(2131753023, null), 0, false);
                this.p0 = o8bVar;
                if (o8bVar != null) {
                    o8bVar.n = true;
                }
            }
            if (o8bVar != null && !o8bVar.l) {
                arrayList.add(rfc.h(5, this.u0, o8bVar));
                arrayList.add(rfc.C(-1, null));
            }
            o8b o8bVar2 = this.q0;
            if (o8bVar2 != null || j == null) {
                i = 2;
            } else {
                TL_stats.StatsGraph statsGraph = j.revenue_graph;
                if (statsGraph != null) {
                    statsGraph.rate = (float) (1.0E7d / j.usd_rate);
                }
                i = 2;
                o8bVar2 = c9b.g0(statsGraph, ag6.M0(2131753022, null), 2, false);
                this.q0 = o8bVar2;
            }
            if (o8bVar2 != null && !o8bVar2.l) {
                arrayList.add(rfc.h(i, this.u0, o8bVar2));
                arrayList.add(rfc.C(-2, null));
            }
            if (!this.o0 && j != null && (tL_starsRevenueStatus = j.status) != null) {
                double d3 = j.usd_rate;
                gk1 gk1Var4 = this.H;
                long j2 = tL_starsRevenueStatus.available_balance.amount;
                gk1Var4.d = j2;
                double d4 = j2 / 1.0E9d;
                long j3 = (long) (d4 * d3 * 100.0d);
                gk1Var4.e = j3;
                if (this.r0 == null) {
                    DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                    decimalFormatSymbols.setDecimalSeparator('.');
                    DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                    this.r0 = decimalFormat;
                    i2 = 2;
                    decimalFormat.setMinimumFractionDigits(2);
                    this.r0.setMaximumFractionDigits(6);
                    this.r0.setGroupingUsed(false);
                } else {
                    i2 = 2;
                }
                DecimalFormat decimalFormat2 = this.r0;
                if (d4 <= 1.5d) {
                    i2 = 6;
                }
                decimalFormat2.setMaximumFractionDigits(i2);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(jk1.L("TON " + this.r0.format(d4), this.g0.getPaint(), 0.9f, 0.0f, true));
                int indexOf = TextUtils.indexOf(spannableStringBuilder2, ".");
                if (indexOf >= 0) {
                    spannableStringBuilder2.setSpan(this.f0, indexOf, spannableStringBuilder2.length(), 33);
                }
                this.g0.setText(spannableStringBuilder2);
                this.h0.setText("≈" + bj0.h().e(j3, "USD"));
                this.H.f = "USD";
                gk1 gk1Var5 = this.I;
                TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus3 = j.status;
                long j4 = tL_starsRevenueStatus3.current_balance.amount;
                gk1Var5.d = j4;
                gk1Var5.e = (long) ((j4 / 1.0E9d) * d3 * 100.0d);
                gk1Var5.f = "USD";
                gk1 gk1Var6 = this.J;
                gk1Var6.a = true;
                long j5 = tL_starsRevenueStatus3.overall_revenue.amount;
                gk1Var6.d = j5;
                gk1Var6.e = (long) ((j5 / 1.0E9d) * d3 * 100.0d);
                gk1Var6.f = "USD";
                this.o0 = true;
                this.i0.setVisibility((tL_starsRevenueStatus3.available_balance.amount <= 0 || !tL_starsRevenueStatus3.withdrawal_enabled) ? 8 : 0);
            }
            if (this.o0) {
                arrayList.add(rfc.b(ag6.M0(2131753010, null)));
                arrayList.add(rfc.w(this.H));
                arrayList.add(rfc.w(this.I));
                arrayList.add(rfc.w(this.J));
                SpannableStringBuilder spannableStringBuilder3 = this.m0;
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = pl.F2(pl.P2(ag6.M0(2131753006, null), -1, 3, new lt0(this, (byte) 4), this.resourceProvider), true);
                    this.m0 = spannableStringBuilder3;
                }
                arrayList.add(rfc.C(-4, spannableStringBuilder3));
            }
            arrayList.add(rfc.b(ag6.M0(2131753027, null)));
            arrayList.add(rfc.k(this.e0));
            SpannableStringBuilder spannableStringBuilder4 = this.n0;
            if (spannableStringBuilder4 == null) {
                spannableStringBuilder4 = pl.F2(pl.P2(ag6.M0(kh7.s1(this.currentAccount).n4.e3.f ? 2131753026 : 2131753024, null), -1, 3, new lt0(this, (byte) 5), null), true);
                this.n0 = spannableStringBuilder4;
            }
            arrayList.add(rfc.C(-5, spannableStringBuilder4));
            this.n = arrayList.size();
            arrayList.add(rfc.n(this.h, -2));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        rt7.f(this.currentAccount).b(this, rt7.F3);
        n0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.P = true;
        rt7.f(this.currentAccount).n(this, rt7.F3);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        m0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            t92 t92Var = this.d;
            if (t92Var != null) {
                t92Var.i(lvb.w0(null, lvb.Fj, false), lvb.w0(null, lvb.Gj, false));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    public final void p0(boolean z, long j, TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.TL_payments_getStarsRevenueWithdrawalUrl tL_payments_getStarsRevenueWithdrawalUrl;
        Activity parentActivity = getParentActivity();
        TLRPC.User f = nic.h(this.currentAccount).f();
        if (parentActivity == null || f == null) {
            return;
        }
        long j2 = this.b;
        if (z) {
            tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
            tL_payments_getStarsRevenueWithdrawalUrl.ton = false;
            tL_payments_getStarsRevenueWithdrawalUrl.peer = kh7.s1(this.currentAccount).j1(j2);
            if (inputCheckPasswordSRP == null) {
                inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
            tL_payments_getStarsRevenueWithdrawalUrl.flags |= 2;
            tL_payments_getStarsRevenueWithdrawalUrl.amount = j;
        } else {
            tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
            tL_payments_getStarsRevenueWithdrawalUrl.ton = true;
            tL_payments_getStarsRevenueWithdrawalUrl.peer = kh7.s1(this.currentAccount).j1(j2);
            if (inputCheckPasswordSRP == null) {
                inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueWithdrawalUrl, new qt0(this, twoStepVerificationActivity, parentActivity, z, j));
    }

    public final void q0(View view) {
        if (!view.isEnabled() || this.i0.R) {
            return;
        }
        if (this.c && s55.c(this.currentAccount)) {
            s55.g(this, this.H.d, new pt0(this, (byte) 0));
            return;
        }
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        o oVar = new o(this, twoStepVerificationActivity, (byte) 24);
        twoStepVerificationActivity.a0 = (byte) 1;
        twoStepVerificationActivity.c0 = oVar;
        this.i0.setLoading(true);
        twoStepVerificationActivity.x0(new nt0(this, twoStepVerificationActivity, (byte) 0));
    }

    public final void r0(Context context, View view) {
        if (view.isEnabled()) {
            b61 b61Var = this.c0;
            if (b61Var.R) {
                return;
            }
            b61Var.setLoading(true);
            TLRPC.TL_payments_getStarsRevenueAdsAccountUrl tL_payments_getStarsRevenueAdsAccountUrl = new TLRPC.TL_payments_getStarsRevenueAdsAccountUrl();
            tL_payments_getStarsRevenueAdsAccountUrl.peer = kh7.s1(this.currentAccount).j1(this.b);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueAdsAccountUrl, new yl(this, context, (byte) 5));
        }
    }

    public final void s0() {
        showDialog(jk1.J(this.resourceProvider, getParentActivity(), true));
    }

    public final void t0(TLRPC.TL_error tL_error, TwoStepVerificationActivity twoStepVerificationActivity, Activity activity, boolean z, long j, TLObject tLObject) {
        int i;
        if (tL_error == null) {
            twoStepVerificationActivity.t0();
            twoStepVerificationActivity.finishFragment();
            if (tLObject instanceof TL_stats.TL_broadcastRevenueWithdrawalUrl) {
                l11.w(getParentActivity(), ((TL_stats.TL_broadcastRevenueWithdrawalUrl) tLObject).url, false);
                return;
            } else {
                if (tLObject instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
                    this.Y = true;
                    l11.w(getParentActivity(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject).url, false);
                    return;
                }
                return;
            }
        }
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new qc7((byte) 1, j, this, twoStepVerificationActivity, z), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
                twoStepVerificationActivity.finishFragment();
            }
            c41.e0(tL_error);
            return;
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.t0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = ag6.M0(2131751254, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(pl.M(24.0f), pl.M(2.0f), pl.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(activity);
        int i2 = lvb.j5;
        jwb.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((ag6.a0 ? 5 : 3) | 48);
        textView.setText(pl.U2(ag6.M0(2131742363, null)));
        linearLayout.addView(textView, j0f.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, j0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(ag6.a0 ? pl.M(11.0f) : 0, pl.M(9.0f), ag6.a0 ? 0 : pl.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        jwb.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(activity);
        jwb.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((ag6.a0 ? 5 : 3) | 48);
        textView2.setText(pl.U2(ag6.M0(2131751257, null)));
        if (ag6.a0) {
            linearLayout2.addView(textView2, j0f.o(-1, -2));
            linearLayout2.addView(imageView, j0f.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, j0f.o(-2, -2));
            linearLayout2.addView(textView2, j0f.o(-1, -2));
        }
        LinearLayout l = tg4.l(activity, 0);
        linearLayout.addView(l, j0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(ag6.a0 ? pl.M(11.0f) : 0, pl.M(9.0f), ag6.a0 ? 0 : pl.M(11.0f), 0);
        jwb.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(activity);
        jwb.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((ag6.a0 ? 5 : 3) | 48);
        textView3.setText(pl.U2(ag6.M0(2131751256, null)));
        if (ag6.a0) {
            l.addView(textView3, j0f.o(-1, -2));
            i = 5;
            l.addView(imageView2, j0f.r(-2, -2, 5));
        } else {
            i = 5;
            l.addView(imageView2, j0f.o(-2, -2));
            l.addView(textView3, j0f.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(ag6.M0(2131751248, null), new mt0(this));
            alertDialog$Builder.g(ag6.M0(2131752562, null), null);
        } else {
            TextView textView4 = new TextView(activity);
            jwb.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            io9.p(textView4, (ag6.a0 ? i : 3) | 48, null, 2131751255);
            linearLayout.addView(textView4, j0f.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(ag6.M0(2131747505, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(qdVar);
        } else {
            showDialog(qdVar);
        }
    }

    public final void u0() {
        u31.e();
        TLRPC.TL_payments_starsRevenueStats h = ju0.g(this.currentAccount).h(this.b, false);
        long j = h == null ? 0L : h.status.available_balance.amount;
        if (j < getMessagesController().n4.B2.f()) {
            this.Y = true;
            this.Z = j;
        } else {
            this.Y = false;
            j = getMessagesController().n4.B2.f();
            this.Z = j;
        }
        this.X = true;
        this.a0.setText(Long.toString(j));
        wt0 wt0Var = this.a0;
        wt0Var.setSelection(wt0Var.getText().length());
        this.X = false;
        lt0 lt0Var = this.t0;
        pl.r(lt0Var);
        lt0Var.run();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(rfc rfcVar) {
        boolean I = rfcVar.I(l6b.class);
        Object obj = rfcVar.H;
        if (I) {
            Activity parentActivity = getParentActivity();
            int i = this.currentAccount;
            hvb resourceProvider = getResourceProvider();
            t6b.l1(parentActivity, true, this.b, i, (TL_stars.StarsTransaction) obj, resourceProvider);
            return;
        }
        if (obj instanceof TL_stats.BroadcastRevenueTransaction) {
            jk1.N(getParentActivity(), this.currentAccount, (TL_stats.BroadcastRevenueTransaction) rfcVar.H, this.b, this.resourceProvider);
        } else if (rfcVar.d == 2) {
            presentFragment(new oh1(this.b));
        }
    }

    public final void w0(TL_stars.StarsAmount starsAmount, int i) {
        if (this.U == null || this.V == null) {
            return;
        }
        long j = (long) (this.j0 * starsAmount.amount * 100.0d);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(t6b.b1(false, TextUtils.concat("XTR ", t6b.H0(starsAmount, 0.8f, ' ')), 1.0f, null));
        int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(this.T, indexOf, spannableStringBuilder.length(), 33);
        }
        this.U.setText(spannableStringBuilder);
        this.V.setText("≈" + bj0.h().e(j, "USD"));
        this.W.setVisibility(j > 0 ? 0 : 8);
        if (this.Y) {
            this.X = true;
            wt0 wt0Var = this.a0;
            long j2 = starsAmount.amount;
            this.Z = j2;
            wt0Var.setText(Long.toString(j2));
            wt0 wt0Var2 = this.a0;
            wt0Var2.setSelection(wt0Var2.getText().length());
            this.X = false;
            this.b0.setEnabled(this.Z > 0);
        }
        this.Q = i;
        lt0 lt0Var = this.t0;
        pl.r(lt0Var);
        lt0Var.run();
    }

    public final void y0() {
        View view = this.r;
        if (view == null) {
            return;
        }
        dn0 dn0Var = this.s;
        view.setTranslationY(this.f != null ? (-(1.0f - (dn0Var == null ? 0.0f : dn0Var.e))) * pl.M(44.0f) : 0.0f);
    }

    public final void z0() {
        ub ubVar = this.b0;
        if (!ubVar.e0 || ubVar.R) {
            return;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        byte b = 1;
        if (this.Q > currentTime) {
            this.k0 = c41.b0(this).Q(R.raw.timer_3, 36, pl.U2(ag6.a0(null, null, 2131752925, x0(this.Q - currentTime)))).j();
            return;
        }
        if (this.Z < getMessagesController().n4.B2.f()) {
            c41.b0(this).M(getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate(), pl.P2(ag6.G((int) getMessagesController().n4.B2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new lt0(this, b), null)).j();
            return;
        }
        long j = this.Z;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        ot0 ot0Var = new ot0((Object) this, j, (Object) twoStepVerificationActivity, (byte) 0);
        twoStepVerificationActivity.a0 = (byte) 1;
        twoStepVerificationActivity.c0 = ot0Var;
        this.b0.setLoading(true);
        twoStepVerificationActivity.x0(new nt0(this, twoStepVerificationActivity, b));
    }
}
