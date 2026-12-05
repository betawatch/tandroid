// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg8 implements ValueAnimator.AnimatorUpdateListener {
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        y21 y21Var;
        Drawable[] drawableArr = PhotoViewer.e9;
        u31 u31Var = u31.x;
        if (u31Var == null || (y21Var = u31Var.e) == null) {
            return;
        }
        y21Var.updatePosition();
    }
}
