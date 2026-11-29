// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vz7 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wz7 b;

    public /* synthetic */ vz7(wz7 wz7Var, byte b) {
        this.a = b;
        this.b = wz7Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wz7 wz7Var = this.b;
        switch (b) {
            case 0:
                wz7Var.K = null;
                wz7Var.f.f(new c97(this, (byte) 20));
                break;
            default:
                wz7Var.f.f(new c97(this, (byte) 21));
                break;
        }
    }
}
