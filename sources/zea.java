// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zea extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fs8 b;

    public /* synthetic */ zea(fs8 fs8Var, byte b) {
        this.a = b;
        this.b = fs8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fs8 fs8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) fs8Var.b;
                secretMediaViewer.b0.getNextView().setText((CharSequence) null);
                cs8 cs8Var = secretMediaViewer.c0;
                cs8Var.o0 = false;
                if (cs8Var.p0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) cs8Var.r0.getLayoutParams()).topMargin = cs8Var.p0;
                    cs8Var.p0 = -1;
                    cs8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((SecretMediaViewer) fs8Var.b).b0.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                cs8 cs8Var = ((SecretMediaViewer) this.b.b).c0;
                Method method = cs8Var.i0;
                if (method != null) {
                    try {
                        method.invoke(cs8Var, null);
                        break;
                    } catch (Exception e) {
                        lk4.g(e, true);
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
