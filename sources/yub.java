// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class yub implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bvb b;

    public /* synthetic */ yub(bvb bvbVar, byte b) {
        this.a = b;
        this.b = bvbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bvb bvbVar = this.b;
        switch (b) {
            case 0:
                nvb nvbVar = bvbVar.m0;
                nvbVar.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nvbVar.V();
                break;
            default:
                nvb nvbVar2 = bvbVar.m0;
                nvbVar2.a0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nvbVar2.V();
                break;
        }
    }
}
