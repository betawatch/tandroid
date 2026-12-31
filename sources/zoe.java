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
import org.telegram.ui.ActionBar.ActionBarLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zoe extends e65 implements ss7 {
    public FrameLayout V;
    public b1g W;
    public m2b X;
    public ona Y;
    public ti8 Z;
    public View a0;
    public zn0 b0;
    public zn0 c0;
    public zn0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public ti8 k0;
    public final boolean l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public xo o0;
    public xo p0;
    public LinearLayout q0;
    public k61 r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public zb v0;
    public int e0 = -1;
    public final ocb j0 = new ocb(this, 10);

    public zoe() {
        boolean z;
        a.t();
        if (n21.a()) {
            z = true;
        } else {
            a.q();
            z = false;
        }
        this.l0 = z;
        this.Q = true;
    }

    @Override // e65
    public final void A0(float f) {
        b1g b1gVar = this.W;
        if (b1gVar != null) {
            b1gVar.setHeaderTilt(f * 70.0f);
        }
    }

    @Override // e65
    public final void B0() {
        super.B0();
        ona onaVar = this.Y;
        this.i0 = onaVar != null && onaVar.i0;
        rb9 rb9Var = this.c;
        if (rb9Var == null || this.T < 0) {
            return;
        }
        this.U -= rb9Var.getPaddingTop();
    }

    @Override // e65
    public final boolean H0() {
        return true;
    }

    public final void K0() {
        O0();
        rb9 rb9Var = this.c;
        if (rb9Var == null || this.Y == null || rb9Var.getLayoutParams() == null) {
            return;
        }
        int z = c50.z(48.0f, this.f0, -pm.M(8.0f));
        int z2 = c50.z(48.0f, this.g0, -pm.M(8.0f));
        pm.A3(this.c, 0, z, 0, z2);
        rb9 rb9Var2 = this.c;
        int i = -z;
        rb9Var2.setPadding(rb9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
        this.Y.A(i, -z2);
    }

    public final void L0(ArrayList arrayList, kgf kgfVar) {
        rb9 rb9Var;
        ona onaVar = this.Y;
        boolean z = onaVar != null && onaVar.i0;
        this.e0 = -1;
        if (getParentActivity() != null) {
            l0b v = l0b.v(this.currentAccount, true);
            wb wbVar = (wb) super.v0(getParentActivity());
            aff affVar = new aff(-2);
            affVar.c = wbVar;
            arrayList.add(affVar);
            arrayList.add(aff.k(this.m0));
            boolean z2 = this.l0;
            if (z2 && !q65.c(this.currentAccount)) {
                arrayList.add(aff.E(rf6.M0(2131749173, null)));
            }
            boolean K = v.K(0);
            this.s0 = K;
            if (!K) {
                arrayList.add(aff.m(this.k0));
                return;
            }
            if (!z2 || q65.c(this.currentAccount)) {
                arrayList.add(aff.E(null));
            }
            this.e0 = arrayList.size();
            arrayList.add(aff.n(this.Z, -2));
            if (!z || (rb9Var = this.c) == null) {
                return;
            }
            ocb ocbVar = this.j0;
            rb9Var.removeCallbacks(ocbVar);
            this.c.post(ocbVar);
        }
    }

    public final void M0(int i) {
        aff G;
        zb zbVar = this.v0;
        if (zbVar == null || (G = zbVar.G(i)) == null) {
            return;
        }
        int i2 = G.d;
        if (i2 == -1) {
            this.v0.O(true);
            return;
        }
        if (i2 == -2) {
            l0b.v(this.currentAccount, true).r();
            i15.c1(true, gl0.a(this.currentAccount).b());
        } else if (i2 == -3) {
            l0b.v(this.currentAccount, true).V();
            this.v0.O(true);
        } else if (i2 == -4) {
            if (gg7.w1(this.currentAccount).B2()) {
                rzg.b(this.currentAccount);
            } else {
                presentFragment(new mh1(getUserConfig().e()));
            }
        }
    }

    public final void N0() {
        eyc eycVar;
        l0b v = l0b.v(this.currentAccount, true);
        double d = getMessagesController().r4.k.i;
        xxc m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) n2b.P0(m, 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        xo xoVar = this.p0;
        if (i > 0) {
            xoVar.setText("≈" + wj0.h().e(i, "USD"));
        } else {
            xoVar.setText(rf6.M0(2131742098, null));
        }
        rrd j = qu0.g(this.currentAccount).j(getUserConfig().e(), false);
        if (this.u0) {
            return;
        }
        boolean z = (j == null || (eycVar = j.status) == null || !zbi.c(eycVar.overall_revenue)) ? false : true;
        if (this.t0 == z) {
            return;
        }
        this.t0 = z;
        this.q0.animate().cancel();
        this.q0.setVisibility(z ? 0 : 8);
        LinearLayout linearLayout = this.q0;
        if (!z) {
            linearLayout.setAlpha(z ? 1.0f : 0.0f);
        } else {
            linearLayout.setAlpha(0.0f);
            this.q0.animate().alpha(1.0f).start();
        }
    }

    public final void O0() {
        if (this.a0 == null) {
            return;
        }
        int M = pm.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.f0;
        ViewGroup.LayoutParams layoutParams = this.a0.getLayoutParams();
        if (layoutParams.height != M) {
            layoutParams.height = M;
            this.a0.setLayoutParams(layoutParams);
        }
        P0();
    }

    public final void P0() {
        View view = this.a0;
        if (view == null) {
            return;
        }
        zn0 zn0Var = this.b0;
        float f = zn0Var == null ? 0.0f : zn0Var.e;
        zn0 zn0Var2 = this.c0;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (zn0Var2 != null ? zn0Var2.e : 0.0f)) * pm.M(44.0f)));
    }

    @Override // e65, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.K = false;
        this.I = pm.M(238.0f);
        ona onaVar = new ona(context);
        this.Y = onaVar;
        final byte b2 = 1;
        onaVar.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            fo5 fo5Var = this.parentLayout;
            this.f0 = (fo5Var == null || !((ActionBarLayout) fo5Var).W0) ? pm.m : 0;
            this.g0 = pm.n;
        }
        byte b3 = 2;
        this.Y.setGeometry(new w6b(this, b3));
        this.Y.A(-c50.z(48.0f, this.f0, -pm.M(8.0f)), -c50.z(48.0f, this.g0, -pm.M(8.0f)));
        ona onaVar2 = this.Y;
        onaVar2.getClass();
        this.Z = new ti8((byte) 12, context, onaVar2);
        this.X = new m2b(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.Y);
        this.k0 = new ti8((byte) 17, context, this);
        super.createView(context);
        d65 d65Var = this.s;
        getBaseSimpleGlass().j(d65Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        byte b4 = 10;
        getBaseSimpleGlass().p = new wh0(this, new l1b(d65Var, b2), b4);
        View tabsContainer = this.X.getTabsContainer();
        View view = new View(getParentActivity());
        this.a0 = view;
        view.setAlpha(0.0f);
        ona onaVar3 = this.Y;
        onaVar3.addView(this.a0, onaVar3.indexOfChild(tabsContainer), g2i.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        voe voeVar = new voe(this, b2);
        t43 t43Var = t43.h;
        zn0 zn0Var = new zn0(0, voeVar, t43Var, 380L, false);
        this.b0 = zn0Var;
        this.c0 = new zn0(1, new voe(this, b3), t43Var, 380L, false);
        this.d0 = new zn0(2, new voe(this, (byte) 3), t43Var, 380L, false);
        zn0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.M(), false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new pma(this, b4));
        O0();
        cn0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(u3h.m(this.resourceProvider));
        c.r(pm.M(9.66f));
        c.s(pm.M(18.0f));
        tabsContainer.setBackground(c);
        fo5 fo5Var2 = this.parentLayout;
        if (fo5Var2 != null && ((ActionBarLayout) fo5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.V = frameLayout;
        frameLayout.setClickable(true);
        b1g b1gVar = new b1g(ws7.z2, context, false);
        this.W = b1gVar;
        b1gVar.setStarParticlesView(this.e);
        this.V.addView(this.W, g2i.d(ws7.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        q0(rf6.M0(2131749170, null), pm.I2(pm.S2(rf6.M0(q65.c(this.currentAccount) ? 2131749171 : 2131749172, null), -1, 0, new ch1(context, (byte) 24), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43Var);
        ad3Var.n(350L);
        this.c.setItemAnimator(ad3Var);
        this.c.setOnItemClickListener(new t39(this, (byte) 21));
        this.s.addView(new zl4(getParentActivity()), g2i.c(-1.0f, -1));
        l0b.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, pm.M(20.0f), 0, pm.M(10.0f));
        xo xoVar = new xo(getParentActivity(), false, true, false);
        this.o0 = xoVar;
        xoVar.setTypeface(pm.o());
        this.o0.setTextSize(pm.M(32.0f));
        this.o0.setGravity(17);
        bwe.U(this.o0, ave.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        fn2 fn2Var = new fn2(R.drawable.mini_gram_72, 0);
        fn2Var.d = false;
        fn2Var.L = 0.5f;
        fn2Var.M = 0.5f;
        fn2Var.r = -pm.M(3.0f);
        fn2Var.s = 0.0f;
        this.n0.setSpan(fn2Var, 0, 1, 33);
        this.m0.addView(this.o0, g2i.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        xo xoVar2 = new xo(getParentActivity(), false, false, false);
        this.p0 = xoVar2;
        xoVar2.setTextSize(pm.M(14.0f));
        this.p0.setGravity(17);
        this.p0.setText(rf6.M0(2131742098, null));
        bwe.U(this.p0, ave.t6, this.resourceProvider);
        this.m0.addView(this.p0, g2i.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.q0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = q65.c(this.currentAccount);
        this.u0 = c2;
        if (c2) {
            this.t0 = true;
            k61 k61Var = new k61(this.resourceProvider, getParentActivity(), true);
            k61Var.setRoundRadius(24);
            this.r0 = k61Var;
            k61Var.i(rf6.M0(2131749164, null), false, true);
            this.r0.setOnClickListener(new View.OnClickListener(this) { // from class: woe
                public final /* synthetic */ zoe b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b5 = b;
                    zoe zoeVar = this.b;
                    switch (b5) {
                        case 0:
                            k61 k61Var2 = zoeVar.r0;
                            if (k61Var2 != null && !k61Var2.U) {
                                k61Var2.setLoading(true);
                                int currentAccount = zoeVar.getCurrentAccount();
                                ye2 ye2Var = new ye2(k61Var2, zoeVar, (byte) 16);
                                gie gieVar = new gie();
                                gieVar.ton = true;
                                gieVar.peer = new q4c();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(gieVar, new h65(ye2Var, (byte) 0));
                                break;
                            }
                            break;
                        default:
                            zoeVar.presentFragment(new gu0(1, zoeVar.getUserConfig().e()));
                            break;
                    }
                }
            });
            this.q0.addView(this.r0, g2i.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            k61 k61Var2 = new k61(this.resourceProvider, getParentActivity(), true);
            k61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new fn2(R.drawable.mini_stats, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) rf6.M0(2131743455, null));
            k61Var2.i(spannableStringBuilder, false, true);
            k61Var2.setOnClickListener(new View.OnClickListener(this) { // from class: woe
                public final /* synthetic */ zoe b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b5 = b2;
                    zoe zoeVar = this.b;
                    switch (b5) {
                        case 0:
                            k61 k61Var22 = zoeVar.r0;
                            if (k61Var22 != null && !k61Var22.U) {
                                k61Var22.setLoading(true);
                                int currentAccount = zoeVar.getCurrentAccount();
                                ye2 ye2Var = new ye2(k61Var22, zoeVar, (byte) 16);
                                gie gieVar = new gie();
                                gieVar.ton = true;
                                gieVar.peer = new q4c();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(gieVar, new h65(ye2Var, (byte) 0));
                                break;
                            }
                            break;
                        default:
                            zoeVar.presentFragment(new gu0(1, zoeVar.getUserConfig().e()));
                            break;
                    }
                }
            });
            this.q0.addView(k61Var2, g2i.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.m0.addView(this.q0, g2i.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
        this.q0.setAlpha(this.t0 ? 1.0f : 0.0f);
        this.q0.setVisibility(this.t0 ? 0 : 8);
        N0();
        zb zbVar = this.v0;
        if (zbVar != null) {
            zbVar.O(false);
        }
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.B3) {
            B0();
            zb zbVar = this.v0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            o0();
            return;
        }
        if (i == ws7.F3) {
            l0b v = l0b.v(this.currentAccount, true);
            if (this.s0 != v.K(0)) {
                this.s0 = v.K(0);
                B0();
                zb zbVar2 = this.v0;
                if (zbVar2 != null) {
                    zbVar2.O(false);
                }
                o0();
                return;
            }
            return;
        }
        if (i == ws7.G3) {
            zb zbVar3 = this.v0;
            if (zbVar3 != null) {
                zbVar3.O(true);
                return;
            }
            return;
        }
        if (i == ws7.E3) {
            N0();
        } else if (i == ws7.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            N0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return ave.v0(null, ave.c5, false);
    }

    @Override // e65, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        ona onaVar = this.Y;
        return onaVar == null || motionEvent == null || onaVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.getViewPager().b == 0;
    }

    @Override // e65
    public final void o0() {
        ona onaVar;
        super.o0();
        if (this.i0 && (onaVar = this.Y) != null && this.e0 != -1) {
            onaVar.a();
        }
        this.i0 = false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ws7.f(this.currentAccount).b(this, ws7.B3);
        ws7.f(this.currentAccount).b(this, ws7.E3);
        ws7.f(this.currentAccount).b(this, ws7.F3);
        ws7.f(this.currentAccount).b(this, ws7.G3);
        ws7.f(this.currentAccount).b(this, ws7.I3);
        l0b.v(this.currentAccount, true).Q(true);
        l0b.v(this.currentAccount, true).P();
        qu0.g(this.currentAccount).j(getUserConfig().e(), true);
        l0b.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rb9 rb9Var = this.c;
        if (rb9Var != null) {
            rb9Var.removeCallbacks(this.j0);
        }
        ws7.f(this.currentAccount).n(this, ws7.B3);
        ws7.f(this.currentAccount).n(this, ws7.E3);
        ws7.f(this.currentAccount).n(this, ws7.F3);
        ws7.f(this.currentAccount).n(this, ws7.G3);
        ws7.f(this.currentAccount).n(this, ws7.I3);
    }

    @Override // e65, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h0 = true;
        this.f0 = i2;
        this.g0 = i4;
        K0();
    }

    @Override // e65, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        b1g b1gVar = this.W;
        if (b1gVar != null) {
            b1gVar.setPaused(true);
        }
    }

    @Override // e65, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        b1g b1gVar = this.W;
        if (b1gVar != null) {
            b1gVar.setPaused(false);
        }
    }

    @Override // e65
    public final void p0() {
        this.s.addView(this.Y, g2i.c(-1.0f, -1));
        this.Y.v(this.c, new voe(this, (byte) 0));
        ona onaVar = this.Y;
        m2b m2bVar = this.X;
        urf viewPager = m2bVar.getViewPager();
        m2b m2bVar2 = this.X;
        Objects.requireNonNull(m2bVar2);
        onaVar.y(m2bVar, viewPager, new i9b((Object) m2bVar2, (byte) 6));
        this.Y.z(this.X.getTabsContainer());
        this.X.getTabsContainer().setLayoutParams(g2i.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        K0();
    }

    @Override // e65
    public final vb9 r0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new j2b(this, (byte) 5), getResourceProvider(), (byte) 6);
        this.v0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override // e65
    public final l86 s0(Context context) {
        ona onaVar = this.Y;
        onaVar.getClass();
        return new wf2((Object) onaVar, (byte) 5);
    }

    @Override // e65
    public final gya t0() {
        return new xoe(getParentActivity(), 75, 1);
    }

    @Override // e65
    public final boolean u0() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // e65
    public final View v0(Context context) {
        throw null;
    }

    @Override // e65
    public final float x0() {
        rb9 rb9Var = this.c;
        if (rb9Var == null) {
            return 0.0f;
        }
        return rb9Var.getY();
    }

    @Override // e65
    public final View y0() {
        return this.Y;
    }

    @Override // e65
    public final void z0(boolean z) {
        zn0 zn0Var = this.d0;
        if (zn0Var == null || zn0Var.f == z) {
            return;
        }
        zn0Var.a(z, true);
    }
}
