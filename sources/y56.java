// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y56 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z56 b;

    public /* synthetic */ y56(z56 z56Var, byte b) {
        this.a = b;
        this.b = z56Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z56 z56Var = this.b;
        switch (b) {
            case 0:
                z56Var.e.W1 = null;
                z56Var.requestLayout();
                break;
            default:
                z56Var.e.W1 = null;
                z56Var.a = false;
                break;
        }
    }
}
