// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ym3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zm3 b;

    public /* synthetic */ ym3(zm3 zm3Var, byte b) {
        this.a = b;
        this.b = zm3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zm3 zm3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = zm3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == zm3Var.e) {
                    zm3Var.e = null;
                    break;
                }
                break;
            default:
                Runnable runnable2 = zm3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == zm3Var.e) {
                    zm3Var.e = null;
                    break;
                }
                break;
        }
    }
}
