// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class vl3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wl3 b;

    public /* synthetic */ vl3(wl3 wl3Var, byte b) {
        this.a = b;
        this.b = wl3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wl3 wl3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = wl3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == wl3Var.e) {
                    wl3Var.e = null;
                    break;
                }
                break;
            default:
                Runnable runnable2 = wl3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == wl3Var.e) {
                    wl3Var.e = null;
                    break;
                }
                break;
        }
    }
}
