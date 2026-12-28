// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zeb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gfb b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    public /* synthetic */ zeb(gfb gfbVar, float f, float f2, byte b) {
        this.a = b;
        this.b = gfbVar;
        this.c = f;
        this.d = f2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        float f = this.d;
        float f2 = this.c;
        gfb gfbVar = this.b;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gfbVar.setScrollY((int) nm.V1(f2, 0.0f, floatValue));
                ffb ffbVar = gfbVar.e0;
                ffbVar.x = nm.V1(f, 0.0f, floatValue);
                ffbVar.invalidate();
                break;
            default:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gfbVar.setScrollY((int) nm.V1(f2, Math.min((gfbVar.getMeasuredHeight() - gfbVar.x0) - nm.M(64.0f), gfbVar.u0.getBottom() - gfbVar.getMeasuredHeight()), floatValue2));
                ffb ffbVar2 = gfbVar.e0;
                ffbVar2.x = nm.V1(f, 1.0f, floatValue2);
                ffbVar2.invalidate();
                break;
        }
    }
}
