// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class w2a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yg8 b;

    public /* synthetic */ w2a(yg8 yg8Var, byte b) {
        this.a = b;
        this.b = yg8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yg8 yg8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) yg8Var.b;
                secretMediaViewer.Y.getNextView().setText((CharSequence) null);
                vg8 vg8Var = secretMediaViewer.Z;
                vg8Var.l0 = false;
                if (vg8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) vg8Var.o0.getLayoutParams()).topMargin = vg8Var.m0;
                    vg8Var.m0 = -1;
                    vg8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((SecretMediaViewer) yg8Var.b).Y.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                vg8 vg8Var = ((SecretMediaViewer) this.b.b).Z;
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
