// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wc6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ xc6 c;

    public /* synthetic */ wc6(xc6 xc6Var, float f, byte b) {
        this.a = b;
        this.c = xc6Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        xc6 xc6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = xc6Var.f;
                int w0 = lvb.w0(null, lvb.y6, false);
                int w02 = lvb.w0(null, lvb.n6, false);
                xc6Var.s = f;
                textView.setTextColor(mo2.f(f, w0, w02));
                break;
            default:
                TextView textView2 = xc6Var.d;
                int w03 = lvb.w0(null, lvb.y6, false);
                int w04 = lvb.w0(null, lvb.n6, false);
                xc6Var.x = f;
                textView2.setTextColor(mo2.f(f, w03, w04));
                break;
        }
    }
}
