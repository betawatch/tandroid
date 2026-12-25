// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class z2a implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c3a b;

    public /* synthetic */ z2a(c3a c3aVar, byte b) {
        this.a = b;
        this.b = c3aVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        c3a c3aVar = this.b;
        switch (b) {
            case 0:
                c3aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c3aVar.g();
                break;
            default:
                c3aVar.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c3aVar.g();
                break;
        }
    }
}
