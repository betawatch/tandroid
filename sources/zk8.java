// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
