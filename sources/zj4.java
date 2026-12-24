// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class zj4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public zj4(tbb tbbVar, float f, int i) {
        this.a = (byte) 1;
        this.d = tbbVar;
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
                ak4 ak4Var = (ak4) view;
                ak4Var.b(i == 5 ? 0.0f : -f, i + 1);
                ak4Var.E = 0.0f;
                ak4Var.invalidate();
                break;
            case 1:
                tbb tbbVar = (tbb) view;
                tbbVar.d0 = f;
                if (tbbVar.getValue() != i) {
                    tbbVar.e(tbbVar.getValue());
                }
                tbbVar.invalidate();
                break;
            default:
                ((pbd) view).c(i, f, false);
                break;
        }
    }

    public /* synthetic */ zj4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
