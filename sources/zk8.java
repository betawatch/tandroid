// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zk8 implements ValueAnimator.AnimatorUpdateListener {
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        f31 f31Var;
        Drawable[] drawableArr = PhotoViewer.f9;
        b41 b41Var = b41.x;
        if (b41Var == null || (f31Var = b41Var.e) == null) {
            return;
        }
        f31Var.updatePosition();
    }
}
