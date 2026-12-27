// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ylb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ amb c;

    public /* synthetic */ ylb(amb ambVar, boolean z, byte b) {
        this.a = b;
        this.c = ambVar;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        amb ambVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    ambVar.h.setVisibility(4);
                    break;
                }
                break;
            default:
                if (!z) {
                    ambVar.y.setVisibility(4);
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        amb ambVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (z) {
                    ambVar.h.setVisibility(0);
                    break;
                }
                break;
            default:
                if (z) {
                    ambVar.y.setVisibility(0);
                    break;
                }
                break;
        }
    }
}
