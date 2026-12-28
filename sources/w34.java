// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class w34 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ t54 c;

    public /* synthetic */ w34(t54 t54Var, boolean z, byte b) {
        this.a = b;
        this.c = t54Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        t54 t54Var = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    t54Var.y.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    t54Var.H.setVisibility(4);
                    break;
                }
                break;
        }
    }
}
