// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class xl8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yl8 b;

    public /* synthetic */ xl8(yl8 yl8Var, byte b) {
        this.a = b;
        this.b = yl8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yl8 yl8Var = this.b;
        switch (b) {
            case 0:
                yl8Var.h = false;
                yl8Var.a = yl8Var.c;
                yl8Var.invalidate();
                int i = yl8Var.K;
                if (i >= 0) {
                    yl8Var.b(i);
                    yl8Var.K = -1;
                    break;
                }
                break;
            default:
                yl8Var.n = false;
                yl8Var.h = false;
                yl8Var.invalidate();
                int i2 = yl8Var.K;
                if (i2 >= 0) {
                    yl8Var.b(i2);
                    yl8Var.K = -1;
                }
                yl8Var.a();
                break;
        }
    }
}
