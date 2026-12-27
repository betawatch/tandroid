// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v92 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ na2 b;

    public /* synthetic */ v92(na2 na2Var, byte b) {
        this.a = b;
        this.b = na2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        na2 na2Var = this.b;
        switch (b) {
            case 0:
                na2Var.T.setTranslationY(0.0f);
                break;
            case 1:
                na2Var.T.setTranslationY(0.0f);
                break;
            default:
                na2Var.u1 = false;
                na2Var.T.setTranslationY(0.0f);
                na2Var.p0();
                break;
        }
    }
}
