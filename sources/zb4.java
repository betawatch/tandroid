// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zb4 extends AnimatorListenerAdapter {
    public final /* synthetic */ bc4 a;

    public zb4(bc4 bc4Var) {
        this.a = bc4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        bc4 bc4Var = this.a;
        jt8 jt8Var = bc4Var.n;
        TextView textView = bc4Var.h;
        a59 a59Var = bc4Var.f;
        if (bc4Var.x) {
            a59Var.setVisibility(4);
            textView.setVisibility(4);
            jt8Var.setVisibility(0);
        } else {
            if (bc4Var.w) {
                a59Var.setVisibility(4);
            } else {
                textView.setVisibility(4);
            }
            jt8Var.setVisibility(8);
        }
    }
}
