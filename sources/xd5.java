// default package

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xd5 extends wi1 {
    public pi1 A0;
    public float B0;
    public boolean C0;

    public xd5(long j) {
        super(j);
        this.d = true;
    }

    @Override // wi1
    public final void B0() {
        fv fvVar = new fv(this, getParentActivity(), this.resourceProvider, (byte) 23);
        this.N = fvVar;
        fvVar.setOnScrollListener(new wp2(this, (byte) 17));
        this.N.setSections(true);
    }

    @Override // wi1
    public final int D0() {
        return getMessagesController().m4.g2.f();
    }

    @Override // wi1
    public final int E0() {
        return 2131749163;
    }

    @Override // wi1
    public final int F0() {
        return 2131749165;
    }

    @Override // wi1
    public final int I0() {
        return 2131749161;
    }

    @Override // wi1
    public final int J0() {
        return getMessagesController().m4.k2.f();
    }

    @Override // wi1
    public final int K0() {
        return 2131749162;
    }

    @Override // wi1
    public final int L0() {
        return getMessagesController().m4.l2.f();
    }

    @Override // wi1
    public final int M0() {
        return 4;
    }

    @Override // wi1
    public final int N0() {
        return getMessagesController().m4.m2.f();
    }

    @Override // wi1
    public final int O0() {
        return 2131749126;
    }

    @Override // wi1
    public final int P0() {
        return 2131749120;
    }

    @Override // wi1
    public final int Q0() {
        return 2131749121;
    }

    @Override // wi1
    public final int R0() {
        return 2131749106;
    }

    @Override // wi1
    public final int S0() {
        return getMessagesController().m4.j2.f();
    }

    @Override // wi1
    public final int T0() {
        return 2131749107;
    }

    @Override // wi1
    public final boolean V0() {
        return de2.c0(getMessagesController().N0(Long.valueOf(-this.a)));
    }

    @Override // wi1
    public final void a1(final int i) {
        if (this.c == null || this.C0) {
            return;
        }
        this.C0 = true;
        ye7.t1(this.currentAccount).H0().b(this.a, this.c, new rfc() { // from class: ud5
            @Override // rfc
            public final void a(Object obj) {
                xd5.this.o1(i, (wh1) obj);
            }
        });
    }

    @Override // wi1, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        View createView = super.createView(context);
        g1(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle("");
        ((ViewGroup) createView).addView(this.actionBar);
        createView.getViewTreeObserver().addOnGlobalLayoutListener(new vd5(this, (FrameLayout) createView));
        return createView;
    }

    @Override // wi1, kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        super.didReceivedNotification(i, i2, objArr);
        if (i == op7.T && ((TLRPC.ChatFull) objArr[0]).id == (-this.a)) {
            i1();
        }
    }

    @Override // wi1
    public final void e1(boolean z) {
        super.e1(z);
        pi1 pi1Var = this.A0;
        if (pi1Var != null) {
            TextView textView = pi1Var.d;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.c;
            textView.setText(hm.S2(nd6.G(tL_premium_boostsStatus != null ? tL_premium_boostsStatus.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
        }
    }

    @Override // wi1
    public final void g1(boolean z) {
        super.g1(z);
        this.actionBar.setBackgroundColor(0);
        go2 go2Var = new go2(new ColorDrawable(brb.v0(brb.d6, this.resourceProvider)), brb.W0(getParentActivity(), R.drawable.greydivider_bottom, brb.b7), 0, 0);
        go2Var.x = true;
        this.P.setBackground(go2Var);
        this.N.setBackgroundColor(getThemedColor(brb.a7));
        pi1 pi1Var = this.A0;
        if (pi1Var == null || z) {
            return;
        }
        pi1Var.a.b(this.currentAccount, this.s, false);
        this.A0.b.b(this.s, false);
        this.A0.updateColors();
    }

    @Override // wi1
    public final void j1() {
        ji1 ji1Var;
        ji1 ji1Var2;
        this.a0 = 0;
        this.b0 = true;
        this.c0 = 2;
        this.S = 4;
        this.d0 = 3;
        if (this.x != 0 || this.s >= 0) {
            boolean z = this.f0 >= 0;
            this.S = 5;
            this.f0 = 4;
            if (!z && (ji1Var = this.O) != null) {
                ji1Var.i(4);
                this.O.g(this.d0);
                this.N.x0(0);
            }
        } else {
            int i = this.f0;
            this.f0 = -1;
            if (i >= 0 && (ji1Var2 = this.O) != null) {
                ji1Var2.s(i);
                this.O.g(this.d0);
            }
        }
        int i2 = this.S;
        this.e0 = i2;
        this.i0 = i2 + 1;
        this.j0 = i2 + 2;
        this.g0 = i2 + 3;
        this.S = i2 + 5;
        this.h0 = i2 + 4;
        TLRPC.ChatFull O0 = getMessagesController().O0(-this.a);
        if (O0 == null || !O0.can_set_stickers) {
            this.k0 = -1;
            this.l0 = -1;
        } else {
            int i3 = this.S;
            this.k0 = i3;
            this.S = i3 + 2;
            this.l0 = i3 + 1;
        }
        int i4 = this.S;
        this.T = i4;
        this.X = i4 + 1;
        this.Y = i4 + 2;
        this.S = i4 + 4;
        this.Z = i4 + 3;
    }

    public final void o1(int i, wh1 wh1Var) {
        if (wh1Var == null || getParentActivity() == null) {
            this.C0 = false;
            return;
        }
        wd5 wd5Var = new wd5(this, this, getParentActivity(), i, this.currentAccount, this.resourceProvider);
        wd5Var.s1(wh1Var);
        wd5Var.r1(this.c, true);
        wd5Var.t1(this.a);
        wd5Var.show();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        pi1 pi1Var = this.A0;
        if (pi1Var != null) {
            pi1Var.a();
        }
    }

    @Override // wi1, org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        op7.f(this.currentAccount).b(this, op7.T);
        return super.onFragmentCreate();
    }

    @Override // wi1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        op7.f(this.currentAccount).n(this, op7.T);
    }

    @Override // wi1
    public final void z0() {
        y0();
        u99 u99Var = this.N;
        if (u99Var != null) {
            u99Var.setBackgroundColor(getThemedColor(brb.a7));
        }
        FrameLayout frameLayout = this.P;
        if (frameLayout == null || !(frameLayout.getBackground() instanceof go2)) {
            return;
        }
        Drawable drawable = ((go2) this.P.getBackground()).a;
        if (drawable instanceof ColorDrawable) {
            ((ColorDrawable) drawable).setColor(brb.v0(brb.d6, this.resourceProvider));
            this.P.invalidate();
        }
    }
}
