// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class zb4 extends AnimatorListenerAdapter {
    public final /* synthetic */ bc4 a;

    public zb4(bc4 bc4Var) {
        this.a = bc4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        bc4 bc4Var = this.a;
        lt8 lt8Var = bc4Var.n;
        TextView textView = bc4Var.h;
        c59 c59Var = bc4Var.f;
        if (bc4Var.x) {
            c59Var.setVisibility(4);
            textView.setVisibility(4);
            lt8Var.setVisibility(0);
        } else {
            if (bc4Var.w) {
                c59Var.setVisibility(4);
            } else {
                textView.setVisibility(4);
            }
            lt8Var.setVisibility(8);
        }
    }
}
