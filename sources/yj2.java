// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yj2 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yj2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ck2 ck2Var = (ck2) obj2;
                ak2 ak2Var = (ak2) obj;
                ck2.b(floatValue, ak2Var);
                ck2Var.a(floatValue, ak2Var, false);
                ck2Var.invalidateSelf();
                break;
            case 1:
                ccb ccbVar = (ccb) obj2;
                ccbVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ccbVar.invalidate();
                ((l2a) obj).invalidate();
                break;
            default:
                ((crc) obj2).D((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
