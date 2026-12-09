// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vm extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bn b;

    public /* synthetic */ vm(bn bnVar, byte b) {
        this.a = b;
        this.b = bnVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Runnable runnable;
        Runnable runnable2;
        byte b = this.a;
        bn bnVar = this.b;
        switch (b) {
            case 0:
                bnVar.scaleAnimator = null;
                bn.lockPositionChanging = false;
                break;
            case 1:
                bnVar.scaleAnimator = null;
                runnable = bnVar.removedAction;
                if (runnable != null) {
                    runnable2 = bnVar.removedAction;
                    runnable2.run();
                    bnVar.removedAction = null;
                    break;
                }
                break;
            default:
                bnVar.moveAnimator = null;
                break;
        }
    }
}
