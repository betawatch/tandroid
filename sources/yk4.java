// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yk4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public yk4(z9b z9bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = z9bVar;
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
                zk4 zk4Var = (zk4) view;
                zk4Var.b(i == 5 ? 0.0f : -f, i + 1);
                zk4Var.H = 0.0f;
                zk4Var.invalidate();
                break;
            case 1:
                z9b z9bVar = (z9b) view;
                z9bVar.g0 = f;
                if (z9bVar.getValue() != i) {
                    z9bVar.e(z9bVar.getValue());
                }
                z9bVar.invalidate();
                break;
            default:
                ((ryf) view).c(i, f, false);
                break;
        }
    }

    public /* synthetic */ yk4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
