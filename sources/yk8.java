// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import java.lang.reflect.Method;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class yk8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk8 b;

    public /* synthetic */ yk8(zk8 zk8Var, byte b) {
        this.a = b;
        this.b = zk8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zk8 zk8Var = this.b;
        switch (b) {
            case 0:
                PhotoViewer photoViewer = (PhotoViewer) zk8Var.b;
                photoViewer.R1.getNextView().setText((CharSequence) null);
                wk8 wk8Var = photoViewer.U1;
                wk8Var.l0 = false;
                if (wk8Var.m0 >= 0) {
                    ((ViewGroup.MarginLayoutParams) wk8Var.o0.getLayoutParams()).topMargin = wk8Var.m0;
                    wk8Var.m0 = -1;
                    wk8Var.requestLayout();
                    break;
                }
                break;
            default:
                ((PhotoViewer) zk8Var.b).R1.setTranslationY(0.0f);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                wk8 wk8Var = ((PhotoViewer) this.b.b).U1;
                Method method = wk8Var.f0;
                if (method != null) {
                    try {
                        method.invoke(wk8Var, null);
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
