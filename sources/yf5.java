// default package

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf5 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ View f;

    public /* synthetic */ yf5(View view, int i, int i2, int i3, int i4, byte b) {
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
                zf5 zf5Var = (zf5) view;
                zf5Var.M = hp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i4, i3);
                zf5Var.N = hp2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), i2, i);
                zf5Var.G.setColorFilter(new PorterDuffColorFilter(zf5Var.M, PorterDuff.Mode.MULTIPLY));
                zf5Var.F.setColor(zf5Var.M);
                zf5Var.r.setColor(zf5Var.N);
                zf5Var.K.d(hp2.o(zf5Var.N, 38));
                zf5Var.invalidate();
                break;
            case 1:
                vg5 vg5Var = (vg5) view;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vg5Var.B0 = hp2.f(floatValue, i4, i3);
                int f = hp2.f(floatValue, i2, i);
                vg5Var.D0 = f;
                vg5Var.T.setColor(f);
                if (vg5Var.S > 0.0f) {
                    vg5Var.invalidate();
                    break;
                }
                break;
            default:
                x9b x9bVar = (x9b) view;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x9bVar.r = hp2.f(floatValue2, i4, i3);
                x9bVar.s = hp2.f(floatValue2, i2, i);
                x9bVar.E = new LinearGradient(0.0f, 0.0f, 255.0f, 0.0f, new int[]{x9bVar.r, x9bVar.s}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                x9bVar.invalidate();
                break;
        }
    }
}
