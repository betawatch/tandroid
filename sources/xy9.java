// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xy9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dz9 b;

    public /* synthetic */ xy9(dz9 dz9Var, byte b) {
        this.a = b;
        this.b = dz9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dz9 dz9Var = this.b;
        switch (b) {
            case 0:
                dz9Var.Y = null;
                break;
            case 1:
                dz9Var.V = null;
                break;
            default:
                dz9Var.p0 = null;
                break;
        }
    }
}
