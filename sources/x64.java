// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class x64 extends wn9 {
    public boolean j3;
    public final /* synthetic */ n94 k3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x64(n94 n94Var, Context context) {
        super(context, null);
        this.k3 = n94Var;
    }

    @Override // wn9, un9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.k3.p2.g();
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        n94 n94Var = this.k3;
        if (n94Var.f) {
            return false;
        }
        n13 e = n13.e();
        x64 x64Var = n94Var.H0;
        n94Var.getMeasuredHeight();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, x64Var, n94Var.j2, this.r2);
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        n94 n94Var = this.k3;
        if (n94Var.M0 && n94Var.C0.b() > 0) {
            this.j3 = true;
            n94Var.I0.g1(0, 0);
            n94Var.M0 = false;
            this.j3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        n94Var.n(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void q0(int i) {
        n94 n94Var = this.k3;
        i94 i94Var = n94Var.D0;
        byte b = 0;
        if (n94Var.G0 != null) {
            n94Var.F0.setUnderlineHeight(n94Var.H0.canScrollVertically(-1) ? cn.i1() : 0);
        }
        if (i94Var != null && getAdapter() == i94Var && i94Var.d == 0) {
            i94 i94Var2 = i94Var.S.x;
            if (i94Var2.U.K0.J || i94Var2.H) {
                return;
            }
            if (n94Var.I0.M0() + 50 > i94Var.b()) {
                h94 h94Var = i94Var.S;
                Objects.requireNonNull(h94Var);
                cn.g3(new w64(h94Var, b));
            }
        }
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.j3) {
            return;
        }
        super.requestLayout();
    }
}
