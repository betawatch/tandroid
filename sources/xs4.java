// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xs4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ys4 b;

    public /* synthetic */ xs4(ys4 ys4Var, byte b) {
        this.a = b;
        this.b = ys4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ys4 ys4Var = this.b;
        switch (b) {
            case 0:
                ws7.f(ys4Var.r.a).j(ys4Var.f);
                ys4Var.requestLayout();
                break;
            default:
                ys4Var.d = null;
                ys4Var.a = null;
                ys4Var.b = false;
                break;
        }
    }
}
