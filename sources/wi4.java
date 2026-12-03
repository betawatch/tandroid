// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wi4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public wi4(s5b s5bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = s5bVar;
        this.b = f;
        this.c = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = this.c;
        View view = this.d;
        switch (b) {
            case 0:
                xi4 xi4Var = (xi4) view;
                xi4Var.b(i == 5 ? 0.0f : -f, i + 1);
                xi4Var.E = 0.0f;
                xi4Var.invalidate();
                break;
            case 1:
                s5b s5bVar = (s5b) view;
                s5bVar.d0 = f;
                if (s5bVar.getValue() != i) {
                    s5bVar.e(s5bVar.getValue());
                }
                s5bVar.invalidate();
                break;
            default:
                ((t3d) view).c(i, f, false);
                break;
        }
    }

    public /* synthetic */ wi4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
