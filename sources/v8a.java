// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class v8a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wm8 b;

    public /* synthetic */ v8a(wm8 wm8Var, byte b) {
        this.a = b;
        this.b = wm8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wm8 wm8Var = this.b;
        switch (b) {
            case 0:
                SecretMediaViewer secretMediaViewer = (SecretMediaViewer) wm8Var.b;
                secretMediaViewer.Y.getNextView().setText((CharSequence) null);
                tm8 tm8Var = secretMediaViewer.Z;
                tm8Var.l0 = false;
                if (tm8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) tm8Var.o0.getLayoutParams()).topMargin = tm8Var.m0;
                    tm8Var.m0 = -1;
                    tm8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((SecretMediaViewer) wm8Var.b).Y.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                tm8 tm8Var = ((SecretMediaViewer) this.b.b).Z;
                Method method = tm8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(tm8Var, null);
                        break;
                    } catch (Exception e) {
                        zf4.g(e, true);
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
