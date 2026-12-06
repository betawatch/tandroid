// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class z26 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i36 b;

    public /* synthetic */ z26(i36 i36Var, byte b) {
        this.a = b;
        this.b = i36Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i36 i36Var = this.b;
        switch (b) {
            case 0:
                i36Var.J1.setTranslationY(0.0f);
                break;
            default:
                i36Var.M1 = false;
                i36Var.J1.setTranslationY(0.0f);
                i36Var.d0();
                break;
        }
    }
}
