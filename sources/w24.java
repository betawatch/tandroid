// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class w24 extends di9 {
    public boolean g3;
    public final /* synthetic */ n54 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w24(n54 n54Var, Context context) {
        super(context, null);
        this.h3 = n54Var;
    }

    @Override // di9, bi9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.h3.m2.g();
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        n54 n54Var = this.h3;
        if (n54Var.f) {
            return false;
        }
        fz2 e = fz2.e();
        w24 w24Var = n54Var.E0;
        n54Var.getMeasuredHeight();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, w24Var, n54Var.g2, this.o2);
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        n54 n54Var = this.h3;
        if (n54Var.J0 && n54Var.z0.b() > 0) {
            this.g3 = true;
            n54Var.F0.g1(0, 0);
            n54Var.J0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        n54Var.n(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        n54 n54Var = this.h3;
        i54 i54Var = n54Var.A0;
        byte b = 0;
        if (n54Var.D0 != null) {
            n54Var.C0.setUnderlineHeight(n54Var.E0.canScrollVertically(-1) ? bm.i1() : 0);
        }
        if (i54Var != null && getAdapter() == i54Var && i54Var.d == 0) {
            i54 i54Var2 = i54Var.P.x;
            if (i54Var2.R.H0.G || i54Var2.E) {
                return;
            }
            if (n54Var.F0.M0() + 50 > i54Var.b()) {
                h54 h54Var = i54Var.P;
                Objects.requireNonNull(h54Var);
                bm.g3(new v24(h54Var, b));
            }
        }
    }

    @Override // bi9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
