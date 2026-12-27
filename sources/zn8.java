// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zn8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bo8 b;

    public /* synthetic */ zn8(bo8 bo8Var, byte b) {
        this.a = b;
        this.b = bo8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bo8 bo8Var = this.b;
        switch (b) {
            case 0:
                bo8Var.s = null;
                break;
            default:
                bo8Var.w = null;
                break;
        }
    }
}
