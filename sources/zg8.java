// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zg8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bh8 b;

    public /* synthetic */ zg8(bh8 bh8Var, byte b) {
        this.a = b;
        this.b = bh8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bh8 bh8Var = this.b;
        switch (b) {
            case 0:
                bh8Var.s = null;
                break;
            default:
                bh8Var.w = null;
                break;
        }
    }
}
