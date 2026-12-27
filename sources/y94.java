// default package

import android.animation.ValueAnimator;
import android.view.ViewGroup;
import java.io.Serializable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y94 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ y94(ViewGroup viewGroup, Serializable serializable, int i, byte b) {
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
                aa4 aa4Var = (aa4) obj2;
                float[] fArr = (float[]) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < 3) {
                    aa4Var.f[i] = an.V1(fArr[i], i == i2 ? 1.0f : 0.0f, floatValue);
                    i++;
                }
                aa4Var.a();
                break;
            case 1:
                c65 c65Var = (c65) obj2;
                int[] iArr = (int[]) obj;
                int round = Math.round(((Float) valueAnimator.getAnimatedValue()).floatValue() * i2);
                int i3 = iArr[0];
                if (round != i3) {
                    c65Var.q1.scrollBy(0, round - i3);
                    iArr[0] = round;
                    break;
                }
                break;
            case 2:
                pb6 pb6Var = (pb6) obj2;
                pb6Var.p1.a = fr2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i2);
                lb6 lb6Var = pb6Var.G0;
                if (lb6Var != null) {
                    lb6Var.invalidate();
                    break;
                }
                break;
            case 3:
                sc8 sc8Var = (sc8) obj2;
                sc8Var.g1.a = fr2.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), ((Integer) obj).intValue(), i2);
                bc8 bc8Var = sc8Var.x0;
                if (bc8Var != null) {
                    bc8Var.invalidate();
                    break;
                }
                break;
            default:
                ((vya) obj2).e.F1.put(i2, (Float) valueAnimator.getAnimatedValue());
                ((cya) obj).invalidate();
                break;
        }
    }

    public /* synthetic */ y94(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }
}
