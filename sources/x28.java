// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class x28 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j38 b;

    public /* synthetic */ x28(j38 j38Var, byte b) {
        this.a = b;
        this.b = j38Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j38 j38Var = this.b;
        switch (b) {
            case 0:
                j38Var.V1 = 0.0f;
                j38Var.T1.setAlpha(1.0f);
                j38Var.T1.setVisibility(8);
                j38Var.T1.k();
                break;
            case 1:
                j38Var.n2.setTranslationY(0.0f);
                break;
            default:
                j38Var.q2 = false;
                j38Var.n2.setTranslationY(0.0f);
                j38Var.v0();
                break;
        }
    }
}
