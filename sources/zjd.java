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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class zjd extends ad5 implements m28 {
    public FrameLayout V;
    public gxe W;
    public whb X;
    public l2b Y;
    public v69 Z;
    public View a0;
    public bp0 b0;
    public bp0 c0;
    public bp0 d0;
    public int f0;
    public int g0;
    public boolean h0;
    public boolean i0;
    public v69 k0;
    public final boolean l0;
    public LinearLayout m0;
    public SpannableStringBuilder n0;
    public ip o0;
    public ip p0;
    public LinearLayout q0;
    public y71 r0;
    public boolean s0;
    public boolean t0;
    public boolean u0;
    public zb v0;
    public int e0 = -1;
    public final ptb j0 = new ptb(this, 8);

    public zjd() {
        boolean z;
        a.t();
        if (z31.a()) {
            z = true;
        } else {
            a.q();
            z = false;
        }
        this.l0 = z;
        this.Q = true;
    }

    @Override // ad5
    public final void A0(boolean z) {
        bp0 bp0Var = this.d0;
        if (bp0Var == null || bp0Var.f == z) {
            return;
        }
        bp0Var.a(z, true);
    }

    @Override // ad5
    public final void B0(float f) {
        gxe gxeVar = this.W;
        if (gxeVar != null) {
            gxeVar.setHeaderTilt(f * 70.0f);
        }
    }

    @Override // ad5
    public final void C0() {
        super.C0();
        l2b l2bVar = this.Y;
        this.i0 = l2bVar != null && l2bVar.i0;
        pn9 pn9Var = this.c;
        if (pn9Var == null || this.T < 0) {
            return;
        }
        this.U -= pn9Var.getPaddingTop();
    }

    @Override // ad5
    public final boolean H0() {
        return true;
    }

    public final void K0() {
        O0();
        pn9 pn9Var = this.c;
        if (pn9Var == null || this.Y == null || pn9Var.getLayoutParams() == null) {
            return;
        }
        int z = w50.z(48.0f, this.f0, -an.M(8.0f));
        int z2 = w50.z(48.0f, this.g0, -an.M(8.0f));
        an.A3(this.c, 0, z, 0, z2);
        pn9 pn9Var2 = this.c;
        int i = -z;
        pn9Var2.setPadding(pn9Var2.getPaddingLeft(), i, this.c.getPaddingRight(), this.g0 - z2);
        this.Y.A(i, -z2);
    }

    public final void L0(ArrayList arrayList, kce kceVar) {
        pn9 pn9Var;
        l2b l2bVar = this.Y;
        boolean z = l2bVar != null && l2bVar.i0;
        this.e0 = -1;
        if (getParentActivity() != null) {
            tfb v = tfb.v(this.currentAccount, true);
            wb wbVar = (wb) super.w0(getParentActivity());
            zae zaeVar = new zae(-2);
            zaeVar.c = wbVar;
            arrayList.add(zaeVar);
            arrayList.add(zae.k(this.m0));
            boolean z2 = this.l0;
            if (z2 && !md5.c(this.currentAccount)) {
                arrayList.add(zae.E(oo6.M0(2131749173, null)));
            }
            boolean K = v.K(0);
            this.s0 = K;
            if (!K) {
                arrayList.add(zae.m(this.k0));
                return;
            }
            if (!z2 || md5.c(this.currentAccount)) {
                arrayList.add(zae.E(null));
            }
            this.e0 = arrayList.size();
            arrayList.add(zae.n(this.Z, -2));
            if (!z || (pn9Var = this.c) == null) {
                return;
            }
            ptb ptbVar = this.j0;
            pn9Var.removeCallbacks(ptbVar);
            this.c.post(ptbVar);
        }
    }

    public final void M0(int i) {
        zae G;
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
            tfb.v(this.currentAccount, true).r();
            a85.c1(true, hm0.a(this.currentAccount).b());
        } else if (i2 == -3) {
            tfb.v(this.currentAccount, true).V();
            this.v0.O(true);
        } else if (i2 == -4) {
            if (wp7.w1(this.currentAccount).B2()) {
                i5.b(this.currentAccount);
            } else {
                presentFragment(new kj1(getUserConfig().e()));
            }
        }
    }

    public final void N0() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        tfb v = tfb.v(this.currentAccount, true);
        double d = getMessagesController().r4.k.i;
        TL_stars.StarsAmount m = v.m();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) this.n0);
        spannableStringBuilder.append((CharSequence) xhb.P0(m, 0.66f, ' '));
        this.o0.setText(spannableStringBuilder);
        int i = (int) ((m.amount / 1.0E9d) * d * 100.0d);
        ip ipVar = this.p0;
        if (i > 0) {
            ipVar.setText("≈" + vk0.h().e(i, "USD"));
        } else {
            ipVar.setText(oo6.M0(2131742135, null));
        }
        TLRPC.TL_payments_starsRevenueStats j = bw0.g(this.currentAccount).j(getUserConfig().e(), false);
        if (this.u0) {
            return;
        }
        boolean z = (j == null || (tL_starsRevenueStatus = j.status) == null || !tL_starsRevenueStatus.overall_revenue.positive()) ? false : true;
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
        int M = an.M(44.0f) + org.telegram.ui.ActionBar.a.getCurrentActionBarHeight() + this.f0;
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
        bp0 bp0Var = this.b0;
        float f = bp0Var == null ? 0.0f : bp0Var.e;
        bp0 bp0Var2 = this.c0;
        view.setTranslationY(((-(1.0f - f)) * org.telegram.ui.ActionBar.a.getCurrentActionBarHeight()) - ((1.0f - (bp0Var2 != null ? bp0Var2.e : 0.0f)) * an.M(44.0f)));
    }

    @Override // ad5, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        final byte b = 0;
        this.K = false;
        this.I = an.M(238.0f);
        l2b l2bVar = new l2b(context);
        this.Y = l2bVar;
        final byte b2 = 1;
        l2bVar.setCommonInsetsManagedExternally(true);
        if (!this.h0) {
            ww5 ww5Var = this.parentLayout;
            this.f0 = (ww5Var == null || !((ActionBarLayout) ww5Var).W0) ? an.m : 0;
            this.g0 = an.n;
        }
        this.Y.setGeometry(new h8a((Object) this, (byte) 11));
        this.Y.A(-w50.z(48.0f, this.f0, -an.M(8.0f)), -w50.z(48.0f, this.g0, -an.M(8.0f)));
        l2b l2bVar2 = this.Y;
        l2bVar2.getClass();
        this.Z = new v69((byte) 9, context, l2bVar2);
        this.X = new whb(context, this.currentAccount, true, 0L, getClassGuid(), getResourceProvider(), this.Y);
        this.k0 = new v69((byte) 14, context, this);
        super.createView(context);
        zc5 zc5Var = this.s;
        getBaseSimpleGlass().j(zc5Var, this.c, this.simpleActionBar, this.resourceProvider);
        this.simpleActionBar.setBackground(null);
        this.H.bringToFront();
        this.simpleActionBar.bringToFront();
        getBaseSimpleGlass().o = this.Y;
        this.c.setCaptureSectionsDecoratorAllowed(true);
        this.X.setGlassEngine(this.glassEngine);
        getBaseSimpleGlass().p = new vi0(this, new tgb(zc5Var, b2), (byte) 10);
        View tabsContainer = this.X.getTabsContainer();
        View view = new View(getParentActivity());
        this.a0 = view;
        view.setAlpha(0.0f);
        l2b l2bVar3 = this.Y;
        l2bVar3.addView(this.a0, l2bVar3.indexOfChild(tabsContainer), hyg.e(-1, 0, 48));
        this.a0.setBackground(getBaseSimpleGlass().b(this.a0));
        vjd vjdVar = new vjd(this, b2);
        c93 c93Var = c93.h;
        bp0 bp0Var = new bp0(0, vjdVar, c93Var, 380L, false);
        this.b0 = bp0Var;
        this.c0 = new bp0(1, new vjd(this, (byte) 2), c93Var, 380L, false);
        this.d0 = new bp0(2, new vjd(this, (byte) 3), c93Var, 380L, false);
        bp0Var.a(this.c.canScrollVertically(-1) || this.simpleActionBar.M(), false);
        this.c0.a(this.Y.i0, false);
        this.c.l(new obb(this, (byte) 5));
        O0();
        eo0 c = getBaseSimpleGlass().c.c(tabsContainer, null, false);
        c.q(d0g.m(this.resourceProvider));
        c.r(an.M(9.66f));
        c.s(an.M(18.0f));
        tabsContainer.setBackground(c);
        ww5 ww5Var2 = this.parentLayout;
        if (ww5Var2 != null && ((ActionBarLayout) ww5Var2).X0) {
            this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_close);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.V = frameLayout;
        frameLayout.setClickable(true);
        gxe gxeVar = new gxe(q28.z2, context, false);
        this.W = gxeVar;
        gxeVar.setStarParticlesView(this.e);
        this.V.addView(this.W, hyg.d(q28.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 12.0f));
        r0(oo6.M0(2131749170, null), an.I2(an.S2(oo6.M0(md5.c(this.currentAccount) ? 2131749171 : 2131749172, null), -1, 0, new bj1(context, (byte) 24), null), true), this.V, null);
        this.c.setOverScrollMode(2);
        kh3 kh3Var = new kh3();
        kh3Var.m = false;
        kh3Var.C = false;
        kh3Var.o(c93Var);
        kh3Var.n(350L);
        this.c.setItemAnimator(kh3Var);
        this.c.setOnItemClickListener(new if9(this, (byte) 21));
        this.s.addView(new gs4(getParentActivity()), hyg.c(-1.0f, -1));
        tfb.v(this.currentAccount, true);
        LinearLayout linearLayout = new LinearLayout(getParentActivity());
        this.m0 = linearLayout;
        linearLayout.setOrientation(1);
        this.m0.setPadding(0, an.M(20.0f), 0, an.M(10.0f));
        ip ipVar = new ip(getParentActivity(), false, true, false);
        this.o0 = ipVar;
        ipVar.setTypeface(an.o());
        this.o0.setTextSize(an.M(32.0f));
        this.o0.setGravity(17);
        hrd.U(this.o0, fqd.A6, this.resourceProvider);
        this.n0 = new SpannableStringBuilder("S");
        gr2 gr2Var = new gr2(R.drawable.mini_gram_72, 0);
        gr2Var.d = false;
        gr2Var.L = 0.5f;
        gr2Var.M = 0.5f;
        gr2Var.r = -an.M(3.0f);
        gr2Var.s = 0.0f;
        this.n0.setSpan(gr2Var, 0, 1, 33);
        this.m0.addView(this.o0, hyg.d(-1, 40.0f, 17, 24.0f, 0.0f, 24.0f, 0.0f));
        ip ipVar2 = new ip(getParentActivity(), false, false, false);
        this.p0 = ipVar2;
        ipVar2.setTextSize(an.M(14.0f));
        this.p0.setGravity(17);
        this.p0.setText(oo6.M0(2131742135, null));
        hrd.U(this.p0, fqd.t6, this.resourceProvider);
        this.m0.addView(this.p0, hyg.d(-1, 20.0f, 17, 24.0f, 0.0f, 24.0f, 8.0f));
        LinearLayout linearLayout2 = new LinearLayout(getParentActivity());
        this.q0 = linearLayout2;
        linearLayout2.setOrientation(0);
        boolean c2 = md5.c(this.currentAccount);
        this.u0 = c2;
        if (c2) {
            this.t0 = true;
            y71 y71Var = new y71(this.resourceProvider, getParentActivity(), true);
            y71Var.setRoundRadius(24);
            this.r0 = y71Var;
            y71Var.i(oo6.M0(2131749164, null), false, true);
            this.r0.setOnClickListener(new View.OnClickListener(this) { // from class: wjd
                public final /* synthetic */ zjd b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b;
                    zjd zjdVar = this.b;
                    switch (b3) {
                        case 0:
                            y71 y71Var2 = zjdVar.r0;
                            if (y71Var2 != null && !y71Var2.U) {
                                y71Var2.setLoading(true);
                                int currentAccount = zjdVar.getCurrentAccount();
                                ui2 ui2Var = new ui2(y71Var2, zjdVar, (byte) 16);
                                add addVar = new add();
                                addVar.ton = true;
                                addVar.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(addVar, new dd5(ui2Var, (byte) 0));
                                break;
                            }
                            break;
                        default:
                            zjdVar.presentFragment(new rv0(1, zjdVar.getUserConfig().e()));
                            break;
                    }
                }
            });
            this.q0.addView(this.r0, hyg.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        } else {
            y71 y71Var2 = new y71(this.resourceProvider, getParentActivity(), true);
            y71Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  ");
            spannableStringBuilder.setSpan(new gr2(R.drawable.mini_stats, 2), 0, 1, 33);
            spannableStringBuilder.append((CharSequence) oo6.M0(2131743491, null));
            y71Var2.i(spannableStringBuilder, false, true);
            y71Var2.setOnClickListener(new View.OnClickListener(this) { // from class: wjd
                public final /* synthetic */ zjd b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    byte b3 = b2;
                    zjd zjdVar = this.b;
                    switch (b3) {
                        case 0:
                            y71 y71Var22 = zjdVar.r0;
                            if (y71Var22 != null && !y71Var22.U) {
                                y71Var22.setLoading(true);
                                int currentAccount = zjdVar.getCurrentAccount();
                                ui2 ui2Var = new ui2(y71Var22, zjdVar, (byte) 16);
                                add addVar = new add();
                                addVar.ton = true;
                                addVar.peer = new TLRPC.TL_inputPeerSelf();
                                ConnectionsManager.getInstance(currentAccount).sendRequest(addVar, new dd5(ui2Var, (byte) 0));
                                break;
                            }
                            break;
                        default:
                            zjdVar.presentFragment(new rv0(1, zjdVar.getUserConfig().e()));
                            break;
                    }
                }
            });
            this.q0.addView(y71Var2, hyg.q(-1, 48, 17.0f, 1, 0, 0, 0, 0));
        }
        this.m0.addView(this.q0, hyg.d(-1, 48.0f, 17, 20.0f, 6.0f, 20.0f, 4.0f));
        this.q0.setAlpha(this.t0 ? 1.0f : 0.0f);
        this.q0.setVisibility(this.t0 ? 0 : 8);
        N0();
        zb zbVar = this.v0;
        if (zbVar != null) {
            zbVar.O(false);
        }
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.B3) {
            C0();
            zb zbVar = this.v0;
            if (zbVar != null) {
                zbVar.O(true);
            }
            p0();
            return;
        }
        if (i == q28.F3) {
            tfb v = tfb.v(this.currentAccount, true);
            if (this.s0 != v.K(0)) {
                this.s0 = v.K(0);
                C0();
                zb zbVar2 = this.v0;
                if (zbVar2 != null) {
                    zbVar2.O(false);
                }
                p0();
                return;
            }
            return;
        }
        if (i == q28.G3) {
            zb zbVar3 = this.v0;
            if (zbVar3 != null) {
                zbVar3.O(true);
                return;
            }
            return;
        }
        if (i == q28.E3) {
            N0();
        } else if (i == q28.I3 && getUserConfig().e() == ((Long) objArr[0]).longValue()) {
            N0();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final int getNavigationBarColor() {
        return fqd.v0(null, fqd.c5, false);
    }

    @Override // ad5, org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        l2b l2bVar = this.Y;
        return l2bVar == null || motionEvent == null || l2bVar.o(motionEvent.getX(), motionEvent.getY()) || !this.Y.c() || this.X.getViewPager().b == 0;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        q28.f(this.currentAccount).b(this, q28.B3);
        q28.f(this.currentAccount).b(this, q28.E3);
        q28.f(this.currentAccount).b(this, q28.F3);
        q28.f(this.currentAccount).b(this, q28.G3);
        q28.f(this.currentAccount).b(this, q28.I3);
        tfb.v(this.currentAccount, true).Q(true);
        tfb.v(this.currentAccount, true).P();
        bw0.g(this.currentAccount).j(getUserConfig().e(), true);
        tfb.v(this.currentAccount, true).w();
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        pn9 pn9Var = this.c;
        if (pn9Var != null) {
            pn9Var.removeCallbacks(this.j0);
        }
        q28.f(this.currentAccount).n(this, q28.B3);
        q28.f(this.currentAccount).n(this, q28.E3);
        q28.f(this.currentAccount).n(this, q28.F3);
        q28.f(this.currentAccount).n(this, q28.G3);
        q28.f(this.currentAccount).n(this, q28.I3);
    }

    @Override // ad5, org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.h0 = true;
        this.f0 = i2;
        this.g0 = i4;
        K0();
    }

    @Override // ad5, org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        gxe gxeVar = this.W;
        if (gxeVar != null) {
            gxeVar.setPaused(true);
        }
    }

    @Override // ad5, org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        gxe gxeVar = this.W;
        if (gxeVar != null) {
            gxeVar.setPaused(false);
        }
    }

    @Override // ad5
    public final void p0() {
        l2b l2bVar;
        super.p0();
        if (this.i0 && (l2bVar = this.Y) != null && this.e0 != -1) {
            l2bVar.a();
        }
        this.i0 = false;
    }

    @Override // ad5
    public final void q0() {
        this.s.addView(this.Y, hyg.c(-1.0f, -1));
        this.Y.v(this.c, new vjd(this, (byte) 0));
        l2b l2bVar = this.Y;
        whb whbVar = this.X;
        qne viewPager = whbVar.getViewPager();
        whb whbVar2 = this.X;
        Objects.requireNonNull(whbVar2);
        l2bVar.y(whbVar, viewPager, new tjd((Object) whbVar2, (byte) 2));
        this.Y.z(this.X.getTabsContainer());
        this.X.getTabsContainer().setLayoutParams(hyg.d(-1, -2.0f, 48, -4.0f, 0.0f, -4.0f, 0.0f));
        K0();
    }

    @Override // ad5
    public final un9 s0() {
        zb zbVar = new zb(this, this.c, getParentActivity(), this.currentAccount, this.classGuid, new thb(this, (byte) 5), getResourceProvider(), (byte) 5);
        this.v0 = zbVar;
        zbVar.r = false;
        return zbVar;
    }

    @Override // ad5
    public final vh6 t0(Context context) {
        l2b l2bVar = this.Y;
        l2bVar.getClass();
        return new tj2((Object) l2bVar, (byte) 5);
    }

    @Override // ad5
    public final odb u0() {
        return new xjd(getParentActivity(), 75, 1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override // ad5
    public final boolean v0() {
        return false;
    }

    @Override // ad5
    public final View w0(Context context) {
        throw null;
    }

    @Override // ad5
    public final float y0() {
        pn9 pn9Var = this.c;
        if (pn9Var == null) {
            return 0.0f;
        }
        return pn9Var.getY();
    }

    @Override // ad5
    public final View z0() {
        return this.Y;
    }
}
