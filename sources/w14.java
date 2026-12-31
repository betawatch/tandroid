// default package

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.MotionEvent;
import android.view.ViewGroup;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class w14 extends erf {
    public final /* synthetic */ w34 A0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w14(w34 w34Var, Context context) {
        super(context);
        this.A0 = w34Var;
    }

    @Override // erf, android.view.ViewGroup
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

    @Override // erf
    public final void x(int i, boolean z) {
        w34 w34Var = this.A0;
        ry3 ry3Var = w34Var.M;
        w34Var.P(i == 1);
        if (i != getCurrentItem()) {
            super.x(i, z);
            return;
        }
        if (i != 0) {
            if (i == 1) {
                w34Var.l0.E0(0);
                return;
            } else {
                w34Var.H0.E0(1);
                return;
            }
        }
        w34Var.U0[1] = 0;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(ry3Var, (Property<ry3, Float>) ViewGroup.TRANSLATION_Y, 0.0f);
        ofFloat.setDuration(150L);
        ofFloat.setInterpolator(t43.h);
        ofFloat.start();
        w34Var.D(1, 0);
        if (ry3Var != null) {
            ry3Var.j(0, true);
        }
    }
}
