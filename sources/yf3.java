// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yf3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fg3 b;

    public /* synthetic */ yf3(fg3 fg3Var, byte b) {
        this.a = b;
        this.b = fg3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fg3 fg3Var = this.b;
        switch (b) {
            case 0:
                fg3Var.Z3 = 1.0f;
                fg3Var.c4 = null;
                fg3Var.d4 = null;
                fg3Var.e4 = null;
                fg3Var.invalidate();
                break;
            case 1:
                fg3Var.a4 = 1.0f;
                fg3Var.invalidate();
                break;
            default:
                int i = (fg3Var.W2 ? 1 : 0) + (fg3Var.U2 ? 2 : 0) + (fg3Var.V2 ? 4 : 0);
                int i2 = fg3Var.z4;
                if (i2 != i) {
                    fg3Var.B(i2, i);
                } else {
                    fg3Var.D4 = false;
                    fg3Var.B4 = i2;
                }
                fg3Var.invalidate();
                break;
        }
    }
}
