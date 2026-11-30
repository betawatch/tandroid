// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vab implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cbb b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    public /* synthetic */ vab(cbb cbbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = cbbVar;
        this.c = f;
        this.d = f2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        cbb cbbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cbbVar.setScrollY((int) hl.S1(f2, 0.0f, floatValue));
                bbb bbbVar = cbbVar.b0;
                bbbVar.x = hl.S1(f, 0.0f, floatValue);
                bbbVar.invalidate();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cbbVar.setScrollY((int) hl.S1(f2, Math.min((cbbVar.getMeasuredHeight() - cbbVar.u0) - hl.M(64.0f), cbbVar.r0.getBottom() - cbbVar.getMeasuredHeight()), floatValue2));
                bbb bbbVar2 = cbbVar.b0;
                bbbVar2.x = hl.S1(f, 1.0f, floatValue2);
                bbbVar2.invalidate();
                break;
        }
    }
}
