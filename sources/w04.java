// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class w04 extends u99 {
    public boolean f3;
    public boolean g3;
    public final /* synthetic */ t34 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w04(t34 t34Var, Context context) {
        super(context, null);
        this.h3 = t34Var;
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        xx2 e = xx2.e();
        t34 t34Var = this.h3;
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, t34Var.i0, t34Var.h2, this.o2);
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        t34 t34Var = this.h3;
        if (t34Var.r0 && t34Var.o0.H > 1) {
            this.f3 = true;
            t34Var.j0.g1(0, 0);
            t34Var.p0.setVisibility(0);
            t34Var.q0.k(0, 0);
            t34Var.r0 = false;
            this.f3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        t34Var.k(true);
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.g3) {
            return;
        }
        this.h3.o0.f();
        this.g3 = true;
    }

    @Override // u99, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f3) {
            return;
        }
        super.requestLayout();
    }
}
