// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf8 implements ValueAnimator.AnimatorUpdateListener {
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        h31 h31Var;
        Drawable[] drawableArr = PhotoViewer.m9;
        c41 c41Var = c41.x;
        if (c41Var == null || (h31Var = c41Var.e) == null) {
            return;
        }
        h31Var.updatePosition();
    }
}
