// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y64 extends ane {
    public final /* synthetic */ i94 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y64(i94 i94Var, Context context) {
        super(context);
        this.A0 = i94Var;
    }

    @Override // ane, android.view.ViewGroup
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

    @Override // ane
    public final void x(int i, boolean z) {
        i94 i94Var = this.A0;
        o74 o74Var = i94Var.M;
        i94Var.Q(i == 1);
        if (i != getCurrentItem()) {
            super.x(i, z);
            return;
        }
        if (i != 0) {
            if (i == 1) {
                i94Var.l0.E0(0);
                return;
            } else {
                i94Var.H0.E0(1);
                return;
            }
        }
        i94Var.U0[1] = 0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(o74Var, (Property<o74, Float>) ViewGroup.TRANSLATION_Y, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(c93.h);
        ofFloat.start();
        i94Var.D(1, 0);
        if (o74Var != null) {
            o74Var.j(0, true);
        }
    }
}
