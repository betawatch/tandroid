// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                gcb gcbVar = (gcb) obj2;
                gcbVar.b = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gcbVar.invalidate();
                ((u2a) obj).invalidate();
                break;
            default:
                ((mrc) obj2).F((View) obj, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
        }
    }
}
