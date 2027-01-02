// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class vg4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public vg4(cya cyaVar, float f, int i) {
        this.a = (byte) 1;
        this.d = cyaVar;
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
                wg4 wg4Var = (wg4) view;
                wg4Var.b(i == 5 ? 0.0f : -f, i + 1);
                wg4Var.H = 0.0f;
                wg4Var.invalidate();
                break;
            case 1:
                cya cyaVar = (cya) view;
                cyaVar.g0 = f;
                if (cyaVar.getValue() != i) {
                    cyaVar.e(cyaVar.getValue());
                }
                cyaVar.invalidate();
                break;
            default:
                ((f6g) view).c(i, f, false);
                break;
        }
    }

    public /* synthetic */ vg4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
