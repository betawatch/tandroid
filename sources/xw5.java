// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xw5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yw5 b;

    public /* synthetic */ xw5(yw5 yw5Var, byte b) {
        this.a = b;
        this.b = yw5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yw5 yw5Var = this.b;
        switch (b) {
            case 0:
                yw5Var.e.W1 = null;
                yw5Var.requestLayout();
                break;
            default:
                yw5Var.e.W1 = null;
                yw5Var.a = false;
                break;
        }
    }
}
