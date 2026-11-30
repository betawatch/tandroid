// default package

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xi3 extends hq9 {
    public boolean T;
    public fk3 U;
    public final /* synthetic */ zj3 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ gk3 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi3(gk3 gk3Var, Context context, zj3 zj3Var, Context context2) {
        super(context);
        this.a0 = gk3Var;
        this.V = zj3Var;
        this.W = context2;
        this.e = 0.0f;
        this.n = new pn((int[]) null);
        this.N = true;
    }

    @Override // hq9
    public final void d(boolean z) {
        fk3 fk3Var = this.U;
        fk3Var.c.G = true;
        fk3Var.d.N(this.U.a, c());
        fk3 fk3Var2 = this.U;
        fk3Var2.d.H = false;
        fk3Var2.H.H = false;
        gk3 gk3Var = this.a0;
        gk3Var.T4(false, true);
        this.U.a.setClipChildren(true);
        this.U.a.invalidate();
        this.U.d.f();
        this.U.H.f();
        this.U.a.E1(null, 0.0f, z);
        gk3Var.E = false;
        this.V.requestLayout();
        if (!c()) {
            gk3Var.R = true;
            if (gk3Var.O != 0.0f) {
                gk3Var.S = true;
            }
            View view = gk3Var.fragmentView;
            if (view != null) {
                view.invalidate();
            }
        }
        mj3 mj3Var = gk3Var.D0;
        if (mj3Var != null) {
            mj3Var.T();
        }
        gk3Var.r5(false, true);
        gk3Var.Y2();
        gk3Var.p5();
    }

    @Override // hq9
    public final void e(boolean z) {
        n05 n05Var;
        int i;
        gk3 gk3Var = this.a0;
        gk3Var.E = true;
        gk3Var.F = z;
        this.V.requestLayout();
        fk3 fk3Var = gk3Var.f0[0];
        this.U = fk3Var;
        if (fk3Var.G == null) {
            fk3Var.G = new vi3(this.W, null);
            n05Var = ((e) gk3Var).glassEngine;
            n05Var.b(this.U.G);
            this.U.G.setLayoutManager(new wi3(this, this.U));
            fk3 fk3Var2 = this.U;
            int i2 = this.U.s;
            int i3 = gk3Var.Y2;
            boolean z2 = gk3Var.n2;
            ArrayList arrayList = gk3Var.K2;
            i = ((e) gk3Var).currentAccount;
            fk3Var2.H = new rk3(gk3Var, this.W, i2, i3, z2, arrayList, i, gk3Var.H);
            fk3 fk3Var3 = this.U;
            rk3 rk3Var = fk3Var3.H;
            rk3Var.T = true;
            fk3Var3.G.setAdapter(rk3Var);
            fk3 fk3Var4 = this.U;
            fk3Var4.addView(fk3Var4.G);
        }
        if (!z) {
            gk3Var.R = false;
            ub9 M = this.U.a.M((gk3Var.x3() && this.U.s == 0) ? 1 : 0, false);
            gk3Var.V4((M == null || M.a.getTop() < this.U.a.getPaddingTop()) ? -gk3Var.p3() : 0.0f);
        }
        this.U.a.F0();
        fk3 fk3Var5 = this.U;
        rk3 rk3Var2 = fk3Var5.H;
        rk3Var2.h = fk3Var5.s;
        rk3Var2.f();
        fk3 fk3Var6 = this.U;
        fk3Var6.d.N(fk3Var6.a, false);
        fk3 fk3Var7 = this.U;
        fk3Var7.d.H = true;
        fk3Var7.H.H = true;
        fk3Var7.c.H = false;
        gk3Var.T4(true, true);
        gk3Var.A3(this.T);
        this.U.d.f();
        this.U.H.f();
        float f = gk3Var.O;
        if (z) {
            f = -f;
        }
        fk3 fk3Var8 = this.U;
        fk3Var8.a.E1(fk3Var8.G, f, false);
        this.U.a.setClipChildren(false);
        this.U.a.F0();
        gk3Var.Y2();
        gk3Var.p5();
    }

    @Override // hq9
    public final boolean getOccupyStatusbar() {
        a aVar;
        a aVar2;
        gk3 gk3Var = this.a0;
        aVar = ((e) gk3Var).actionBar;
        if (aVar == null) {
            return false;
        }
        aVar2 = ((e) gk3Var).actionBar;
        return aVar2.getOccupyStatusBar();
    }

    @Override // hq9
    public final void setOpenProgress(float f) {
        a aVar;
        a aVar2;
        ck3 ck3Var;
        a aVar3;
        a aVar4;
        a aVar5;
        a aVar6;
        boolean z = f > 0.0f;
        if (this.T != z) {
            this.T = z;
        }
        gk3 gk3Var = this.a0;
        View view = gk3Var.fragmentView;
        if (view != null) {
            view.invalidate();
        }
        aVar = ((e) gk3Var).actionBar;
        if (aVar.getTitleTextView() != null) {
            aVar4 = ((e) gk3Var).actionBar;
            aVar4.getTitleTextView().setAlpha(1.0f - f);
            aVar5 = ((e) gk3Var).actionBar;
            if (aVar5.getTitleTextView().getAlpha() > 0.0f) {
                aVar6 = ((e) gk3Var).actionBar;
                aVar6.getTitleTextView().setVisibility(0);
            }
        }
        aVar2 = ((e) gk3Var).actionBar;
        if (aVar2.getBackButton() != null) {
            aVar3 = ((e) gk3Var).actionBar;
            aVar3.getBackButton().setAlpha(f != 1.0f ? 1.0f : 0.0f);
        }
        if (gk3Var.Y2 != 0 || gk3Var.a3 != 0) {
            Paint paint = gk3Var.h1;
            int i = xrb.d6;
            paint.setColor(fn2.f(f, gk3Var.getThemedColor(i), gk3Var.getThemedColor(i)));
        }
        fk3 fk3Var = this.U;
        if (fk3Var != null) {
            fk3Var.a.setOpenRightFragmentProgress(f);
        }
        gk3Var.X2();
        gk3Var.c3();
        gk3Var.P2();
        gk3Var.Z2();
        fk3 fk3Var2 = gk3Var.f0[0];
        if (fk3Var2 != null && (ck3Var = fk3Var2.a) != null) {
            ck3Var.requestLayout();
        }
        View view2 = gk3Var.fragmentView;
        if (view2 != null) {
            view2.invalidate();
        }
    }
}
