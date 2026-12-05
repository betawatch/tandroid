// default package

import android.animation.ValueAnimator;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zpc implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mqc b;

    public /* synthetic */ zpc(mqc mqcVar, byte b) {
        this.a = b;
        this.b = mqcVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        mqc mqcVar = this.b;
        switch (b) {
            case 0:
                mqcVar.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View[] viewArr = mqcVar.e;
                View view = viewArr[1];
                if (view != null) {
                    if (mqcVar.E) {
                        mqcVar.E(view, (1.0f - floatValue) * viewArr[0].getMeasuredWidth());
                        mqcVar.E(viewArr[0], (-r0.getMeasuredWidth()) * floatValue);
                    } else {
                        mqcVar.E(view, (1.0f - floatValue) * (-viewArr[0].getMeasuredWidth()));
                        mqcVar.E(viewArr[0], r0.getMeasuredWidth() * floatValue);
                    }
                    mqcVar.c = floatValue;
                    mqcVar.w(true);
                    bqc bqcVar = mqcVar.N;
                    if (bqcVar != null) {
                        bqcVar.w.invalidate();
                        mqcVar.N.w.l1();
                        mqcVar.N.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                mqcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                mqcVar.O.onAnimationUpdate(valueAnimator);
                mqcVar.N.a = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mqcVar.N.w.l1();
                mqcVar.N.invalidate();
                break;
            default:
                mqcVar.getClass();
                mqcVar.U = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
