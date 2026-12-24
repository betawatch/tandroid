// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yz0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yz0(Object obj, int i, byte b) {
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
                ((i01) obj).s0(i2, intValue, intValue);
                break;
            case 1:
                g14 g14Var = (g14) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g14Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                g14Var.b0 = f;
                if (i2 > 0 && ((i = g14Var.O) == 2 || i == 3)) {
                    g14Var.d.setAlpha(f);
                }
                g14Var.c();
                break;
            case 2:
                Float f2 = (Float) valueAnimator.getAnimatedValue();
                zn9 zn9Var = (zn9) ((d72) obj).d;
                zn9Var.b.put(i2, f2);
                zn9Var.d = true;
                zn9Var.a.invalidate();
                break;
            case 3:
                y8b y8bVar = (y8b) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y8bVar.n = floatValue2;
                y8bVar.setAlpha((int) ((1.0f - floatValue2) * i2));
                y8bVar.p = true;
                y8bVar.invalidateSelf();
                break;
            default:
                eg2 eg2Var = (eg2) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (eg2Var.getMessageObject() != null && eg2Var.getMessageObject().i1() == i2) {
                    eg2Var.setSelectedBackgroundProgress(floatValue3);
                    break;
                }
                break;
        }
    }
}
