// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yb4 extends AnimatorListenerAdapter {
    public final /* synthetic */ ac4 a;

    public yb4(ac4 ac4Var) {
        this.a = ac4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ac4 ac4Var = this.a;
        it8 it8Var = ac4Var.n;
        TextView textView = ac4Var.h;
        z49 z49Var = ac4Var.f;
        if (ac4Var.x) {
            z49Var.setVisibility(4);
            textView.setVisibility(4);
            it8Var.setVisibility(0);
        } else {
            if (ac4Var.w) {
                z49Var.setVisibility(4);
            } else {
                textView.setVisibility(4);
            }
            it8Var.setVisibility(8);
        }
    }
}
