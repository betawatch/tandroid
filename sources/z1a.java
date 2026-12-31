// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class z1a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ SecretMediaViewer b;

    public /* synthetic */ z1a(SecretMediaViewer secretMediaViewer, byte b) {
        this.a = b;
        this.b = secretMediaViewer;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        SecretMediaViewer secretMediaViewer = this.b;
        switch (b) {
            case 0:
                Runnable runnable = secretMediaViewer.q0;
                if (runnable != null) {
                    runnable.run();
                    secretMediaViewer.q0 = null;
                    break;
                }
                break;
            case 1:
                AnimatorSet animatorSet = secretMediaViewer.K;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    secretMediaViewer.J.setVisibility(8);
                    secretMediaViewer.K = null;
                    secretMediaViewer.c0.scrollTo(0, 0);
                    break;
                }
                break;
            case 2:
                Runnable runnable2 = secretMediaViewer.q0;
                if (runnable2 != null) {
                    runnable2.run();
                    secretMediaViewer.q0 = null;
                    break;
                }
                break;
            default:
                secretMediaViewer.M0 = null;
                secretMediaViewer.e.invalidate();
                break;
        }
    }
}
