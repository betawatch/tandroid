// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class vi8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi8 b;

    public /* synthetic */ vi8(wi8 wi8Var, byte b) {
        this.a = b;
        this.b = wi8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wi8 wi8Var = this.b;
        switch (b) {
            case 0:
                wi8Var.h = false;
                wi8Var.a = wi8Var.c;
                wi8Var.invalidate();
                int i = wi8Var.K;
                if (i >= 0) {
                    wi8Var.b(i);
                    wi8Var.K = -1;
                    break;
                }
                break;
            default:
                wi8Var.n = false;
                wi8Var.h = false;
                wi8Var.invalidate();
                int i2 = wi8Var.K;
                if (i2 >= 0) {
                    wi8Var.b(i2);
                    wi8Var.K = -1;
                }
                wi8Var.a();
                break;
        }
    }
}
