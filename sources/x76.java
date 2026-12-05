// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class x76 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y76 b;
    public final /* synthetic */ z76 c;

    public /* synthetic */ x76(z76 z76Var, y76 y76Var, byte b) {
        this.a = b;
        this.c = z76Var;
        this.b = y76Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z76 z76Var = this.c;
        y76 y76Var = this.b;
        switch (b) {
            case 0:
                y76Var.f = null;
                z76Var.a();
                break;
            default:
                y76Var.f = null;
                z76Var.a();
                break;
        }
    }
}
