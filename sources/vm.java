// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
