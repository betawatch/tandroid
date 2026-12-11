// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wd5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xe5 b;

    public /* synthetic */ wd5(xe5 xe5Var, byte b) {
        this.a = b;
        this.b = xe5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xe5 xe5Var = this.b;
        switch (b) {
            case 0:
                xe5Var.K1.setVisibility(4);
                xe5Var.L1.setVisibility(4);
                xe5Var.J1.setVisibility(4);
                break;
            default:
                xe5Var.W1 = null;
                break;
        }
    }
}
