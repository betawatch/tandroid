// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class y54 extends z2d {
    public final /* synthetic */ i84 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y54(i84 i84Var, Context context) {
        super(context);
        this.A0 = i84Var;
    }

    @Override // z2d, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.A0.f) {
            return false;
        }
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
        }
        try {
            return super.onInterceptTouchEvent(motionEvent);
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    @Override // z2d
    public final void x(int i, boolean z) {
        i84 i84Var = this.A0;
        o64 o64Var = i84Var.M;
        i84Var.Q(i == 1);
        if (i != getCurrentItem()) {
            super.x(i, z);
            return;
        }
        if (i != 0) {
            if (i == 1) {
                i84Var.l0.E0(0);
                return;
            } else {
                i84Var.H0.E0(1);
                return;
            }
        }
        i84Var.U0[1] = 0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(o64Var, (Property<o64, Float>) ViewGroup.TRANSLATION_Y, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(i83.h);
        ofFloat.start();
        i84Var.D(1, 0);
        if (o64Var != null) {
            o64Var.j(0, true);
        }
    }
}
