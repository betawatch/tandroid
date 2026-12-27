// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z62 extends g42 {
    public final i94 M;
    public final pn9 N;
    public final vh6 O;
    public final HorizontalScrollView P;
    public final boolean Q;

    public z62(s42 s42Var, Context context, bqd bqdVar, boolean z) {
        super(s42Var, bqdVar, context);
        this.Q = z;
        this.n = true;
        e eVar = s42Var.n1;
        boolean z2 = !z;
        i94 i94Var = new i94(eVar, z2, z, false, getContext(), true, null, null, false, bqdVar, false, true);
        this.M = i94Var;
        i94Var.A0 = false;
        i94Var.G(z2, z, false, false);
        i94Var.q2 = true;
        z64 z64Var = i94Var.y;
        if (z64Var != null) {
            z64Var.setVisibility(8);
        }
        i94Var.r2 = true;
        ImageView imageView = i94Var.H;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        i94Var.U2 = true;
        addView(i94Var, hyg.c(-1.0f, -1));
        HorizontalScrollView w = i94Var.w(z2 ? 1 : 0);
        this.P = w;
        pn9 v = i94Var.v(z2 ? 1 : 0);
        this.N = v;
        v.l(new x(this, (byte) 22));
        this.O = (vh6) v.getLayoutManager();
        a(v);
        w.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override // g42
    public final void L(int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        s42 s42Var = this.d;
        layoutParams.topMargin = s42Var.N0();
        int M = (s42Var.l() ? (int) (i2 / 3.5f) : (i2 / 5) << 1) - an.M(52.0f);
        if (M < 0) {
            M = 0;
        }
        int M2 = an.M(36.0f) + M;
        pn9 pn9Var = this.N;
        if (pn9Var.getPaddingTop() != M2) {
            pn9Var.setPadding(an.M(6.0f), M2, an.M(6.0f), an.M(48.0f));
        }
    }

    @Override // g42
    public final void T(g42 g42Var) {
        try {
            this.d.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        setHeaderTitle(oo6.M0(this.Q ? 2131745208 : 2131745214, null));
        this.O.g1(0, 0);
    }

    @Override // g42
    public final void V() {
        this.N.E0(0);
    }

    @Override // g42
    public int getCurrentItemTop() {
        pn9 pn9Var = this.N;
        if (pn9Var.getChildCount() <= 0) {
            pn9Var.setTopGlowOffset(pn9Var.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = pn9Var.getChildAt(0);
        zm9 zm9Var = (zm9) pn9Var.J(childAt);
        int top = childAt.getTop() - an.M(36.0f);
        int M = an.M(7.0f);
        if (top < an.M(7.0f) || zm9Var == null || zm9Var.b() != 0) {
            top = M;
        }
        pn9Var.setTopGlowOffset(top);
        return top;
    }

    @Override // g42
    public int getFirstOffset() {
        return an.M(56.0f) + getListTopPadding();
    }

    @Override // g42
    public int getListTopPadding() {
        return this.N.getPaddingTop();
    }

    @Override // g42
    public final void j(ArrayList arrayList) {
        arrayList.add(this.M);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.P.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    @Override // g42
    public final int r() {
        return 1;
    }

    public void setDelegate(j84 j84Var) {
        this.M.setDelegate(j84Var);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
        invalidate();
    }
}
