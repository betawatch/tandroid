// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wm extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn b;

    public /* synthetic */ wm(cn cnVar, byte b) {
        this.a = b;
        this.b = cnVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Runnable runnable;
        Runnable runnable2;
        byte b = this.a;
        cn cnVar = this.b;
        switch (b) {
            case 0:
                cnVar.scaleAnimator = null;
                cn.lockPositionChanging = false;
                break;
            case 1:
                cnVar.scaleAnimator = null;
                runnable = cnVar.removedAction;
                if (runnable != null) {
                    runnable2 = cnVar.removedAction;
                    runnable2.run();
                    cnVar.removedAction = null;
                    break;
                }
                break;
            default:
                cnVar.moveAnimator = null;
                break;
        }
    }
}
