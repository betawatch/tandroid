// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yy5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zy5 b;

    public /* synthetic */ yy5(zy5 zy5Var, byte b) {
        this.a = b;
        this.b = zy5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zy5 zy5Var = this.b;
        switch (b) {
            case 0:
                zy5Var.e.T1 = null;
                zy5Var.requestLayout();
                break;
            default:
                zy5Var.e.T1 = null;
                zy5Var.a = false;
                break;
        }
    }
}
