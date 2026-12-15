// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b68 b;
    public final /* synthetic */ bma c;

    public /* synthetic */ x58(b68 b68Var, bma bmaVar, byte b) {
        this.a = b;
        this.b = b68Var;
        this.c = bmaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bma bmaVar = this.c;
        b68 b68Var = this.b;
        switch (b) {
            case 0:
                b68Var.c = bmaVar;
                RectF rectF = b68Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    b68Var.h = rectF;
                }
                b68Var.c.a(rectF);
                iv8 iv8Var = b68Var.a;
                if (iv8Var != null) {
                    iv8Var.o2();
                    break;
                }
                break;
            default:
                if (bmaVar != null && b68Var.q == 0) {
                    b68Var.q = cxb.b(b68Var.g);
                }
                byte b2 = 0;
                if (b68Var.H == (bmaVar != null)) {
                    if (bmaVar != b68Var.d) {
                        b68Var.d = bmaVar;
                        iv8 iv8Var2 = b68Var.a;
                        if (iv8Var2 != null) {
                            iv8Var2.o2();
                            break;
                        }
                    }
                } else {
                    b68Var.H = bmaVar != null;
                    ValueAnimator valueAnimator = b68Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        b68Var.K = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(b68Var.I, b68Var.H ? 1.0f : 0.0f);
                    b68Var.K = ofFloat;
                    ofFloat.addUpdateListener(new w58(b68Var, b2));
                    b68Var.K.addListener(new a68(b68Var, b2));
                    b68Var.K.setInterpolator(f73.h);
                    b68Var.K.start();
                    b68Var.d = bmaVar;
                    iv8 iv8Var3 = b68Var.a;
                    if (iv8Var3 != null) {
                        iv8Var3.o2();
                    }
                    if (b68Var.H) {
                        gy0.y.a();
                        break;
                    }
                }
                break;
        }
    }
}
