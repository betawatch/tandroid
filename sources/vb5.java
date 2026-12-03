// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vb5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ee5 b;
    public final /* synthetic */ dd5 c;

    public /* synthetic */ vb5(dd5 dd5Var, ee5 ee5Var, byte b) {
        this.a = b;
        this.c = dd5Var;
        this.b = ee5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dd5 dd5Var = this.c;
        ee5 ee5Var = this.b;
        switch (b) {
            case 0:
                if (ee5Var.getParent() != null) {
                    dd5Var.b.removeView(ee5Var);
                    break;
                }
                break;
            default:
                if (ee5Var.getParent() != null) {
                    dd5Var.b.removeView(ee5Var);
                    break;
                }
                break;
        }
    }
}
