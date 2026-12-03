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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class yt0 extends e implements zr7 {
    public final gk1 E;
    public final gk1 F;
    public final gk1 G;
    public final gk1 H;
    public final gk1 I;
    public final gk1 J;
    public final SpannableStringBuilder K;
    public d5b L;
    public FrameLayout M;
    public FrameLayout N;
    public voc O;
    public boolean P;
    public int Q;
    public u1 R;
    public LinearLayout S;
    public RelativeSizeSpan T;
    public un U;
    public un V;
    public ut0 W;
    public boolean X;
    public boolean Y;
    public long Z;
    public final boolean a;
    public vt0 a0;
    public final long b;
    public ub b0;
    public final boolean c;
    public a61 c0;
    public t92 d;
    public final mo2[] d0;
    public pfc e;
    public u1 e0;
    public mqa f;
    public RelativeSizeSpan f0;
    public un g0;
    public xv8 h;
    public un h0;
    public a61 i0;
    public double j0;
    public t31 k0;
    public SpannableStringBuilder l0;
    public SpannableStringBuilder m0;
    public int n;
    public SpannableStringBuilder n0;
    public boolean o0;
    public a7b p0;
    public a7b q0;
    public View r;
    public DecimalFormat r0;
    public cn0 s;
    public SpannableStringBuilder s0;
    public final kt0 t0;
    public final int u0;
    public TLRPC.TL_payments_starsRevenueStats w;
    public TLRPC.TL_starsRevenueStatus x;
    public a7b y;

    /* JADX WARN: Multi-variable type inference failed */
    public yt0(int i, long j) {
        super(null);
        this.n = -1;
        this.E = gk1.a("XTR", of6.M0(2131752934, null));
        this.F = gk1.a("XTR", of6.M0(2131752932, null));
        this.G = gk1.a("XTR", of6.M0(2131752931, null));
        this.H = gk1.a("TON", of6.M0(2131753009, null));
        this.I = gk1.a("TON", of6.M0(2131753008, null));
        this.J = gk1.a("TON", of6.M0(2131753007, null));
        this.X = false;
        this.Y = true;
        this.d0 = new mo2[1];
        this.t0 = new kt0(this, (byte) 0);
        this.u0 = -1;
        this.a = i;
        this.b = j;
        boolean z = j == getUserConfig().e();
        this.c = z;
        if (i == 0) {
            iu0.g(this.currentAccount).r(j);
            if (!z) {
                iu0.g(this.currentAccount).l(j);
            }
        } else if (i == 1) {
            iu0 g = iu0.g(this.currentAccount);
            Long l = (Long) g.d.get(Long.valueOf(j));
            g.j(j, l == null || System.currentTimeMillis() - l.longValue() > 30000);
        }
        this.K = ol.E2(ol.O2(z ? of6.H(',', "SelfStarsWithdrawInfo", (int) getMessagesController().l4.A2.f()) : of6.M0(2131752930, null), -1, 0, new kt0(this, (byte) 2), null), true);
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
        return of6.a0(null, null, 2131747036, String.format(locale, "%02d", Integer.valueOf(i2)), String.format(locale, "%02d", Integer.valueOf(i4)), String.format(locale, "%02d", Integer.valueOf(i6)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v131, types: [android.widget.FrameLayout] */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        mqa mqaVar;
        byte b = 8;
        byte b2 = 1;
        if (this.a || !this.c) {
            mqa mqaVar2 = new mqa(context);
            this.f = mqaVar2;
            mqaVar2.setCommonInsetsManagedExternally(true);
            this.f.setGeometry(new uu2(this));
            mqa mqaVar3 = this.f;
            mqaVar3.getClass();
            this.h = new xv8(b, context, mqaVar3);
            mqaVar = this.f;
        } else {
            this.f = null;
            this.h = null;
            mqaVar = new FrameLayout(context);
        }
        FrameLayout frameLayout = mqaVar;
        frameLayout.setBackgroundColor(getThemedColor(wtb.a7));
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        this.d = new t92(context, null, false, getResourceProvider());
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.b));
        this.d.k(X1, true);
        this.simpleActionBar.setTitle(lhc.r(X1));
        boolean z7 = this.a;
        ara araVar = this.simpleActionBar;
        if (z7) {
            araVar.setSubtitle(of6.M0(2131752921, null));
        } else {
            araVar.setSubtitle(of6.M0(2131752922, null));
        }
        this.simpleActionBar.setBackButtonDrawable(new de0(false));
        this.simpleActionBar.setActionBarMenuOnItemClick(new r8(this, (byte) 10));
        this.simpleActionBar.setBackground(null);
        d5b d5bVar = (this.a || this.f == null) ? null : new d5b(context, this.currentAccount, false, this.b, getClassGuid(), getResourceProvider(), this.f);
        this.L = d5bVar;
        if (this.a) {
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.M = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.M.setClipToPadding(false);
            pc9 pc9Var = new pc9(context, this.resourceProvider, this.f);
            this.O = pc9Var;
            pc9Var.setAdapter(new wt0(this, context, pc9Var));
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.N = frameLayout3;
            frameLayout3.setPadding(ol.M(4.0f), ol.M(4.0f), ol.M(4.0f), ol.M(4.0f));
            this.N.addView(pc9Var.k(-2, true), sye.e(-1, 48, 48));
            this.M.addView(pc9Var, sye.c(-1.0f, -1));
        } else if (d5bVar != null) {
            this.O = d5bVar.getViewPager();
            this.N = this.L.getTabsContainer();
        }
        u1 u1Var = new u1(b2, context, z);
        this.R = u1Var;
        u1Var.setOrientation(1);
        u1 u1Var2 = this.R;
        int i = wtb.d6;
        uub.h(i, getResourceProvider(), u1Var2);
        this.R.setPadding(0, 0, 0, ol.M(17.0f));
        un unVar = new un(context, false, true, true);
        this.U = unVar;
        unVar.setTypeface(ol.o());
        un unVar2 = this.U;
        int i2 = wtb.G6;
        uub.U(unVar2, i2, getResourceProvider());
        this.U.setTextSize(ol.M(32.0f));
        this.U.setGravity(17);
        this.T = new RelativeSizeSpan(0.6770833f);
        this.R.addView(this.U, sye.t(-1, 38, 49, 22, 15, 22, 0));
        un unVar3 = new un(context, true, true, true);
        this.V = unVar3;
        unVar3.setGravity(17);
        un unVar4 = this.V;
        int i3 = wtb.y6;
        uub.U(unVar4, i3, getResourceProvider());
        this.V.setTextSize(ol.M(14.0f));
        this.R.addView(this.V, sye.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        ut0 ut0Var = new ut0(z6 ? 1 : 0, context, this);
        this.W = ut0Var;
        ut0Var.setText(of6.M0(2131752926, null));
        this.W.setLeftPadding(ol.M(36.0f));
        vt0 vt0Var = new vt0(context, (byte) (z5 ? 1 : 0));
        this.a0 = vt0Var;
        vt0Var.setFocusable(false);
        uub.X(this.a0, i2, getResourceProvider());
        this.a0.setCursorSize(ol.M(20.0f));
        this.a0.setCursorWidth(1.5f);
        this.a0.setBackground(null);
        this.a0.setTextSize(1, 18.0f);
        this.a0.setMaxLines(1);
        int M = ol.M(16.0f);
        this.a0.setPadding(ol.M(6.0f), M, M, M);
        byte b3 = 2;
        this.a0.setInputType(2);
        this.a0.setTypeface(Typeface.DEFAULT);
        uub.C(this.a0, wtb.lg, getResourceProvider());
        uub.y(this.a0, wtb.mg, getResourceProvider());
        byte b4 = 3;
        this.a0.setGravity(of6.a0 ? 5 : 3);
        this.a0.setOnFocusChangeListener(new rt0(this, z4 ? 1 : 0));
        this.a0.addTextChangedListener(new b7(this, b3));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(R.drawable.star_small_inner);
        linearLayout.addView(imageView, sye.q(-2, -2, 0.0f, 19, 14, 0, 0, 0));
        linearLayout.addView(this.a0, sye.p(-1, -2, 1.0f, ds7.D1));
        this.W.e(this.a0);
        this.W.addView(linearLayout, sye.e(-1, -2, 48));
        this.a0.setOnEditorActionListener(new j(this, b4));
        this.R.addView(this.W, sye.t(-1, -2, 1, 18, 14, 18, 2));
        this.W.setVisibility(8);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.S = linearLayout2;
        linearLayout2.setOrientation(0);
        ub ubVar = new ub(context, true, getResourceProvider(), b4);
        ubVar.setRoundRadius(24);
        this.b0 = ubVar;
        ubVar.setEnabled(yg7.s1(this.currentAccount).l4.d3.f);
        this.b0.i(of6.M0(2131752942, null), false, true);
        ub ubVar2 = this.b0;
        final boolean z8 = z3 ? 1 : 0;
        ubVar2.setOnClickListener(new View.OnClickListener(this) { // from class: tt0
            public final /* synthetic */ yt0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b5 = z8;
                yt0 yt0Var = this.b;
                switch (b5) {
                    case 0:
                        yt0Var.z0();
                        break;
                    default:
                        yt0Var.q0(view);
                        break;
                }
            }
        });
        a61 a61Var = new a61(getResourceProvider(), context, true);
        a61Var.setRoundRadius(24);
        this.c0 = a61Var;
        a61Var.setEnabled(true);
        this.c0.i(of6.M0(2131748117, null), false, true);
        this.c0.setOnClickListener(new t(this, context, (byte) 24));
        this.S.addView(this.b0, sye.p(-1, 48, 1.0f, ds7.D1));
        if (!this.c) {
            this.S.addView(new Space(context), sye.p(8, 48, 0.0f, ds7.D1));
            this.S.addView(this.c0, sye.p(-1, 48, 1.0f, ds7.D1));
        }
        this.R.addView(this.S, sye.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        u1 u1Var3 = new u1((byte) 2, context, z2 ? 1 : 0);
        this.e0 = u1Var3;
        u1Var3.setOrientation(1);
        uub.h(i, this.resourceProvider, this.e0);
        this.e0.setPadding(0, 0, 0, ol.M(17.0f));
        un unVar5 = new un(context, false, true, true);
        this.g0 = unVar5;
        unVar5.setTypeface(ol.o());
        uub.U(this.g0, i2, this.resourceProvider);
        this.g0.setTextSize(ol.M(32.0f));
        this.g0.setGravity(17);
        this.f0 = new RelativeSizeSpan(0.6770833f);
        this.e0.addView(this.g0, sye.t(-1, 38, 49, 22, 15, 22, 0));
        un unVar6 = new un(context, true, true, true);
        this.h0 = unVar6;
        unVar6.setGravity(17);
        uub.U(this.h0, i3, this.resourceProvider);
        this.h0.setTextSize(ol.M(14.0f));
        this.e0.addView(this.h0, sye.d(-1, 17.0f, 49, 22.0f, 4.0f, 22.0f, 0.0f));
        a61 a61Var2 = new a61(this.resourceProvider, context, true);
        a61Var2.setRoundRadius(24);
        this.i0 = a61Var2;
        a61Var2.setEnabled(yg7.s1(this.currentAccount).l4.d3.f);
        final byte b5 = 1;
        this.i0.i(of6.M0(this.c ? 2131748118 : 2131748094, null), false, true);
        this.i0.setVisibility(8);
        this.i0.setOnClickListener(new View.OnClickListener(this) { // from class: tt0
            public final /* synthetic */ yt0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b52 = b5;
                yt0 yt0Var = this.b;
                switch (b52) {
                    case 0:
                        yt0Var.z0();
                        break;
                    default:
                        yt0Var.q0(view);
                        break;
                }
            }
        });
        this.e0.addView(this.i0, sye.d(-1, 48.0f, 55, 18.0f, 13.0f, 18.0f, 0.0f));
        pfc pfcVar = new pfc(this, new ot0(this, (byte) 1), new lt0(this), new on0(this, (byte) 5));
        this.e = pfcVar;
        pfcVar.y1();
        pfc pfcVar2 = this.e;
        pfcVar2.g3.r = false;
        pfcVar2.setCaptureSectionsDecoratorAllowed(true);
        this.e.setClipToPadding(false);
        this.e.setOverScrollMode(0);
        mqa mqaVar4 = this.f;
        pfc pfcVar3 = this.e;
        if (mqaVar4 != null) {
            getParentActivity();
            eh2 eh2Var = new eh2((Object) mqaVar4, (byte) 5);
            pfcVar3.f3 = eh2Var;
            pfcVar3.setLayoutManager(eh2Var);
            this.f.v(this.e, new lt0(this));
            this.f.y(this.a ? this.M : this.L, this.O, new lt0(this));
            FrameLayout frameLayout4 = this.N;
            this.f.z(frameLayout4);
            frameLayout4.setLayoutParams(sye.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        } else {
            frameLayout.addView(pfcVar3, sye.c(-1.0f, -1));
        }
        this.fragmentView = frameLayout;
        getBaseSimpleGlass().j(frameLayout, this.e, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.r = new View(getParentActivity());
        frameLayout.addView(this.r, frameLayout.indexOfChild(this.f != null ? this.N : this.simpleActionBar), sye.e(-1, 0, 48));
        this.r.setBackground(getBaseSimpleGlass().b(this.r));
        cn0 cn0Var = new cn0(0, new lt0(this), j63.h, 380L, false);
        this.s = cn0Var;
        mqa mqaVar5 = this.f;
        cn0Var.a(mqaVar5 != null && mqaVar5.f0, false);
        if (this.f != null) {
            getBaseSimpleGlass().n = this.f;
            d5b d5bVar2 = this.L;
            d25 d25Var = this.glassEngine;
            if (d5bVar2 != null) {
                d5bVar2.setGlassEngine(d25Var);
            } else {
                d25Var.c(this.O);
            }
            getBaseSimpleGlass().o = new bh0(this, new rd(frameLayout, (byte) 1), (byte) 2);
            View view = this.N;
            gm0 c = getBaseSimpleGlass().c.c(view, null, false);
            c.q(h0e.l(this.resourceProvider));
            c.r(ol.M(9.66f));
            c.s(ol.M(18.0f));
            view.setBackground(c);
        }
        ol.C2(this.d.e);
        frameLayout.addView(this.d.e, sye.e(42, 42, 53));
        m0();
        return this.fragmentView;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.D3 && ((Long) objArr[0]).longValue() == this.b) {
            n0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return ol.B(wtb.w0(null, wtb.d6, false)) > 0.721f;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        voc vocVar = this.O;
        if (vocVar == null || !vocVar.canScrollHorizontally(-1)) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void m0() {
        if (this.e != null) {
            ol.w3(this.d.e, 0, ((a.getCurrentActionBarHeight() - ol.M(42.0f)) / 2) + this.mSystemInsets.b, ol.M(6.0f), 0);
            pfc pfcVar = this.e;
            eu5 eu5Var = this.mSystemInsets;
            ch0.i(pfcVar, eu5Var.b, eu5Var.d, a.getCurrentActionBarHeight(), 0);
            if (this.f != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
                this.f.A(-marginLayoutParams.topMargin, -marginLayoutParams.bottomMargin);
                mqa mqaVar = this.f;
                mqaVar.C();
                mqaVar.requestLayout();
                mqaVar.invalidate();
            }
            if (this.r != null) {
                int currentActionBarHeight = a.getCurrentActionBarHeight() + this.mSystemInsets.b + (this.f != null ? ol.M(44.0f) : 0);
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
        TLRPC.TL_payments_starsRevenueStats h = iu0.g(this.currentAccount).h(this.b, false);
        if (h == this.w) {
            if ((h == null ? null : h.status) == this.x) {
                return;
            }
        }
        this.w = h;
        this.x = h == null ? null : h.status;
        if (h != null) {
            this.j0 = h.usd_rate;
            a7b g0 = o7b.g0(h.revenue_graph, of6.M0(2131752936, null), 2, false);
            this.y = g0;
            if (g0 != null && (pl1Var = g0.d) != null && (arrayList = pl1Var.d) != null && !arrayList.isEmpty() && this.y.d.d.get(0) != null) {
                a7b a7bVar = this.y;
                a7bVar.h = true;
                ((ol1) a7bVar.d.d.get(0)).g = wtb.pk;
                this.y.d.h = (float) ((1.0d / this.j0) / 100.0d);
            }
            TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus = h.status;
            w0(tL_starsRevenueStatus.available_balance, tL_starsRevenueStatus.next_withdrawal_at);
            pfc pfcVar = this.e;
            if (pfcVar != null) {
                mqa mqaVar = this.f;
                boolean z = mqaVar != null && mqaVar.f0;
                pfcVar.g3.O(mqaVar == null);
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
        iu0 g = iu0.g(this.currentAccount);
        boolean z = this.a;
        if (!z) {
            arrayList.add(bec.h(2, this.u0, this.y));
            arrayList.add(bec.C(-1, null));
            arrayList.add(bec.b(of6.M0(2131752935, null)));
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
            arrayList.add(bec.w(this.E));
            arrayList.add(bec.w(this.F));
            arrayList.add(bec.w(this.G));
            arrayList.add(bec.C(-2, of6.M0(this.c ? 2131745360 : 2131752933, null)));
            arrayList.add(bec.b(of6.M0(2131752945, null)));
            arrayList.add(bec.j(1, this.R));
            arrayList.add(bec.C(-3, this.K));
            if (this.c) {
                return;
            }
            if (getMessagesController().l4.M2.f) {
                arrayList.add(yb.i(2, wtb.v0(wtb.lk, this.resourceProvider), ua2.b0(of6.M0(2131753130, null)), of6.M0(2131753131, null)));
                arrayList.add(bec.C(-4, null));
            }
            this.n = arrayList.size();
            arrayList.add(bec.n(this.h, -2));
            return;
        }
        if (z) {
            TLRPC.TL_payments_starsRevenueStats j = g.j(this.b, true);
            byte b = 3;
            if (!this.c) {
                SpannableStringBuilder spannableStringBuilder = this.l0;
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = ol.E2(ol.O2(of6.a0(null, null, 2131753021, 50), -1, 3, new kt0(this, b), this.resourceProvider), true);
                    this.l0 = spannableStringBuilder;
                }
                arrayList.add(bec.g(spannableStringBuilder));
            }
            a7b a7bVar = this.p0;
            if (a7bVar == null && j != null) {
                a7bVar = o7b.g0(j.top_hours_graph, of6.M0(2131753023, null), 0, false);
                this.p0 = a7bVar;
                if (a7bVar != null) {
                    a7bVar.n = true;
                }
            }
            if (a7bVar != null && !a7bVar.l) {
                arrayList.add(bec.h(5, this.u0, a7bVar));
                arrayList.add(bec.C(-1, null));
            }
            a7b a7bVar2 = this.q0;
            if (a7bVar2 != null || j == null) {
                i = 2;
            } else {
                TL_stats.StatsGraph statsGraph = j.revenue_graph;
                if (statsGraph != null) {
                    statsGraph.rate = (float) (1.0E7d / j.usd_rate);
                }
                i = 2;
                a7bVar2 = o7b.g0(statsGraph, of6.M0(2131753022, null), 2, false);
                this.q0 = a7bVar2;
            }
            if (a7bVar2 != null && !a7bVar2.l) {
                arrayList.add(bec.h(i, this.u0, a7bVar2));
                arrayList.add(bec.C(-2, null));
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
                this.h0.setText("≈" + aj0.h().e(j3, "USD"));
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
                arrayList.add(bec.b(of6.M0(2131753010, null)));
                arrayList.add(bec.w(this.H));
                arrayList.add(bec.w(this.I));
                arrayList.add(bec.w(this.J));
                SpannableStringBuilder spannableStringBuilder3 = this.m0;
                if (spannableStringBuilder3 == null) {
                    spannableStringBuilder3 = ol.E2(ol.O2(of6.M0(2131753006, null), -1, 3, new kt0(this, (byte) 4), this.resourceProvider), true);
                    this.m0 = spannableStringBuilder3;
                }
                arrayList.add(bec.C(-4, spannableStringBuilder3));
            }
            arrayList.add(bec.b(of6.M0(2131753027, null)));
            arrayList.add(bec.k(this.e0));
            SpannableStringBuilder spannableStringBuilder4 = this.n0;
            if (spannableStringBuilder4 == null) {
                spannableStringBuilder4 = ol.E2(ol.O2(of6.M0(yg7.s1(this.currentAccount).l4.d3.f ? 2131753026 : 2131753024, null), -1, 3, new kt0(this, (byte) 5), null), true);
                this.n0 = spannableStringBuilder4;
            }
            arrayList.add(bec.C(-5, spannableStringBuilder4));
            this.n = arrayList.size();
            arrayList.add(bec.n(this.h, -2));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ds7.f(this.currentAccount).b(this, ds7.D3);
        n0();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        this.P = true;
        ds7.f(this.currentAccount).n(this, ds7.D3);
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
                t92Var.i(wtb.w0(null, wtb.Fj, false), wtb.w0(null, wtb.Gj, false));
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    public final void p0(boolean z, long j, TLRPC.InputCheckPasswordSRP inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        TLRPC.TL_payments_getStarsRevenueWithdrawalUrl tL_payments_getStarsRevenueWithdrawalUrl;
        Activity parentActivity = getParentActivity();
        TLRPC.User f = xgc.h(this.currentAccount).f();
        if (parentActivity == null || f == null) {
            return;
        }
        long j2 = this.b;
        if (z) {
            tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
            tL_payments_getStarsRevenueWithdrawalUrl.ton = false;
            tL_payments_getStarsRevenueWithdrawalUrl.peer = yg7.s1(this.currentAccount).j1(j2);
            if (inputCheckPasswordSRP == null) {
                inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
            tL_payments_getStarsRevenueWithdrawalUrl.flags |= 2;
            tL_payments_getStarsRevenueWithdrawalUrl.amount = j;
        } else {
            tL_payments_getStarsRevenueWithdrawalUrl = new TLRPC.TL_payments_getStarsRevenueWithdrawalUrl();
            tL_payments_getStarsRevenueWithdrawalUrl.ton = true;
            tL_payments_getStarsRevenueWithdrawalUrl.peer = yg7.s1(this.currentAccount).j1(j2);
            if (inputCheckPasswordSRP == null) {
                inputCheckPasswordSRP = new TLRPC.TL_inputCheckPasswordEmpty();
            }
            tL_payments_getStarsRevenueWithdrawalUrl.password = inputCheckPasswordSRP;
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueWithdrawalUrl, new pt0(this, twoStepVerificationActivity, parentActivity, z, j));
    }

    public final void q0(View view) {
        if (!view.isEnabled() || this.i0.R) {
            return;
        }
        if (this.c && i55.c(this.currentAccount)) {
            i55.g(this, this.H.d, new ot0(this, (byte) 0));
            return;
        }
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        o oVar = new o(this, twoStepVerificationActivity, (byte) 24);
        twoStepVerificationActivity.a0 = (byte) 1;
        twoStepVerificationActivity.c0 = oVar;
        this.i0.setLoading(true);
        twoStepVerificationActivity.x0(new mt0(this, twoStepVerificationActivity, (byte) 0));
    }

    public final void r0(Context context, View view) {
        if (view.isEnabled()) {
            a61 a61Var = this.c0;
            if (a61Var.R) {
                return;
            }
            a61Var.setLoading(true);
            TLRPC.TL_payments_getStarsRevenueAdsAccountUrl tL_payments_getStarsRevenueAdsAccountUrl = new TLRPC.TL_payments_getStarsRevenueAdsAccountUrl();
            tL_payments_getStarsRevenueAdsAccountUrl.peer = yg7.s1(this.currentAccount).j1(this.b);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_payments_getStarsRevenueAdsAccountUrl, new xl(this, context, (byte) 5));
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
                k11.w(getParentActivity(), ((TL_stats.TL_broadcastRevenueWithdrawalUrl) tLObject).url, false);
                return;
            } else {
                if (tLObject instanceof TLRPC.TL_payments_starsRevenueWithdrawalUrl) {
                    this.Y = true;
                    k11.w(getParentActivity(), ((TLRPC.TL_payments_starsRevenueWithdrawalUrl) tLObject).url, false);
                    return;
                }
                return;
            }
        }
        if (!"PASSWORD_MISSING".equals(tL_error.text) && !tL_error.text.startsWith("PASSWORD_TOO_FRESH_") && !tL_error.text.startsWith("SESSION_TOO_FRESH_")) {
            if ("SRP_ID_INVALID".equals(tL_error.text)) {
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.getPassword(), new gc7((byte) 1, j, this, twoStepVerificationActivity, z), 8);
                return;
            }
            if (twoStepVerificationActivity != null) {
                twoStepVerificationActivity.t0();
                twoStepVerificationActivity.finishFragment();
            }
            b41.e0(tL_error);
            return;
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.t0();
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(activity);
        String M0 = of6.M0(2131751254, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setPadding(ol.M(24.0f), ol.M(2.0f), ol.M(24.0f), 0);
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        TextView textView = new TextView(activity);
        int i2 = wtb.j5;
        uub.X(textView, i2, null);
        textView.setTextSize(1, 16.0f);
        textView.setGravity((of6.a0 ? 5 : 3) | 48);
        textView.setText(ol.T2(of6.M0(2131742408, null)));
        linearLayout.addView(textView, sye.o(-1, -2));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout.addView(linearLayout2, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(R.drawable.list_circle);
        imageView.setPadding(of6.a0 ? ol.M(11.0f) : 0, ol.M(9.0f), of6.a0 ? 0 : ol.M(11.0f), 0);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.s(imageView, i2, null, mode);
        TextView textView2 = new TextView(activity);
        uub.X(textView2, i2, null);
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity((of6.a0 ? 5 : 3) | 48);
        textView2.setText(ol.T2(of6.M0(2131751257, null)));
        if (of6.a0) {
            linearLayout2.addView(textView2, sye.o(-1, -2));
            linearLayout2.addView(imageView, sye.r(-2, -2, 5));
        } else {
            linearLayout2.addView(imageView, sye.o(-2, -2));
            linearLayout2.addView(textView2, sye.o(-1, -2));
        }
        LinearLayout m = wt2.m(activity, 0);
        linearLayout.addView(m, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
        ImageView imageView2 = new ImageView(activity);
        imageView2.setImageResource(R.drawable.list_circle);
        imageView2.setPadding(of6.a0 ? ol.M(11.0f) : 0, ol.M(9.0f), of6.a0 ? 0 : ol.M(11.0f), 0);
        uub.s(imageView2, i2, null, mode);
        TextView textView3 = new TextView(activity);
        uub.X(textView3, i2, null);
        textView3.setTextSize(1, 16.0f);
        textView3.setGravity((of6.a0 ? 5 : 3) | 48);
        textView3.setText(ol.T2(of6.M0(2131751256, null)));
        if (of6.a0) {
            m.addView(textView3, sye.o(-1, -2));
            i = 5;
            m.addView(imageView2, sye.r(-2, -2, 5));
        } else {
            i = 5;
            m.addView(imageView2, sye.o(-2, -2));
            m.addView(textView3, sye.o(-1, -2));
        }
        if ("PASSWORD_MISSING".equals(tL_error.text)) {
            alertDialog$Builder.j(of6.M0(2131751248, null), new lt0(this));
            alertDialog$Builder.g(of6.M0(2131752562, null), null);
        } else {
            TextView textView4 = new TextView(activity);
            uub.X(textView4, i2, null);
            textView4.setTextSize(1, 16.0f);
            cn9.q(textView4, (of6.a0 ? i : 3) | 48, null, 2131751255);
            linearLayout.addView(textView4, sye.k(0.0f, 11.0f, 0.0f, 0.0f, -1, -2));
            alertDialog$Builder.g(of6.M0(2131747545, null), null);
        }
        if (twoStepVerificationActivity != null) {
            twoStepVerificationActivity.showDialog(pdVar);
        } else {
            showDialog(pdVar);
        }
    }

    public final void u0() {
        t31.e();
        TLRPC.TL_payments_starsRevenueStats h = iu0.g(this.currentAccount).h(this.b, false);
        long j = h == null ? 0L : h.status.available_balance.amount;
        if (j < getMessagesController().l4.A2.f()) {
            this.Y = true;
            this.Z = j;
        } else {
            this.Y = false;
            j = getMessagesController().l4.A2.f();
            this.Z = j;
        }
        this.X = true;
        this.a0.setText(Long.toString(j));
        vt0 vt0Var = this.a0;
        vt0Var.setSelection(vt0Var.getText().length());
        this.X = false;
        kt0 kt0Var = this.t0;
        ol.r(kt0Var);
        kt0Var.run();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(bec becVar) {
        boolean I = becVar.I(y4b.class);
        Object obj = becVar.H;
        if (I) {
            Activity parentActivity = getParentActivity();
            int i = this.currentAccount;
            rtb resourceProvider = getResourceProvider();
            e5b.l1(parentActivity, true, this.b, i, (TL_stars.StarsTransaction) obj, resourceProvider);
            return;
        }
        if (obj instanceof TL_stats.BroadcastRevenueTransaction) {
            jk1.N(getParentActivity(), this.currentAccount, (TL_stats.BroadcastRevenueTransaction) becVar.H, this.b, this.resourceProvider);
        } else if (becVar.d == 2) {
            presentFragment(new oh1(this.b));
        }
    }

    public final void w0(TL_stars.StarsAmount starsAmount, int i) {
        if (this.U == null || this.V == null) {
            return;
        }
        long j = (long) (this.j0 * starsAmount.amount * 100.0d);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(e5b.b1(false, TextUtils.concat("XTR ", e5b.H0(starsAmount, 0.8f, ' ')), 1.0f, null));
        int indexOf = TextUtils.indexOf(spannableStringBuilder, ".");
        if (indexOf >= 0) {
            spannableStringBuilder.setSpan(this.T, indexOf, spannableStringBuilder.length(), 33);
        }
        this.U.setText(spannableStringBuilder);
        this.V.setText("≈" + aj0.h().e(j, "USD"));
        this.W.setVisibility(j > 0 ? 0 : 8);
        if (this.Y) {
            this.X = true;
            vt0 vt0Var = this.a0;
            long j2 = starsAmount.amount;
            this.Z = j2;
            vt0Var.setText(Long.toString(j2));
            vt0 vt0Var2 = this.a0;
            vt0Var2.setSelection(vt0Var2.getText().length());
            this.X = false;
            this.b0.setEnabled(this.Z > 0);
        }
        this.Q = i;
        kt0 kt0Var = this.t0;
        ol.r(kt0Var);
        kt0Var.run();
    }

    public final void y0() {
        View view = this.r;
        if (view == null) {
            return;
        }
        cn0 cn0Var = this.s;
        view.setTranslationY(this.f != null ? (-(1.0f - (cn0Var == null ? 0.0f : cn0Var.e))) * ol.M(44.0f) : 0.0f);
    }

    public final void z0() {
        ub ubVar = this.b0;
        if (!ubVar.e0 || ubVar.R) {
            return;
        }
        int currentTime = getConnectionsManager().getCurrentTime();
        byte b = 1;
        if (this.Q > currentTime) {
            this.k0 = b41.b0(this).Q(R.raw.timer_3, 36, ol.T2(of6.a0(null, null, 2131752925, x0(this.Q - currentTime)))).j();
            return;
        }
        if (this.Z < getMessagesController().l4.A2.f()) {
            b41.b0(this).M(getParentActivity().getResources().getDrawable(R.drawable.star_small_inner).mutate(), ol.O2(of6.G((int) getMessagesController().l4.A2.f(), "BotStarsWithdrawMinLimit", new Object[0]), -1, 0, new kt0(this, b), null)).j();
            return;
        }
        long j = this.Z;
        TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
        nt0 nt0Var = new nt0((Object) this, j, (Object) twoStepVerificationActivity, (byte) 0);
        twoStepVerificationActivity.a0 = (byte) 1;
        twoStepVerificationActivity.c0 = nt0Var;
        this.b0.setLoading(true);
        twoStepVerificationActivity.x0(new mt0(this, twoStepVerificationActivity, b));
    }
}
