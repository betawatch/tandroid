// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wb4 extends AnimatorListenerAdapter {
    public final /* synthetic */ yb4 a;

    public wb4(yb4 yb4Var) {
        this.a = yb4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        yb4 yb4Var = this.a;
        ft8 ft8Var = yb4Var.n;
        TextView textView = yb4Var.h;
        w49 w49Var = yb4Var.f;
        if (yb4Var.x) {
            w49Var.setVisibility(4);
            textView.setVisibility(4);
            ft8Var.setVisibility(0);
        } else {
            if (yb4Var.w) {
                w49Var.setVisibility(4);
            } else {
                textView.setVisibility(4);
            }
            ft8Var.setVisibility(8);
        }
    }
}
