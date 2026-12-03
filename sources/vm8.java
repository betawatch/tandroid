// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class vm8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn8 b;

    public /* synthetic */ vm8(cn8 cn8Var, byte b) {
        this.a = b;
        this.b = cn8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cn8 cn8Var = this.b;
        switch (b) {
            case 0:
                cn8Var.S.setTranslationY(0.0f);
                break;
            case 1:
                cn8Var.S.setTranslationY(0.0f);
                break;
            default:
                cn8Var.S.setTranslationY(0.0f);
                cn8Var.n0();
                break;
        }
    }
}
