// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class y46 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h56 b;

    public /* synthetic */ y46(h56 h56Var, byte b) {
        this.a = b;
        this.b = h56Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        h56 h56Var = this.b;
        switch (b) {
            case 0:
                h56Var.K1.setTranslationY(0.0f);
                break;
            default:
                h56Var.N1 = false;
                h56Var.K1.setTranslationY(0.0f);
                h56Var.d0();
                break;
        }
    }
}
