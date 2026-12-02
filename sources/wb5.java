// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class wb5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fe5 b;
    public final /* synthetic */ ed5 c;

    public /* synthetic */ wb5(ed5 ed5Var, fe5 fe5Var, byte b) {
        this.a = b;
        this.c = ed5Var;
        this.b = fe5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ed5 ed5Var = this.c;
        fe5 fe5Var = this.b;
        switch (b) {
            case 0:
                if (fe5Var.getParent() != null) {
                    ed5Var.b.removeView(fe5Var);
                    break;
                }
                break;
            default:
                if (fe5Var.getParent() != null) {
                    ed5Var.b.removeView(fe5Var);
                    break;
                }
                break;
        }
    }
}
