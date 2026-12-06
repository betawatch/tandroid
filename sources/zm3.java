// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zm3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef9 b;
    public final /* synthetic */ sh3 c;
    public final /* synthetic */ wj3 d;

    public /* synthetic */ zm3(wj3 wj3Var, ef9 ef9Var, sh3 sh3Var, byte b) {
        this.a = b;
        this.d = wj3Var;
        this.b = ef9Var;
        this.c = sh3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ef9 ef9Var = this.b;
        wj3 wj3Var = this.d;
        sh3 sh3Var = this.c;
        switch (b) {
            case 0:
                animator.removeAllListeners();
                sh3Var.setClipProgress(0.0f);
                sh3Var.setElevation(0.0f);
                wj3Var.d(ef9Var);
                wj3Var.x.remove(ef9Var);
                wj3Var.A();
                break;
            default:
                animator.removeAllListeners();
                sh3Var.setClipProgress(0.0f);
                sh3Var.setElevation(0.0f);
                wj3Var.d(ef9Var);
                wj3Var.x.remove(ef9Var);
                wj3Var.A();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        wj3 wj3Var = this.d;
        switch (b) {
            case 0:
                wj3Var.y();
                break;
            default:
                wj3Var.y();
                break;
        }
    }
}
