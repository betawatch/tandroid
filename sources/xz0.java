// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class xz0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xz0(Object obj, int i, byte b) {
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
                ((h01) obj).s0(i2, intValue, intValue);
                break;
            case 1:
                e14 e14Var = (e14) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e14Var.d.setTranslationY(floatValue);
                float f = 1.0f - (floatValue / i2);
                e14Var.b0 = f;
                if (i2 > 0 && ((i = e14Var.O) == 2 || i == 3)) {
                    e14Var.d.setAlpha(f);
                }
                e14Var.c();
                break;
            case 2:
                Float f2 = (Float) valueAnimator.getAnimatedValue();
                zm9 zm9Var = (zm9) ((b72) obj).d;
                zm9Var.b.put(i2, f2);
                zm9Var.d = true;
                zm9Var.a.invalidate();
                break;
            case 3:
                z7b z7bVar = (z7b) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z7bVar.n = floatValue2;
                z7bVar.setAlpha((int) ((1.0f - floatValue2) * i2));
                z7bVar.p = true;
                z7bVar.invalidateSelf();
                break;
            default:
                dg2 dg2Var = (dg2) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (dg2Var.getMessageObject() != null && dg2Var.getMessageObject().i1() == i2) {
                    dg2Var.setSelectedBackgroundProgress(floatValue3);
                    break;
                }
                break;
        }
    }
}
