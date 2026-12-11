// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class wi3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi3 b;

    public /* synthetic */ wi3(xi3 xi3Var, byte b) {
        this.a = b;
        this.b = xi3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xi3 xi3Var = this.b;
        switch (b) {
            case 0:
                pk3 pk3Var = xi3Var.c0;
                ValueAnimator valueAnimator = pk3Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.start();
                }
                pk3Var.l0 = null;
                break;
            default:
                xi3Var.x = false;
                xi3Var.invalidate();
                break;
        }
    }
}
