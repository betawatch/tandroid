// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xl3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yl3 b;

    public /* synthetic */ xl3(yl3 yl3Var, byte b) {
        this.a = b;
        this.b = yl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yl3 yl3Var = this.b;
        switch (b) {
            case 0:
                qn3 qn3Var = yl3Var.f0;
                ValueAnimator valueAnimator = qn3Var.n0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                qn3Var.o0 = null;
                break;
            default:
                yl3Var.x = false;
                yl3Var.invalidate();
                break;
        }
    }
}
