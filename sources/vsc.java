// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vsc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ htc b;

    public /* synthetic */ vsc(htc htcVar, byte b) {
        this.a = b;
        this.b = htcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        htc htcVar = this.b;
        switch (b) {
            case 0:
                htcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = htcVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (htcVar.E) {
                        htcVar.F(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        htcVar.F(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        htcVar.F(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        htcVar.F(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    htcVar.c = floatValue;
                    htcVar.x(true);
                    xsc xscVar = htcVar.N;
                    if (xscVar != null) {
                        xscVar.w.invalidate();
                        htcVar.N.w.m1();
                        htcVar.N.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                htcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                htcVar.O.onAnimationUpdate(valueAnimator);
                htcVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                htcVar.N.w.m1();
                htcVar.N.invalidate();
                break;
            default:
                htcVar.getClass();
                htcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
