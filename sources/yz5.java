// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yz5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g06 b;

    public /* synthetic */ yz5(g06 g06Var, byte b) {
        this.a = b;
        this.b = g06Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g06 g06Var = this.b;
        switch (b) {
            case 0:
                g06Var.O1.setTranslationY(0.0f);
                break;
            default:
                g06Var.R1 = false;
                g06Var.O1.setTranslationY(0.0f);
                g06Var.d0();
                break;
        }
    }
}
