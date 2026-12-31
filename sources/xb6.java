// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xb6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ yb6 c;

    public /* synthetic */ xb6(yb6 yb6Var, float f, byte b) {
        this.a = b;
        this.c = yb6Var;
        this.b = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        yb6 yb6Var = this.c;
        switch (b) {
            case 0:
                TextView textView = yb6Var.f;
                int v0 = ave.v0(null, ave.s6, false);
                int v02 = ave.v0(null, ave.h6, false);
                yb6Var.s = f;
                textView.setTextColor(en2.f(f, v0, v02));
                break;
            default:
                TextView textView2 = yb6Var.d;
                int v03 = ave.v0(null, ave.s6, false);
                int v04 = ave.v0(null, ave.h6, false);
                yb6Var.x = f;
                textView2.setTextColor(en2.f(f, v03, v04));
                break;
        }
    }
}
