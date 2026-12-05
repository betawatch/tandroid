// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class v9b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w9b b;

    public /* synthetic */ v9b(w9b w9bVar, byte b) {
        this.a = b;
        this.b = w9bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w9b w9bVar = this.b;
        switch (b) {
            case 0:
                w9bVar.E = 1.0f;
                w9bVar.invalidate();
                w9bVar.H = null;
                break;
            case 1:
                w9bVar.m(((Float) w9bVar.w.getAnimatedValue()).floatValue());
                w9bVar.w = null;
                break;
            default:
                super.onAnimationEnd(animator);
                w9bVar.G = null;
                break;
        }
    }
}
