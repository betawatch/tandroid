// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class x71 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y71 b;

    public /* synthetic */ x71(y71 y71Var, byte b) {
        this.a = b;
        this.b = y71Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y71 y71Var = this.b;
        switch (b) {
            case 0:
                y71Var.Q = false;
                y71Var.e.t(null, false, true);
                break;
            default:
                y71Var.a0 = 1.0f;
                y71Var.invalidate();
                break;
        }
    }
}
