// default package

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xd5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ View f;

    public /* synthetic */ xd5(View view, int i, int i2, int i3, int i4, byte b) {
        this.a = b;
        this.f = view;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = this.e;
        int i2 = this.d;
        int i3 = this.c;
        int i4 = this.b;
        View view = this.f;
        switch (b) {
            case 0:
                yd5 yd5Var = (yd5) view;
                yd5Var.M = qo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                yd5Var.N = qo2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                yd5Var.G.setColorFilter(new PorterDuffColorFilter(yd5Var.M, PorterDuff.Mode.MULTIPLY));
                yd5Var.F.setColor(yd5Var.M);
                yd5Var.r.setColor(yd5Var.N);
                yd5Var.K.d(qo2.o(yd5Var.N, 38));
                yd5Var.invalidate();
                break;
            case 1:
                te5 te5Var = (te5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                te5Var.B0 = qo2.f(floatValue, i4, i3);
                int f = qo2.f(floatValue, i2, i);
                te5Var.D0 = f;
                te5Var.T.setColor(f);
                if (te5Var.S > 0.0f) {
                    te5Var.invalidate();
                    break;
                }
                break;
            default:
                q7b q7bVar = (q7b) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q7bVar.r = qo2.f(floatValue2, i4, i3);
                q7bVar.s = qo2.f(floatValue2, i2, i);
                q7bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{q7bVar.r, q7bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                q7bVar.invalidate();
                break;
        }
    }
}
