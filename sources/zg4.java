// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zg4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public zg4(p2b p2bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = p2bVar;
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
                ah4 ah4Var = (ah4) view;
                ah4Var.b(i == 5 ? 0.0f : -f, i + 1);
                ah4Var.E = 0.0f;
                ah4Var.invalidate();
                break;
            case 1:
                p2b p2bVar = (p2b) view;
                p2bVar.d0 = f;
                if (p2bVar.getValue() != i) {
                    p2bVar.e(p2bVar.getValue());
                }
                p2bVar.invalidate();
                break;
            default:
                ((a0d) view).c(i, f, false);
                break;
        }
    }

    public /* synthetic */ zg4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
