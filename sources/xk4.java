// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xk4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public xk4(g8b g8bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = g8bVar;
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
                yk4 yk4Var = (yk4) view;
                yk4Var.b(i == 5 ? 0.0f : -f, i + 1);
                yk4Var.H = 0.0f;
                yk4Var.invalidate();
                break;
            case 1:
                g8b g8bVar = (g8b) view;
                g8bVar.g0 = f;
                if (g8bVar.getValue() != i) {
                    g8bVar.e(g8bVar.getValue());
                }
                g8bVar.invalidate();
                break;
            default:
                ((uuf) view).c(i, f, false);
                break;
        }
    }

    public /* synthetic */ xk4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
