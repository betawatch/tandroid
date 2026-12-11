// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vbb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ xbb c;

    public /* synthetic */ vbb(xbb xbbVar, boolean z, byte b) {
        this.a = b;
        this.c = xbbVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xbb xbbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    xbbVar.h.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    xbbVar.y.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        xbb xbbVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    xbbVar.h.setVisibility(0);
                    break;
                }
                break;
            default:
                if (z) {
                    xbbVar.y.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
