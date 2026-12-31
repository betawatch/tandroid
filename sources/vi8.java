// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class vi8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi8 b;

    public /* synthetic */ vi8(wi8 wi8Var, byte b) {
        this.a = b;
        this.b = wi8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wi8 wi8Var = this.b;
        switch (b) {
            case 0:
                wi8Var.a.n.setVisibility(8);
                break;
            default:
                wi8Var.a.h.setVisibility(8);
                break;
        }
    }
}
