// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class xn4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ do4 b;

    public /* synthetic */ xn4(do4 do4Var, byte b) {
        this.a = b;
        this.b = do4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        do4 do4Var = this.b;
        switch (b) {
            case 0:
                do4Var.a.c(false, true);
                break;
            default:
                do4Var.z = null;
                break;
        }
    }
}
