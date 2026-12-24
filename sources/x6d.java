// default package

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class x6d implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ z6d c;

    public x6d(z6d z6dVar, float f, float f2) {
        this.c = z6dVar;
        this.a = f;
        this.b = f2;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        z6d z6dVar = this.c;
        if (z6dVar.T) {
            z6dVar.Q = false;
            z6dVar.requestLayout();
            return false;
        }
        ValueAnimator valueAnimator = z6dVar.h0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(z6dVar.N, 0.0f);
        z6dVar.h0 = ofFloat;
        ofFloat.addUpdateListener(z6dVar.i0);
        z6dVar.h0.setDuration(300L);
        z6dVar.h0.start();
        float measuredWidth = this.a - ((z6dVar.getMeasuredWidth() - (z6dVar.getMeasuredWidth() * 0.23f)) / 2.0f);
        float measuredHeight = this.b - ((z6dVar.getMeasuredHeight() - (z6dVar.getMeasuredHeight() * 0.23f)) / 2.0f);
        z6dVar.getViewTreeObserver().removeOnPreDrawListener(this);
        z6dVar.setTranslationX(measuredWidth);
        z6dVar.setTranslationY(measuredHeight);
        z6dVar.setScaleX(0.23f);
        z6dVar.setScaleY(0.23f);
        z6dVar.animate().setListener(null).cancel();
        z6dVar.animate().setListener(new qib(this, (byte) 29)).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(0L).setInterpolator(m93.f).start();
        return false;
    }
}
