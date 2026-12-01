// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class vmb extends c45 implements jr7 {
    public FrameLayout S;
    public ixc T;
    public k4b U;
    public wpa V;
    public hv8 W;
    public View X;
    public qm0 Y;
    public qm0 Z;
    public qm0 a0;
    public int c0;
    public int d0;
    public boolean e0;
    public boolean f0;
    public hv8 h0;
    public final boolean i0;
    public LinearLayout j0;
    public SpannableStringBuilder k0;
    public hn l0;
    public hn m0;
    public LinearLayout n0;
    public o51 o0;
    public boolean p0;
    public boolean q0;
    public boolean r0;
    public vb s0;
    public int b0 = -1;
    public final ubb g0 = new ubb(this, 16);

    public vmb() {
        boolean z;
        a.t();
        if (r11.a()) {
            z = true;
        } else {
            a.q();
            z = false;
        }
        this.i0 = z;
        this.N = true;
    }

    public final void B0() {
        F0();
        tb9 tb9Var = this.c;
        if (tb9Var == null || this.V == null || tb9Var.getLayoutParams() == null) {
            return;
        }
        int y = m00.y(48.0f, this.c0, -gl.M(8.0f));
        int y2 = m00.y(48.0f, this.d0, -gl.M(8.0f));
        gl.w3(this.c, 0, y, 0, y2);
        tb9 tb9Var2 = this.c;
        int i = -y;
        tb9Var2.setPadding(tb9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.d0 - y2);
        this.V.A(i, -y2);
    }

    public final void C0(ArrayList arrayList, oec oecVar) {
        tb9 tb9Var;
        wpa wpaVar = this.V;
        boolean z = wpaVar != null && wpaVar.f0;
        this.b0 = -1;
        if (getParentActivity() != null) {
            i2b v = i2b.v(this.currentAccount, true);
            sb sbVar = (sb) super.n0(getParentActivity());
            fdc fdcVar = new fdc(-2);
            fdcVar.c = sbVar;
            arrayList.add(fdcVar);
            arrayList.add(fdc.k(this.j0));
            boolean z2 = this.i0;
            if (z2 && !p45.c(this.currentAccount)) {
                arrayList.add(fdc.D(ve6.M0(2131749277, null)));
            }
            boolean K = v.K(0);
            this.p0 = K;
            if (!K) {
                arrayList.add(fdc.m(this.h0));
                return;
            }
            if (!z2 || p45.c(this.currentAccount)) {
                arrayList.add(fdc.D(null));
            }
            this.b0 = arrayList.size();
            arrayList.add(fdc.n(this.W, -2));
            if (!z || (tb9Var = this.c) == null) {
                return;
            }
            ubb ubbVar = this.g0;
            tb9Var.removeCallbacks(ubbVar);
            this.c.post(ubbVar);
        }
    }

    public final void D0(int i) {
        fdc G;
        vb vbVar = this.s0;
        if (vbVar == null || (G = vbVar.G(i)) == null) {
            return;
        }
        int i2 = G.d;
        if (i2 == -1) {
            this.s0.O(true);
            return;
        }
        if (i2 == -2) {
            i2b.v(this.currentAccount, true).r();
            qz4.a1(true, ak0.a(this.currentAccount).b());
        } else if (i2 == -3) {
            i2b.v(this.currentAccount, true).V();
            this.s0.O(true);
        } else if (i2 == -4) {
            if (fg7.s1(this.currentAccount).x2()) {
                i5.b(this.currentAccount);
            } else {
                presentFragment(new bh1(getUserConfig().e()));
            }
        }
    }

    public final void E0() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        i2b v = i2b.v(this.currentAccount, true);
        double d = getMessagesController().l4.k.i;
        TL_stars.StarsAmount m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.k0);
        spannableStringBuilder.append((CharSequence) l4b.G0(m, 0.66f, ' '));
        this.l0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        hn hnVar = this.m0;
        if (i > 0) {
            hnVar.setText("≈" + ni0.h().e(i, "USD"));
        } else {
            hnVar.setText(ve6.M0(2131742339, null));
        }
        TLRPC.TL_payments_starsRevenueStats j = wt0.g(this.currentAccount).j(getUserConfig().e(), false);
        if (this.r0) {
            return;
        }
        boolean z = (j == null || (tL_starsRevenueStatus = j.status) == null || !tL_starsRevenueStatus.overall_revenue.positive()) ? false : true;
        if (this.q0 == z) {
            return;
        }
        this.q0 = z;
        this.n0.animate().cancel();
        this.n0.setVisibility(z ? 0 : 8);
        LinearLayout linearLayout = this.n0;
        if (!z) {
            linearLayout.setAlpha(z ? 1.0f : 0.0f);
        } else {
            linearLayout.setAlpha(0.0f);
            this.n0.animate().alpha(1.0f).start();
        }
    }

    public final void F0() {
        if (this.X == null) {
            return;
        }
        int M = gl.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.c0;
        ViewGroup.LayoutParams layoutParams = this.X.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.X.setLayoutParams(layoutParams);
        }
        G0();
    }

    public final void G0() {
        View view = this.X;
        if (view == null) {
            return;
        }
        qm0 qm0Var = this.Y;
        float f = qm0Var == null ? 0.0f : qm0Var.e;
        qm0 qm0Var2 = this.Z;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (qm0Var2 != null ? qm0Var2.e : 0.0f)) * gl.M(44.0f)));
    }

    @Override // c45, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.H = false;
        this.F = gl.M(238.0f);
        wpa wpaVar = new wpa(context);
        this.V = wpaVar;
        final byte b2 = 1;
        wpaVar.setCommonInsetsManagedExternally(true);
        if (!this.e0) {
            xn5 xn5Var = this.parentLayout;
            this.c0 = (xn5Var == null || !((ActionBarLayout) xn5Var).T0) ? gl.m : 0;
            this.d0 = gl.n;
        }
        this.V.setGeometry(new ic9(this, (byte) 17));
        this.V.A(-m00.y(48.0f, this.c0, -gl.M(8.0f)), -m00.y(48.0f, this.d0, -gl.M(8.0f)));
        wpa wpaVar2 = this.V;
        wpaVar2.getClass();
        this.W = new hv8((byte) 8, context, wpaVar2);
        this.U = new k4b(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.V);
        this.h0 = new hv8((byte) 14, context, this);
        super.createView(context);
        b45 b45Var = this.s;
        getBaseSimpleGlass().j(b45Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.E.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().n = this.V;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.U.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().o = new og0(this, new i3b(b45Var, b2), (byte) 10);
        View tabsContainer = this.U.getTabsContainer();
        View view = new View(getParentActivity());
        this.X = view;
        view.setAlpha(0.0f);
        wpa wpaVar3 = this.V;
        wpaVar3.addView(this.X, wpaVar3.indexOfChild(tabsContainer), uxe.e(-1, 0, 48));
        this.X.setBackground(getBaseSimpleGlass().b(this.X));
        rmb rmbVar = new rmb(this, b2);
        q53 q53Var = q53.h;
        qm0 qm0Var = new qm0(0, rmbVar, q53Var, 380L, false);
        this.Y = qm0Var;
        byte b3 = 2;
        this.Z = new qm0(1, new rmb(this, b3), q53Var, 380L, false);
        this.a0 = new qm0(2, new rmb(this, (byte) 3), q53Var, 380L, false);
        qm0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.N(), false);
        this.Z.a(this.V.f0, false);
        this.c.j(new w5b(this, b3));
        F0();
        ul0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(hzd.l(this.resourceProvider));
        c.r(gl.M(9.66f));
        c.s(gl.M(18.0f));
        tabsContainer.setBackground(c);
        xn5 xn5Var2 = this.parentLayout;
        if (xn5Var2 != null && ((ActionBarLayout) xn5Var2).U0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.S = frameLayout;
        frameLayout.setClickable(true);
        ixc ixcVar = new ixc(nr7.z2, context, false);
        this.T = ixcVar;
        ixcVar.setStarParticlesView(this.e);
        this.S.addView(this.T, uxe.d(nr7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        i0(ve6.M0(2131749274, null), gl.E2(gl.O2(ve6.M0(p45.c(this.currentAccount) ? 2131749275 : 2131749276, null), -1, 0, new lg1(context, (byte) 24), null), true), this.S, null);
        this.c.setOverScrollMode(2);
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53Var);
        fd3Var.n(350L);
        this.c.setItemAnimator(fd3Var);
        this.c.setOnItemClickListener(new k89(this, (byte) 19));
        this.s.addView(new sl4(getParentActivity()), uxe.c(-1.0f, -1));
        i2b.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.j0 = linearLayout;
        linearLayout.setOrientation(1);
        this.j0.setPadding(0, gl.M(20.0f), 0, gl.M(10.0f));
        hn hnVar = new hn(getParentActivity(), false, true, false);
        this.l0 = hnVar;
        hnVar.setTypeface(gl.o());
        this.l0.setTextSize(gl.M(32.0f));
        this.l0.setGravity(17);
        aub.U(this.l0, ctb.G6, this.resourceProvider);
        this.k0 = new SpannableStringBuilder("S");
        zn2 zn2Var = new zn2(R.drawable.mini_gram_72, 0);
        zn2Var.d = false;
        zn2Var.I = 0.5f;
        zn2Var.J = 0.5f;
        zn2Var.r = -gl.M(3.0f);
        zn2Var.s = 0.0f;
        this.k0.setSpan(zn2Var, 0, 1, 33);
        this.j0.addView(this.l0, uxe.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        hn hnVar2 = new hn(getParentActivity(), false, false, false);
        this.m0 = hnVar2;
        hnVar2.setTextSize(gl.M(14.0f));
        this.m0.setGravity(17);
        this.m0.setText(ve6.M0(2131742339, null));
        aub.U(this.m0, ctb.z6, this.resourceProvider);
        this.j0.addView(this.m0, uxe.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.n0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = p45.c(this.currentAccount);
        this.r0 = c2;
        if (c2) {
            this.q0 = true;
            o51 o51Var = new o51(this.resourceProvider, getParentActivity(), true);
            o51Var.setRoundRadius(24);
            this.o0 = o51Var;
            o51Var.i(ve6.M0(2131749268, null), false, true);
            this.o0.setOnClickListener(new View.OnClickListener(this) { // from class: smb
                public final /* synthetic */ vmb b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b;
                    vmb vmbVar = this.b;
                    switch (b4) {
                        case 0:
                            o51 o51Var2 = vmbVar.o0;
                            if (o51Var2 != null && !o51Var2.R) {
                                o51Var2.setLoading(true);
                                int currentAccount = vmbVar.getCurrentAccount();
                                tf2 tf2Var = new tf2(o51Var2, vmbVar, (byte) 15);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new xe(tf2Var, (byte) 29));
                                break;
                            }
                            break;
                        default:
                            vmbVar.presentFragment(new mt0(1, vmbVar.getUserConfig().e()));
                            break;
                    }
                }
            });
            this.n0.addView(this.o0, uxe.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            o51 o51Var2 = new o51(this.resourceProvider, getParentActivity(), true);
            o51Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new zn2(R.drawable.mini_stats, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) ve6.M0(2131743689, null));
            o51Var2.i(spannableStringBuilder, false, true);
            o51Var2.setOnClickListener(new View.OnClickListener(this) { // from class: smb
                public final /* synthetic */ vmb b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b4 = b2;
                    vmb vmbVar = this.b;
                    switch (b4) {
                        case 0:
                            o51 o51Var22 = vmbVar.o0;
                            if (o51Var22 != null && !o51Var22.R) {
                                o51Var22.setLoading(true);
                                int currentAccount = vmbVar.getCurrentAccount();
                                tf2 tf2Var = new tf2(o51Var22, vmbVar, (byte) 15);
                                TLRPC.TL_payments_getStarsRevenueStats tL_payments_getStarsRevenueStats = new TLRPC.TL_payments_getStarsRevenueStats();
                                tL_payments_getStarsRevenueStats.ton = true;
                                tL_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(tL_payments_getStarsRevenueStats, new xe(tf2Var, (byte) 29));
                                break;
                            }
                            break;
                        default:
                            vmbVar.presentFragment(new mt0(1, vmbVar.getUserConfig().e()));
                            break;
                    }
                }
            });
            this.n0.addView(o51Var2, uxe.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.j0.addView(this.n0, uxe.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
        this.n0.setAlpha(this.q0 ? 1.0f : 0.0f);
        this.n0.setVisibility(this.q0 ? (byte) 0 : (byte) 8);
        E0();
        vb vbVar = this.s0;
        if (vbVar != null) {
            vbVar.O(false);
        }
        return this.fragmentView;
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.w3) {
            t0();
            vb vbVar = this.s0;
            if (vbVar != null) {
                vbVar.O(true);
            }
            g0();
            return;
        }
        if (i == nr7.A3) {
            i2b v = i2b.v(this.currentAccount, true);
            if (this.p0 != v.K(0)) {
                this.p0 = v.K(0);
                t0();
                vb vbVar2 = this.s0;
                if (vbVar2 != null) {
                    vbVar2.O(false);
                }
                g0();
                return;
            }
            return;
        }
        if (i == nr7.B3) {
            vb vbVar3 = this.s0;
            if (vbVar3 != null) {
                vbVar3.O(true);
                return;
            }
            return;
        }
        if (i == nr7.z3) {
            E0();
        } else if (i == nr7.D3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            E0();
        }
    }

    @Override // c45
    public final void g0() {
        wpa wpaVar;
        super.g0();
        if (this.f0 && (wpaVar = this.V) != null && this.b0 != -1) {
            wpaVar.a();
        }
        this.f0 = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return ctb.w0(null, ctb.i5, false);
    }

    @Override // c45
    public final void h0() {
        this.s.addView(this.V, uxe.c(-1.0f, -1));
        this.V.v(this.c, new rmb(this, (byte) 0));
        wpa wpaVar = this.V;
        k4b k4bVar = this.U;
        xnc viewPager = k4bVar.getViewPager();
        k4b k4bVar2 = this.U;
        Objects.requireNonNull(k4bVar2);
        wpaVar.y(k4bVar, viewPager, new cla(k4bVar2, (byte) 27));
        this.V.z(this.U.getTabsContainer());
        this.U.getTabsContainer().setLayoutParams(uxe.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        B0();
    }

    @Override // c45, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        wpa wpaVar = this.V;
        return wpaVar == null || motionEvent == null || wpaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.V.c() || this.U.getViewPager().b == 0;
    }

    @Override // c45
    public final bc9 j0() {
        vb vbVar = new vb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new g9b(this, (byte) 4), getResourceProvider(), (byte) 5);
        this.s0 = vbVar;
        vbVar.r = false;
        return vbVar;
    }

    @Override // c45
    public final b86 k0(Context context) {
        wpa wpaVar = this.V;
        wpaVar.getClass();
        return new rg2((Object) wpaVar, (byte) 5);
    }

    @Override // c45
    public final d0b l0() {
        return new tmb(getParentActivity(), 75, 1);
    }

    @Override // c45
    public final boolean m0() {
        return false;
    }

    @Override // c45
    public final View n0(Context context) {
        throw null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        nr7.f(this.currentAccount).b(this, nr7.w3);
        nr7.f(this.currentAccount).b(this, nr7.z3);
        nr7.f(this.currentAccount).b(this, nr7.A3);
        nr7.f(this.currentAccount).b(this, nr7.B3);
        nr7.f(this.currentAccount).b(this, nr7.D3);
        i2b.v(this.currentAccount, true).Q(true);
        i2b.v(this.currentAccount, true).P();
        wt0.g(this.currentAccount).j(getUserConfig().e(), true);
        i2b.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        tb9 tb9Var = this.c;
        if (tb9Var != null) {
            tb9Var.removeCallbacks(this.g0);
        }
        nr7.f(this.currentAccount).n(this, nr7.w3);
        nr7.f(this.currentAccount).n(this, nr7.z3);
        nr7.f(this.currentAccount).n(this, nr7.A3);
        nr7.f(this.currentAccount).n(this, nr7.B3);
        nr7.f(this.currentAccount).n(this, nr7.D3);
    }

    @Override // c45, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.e0 = true;
        this.c0 = i2;
        this.d0 = i4;
        B0();
    }

    @Override // c45, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        ixc ixcVar = this.T;
        if (ixcVar != null) {
            ixcVar.setPaused(true);
        }
    }

    @Override // c45, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ixc ixcVar = this.T;
        if (ixcVar != null) {
            ixcVar.setPaused(false);
        }
    }

    @Override // c45
    public final float p0() {
        tb9 tb9Var = this.c;
        if (tb9Var == null) {
            return 0.0f;
        }
        return tb9Var.getY();
    }

    @Override // c45
    public final View q0() {
        return this.V;
    }

    @Override // c45
    public final void r0(boolean z) {
        qm0 qm0Var = this.a0;
        if (qm0Var == null || qm0Var.f == z) {
            return;
        }
        qm0Var.a(z, true);
    }

    @Override // c45
    public final void s0(float f) {
        ixc ixcVar = this.T;
        if (ixcVar != null) {
            ixcVar.setHeaderTilt(f * 70.0f);
        }
    }

    @Override // c45
    public final void t0() {
        super.t0();
        wpa wpaVar = this.V;
        this.f0 = wpaVar != null && wpaVar.f0;
        tb9 tb9Var = this.c;
        if (tb9Var == null || this.Q < 0) {
            return;
        }
        this.R -= tb9Var.getPaddingTop();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // c45
    public final boolean y0() {
        return true;
    }
}
