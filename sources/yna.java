// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yna implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xoa b;
    public final /* synthetic */ bqa c;

    public /* synthetic */ yna(bqa bqaVar, xoa xoaVar, byte b) {
        this.a = b;
        this.c = bqaVar;
        this.b = xoaVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        xoa xoaVar = this.b;
        bqa bqaVar = this.c;
        switch (b) {
            case 0:
                bqaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xoaVar.h.invalidate();
                break;
            default:
                bqaVar.q1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xoaVar.h.invalidate();
                break;
        }
    }
}
