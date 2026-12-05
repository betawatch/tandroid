// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class y42 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ z42 b;

    public y42(z42 z42Var) {
        this.b = z42Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z42 z42Var = this.b;
        switch (b) {
            case 0:
                ((b52) z42Var.d).V.e();
                break;
            default:
                vn4 vn4Var = z42Var.b;
                vn4Var.setAlpha(1.0f);
                fe9.w0(vn4Var);
                ((b52) z42Var.d).Y.K.removeView(vn4Var);
                break;
        }
    }

    public y42(z42 z42Var, fe9 fe9Var) {
        this.b = z42Var;
    }
}
