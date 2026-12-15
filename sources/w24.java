// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class w24 extends fg9 {
    public boolean h3;
    public final /* synthetic */ o54 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w24(o54 o54Var, Context context) {
        super(context, null);
        this.i3 = o54Var;
    }

    @Override // fg9, dg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.i3.n2.g();
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        o54 o54Var = this.i3;
        if (o54Var.f) {
            return false;
        }
        iz2 e = iz2.e();
        w24 w24Var = o54Var.E0;
        o54Var.getMeasuredHeight();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, w24Var, o54Var.h2, this.o2);
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        o54 o54Var = this.i3;
        if (o54Var.J0 && o54Var.z0.b() > 0) {
            this.h3 = true;
            o54Var.F0.g1(0, 0);
            o54Var.J0 = false;
            this.h3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        o54Var.n(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        o54 o54Var = this.i3;
        j54 j54Var = o54Var.A0;
        byte b = 0;
        if (o54Var.D0 != null) {
            o54Var.C0.setUnderlineHeight(o54Var.E0.canScrollVertically(-1) ? bm.h1() : 0);
        }
        if (j54Var != null && getAdapter() == j54Var && j54Var.d == 0) {
            j54 j54Var2 = j54Var.P.x;
            if (j54Var2.R.H0.G || j54Var2.E) {
                return;
            }
            if (o54Var.F0.M0() + 50 > j54Var.b()) {
                i54 i54Var = j54Var.P;
                Objects.requireNonNull(i54Var);
                bm.f3(new v24(i54Var, b));
            }
        }
    }

    @Override // dg9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h3) {
            return;
        }
        super.requestLayout();
    }
}
