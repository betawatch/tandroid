// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class wb4 extends AnimatorListenerAdapter {
    public final /* synthetic */ yb4 a;

    public wb4(yb4 yb4Var) {
        this.a = yb4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        yb4 yb4Var = this.a;
        cv8 cv8Var = yb4Var.n;
        TextView textView = yb4Var.h;
        w69 w69Var = yb4Var.f;
        if (yb4Var.x) {
            w69Var.setVisibility(4);
            textView.setVisibility(4);
            cv8Var.setVisibility(0);
        } else {
            if (yb4Var.w) {
                w69Var.setVisibility(4);
            } else {
                textView.setVisibility(4);
            }
            cv8Var.setVisibility(8);
        }
    }
}
