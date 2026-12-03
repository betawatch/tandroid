// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class xi4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public xi4(t5b t5bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = t5bVar;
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
                yi4 yi4Var = (yi4) view;
                yi4Var.b(i == 5 ? 0.0f : -f, i + 1);
                yi4Var.E = 0.0f;
                yi4Var.invalidate();
                break;
            case 1:
                t5b t5bVar = (t5b) view;
                t5bVar.d0 = f;
                if (t5bVar.getValue() != i) {
                    t5bVar.e(t5bVar.getValue());
                }
                t5bVar.invalidate();
                break;
            default:
                ((u3d) view).c(i, f, false);
                break;
        }
    }

    public /* synthetic */ xi4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
