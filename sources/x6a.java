// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class x6a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cl8 b;

    public /* synthetic */ x6a(cl8 cl8Var, byte b) {
        this.a = b;
        this.b = cl8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cl8 cl8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) cl8Var.b;
                secretMediaViewer.Y.getNextView().setText((CharSequence) null);
                zk8 zk8Var = secretMediaViewer.Z;
                zk8Var.l0 = false;
                if (zk8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) zk8Var.o0.getLayoutParams()).topMargin = zk8Var.m0;
                    zk8Var.m0 = -1;
                    zk8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((SecretMediaViewer) cl8Var.b).Y.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                zk8 zk8Var = ((SecretMediaViewer) this.b.b).Z;
                Method method = zk8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(zk8Var, null);
                        break;
                    } catch (Exception e) {
                        bg4.g(e, true);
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
