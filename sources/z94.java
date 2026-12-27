// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z94 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ z94(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
        this.a = b;
        this.c = viewGroup;
        this.d = serializable;
        this.b = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = 0;
        Object obj = this.d;
        int i2 = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ba4 ba4Var = (ba4) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < 3) {
                    ba4Var.f[i] = an.V1(fArr[i], i == i2 ? 1.0f : 0.0f, floatValue);
                    i++;
                }
                ba4Var.a();
                break;
            case 1:
                d65 d65Var = (d65) obj2;
                int[] iArr = (int[]) obj;
                int round = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue() * i2);
                int i3 = iArr[0];
                if (round != i3) {
                    d65Var.q1.scrollBy(0, round - i3);
                    iArr[0] = round;
                    break;
                }
                break;
            case 2:
                rb6 rb6Var = (rb6) obj2;
                rb6Var.p1.a = gr2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i2);
                nb6 nb6Var = rb6Var.G0;
                if (nb6Var != null) {
                    nb6Var.invalidate();
                    break;
                }
                break;
            case 3:
                sd8 sd8Var = (sd8) obj2;
                sd8Var.g1.a = gr2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i2);
                bd8 bd8Var = sd8Var.x0;
                if (bd8Var != null) {
                    bd8Var.invalidate();
                    break;
                }
                break;
            default:
                ((uza) obj2).e.F1.put(i2, (Float) valueAnimator.getAnimatedValue());
                ((bza) obj).invalidate();
                break;
        }
    }

    public /* synthetic */ z94(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
