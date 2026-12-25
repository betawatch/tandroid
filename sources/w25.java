// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class w25 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bp0 b;

    public /* synthetic */ w25(bp0 bp0Var, byte b) {
        this.a = b;
        this.b = bp0Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        bp0 bp0Var = this.b;
        switch (b) {
            case 0:
                ((g35) bp0Var.c).invalidate();
                break;
            default:
                ((g35) bp0Var.c).invalidate();
                break;
        }
    }
}
