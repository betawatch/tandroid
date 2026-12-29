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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yi5 extends kj1 {
    public dj1 D0;
    public float E0;
    public boolean F0;

    public yi5(long j) {
        super(j);
        this.d = true;
    }

    @Override // kj1
    public final void H0() {
        G0();
        ch9 ch9Var = this.Q;
        if (ch9Var != null) {
            ch9Var.setBackgroundColor(getThemedColor(yle.U6));
        }
        FrameLayout frameLayout = this.S;
        if (frameLayout == null || !(frameLayout.getBackground() instanceof wo2)) {
            return;
        }
        Drawable drawable = ((wo2) this.S.getBackground()).a;
        if (drawable instanceof ColorDrawable) {
            ((ColorDrawable) drawable).setColor(yle.u0(yle.X5, this.resourceProvider));
            this.S.invalidate();
        }
    }

    @Override // kj1
    public final void J0() {
        ov ovVar = new ov(this, getParentActivity(), this.resourceProvider, (byte) 25);
        this.Q = ovVar;
        ovVar.setOnScrollListener(new fq2(this, (byte) 19));
        this.Q.setSections(true);
    }

    @Override // kj1
    public final int L0() {
        return getMessagesController().r4.q2.f();
    }

    @Override // kj1
    public final int M0() {
        return 2131749083;
    }

    @Override // kj1
    public final int N0() {
        return 2131749085;
    }

    @Override // kj1
    public final int Q0() {
        return 2131749081;
    }

    @Override // kj1
    public final int R0() {
        return getMessagesController().r4.u2.f();
    }

    @Override // kj1
    public final int S0() {
        return 2131749082;
    }

    @Override // kj1
    public final int T0() {
        return getMessagesController().r4.v2.f();
    }

    @Override // kj1
    public final int U0() {
        return 4;
    }

    @Override // kj1
    public final int V0() {
        return getMessagesController().r4.w2.f();
    }

    @Override // kj1
    public final int W0() {
        return 2131749046;
    }

    @Override // kj1
    public final int X0() {
        return 2131749040;
    }

    @Override // kj1
    public final int Y0() {
        return 2131749041;
    }

    @Override // kj1
    public final int Z0() {
        return 2131749026;
    }

    @Override // kj1
    public final int a1() {
        return getMessagesController().r4.t2.f();
    }

    @Override // kj1
    public final int b1() {
        return 2131749027;
    }

    @Override // kj1, org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        View createView = super.createView(context);
        o1(false);
        this.actionBar.setAddToContainer(false);
        this.actionBar.setTitle("");
        ((ViewGroup) createView).addView(this.actionBar);
        createView.getViewTreeObserver().addOnGlobalLayoutListener(new wi5(this, (FrameLayout) createView));
        return createView;
    }

    @Override // kj1
    public final boolean d1() {
        return qe2.c0(getMessagesController().O0(Long.valueOf(-this.a)));
    }

    @Override // kj1, ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        super.didReceivedNotification(i, i2, objArr);
        if (i == ex7.V && ((dxb) objArr[0]).id == (-this.a)) {
            q1();
        }
    }

    @Override // kj1
    public final void i1(final int i) {
        if (this.c == null || this.F0) {
            return;
        }
        this.F0 = true;
        mk7.w1(this.currentAccount).I0().b(this.a, this.c, new ubf() { // from class: vi5
            @Override // ubf
            public final void a(Object obj) {
                yi5.this.w1(i, (ki1) obj);
            }
        });
    }

    @Override // kj1
    public final void m1(boolean z) {
        super.m1(z);
        dj1 dj1Var = this.D0;
        if (dj1Var != null) {
            TextView textView = dj1Var.d;
            ujd ujdVar = this.c;
            textView.setText(nm.X2(fj6.G(ujdVar != null ? ujdVar.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
        }
    }

    @Override // kj1
    public final void o1(boolean z) {
        super.o1(z);
        this.actionBar.setBackgroundColor(0);
        wo2 wo2Var = new wo2(new ColorDrawable(yle.u0(yle.X5, this.resourceProvider)), yle.Y0(getParentActivity(), R.drawable.greydivider_bottom, yle.V6), 0, 0);
        wo2Var.x = true;
        this.S.setBackground(wo2Var);
        this.Q.setBackgroundColor(getThemedColor(yle.U6));
        dj1 dj1Var = this.D0;
        if (dj1Var == null || z) {
            return;
        }
        dj1Var.a.b(this.currentAccount, this.s, false);
        this.D0.b.b(this.s, false);
        this.D0.updateColors();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        dj1 dj1Var = this.D0;
        if (dj1Var != null) {
            dj1Var.a();
        }
    }

    @Override // kj1, org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ex7.f(this.currentAccount).b(this, ex7.V);
        return super.onFragmentCreate();
    }

    @Override // kj1, org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ex7.f(this.currentAccount).n(this, ex7.V);
    }

    @Override // kj1
    public final void r1() {
        xi1 xi1Var;
        xi1 xi1Var2;
        this.d0 = 0;
        this.e0 = true;
        this.f0 = 2;
        this.V = 4;
        this.g0 = 3;
        if (this.x != 0 || this.s >= 0) {
            boolean z = this.i0 >= 0;
            this.V = 5;
            this.i0 = 4;
            if (!z && (xi1Var = this.R) != null) {
                xi1Var.i(4);
                this.R.g(this.g0);
                this.Q.B0(0);
            }
        } else {
            int i = this.i0;
            this.i0 = -1;
            if (i >= 0 && (xi1Var2 = this.R) != null) {
                xi1Var2.s(i);
                this.R.g(this.g0);
            }
        }
        int i2 = this.V;
        this.h0 = i2;
        this.l0 = i2 + 1;
        this.m0 = i2 + 2;
        this.j0 = i2 + 3;
        this.V = i2 + 5;
        this.k0 = i2 + 4;
        dxb P0 = getMessagesController().P0(-this.a);
        if (P0 == null || !P0.can_set_stickers) {
            this.n0 = -1;
            this.o0 = -1;
        } else {
            int i3 = this.V;
            this.n0 = i3;
            this.V = i3 + 2;
            this.o0 = i3 + 1;
        }
        int i4 = this.V;
        this.W = i4;
        this.a0 = i4 + 1;
        this.b0 = i4 + 2;
        this.V = i4 + 4;
        this.c0 = i4 + 3;
    }

    public final void w1(int i, ki1 ki1Var) {
        if (ki1Var == null || getParentActivity() == null) {
            this.F0 = false;
            return;
        }
        xi5 xi5Var = new xi5(this, this, getParentActivity(), i, this.currentAccount, this.resourceProvider);
        xi5Var.n1(ki1Var);
        xi5Var.m1(this.c, true);
        xi5Var.o1(this.a);
        xi5Var.show();
    }
}
