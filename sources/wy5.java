// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wy5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xy5 b;

    public /* synthetic */ wy5(xy5 xy5Var, byte b) {
        this.a = b;
        this.b = xy5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xy5 xy5Var = this.b;
        switch (b) {
            case 0:
                xy5Var.e.T1 = null;
                xy5Var.requestLayout();
                break;
            default:
                xy5Var.e.T1 = null;
                xy5Var.a = false;
                break;
        }
    }
}
