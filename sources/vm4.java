// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class vm4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an4 b;

    public /* synthetic */ vm4(an4 an4Var, byte b) {
        this.a = b;
        this.b = an4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        an4 an4Var = this.b;
        switch (b) {
            case 0:
                an4Var.a.c(false, true);
                break;
            default:
                an4Var.y = null;
                break;
        }
    }
}
