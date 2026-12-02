// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class y42 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ z42 b;

    public y42(z42 z42Var) {
        this.b = z42Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z42 z42Var = this.b;
        switch (b) {
            case 0:
                ((b52) z42Var.d).V.e();
                break;
            default:
                ln4 ln4Var = z42Var.b;
                ln4Var.setAlpha(1.0f);
                ad9.w0(ln4Var);
                ((b52) z42Var.d).Y.K.removeView(ln4Var);
                break;
        }
    }

    public y42(z42 z42Var, ad9 ad9Var) {
        this.b = z42Var;
    }
}
