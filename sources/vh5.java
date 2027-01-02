// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vh5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zh5 b;

    public /* synthetic */ vh5(zh5 zh5Var, byte b) {
        this.a = b;
        this.b = zh5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zh5 zh5Var = this.b;
        switch (b) {
            case 0:
                zh5Var.d = null;
                c55 c55Var = new c55(this, (byte) 18);
                zh5Var.e = c55Var;
                pm.i3(c55Var, zh5Var.w);
                break;
            default:
                zh5Var.setVisibility(4);
                zh5Var.c = null;
                zh5Var.d = null;
                break;
        }
    }
}
