// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class z42 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ a52 b;

    public z42(a52 a52Var) {
        this.b = a52Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a52 a52Var = this.b;
        switch (b) {
            case 0:
                ((c52) a52Var.d).V.e();
                break;
            default:
                mn4 mn4Var = a52Var.b;
                mn4Var.setAlpha(1.0f);
                ad9.w0(mn4Var);
                ((c52) a52Var.d).Y.K.removeView(mn4Var);
                break;
        }
    }

    public z42(a52 a52Var, ad9 ad9Var) {
        this.b = a52Var;
    }
}
