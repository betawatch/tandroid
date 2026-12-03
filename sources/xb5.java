// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class xb5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ge5 b;
    public final /* synthetic */ fd5 c;

    public /* synthetic */ xb5(fd5 fd5Var, ge5 ge5Var, byte b) {
        this.a = b;
        this.c = fd5Var;
        this.b = ge5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fd5 fd5Var = this.c;
        ge5 ge5Var = this.b;
        switch (b) {
            case 0:
                if (ge5Var.getParent() != null) {
                    fd5Var.b.removeView(ge5Var);
                    break;
                }
                break;
            default:
                if (ge5Var.getParent() != null) {
                    fd5Var.b.removeView(ge5Var);
                    break;
                }
                break;
        }
    }
}
