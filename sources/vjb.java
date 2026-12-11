// default package

import android.graphics.Canvas;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class vjb extends wjb {
    public final /* synthetic */ xi3 g;
    public final /* synthetic */ float h;

    public vjb(xi3 xi3Var, float f) {
        this.g = xi3Var;
        this.h = f;
    }

    @Override // wjb
    public final void a(Canvas canvas, float f) {
        float pow = (float) Math.pow(f, 16.0d);
        xi3 xi3Var = this.g;
        float f2 = this.h;
        xi3Var.c(canvas, f2, f2, pow);
    }

    @Override // wjb
    public final void e() {
        xi3 xi3Var = this.g;
        xi3Var.post(new wi3(xi3Var, (byte) 1));
    }

    @Override // wjb
    public final void f(boolean z) {
        xi3 xi3Var = this.g;
        xi3Var.x = true;
        xi3Var.invalidate();
        if (z) {
            xi3Var.getLocationInWindow(new int[2]);
            LaunchActivity.a0((xi3Var.getWidth() / 2.0f) + r5[0], (xi3Var.getHeight() / 2.0f) + r5[1], 1.0f);
        }
    }
}
