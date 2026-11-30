// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vqc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wqc b;

    public /* synthetic */ vqc(wqc wqcVar, byte b) {
        this.a = b;
        this.b = wqcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wqc wqcVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wqcVar.d = intValue;
                wqcVar.e = intValue;
                wqcVar.f = intValue;
                wqcVar.h = intValue;
                wqcVar.n = intValue;
                wqcVar.invalidate();
                break;
            default:
                wqcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wqcVar.d = hl.V1(floatValue, wqcVar.G, hl.M(56.0f));
                wqcVar.e = hl.V1(floatValue, wqcVar.G, hl.M(36.0f));
                wqcVar.f = hl.V1(floatValue, wqcVar.G, hl.M(60.0f));
                wqcVar.h = hl.V1(floatValue, wqcVar.G, hl.M(36.0f));
                wqcVar.n = hl.V1(floatValue, wqcVar.G, hl.M(64.0f));
                wqcVar.r = hl.V1(floatValue, 0, hl.M(50.0f));
                wqcVar.s = hl.V1(floatValue, 0, hl.M(20.0f));
                wqcVar.w = hl.V1(floatValue, 0, 0);
                wqcVar.x = hl.V1(floatValue, 0, hl.M(-20.0f));
                wqcVar.y = hl.V1(floatValue, 0, hl.M(-40.0f));
                wqcVar.invalidate();
                break;
        }
    }
}
