// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yo4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public yo4(rjb rjbVar, float f, int i) {
        this.a = (byte) 1;
        this.d = rjbVar;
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
                zo4 zo4Var = (zo4) view;
                zo4Var.b(i == 5 ? 0.0f : -f, i + 1);
                zo4Var.H = 0.0f;
                zo4Var.invalidate();
                break;
            case 1:
                rjb rjbVar = (rjb) view;
                rjbVar.g0 = f;
                if (rjbVar.getValue() != i) {
                    rjbVar.e(rjbVar.getValue());
                }
                rjbVar.invalidate();
                break;
            default:
                ((eld) view).c(i, f, false);
                break;
        }
    }

    public /* synthetic */ yo4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
