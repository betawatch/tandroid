// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wn extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ co b;

    public /* synthetic */ wn(co coVar, byte b) {
        this.a = b;
        this.b = coVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Runnable runnable;
        Runnable runnable2;
        byte b = this.a;
        co coVar = this.b;
        switch (b) {
            case 0:
                coVar.scaleAnimator = null;
                co.lockPositionChanging = false;
                break;
            case 1:
                coVar.scaleAnimator = null;
                runnable = coVar.removedAction;
                if (runnable != null) {
                    runnable2 = coVar.removedAction;
                    runnable2.run();
                    coVar.removedAction = null;
                    break;
                }
                break;
            default:
                coVar.moveAnimator = null;
                break;
        }
    }
}
