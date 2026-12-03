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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class zf5 extends yi1 {
    public ri1 A0;
    public float B0;
    public boolean C0;

    public zf5(long j) {
        super(j);
        this.d = true;
    }

    @Override // yi1
    public final void B0() {
        su suVar = new su(this, getParentActivity(), this.resourceProvider, (byte) 23);
        this.N = suVar;
        suVar.setOnScrollListener(new hq2(this, (byte) 17));
        this.N.setSections(true);
    }

    @Override // yi1
    public final int D0() {
        return getMessagesController().n4.i2.f();
    }

    @Override // yi1
    public final int E0() {
        return 2131749187;
    }

    @Override // yi1
    public final int F0() {
        return 2131749189;
    }

    @Override // yi1
    public final int I0() {
        return 2131749185;
    }

    @Override // yi1
    public final int J0() {
        return getMessagesController().n4.m2.f();
    }

    @Override // yi1
    public final int K0() {
        return 2131749186;
    }

    @Override // yi1
    public final int L0() {
        return getMessagesController().n4.n2.f();
    }

    @Override // yi1
    public final int M0() {
        return 4;
    }

    @Override // yi1
    public final int N0() {
        return getMessagesController().n4.o2.f();
    }

    @Override // yi1
    public final int O0() {
        return 2131749150;
    }

    @Override // yi1
    public final int P0() {
        return 2131749144;
    }

    @Override // yi1
    public final int Q0() {
        return 2131749145;
    }

    @Override // yi1
    public final int R0() {
        return 2131749130;
    }

    @Override // yi1
    public final int S0() {
        return getMessagesController().n4.l2.f();
    }

    @Override // yi1
    public final int T0() {
        return 2131749131;
    }

    @Override // yi1
    public final boolean V0() {
        return oe2.c0(getMessagesController().M0(Long.valueOf(-this.a)));
    }

    @Override // yi1
    public final void a1(final int i) {
        if (this.c == null || this.C0) {
            return;
        }
        this.C0 = true;
        ah7.s1(this.currentAccount).G0().b(this.a, this.c, new qic() { // from class: wf5
            @Override // qic
            public final void a(Object obj) {
                zf5.this.o1(i, (yh1) obj);
            }
        });
    }

    @Override // yi1, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        View createView = super.createView(context);
        g1(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle("");
        ((ViewGroup) createView).addView(this.actionBar);
        createView.getViewTreeObserver().addOnGlobalLayoutListener(new xf5(this, (FrameLayout) createView));
        return createView;
    }

    @Override // yi1, as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        super.didReceivedNotification(i, i2, objArr);
        if (i == es7.T && ((TLRPC.ChatFull) objArr[0]).id == (-this.a)) {
            i1();
        }
    }

    @Override // yi1
    public final void e1(boolean z) {
        super.e1(z);
        ri1 ri1Var = this.A0;
        if (ri1Var != null) {
            TextView textView = ri1Var.d;
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.c;
            textView.setText(pl.U2(qf6.G(tL_premium_boostsStatus != null ? tL_premium_boostsStatus.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
        }
    }

    @Override // yi1
    public final void g1(boolean z) {
        super.g1(z);
        this.actionBar.setBackgroundColor(0);
        qo2 qo2Var = new qo2(new ColorDrawable(wtb.v0(wtb.d6, this.resourceProvider)), wtb.W0(getParentActivity(), R.drawable.greydivider_bottom, wtb.b7), 0, 0);
        qo2Var.x = true;
        this.P.setBackground(qo2Var);
        this.N.setBackgroundColor(getThemedColor(wtb.a7));
        ri1 ri1Var = this.A0;
        if (ri1Var == null || z) {
            return;
        }
        ri1Var.a.b(this.currentAccount, this.s, false);
        this.A0.b.b(this.s, false);
        this.A0.updateColors();
    }

    @Override // yi1
    public final void j1() {
        li1 li1Var;
        li1 li1Var2;
        this.a0 = 0;
        this.b0 = true;
        this.c0 = 2;
        this.S = 4;
        this.d0 = 3;
        if (this.x != 0 || this.s >= 0) {
            boolean z = this.f0 >= 0;
            this.S = 5;
            this.f0 = 4;
            if (!z && (li1Var = this.O) != null) {
                li1Var.i(4);
                this.O.g(this.d0);
                this.N.z0(0);
            }
        } else {
            int i = this.f0;
            this.f0 = -1;
            if (i >= 0 && (li1Var2 = this.O) != null) {
                li1Var2.s(i);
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
        TLRPC.ChatFull N0 = getMessagesController().N0(-this.a);
        if (N0 == null || !N0.can_set_stickers) {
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

    public final void o1(int i, yh1 yh1Var) {
        if (yh1Var == null || getParentActivity() == null) {
            this.C0 = false;
            return;
        }
        yf5 yf5Var = new yf5(this, this, getParentActivity(), i, this.currentAccount, this.resourceProvider);
        yf5Var.m1(yh1Var);
        yf5Var.l1(this.c, true);
        yf5Var.n1(this.a);
        yf5Var.show();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ri1 ri1Var = this.A0;
        if (ri1Var != null) {
            ri1Var.a();
        }
    }

    @Override // yi1, org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        es7.f(this.currentAccount).b(this, es7.T);
        return super.onFragmentCreate();
    }

    @Override // yi1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        es7.f(this.currentAccount).n(this, es7.T);
    }

    @Override // yi1
    public final void z0() {
        y0();
        mc9 mc9Var = this.N;
        if (mc9Var != null) {
            mc9Var.setBackgroundColor(getThemedColor(wtb.a7));
        }
        FrameLayout frameLayout = this.P;
        if (frameLayout == null || !(frameLayout.getBackground() instanceof qo2)) {
            return;
        }
        Drawable drawable = ((qo2) this.P.getBackground()).a;
        if (drawable instanceof ColorDrawable) {
            ((ColorDrawable) drawable).setColor(wtb.v0(wtb.d6, this.resourceProvider));
            this.P.invalidate();
        }
    }
}
