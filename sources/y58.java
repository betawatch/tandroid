// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c68 b;
    public final /* synthetic */ cma c;

    public /* synthetic */ y58(c68 c68Var, cma cmaVar, byte b) {
        this.a = b;
        this.b = c68Var;
        this.c = cmaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cma cmaVar = this.c;
        c68 c68Var = this.b;
        switch (b) {
            case 0:
                c68Var.c = cmaVar;
                RectF rectF = c68Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    c68Var.h = rectF;
                }
                c68Var.c.a(rectF);
                jv8 jv8Var = c68Var.a;
                if (jv8Var != null) {
                    jv8Var.o2();
                    break;
                }
                break;
            default:
                if (cmaVar != null && c68Var.q == 0) {
                    c68Var.q = exb.b(c68Var.g);
                }
                byte b2 = 0;
                if (c68Var.H == (cmaVar != null)) {
                    if (cmaVar != c68Var.d) {
                        c68Var.d = cmaVar;
                        jv8 jv8Var2 = c68Var.a;
                        if (jv8Var2 != null) {
                            jv8Var2.o2();
                            break;
                        }
                    }
                } else {
                    c68Var.H = cmaVar != null;
                    ValueAnimator valueAnimator = c68Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        c68Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(c68Var.I, c68Var.H ? 1.0f : 0.0f);
                    c68Var.K = ofFloat;
                    ofFloat.addUpdateListener(new x58(c68Var, b2));
                    c68Var.K.addListener(new b68(c68Var, b2));
                    c68Var.K.setInterpolator(f73.h);
                    c68Var.K.start();
                    c68Var.d = cmaVar;
                    jv8 jv8Var3 = c68Var.a;
                    if (jv8Var3 != null) {
                        jv8Var3.o2();
                    }
                    if (c68Var.H) {
                        gy0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
