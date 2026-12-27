// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class z64 extends poe {
    public final /* synthetic */ j94 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z64(j94 j94Var, Context context) {
        super(context);
        this.A0 = j94Var;
    }

    @Override // poe, android.view.ViewGroup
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

    @Override // poe
    public final void x(int i, boolean z) {
        j94 j94Var = this.A0;
        p74 p74Var = j94Var.M;
        j94Var.Q(i == 1);
        if (i != getCurrentItem()) {
            super.x(i, z);
            return;
        }
        if (i != 0) {
            if (i == 1) {
                j94Var.l0.E0(0);
                return;
            } else {
                j94Var.H0.E0(1);
                return;
            }
        }
        j94Var.U0[1] = 0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(p74Var, (Property<p74, Float>) ViewGroup.TRANSLATION_Y, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(d93.h);
        ofFloat.start();
        j94Var.D(1, 0);
        if (p74Var != null) {
            p74Var.j(0, true);
        }
    }
}
