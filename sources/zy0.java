// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zy0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zy0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i;
        byte b = this.a;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                ((jz0) obj).r0(i2, intValue, intValue);
                break;
            case 1:
                yz3 yz3Var = (yz3) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yz3Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                yz3Var.b0 = f;
                if (i2 > 0 && ((i = yz3Var.O) == 2 || i == 3)) {
                    yz3Var.d.setAlpha(f);
                }
                yz3Var.c();
                break;
            case 2:
                Float f2 = (Float) valueAnimator.getAnimatedValue();
                fm9 fm9Var = (fm9) ((g62) obj).d;
                fm9Var.b.put(i2, f2);
                fm9Var.d = true;
                fm9Var.a.invalidate();
                break;
            case 3:
                b7b b7bVar = (b7b) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b7bVar.n = floatValue2;
                b7bVar.setAlpha((int) ((1.0f - floatValue2) * i2));
                b7bVar.p = true;
                b7bVar.invalidateSelf();
                break;
            default:
                bf2 bf2Var = (bf2) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (bf2Var.getMessageObject() != null && bf2Var.getMessageObject().f1() == i2) {
                    bf2Var.setSelectedBackgroundProgress(floatValue3);
                    break;
                }
                break;
        }
    }
}
