// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zr9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ as9 b;

    public /* synthetic */ zr9(as9 as9Var, byte b) {
        this.a = b;
        this.b = as9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        as9 as9Var = this.b;
        switch (b) {
            case 0:
                if (as9Var.h != null) {
                    as9Var.h = null;
                    as9Var.e = 0.0f;
                    as9Var.g();
                    as9Var.n.e();
                    qk3 qk3Var = as9Var.a;
                    if (qk3Var != null) {
                        qk3Var.onPause();
                        as9Var.a.onFragmentDestroy();
                        as9Var.removeAllViews();
                        as9Var.a = null;
                        ds7.e().k(ds7.u4, new Object[0]);
                    }
                    as9Var.d(false);
                    break;
                }
                break;
            default:
                if (as9Var.h != null) {
                    as9Var.h = null;
                    as9Var.d(true);
                    break;
                }
                break;
        }
    }
}
