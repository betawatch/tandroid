// default package

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class wub implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ svb b;

    public /* synthetic */ wub(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                svbVar.g1.m();
                break;
            default:
                svbVar.n0();
                break;
        }
    }
}
