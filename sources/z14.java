// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class z14 extends pc9 {
    public boolean g3;
    public final /* synthetic */ r44 h3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z14(r44 r44Var, Context context) {
        super(context, null);
        this.h3 = r44Var;
    }

    @Override // pc9, mc9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.h3.n2.g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void o0(int i) {
        r44 r44Var = this.h3;
        m44 m44Var = r44Var.A0;
        byte b = 0;
        if (r44Var.D0 != null) {
            r44Var.C0.setUnderlineHeight(r44Var.E0.canScrollVertically(-1) ? ol.f1() : 0);
        }
        if (m44Var != null && getAdapter() == m44Var && m44Var.d == 0) {
            m44 m44Var2 = m44Var.P.x;
            if (m44Var2.R.H0.G || m44Var2.E) {
                return;
            }
            if (r44Var.F0.M0() + 50 > m44Var.b()) {
                l44 l44Var = m44Var.P;
                Objects.requireNonNull(l44Var);
                ol.d3(new y14(l44Var, b));
            }
        }
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        r44 r44Var = this.h3;
        if (r44Var.f) {
            return false;
        }
        oy2 e = oy2.e();
        z14 z14Var = r44Var.E0;
        r44Var.getMeasuredHeight();
        return super.onInterceptTouchEvent(motionEvent) || e.h(motionEvent, z14Var, r44Var.h2, this.o2);
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        r44 r44Var = this.h3;
        if (r44Var.J0 && r44Var.z0.b() > 0) {
            this.g3 = true;
            r44Var.F0.g1(0, 0);
            r44Var.J0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        r44Var.n(true);
    }

    @Override // mc9, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
