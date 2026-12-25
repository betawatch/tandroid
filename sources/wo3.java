// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wo3 extends c3a {
    public boolean W;
    public dq3 a0;
    public final /* synthetic */ xp3 b0;
    public final /* synthetic */ Context c0;
    public final /* synthetic */ eq3 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wo3(eq3 eq3Var, Context context, xp3 xp3Var, Context context2) {
        super(context);
        this.d0 = eq3Var;
        this.b0 = xp3Var;
        this.c0 = context2;
        this.e = 0.0f;
        this.n = new rp((int[]) null);
        this.Q = true;
    }

    @Override // c3a
    public final void d(boolean z) {
        dq3 dq3Var = this.a0;
        dq3Var.c.G = true;
        dq3Var.d.N(this.a0.a, c());
        dq3 dq3Var2 = this.a0;
        dq3Var2.d.K = false;
        dq3Var2.K.K = false;
        eq3 eq3Var = this.d0;
        eq3Var.c5(false, true);
        this.a0.a.setClipChildren(true);
        this.a0.a.invalidate();
        this.a0.d.f();
        this.a0.K.f();
        this.a0.a.K1(null, 0.0f, z);
        eq3Var.H = false;
        this.b0.requestLayout();
        if (!c()) {
            eq3Var.U = true;
            if (eq3Var.R != 0.0f) {
                eq3Var.V = true;
            }
            View view = eq3Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        lp3 lp3Var = eq3Var.G0;
        if (lp3Var != null) {
            lp3Var.S();
        }
        eq3Var.A5(false, true);
        eq3Var.g3();
        eq3Var.y5();
    }

    @Override // c3a
    public final void e(boolean z) {
        ia5 ia5Var;
        int i;
        eq3 eq3Var = this.d0;
        eq3Var.H = true;
        eq3Var.I = z;
        this.b0.requestLayout();
        dq3 dq3Var = eq3Var.i0[0];
        this.a0 = dq3Var;
        if (dq3Var.J == null) {
            dq3Var.J = new uo3(this.c0, null);
            ia5Var = ((e) eq3Var).glassEngine;
            ia5Var.b(this.a0.J);
            this.a0.J.setLayoutManager(new vo3(this, this.a0));
            dq3 dq3Var2 = this.a0;
            int i2 = this.a0.s;
            int i3 = eq3Var.b3;
            boolean z2 = eq3Var.q2;
            ArrayList arrayList = eq3Var.N2;
            i = ((e) eq3Var).currentAccount;
            dq3Var2.K = new pq3(eq3Var, this.c0, i2, i3, z2, arrayList, i, eq3Var.K);
            dq3 dq3Var3 = this.a0;
            pq3 pq3Var = dq3Var3.K;
            pq3Var.W = true;
            dq3Var3.J.setAdapter(pq3Var);
            dq3 dq3Var4 = this.a0;
            dq3Var4.addView(dq3Var4.J);
        }
        if (!z) {
            eq3Var.U = false;
            vo9 O = this.a0.a.O((eq3Var.F3() && this.a0.s == 0) ? 1 : 0, false);
            eq3Var.e5((O == null || O.a.getTop() < this.a0.a.getPaddingTop()) ? -eq3Var.x3() : 0.0f);
        }
        this.a0.a.I0();
        dq3 dq3Var5 = this.a0;
        pq3 pq3Var2 = dq3Var5.K;
        pq3Var2.h = dq3Var5.s;
        pq3Var2.f();
        dq3 dq3Var6 = this.a0;
        dq3Var6.d.N(dq3Var6.a, false);
        dq3 dq3Var7 = this.a0;
        dq3Var7.d.K = true;
        dq3Var7.K.K = true;
        dq3Var7.c.H = false;
        eq3Var.c5(true, true);
        eq3Var.I3(this.W);
        this.a0.d.f();
        this.a0.K.f();
        float f = eq3Var.R;
        if (z) {
            f = -f;
        }
        dq3 dq3Var8 = this.a0;
        dq3Var8.a.K1(dq3Var8.J, f, false);
        this.a0.a.setClipChildren(false);
        this.a0.a.I0();
        eq3Var.g3();
        eq3Var.y5();
    }

    @Override // c3a
    public final boolean getOccupyStatusbar() {
        a aVar;
        a aVar2;
        eq3 eq3Var = this.d0;
        aVar = ((e) eq3Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) eq3Var).actionBar;
        return aVar2.getOccupyStatusBar();
    }

    @Override // c3a
    public final void setOpenProgress(float f) {
        a aVar;
        a aVar2;
        aq3 aq3Var;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        boolean z = f > 0.0f;
        if (this.W != z) {
            this.W = z;
        }
        eq3 eq3Var = this.d0;
        View view = eq3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        aVar = ((e) eq3Var).actionBar;
        if (aVar.getTitleTextView() != null) {
            aVar4 = ((e) eq3Var).actionBar;
            aVar4.getTitleTextView().setAlpha(1.0f - f);
            aVar5 = ((e) eq3Var).actionBar;
            if (aVar5.getTitleTextView().getAlpha() > 0.0f) {
                aVar6 = ((e) eq3Var).actionBar;
                aVar6.getTitleTextView().setVisibility(0);
            }
        }
        aVar2 = ((e) eq3Var).actionBar;
        if (aVar2.getBackButton() != null) {
            aVar3 = ((e) eq3Var).actionBar;
            aVar3.getBackButton().setAlpha(f != 1.0f ? 1.0f : 0.0f);
        }
        if (eq3Var.b3 != 0 || eq3Var.d3 != 0) {
            Paint paint = eq3Var.k1;
            int i = d7c.X5;
            paint.setColor(mr2.f(f, eq3Var.getThemedColor(i), eq3Var.getThemedColor(i)));
        }
        dq3 dq3Var = this.a0;
        if (dq3Var != null) {
            dq3Var.a.setOpenRightFragmentProgress(f);
        }
        eq3Var.f3();
        eq3Var.k3();
        eq3Var.X2();
        eq3Var.h3();
        dq3 dq3Var2 = eq3Var.i0[0];
        if (dq3Var2 != null && (aq3Var = dq3Var2.a) != null) {
            aq3Var.requestLayout();
        }
        View view2 = eq3Var.fragmentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }
}
