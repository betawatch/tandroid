// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class vdb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ seb b;

    public /* synthetic */ vdb(seb sebVar, byte b) {
        this.a = b;
        this.b = sebVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                sebVar.d1.m();
                break;
            default:
                sebVar.n0();
                break;
        }
    }
}
