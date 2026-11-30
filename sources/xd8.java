// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xd8 implements ValueAnimator.AnimatorUpdateListener {
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        a21 a21Var;
        Drawable[] drawableArr = PhotoViewer.e9;
        w21 w21Var = w21.x;
        if (w21Var == null || (a21Var = w21Var.e) == null) {
            return;
        }
        a21Var.updatePosition();
    }
}
