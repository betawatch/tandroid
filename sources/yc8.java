// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yc8 implements ValueAnimator.AnimatorUpdateListener {
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        z21 z21Var;
        Drawable[] drawableArr = PhotoViewer.e9;
        v31 v31Var = v31.x;
        if (v31Var == null || (z21Var = v31Var.e) == null) {
            return;
        }
        z21Var.updatePosition();
    }
}
