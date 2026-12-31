// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yi4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ v32 b;

    public yi4(v32 v32Var) {
        this.b = v32Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v32 v32Var = this.b;
        switch (b) {
            case 0:
                ((hj4) v32Var.d).p0.e();
                break;
            default:
                zm4 zm4Var = v32Var.b;
                zm4Var.setAlpha(1.0f);
                cc9.w0(zm4Var);
                ((hj4) v32Var.d).b.removeView(zm4Var);
                break;
        }
    }

    public yi4(v32 v32Var, cc9 cc9Var) {
        this.b = v32Var;
    }
}
