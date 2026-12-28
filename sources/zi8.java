// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi8 implements ValueAnimator.AnimatorUpdateListener {
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        s31 s31Var;
        Drawable[] drawableArr = PhotoViewer.i9;
        n41 n41Var = n41.x;
        if (n41Var == null || (s31Var = n41Var.e) == null) {
            return;
        }
        s31Var.updatePosition();
    }
}
