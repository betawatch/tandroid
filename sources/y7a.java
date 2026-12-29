// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class y7a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nm8 b;

    public /* synthetic */ y7a(nm8 nm8Var, byte b) {
        this.a = b;
        this.b = nm8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nm8 nm8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) nm8Var.b;
                secretMediaViewer.b0.getNextView().setText((CharSequence) null);
                km8 km8Var = secretMediaViewer.c0;
                km8Var.o0 = false;
                if (km8Var.p0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) km8Var.r0.getLayoutParams()).topMargin = km8Var.p0;
                    km8Var.p0 = -1;
                    km8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((SecretMediaViewer) nm8Var.b).b0.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                km8 km8Var = ((SecretMediaViewer) this.b.b).c0;
                Method method = km8Var.i0;
                if (method != null) {
                    try {
                        method.invoke(km8Var, null);
                        break;
                    } catch (Exception e) {
                        ug4.g(e, true);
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
