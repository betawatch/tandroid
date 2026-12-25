// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wo4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public wo4(sib sibVar, float f, int i) {
        this.a = (byte) 1;
        this.d = sibVar;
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
                xo4 xo4Var = (xo4) view;
                xo4Var.b(i == 5 ? 0.0f : -f, i + 1);
                xo4Var.H = 0.0f;
                xo4Var.invalidate();
                break;
            case 1:
                sib sibVar = (sib) view;
                sibVar.g0 = f;
                if (sibVar.getValue() != i) {
                    sibVar.e(sibVar.getValue());
                }
                sibVar.invalidate();
                break;
            default:
                ((ujd) view).c(i, f, false);
                break;
        }
    }

    public /* synthetic */ wo4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
