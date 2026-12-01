// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
