// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zr8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ byte b;
    public final /* synthetic */ PhotoViewer c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zr8(PhotoViewer photoViewer, int i, byte b) {
        this.a = b;
        this.c = photoViewer;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        byte b2 = this.b;
        PhotoViewer photoViewer = this.c;
        switch (b) {
            case 0:
                as8 as8Var = photoViewer.R1;
                as8Var.e.setVisibility(0);
                FrameLayout frameLayout = as8Var.r;
                frameLayout.setVisibility(0);
                frameLayout.setTranslationY(an.M(18.0f));
                ViewPropertyAnimator translationY = frameLayout.animate().alpha(1.0f).translationY(0.0f);
                c93 c93Var = c93.h;
                g09.u(translationY, c93Var, 320L);
                as8Var.x.animate().alpha(1.0f).translationX(0.0f).setInterpolator(c93Var).setDuration(320L).start();
                photoViewer.w4 = b2;
                photoViewer.s6 = null;
                photoViewer.q6 = -1;
                break;
            default:
                photoViewer.w4 = b2;
                photoViewer.s6 = null;
                photoViewer.q6 = -1;
                break;
        }
    }
}
