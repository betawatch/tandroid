// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class w42 extends g22 {
    public final t34 n;
    public final u99 r;
    public final v66 s;
    public final HorizontalScrollView w;
    public final boolean x;

    public w42(o22 o22Var, Context context, wqb wqbVar, boolean z) {
        super(o22Var, wqbVar, context);
        this.x = z;
        this.f = true;
        e eVar = o22Var.Z1;
        boolean z2 = !z;
        t34 t34Var = new t34(eVar, z2, z, false, getContext(), true, null, null, false, wqbVar, false, true);
        this.n = t34Var;
        t34Var.x0 = false;
        t34Var.H(z2, z, false, false);
        t34Var.o2 = true;
        j14 j14Var = t34Var.y;
        if (j14Var != null) {
            j14Var.setVisibility(8);
        }
        t34Var.p2 = true;
        ImageView imageView = t34Var.E;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        t34Var.S2 = true;
        addView(t34Var, dve.c(-1.0f, -1));
        HorizontalScrollView w = t34Var.w(z2 ? 1 : 0);
        this.w = w;
        u99 v = t34Var.v(z2 ? 1 : 0);
        this.r = v;
        v.j(new y(this, (byte) 21));
        this.s = (v66) v.getLayoutManager();
        w.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:14:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    @Override // g22
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C(int i, int i2) {
        int i3;
        int L;
        int L2;
        u99 u99Var;
        ((FrameLayout.LayoutParams) getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        if (!hm.O1()) {
            Point point = hm.q;
            if (point.x > point.y) {
                i3 = (int) (i2 / 3.5f);
                L = i3 - hm.L(52.0f);
                if (L < 0) {
                    L = 0;
                }
                L2 = hm.L(36.0f) + L;
                u99Var = this.r;
                if (u99Var.getPaddingTop() == L2) {
                    u99Var.setPadding(hm.L(6.0f), L2, hm.L(6.0f), hm.L(48.0f));
                    return;
                }
                return;
            }
        }
        i3 = (i2 / 5) << 1;
        L = i3 - hm.L(52.0f);
        if (L < 0) {
        }
        L2 = hm.L(36.0f) + L;
        u99Var = this.r;
        if (u99Var.getPaddingTop() == L2) {
        }
    }

    @Override // g22
    public final void H(g22 g22Var) {
        o22 o22Var = this.b;
        try {
            o22Var.U2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        o22Var.U2.setTitle(nd6.M0(this.x ? 2131745348 : 2131745354, null));
        this.s.g1(0, 0);
    }

    @Override // g22
    public final void J() {
        this.r.A0(0);
    }

    @Override // g22
    public int getCurrentItemTop() {
        u99 u99Var = this.r;
        if (u99Var.getChildCount() <= 0) {
            u99Var.setTopGlowOffset(u99Var.getPaddingTop());
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        View childAt = u99Var.getChildAt(0);
        e99 e99Var = (e99) u99Var.H(childAt);
        int top = childAt.getTop() - hm.L(36.0f);
        int L = hm.L(7.0f);
        if (top < hm.L(7.0f) || e99Var == null || e99Var.b() != 0) {
            top = L;
        }
        u99Var.setTopGlowOffset(top);
        return top;
    }

    @Override // g22
    public int getFirstOffset() {
        return hm.L(56.0f) + getListTopPadding();
    }

    @Override // g22
    public int getListTopPadding() {
        return this.r.getPaddingTop();
    }

    @Override // g22
    public final int j() {
        return 1;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.w.setTranslationY(Math.max(0, getCurrentItemTop()));
    }

    public void setDelegate(u24 u24Var) {
        this.n.setDelegate(u24Var);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
        invalidate();
    }
}
