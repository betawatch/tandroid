// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class xg8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg8 b;

    public /* synthetic */ xg8(yg8 yg8Var, byte b) {
        this.a = b;
        this.b = yg8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yg8 yg8Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) yg8Var.b;
                photoViewer.R1.getNextView().setText((CharSequence) null);
                vg8 vg8Var = photoViewer.U1;
                vg8Var.l0 = false;
                if (vg8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) vg8Var.o0.getLayoutParams()).topMargin = vg8Var.m0;
                    vg8Var.m0 = -1;
                    vg8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((PhotoViewer) yg8Var.b).R1.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                vg8 vg8Var = ((PhotoViewer) this.b.b).U1;
                Method method = vg8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(vg8Var, null);
                        break;
                    } catch (Exception e) {
                        zd4.g(e, true);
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
