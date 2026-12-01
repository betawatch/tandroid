// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class z04 extends ub9 {
    public boolean f3;
    public boolean g3;
    public final /* synthetic */ w34 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z04(w34 w34Var, Context context) {
        super(context, null);
        this.h3 = w34Var;
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        vx2 e = vx2.e();
        w34 w34Var = this.h3;
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, w34Var.i0, w34Var.h2, this.o2);
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        w34 w34Var = this.h3;
        if (w34Var.r0 && w34Var.o0.H > 1) {
            this.f3 = true;
            w34Var.j0.g1(0, 0);
            w34Var.p0.setVisibility(0);
            w34Var.q0.k(0, 0);
            w34Var.r0 = false;
            this.f3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        w34Var.k(true);
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.g3) {
            return;
        }
        this.h3.o0.f();
        this.g3 = true;
    }

    @Override // ub9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3) {
            return;
        }
        super.requestLayout();
    }
}
