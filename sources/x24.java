// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class x24 extends ig9 {
    public boolean h3;
    public final /* synthetic */ p54 i3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x24(p54 p54Var, Context context) {
        super(context, null);
        this.i3 = p54Var;
    }

    @Override // ig9, gg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.i3.n2.g();
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        p54 p54Var = this.i3;
        if (p54Var.f) {
            return false;
        }
        iz2 e = iz2.e();
        x24 x24Var = p54Var.E0;
        p54Var.getMeasuredHeight();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, x24Var, p54Var.h2, this.o2);
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        p54 p54Var = this.i3;
        if (p54Var.J0 && p54Var.z0.b() > 0) {
            this.h3 = true;
            p54Var.F0.g1(0, 0);
            p54Var.J0 = false;
            this.h3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        p54Var.n(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void p0(int i) {
        p54 p54Var = this.i3;
        k54 k54Var = p54Var.A0;
        byte b = 0;
        if (p54Var.D0 != null) {
            p54Var.C0.setUnderlineHeight(p54Var.E0.canScrollVertically(-1) ? bm.h1() : 0);
        }
        if (k54Var != null && getAdapter() == k54Var && k54Var.d == 0) {
            k54 k54Var2 = k54Var.P.x;
            if (k54Var2.R.H0.G || k54Var2.E) {
                return;
            }
            if (p54Var.F0.M0() + 50 > k54Var.b()) {
                j54 j54Var = k54Var.P;
                Objects.requireNonNull(j54Var);
                bm.f3(new w24(j54Var, b));
            }
        }
    }

    @Override // gg9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.h3) {
            return;
        }
        super.requestLayout();
    }
}
