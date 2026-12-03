// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class xo4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp4 b;

    public /* synthetic */ xo4(bp4 bp4Var, byte b) {
        this.a = b;
        this.b = bp4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                ds7.f(xgc.t0).d(new ul4(this, (byte) 6));
                break;
            default:
                ds7.f(xgc.t0).d(new ul4(this, (byte) 7));
                break;
        }
    }
}
