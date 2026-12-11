// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class xm3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ym3 b;

    public /* synthetic */ xm3(ym3 ym3Var, byte b) {
        this.a = b;
        this.b = ym3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ym3 ym3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = ym3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == ym3Var.e) {
                    ym3Var.e = null;
                    break;
                }
                break;
            default:
                Runnable runnable2 = ym3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == ym3Var.e) {
                    ym3Var.e = null;
                    break;
                }
                break;
        }
    }
}
