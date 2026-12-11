// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ze8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cf8 b;

    public /* synthetic */ ze8(cf8 cf8Var, byte b) {
        this.a = b;
        this.b = cf8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cf8 cf8Var = this.b;
        switch (b) {
            case 0:
                cf8Var.s1 = null;
                break;
            default:
                cf8Var.t1 = null;
                break;
        }
    }
}
