// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yt4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bu4 b;

    public /* synthetic */ yt4(bu4 bu4Var, byte b) {
        this.a = b;
        this.b = bu4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bu4 bu4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                bu4Var.b.d = 0.0f;
                bu4Var.h0 = null;
                bu4Var.j(bu4Var.P);
                break;
            case 1:
                super.onAnimationEnd(animator);
                bu4Var.b.d = 0.0f;
                bu4Var.h0 = null;
                bu4Var.j(bu4Var.P);
                break;
            case 2:
                super.onAnimationEnd(animator);
                bu4Var.b.d = 0.0f;
                bu4Var.h0 = null;
                bu4Var.j(bu4Var.P);
                break;
            default:
                super.onAnimationEnd(animator);
                bu4Var.b.d = 0.0f;
                bu4Var.h0 = null;
                bu4Var.j(bu4Var.P);
                break;
        }
    }
}
