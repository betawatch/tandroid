// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yd8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce8 b;
    public final /* synthetic */ kva c;

    public /* synthetic */ yd8(ce8 ce8Var, kva kvaVar, byte b) {
        this.a = b;
        this.b = ce8Var;
        this.c = kvaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kva kvaVar = this.c;
        ce8 ce8Var = this.b;
        switch (b) {
            case 0:
                ce8Var.c = kvaVar;
                RectF rectF = ce8Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    ce8Var.h = rectF;
                }
                ce8Var.c.a(rectF);
                c89 c89Var = ce8Var.a;
                if (c89Var != null) {
                    c89Var.n2();
                    break;
                }
                break;
            default:
                if (kvaVar != null && ce8Var.q == 0) {
                    ce8Var.q = nqd.b(ce8Var.g);
                }
                byte b2 = 0;
                if (ce8Var.H == (kvaVar != null)) {
                    if (kvaVar != ce8Var.d) {
                        ce8Var.d = kvaVar;
                        c89 c89Var2 = ce8Var.a;
                        if (c89Var2 != null) {
                            c89Var2.n2();
                            break;
                        }
                    }
                } else {
                    ce8Var.H = kvaVar != null;
                    ValueAnimator valueAnimator = ce8Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        ce8Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(ce8Var.I, ce8Var.H ? 1.0f : 0.0f);
                    ce8Var.K = ofFloat;
                    ofFloat.addUpdateListener(new xd8(ce8Var, b2));
                    ce8Var.K.addListener(new be8(ce8Var, b2));
                    ce8Var.K.setInterpolator(d93.h);
                    ce8Var.K.start();
                    ce8Var.d = kvaVar;
                    c89 c89Var3 = ce8Var.a;
                    if (c89Var3 != null) {
                        c89Var3.n2();
                    }
                    if (ce8Var.H) {
                        oz0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
