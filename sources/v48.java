// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class v48 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x48 b;

    public /* synthetic */ v48(x48 x48Var, byte b) {
        this.a = b;
        this.b = x48Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x48 x48Var = this.b;
        switch (b) {
            case 0:
                x48Var.K = null;
                x48Var.f.f(new qa7(this, (byte) 29));
                break;
            default:
                x48Var.f.f(new w48(this, (byte) 0));
                break;
        }
    }
}
