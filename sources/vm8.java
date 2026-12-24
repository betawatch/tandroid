// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class vm8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wm8 b;

    public /* synthetic */ vm8(wm8 wm8Var, byte b) {
        this.a = b;
        this.b = wm8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wm8 wm8Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) wm8Var.b;
                photoViewer.R1.getNextView().setText((CharSequence) null);
                tm8 tm8Var = photoViewer.U1;
                tm8Var.l0 = false;
                if (tm8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) tm8Var.o0.getLayoutParams()).topMargin = tm8Var.m0;
                    tm8Var.m0 = -1;
                    tm8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((PhotoViewer) wm8Var.b).R1.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                tm8 tm8Var = ((PhotoViewer) this.b.b).U1;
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
