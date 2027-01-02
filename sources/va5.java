// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class va5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uc5 b;
    public final /* synthetic */ vb5 c;

    public /* synthetic */ va5(vb5 vb5Var, uc5 uc5Var, byte b) {
        this.a = b;
        this.c = vb5Var;
        this.b = uc5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vb5 vb5Var = this.c;
        uc5 uc5Var = this.b;
        switch (b) {
            case 0:
                if (uc5Var.getParent() != null) {
                    vb5Var.b.removeView(uc5Var);
                    break;
                }
                break;
            default:
                if (uc5Var.getParent() != null) {
                    vb5Var.b.removeView(uc5Var);
                    break;
                }
                break;
        }
    }
}
