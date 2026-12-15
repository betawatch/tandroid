// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yg5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dh5 b;

    public /* synthetic */ yg5(dh5 dh5Var, byte b) {
        this.a = b;
        this.b = dh5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dh5 dh5Var = this.b;
        switch (b) {
            case 0:
                dh5Var.b.setVisibility(8);
                dh5Var.F = false;
                dh5Var.G = 0.0f;
                break;
            default:
                dh5Var.e.setVisibility(8);
                break;
        }
    }
}
