// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vg8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wg8 b;

    public /* synthetic */ vg8(wg8 wg8Var, byte b) {
        this.a = b;
        this.b = wg8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wg8 wg8Var = this.b;
        switch (b) {
            case 0:
                wg8Var.h = false;
                wg8Var.a = wg8Var.c;
                wg8Var.invalidate();
                int i = wg8Var.N;
                if (i >= 0) {
                    wg8Var.b(i);
                    wg8Var.N = -1;
                    break;
                }
                break;
            default:
                wg8Var.n = false;
                wg8Var.h = false;
                wg8Var.invalidate();
                int i2 = wg8Var.N;
                if (i2 >= 0) {
                    wg8Var.b(i2);
                    wg8Var.N = -1;
                }
                wg8Var.a();
                break;
        }
    }
}
