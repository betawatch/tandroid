// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class xw0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ay0 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ xw0(ay0 ay0Var, int i, int i2, byte b) {
        this.a = b;
        this.b = ay0Var;
        this.c = i;
        this.d = i2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        ay0 ay0Var = this.b;
        switch (b) {
            case 0:
                Paint paint = ay0Var.R;
                paint.setColor(qo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i));
                ay0Var.F();
                ay0Var.f.invalidate();
                uw uwVar = ay0Var.Z0;
                if (uwVar != null) {
                    uwVar.b(ul.B(paint.getColor()) <= 0.721f, false);
                    ay0Var.Z0.setBackgroundColor(paint.getColor());
                }
                ay0Var.K();
                break;
            default:
                ay0Var.T = qo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                ay0Var.i();
                break;
        }
    }
}
