// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class v95 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ec5 b;
    public final /* synthetic */ db5 c;

    public /* synthetic */ v95(db5 db5Var, ec5 ec5Var, byte b) {
        this.a = b;
        this.c = db5Var;
        this.b = ec5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        db5 db5Var = this.c;
        ec5 ec5Var = this.b;
        switch (b) {
            case 0:
                if (ec5Var.getParent() != null) {
                    db5Var.b.removeView(ec5Var);
                    break;
                }
                break;
            default:
                if (ec5Var.getParent() != null) {
                    db5Var.b.removeView(ec5Var);
                    break;
                }
                break;
        }
    }
}
