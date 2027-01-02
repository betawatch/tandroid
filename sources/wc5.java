// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wc5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ad5 b;

    public /* synthetic */ wc5(ad5 ad5Var, byte b) {
        this.a = b;
        this.b = ad5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ad5 ad5Var = this.b;
        switch (b) {
            case 0:
                ad5Var.b.setVisibility(8);
                ad5Var.I = false;
                ad5Var.J = 0.0f;
                break;
            default:
                ad5Var.e.setVisibility(8);
                break;
        }
    }
}
