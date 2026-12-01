// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wg8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xg8 b;

    public /* synthetic */ wg8(xg8 xg8Var, byte b) {
        this.a = b;
        this.b = xg8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xg8 xg8Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) xg8Var.b;
                photoViewer.R1.getNextView().setText((CharSequence) null);
                ug8 ug8Var = photoViewer.U1;
                ug8Var.l0 = false;
                if (ug8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) ug8Var.o0.getLayoutParams()).topMargin = ug8Var.m0;
                    ug8Var.m0 = -1;
                    ug8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((PhotoViewer) xg8Var.b).R1.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ug8 ug8Var = ((PhotoViewer) this.b.b).U1;
                Method method = ug8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(ug8Var, null);
                        break;
                    } catch (Exception e) {
                        ae4.g(e, true);
                        return;
                    }
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
