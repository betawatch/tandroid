// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zp8 implements ValueAnimator.AnimatorUpdateListener {
    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        a41 a41Var;
        Drawable[] drawableArr = PhotoViewer.i9;
        w41 w41Var = w41.x;
        if (w41Var == null || (a41Var = w41Var.e) == null) {
            return;
        }
        a41Var.updatePosition();
    }
}
