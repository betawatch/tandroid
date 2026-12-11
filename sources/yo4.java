// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class yo4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep4 b;

    public /* synthetic */ yo4(ep4 ep4Var, byte b) {
        this.a = b;
        this.b = ep4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ep4 ep4Var = this.b;
        switch (b) {
            case 0:
                ep4Var.a.c(false, true);
                break;
            default:
                ep4Var.y = null;
                break;
        }
    }
}
