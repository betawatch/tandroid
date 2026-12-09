// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xi3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yi3 b;

    public /* synthetic */ xi3(yi3 yi3Var, byte b) {
        this.a = b;
        this.b = yi3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yi3 yi3Var = this.b;
        switch (b) {
            case 0:
                qk3 qk3Var = yi3Var.c0;
                ValueAnimator valueAnimator = qk3Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                qk3Var.l0 = null;
                break;
            default:
                yi3Var.x = false;
                yi3Var.invalidate();
                break;
        }
    }
}
