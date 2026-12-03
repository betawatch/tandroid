// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vsc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wsc b;

    public /* synthetic */ vsc(wsc wscVar, byte b) {
        this.a = b;
        this.b = wscVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        wsc wscVar = this.b;
        switch (b) {
            case 0:
                int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wscVar.d = intValue;
                wscVar.e = intValue;
                wscVar.f = intValue;
                wscVar.h = intValue;
                wscVar.n = intValue;
                wscVar.invalidate();
                break;
            default:
                wscVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wscVar.d = ol.V1(floatValue, wscVar.G, ol.M(56.0f));
                wscVar.e = ol.V1(floatValue, wscVar.G, ol.M(36.0f));
                wscVar.f = ol.V1(floatValue, wscVar.G, ol.M(60.0f));
                wscVar.h = ol.V1(floatValue, wscVar.G, ol.M(36.0f));
                wscVar.n = ol.V1(floatValue, wscVar.G, ol.M(64.0f));
                wscVar.r = ol.V1(floatValue, 0, ol.M(50.0f));
                wscVar.s = ol.V1(floatValue, 0, ol.M(20.0f));
                wscVar.w = ol.V1(floatValue, 0, 0);
                wscVar.x = ol.V1(floatValue, 0, ol.M(-20.0f));
                wscVar.y = ol.V1(floatValue, 0, ol.M(-40.0f));
                wscVar.invalidate();
                break;
        }
    }
}
