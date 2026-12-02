// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class x72 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o82 b;

    public /* synthetic */ x72(o82 o82Var, byte b) {
        this.a = b;
        this.b = o82Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o82 o82Var = this.b;
        switch (b) {
            case 0:
                o82Var.Q.setTranslationY(0.0f);
                break;
            case 1:
                o82Var.Q.setTranslationY(0.0f);
                break;
            default:
                o82Var.r1 = false;
                o82Var.Q.setTranslationY(0.0f);
                o82Var.o0();
                break;
        }
    }
}
