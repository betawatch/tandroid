// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class w2b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z2b b;

    public /* synthetic */ w2b(z2b z2bVar, byte b) {
        this.a = b;
        this.b = z2bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z2b z2bVar = this.b;
        switch (b) {
            case 0:
                z2bVar.l0 = false;
                break;
            case 1:
                z2bVar.l0 = false;
                break;
            case 2:
                z2bVar.Q.setVisibility(4);
                break;
            case 3:
                z2bVar.A0 = z2bVar.z0;
                z2bVar.d(z2bVar.c0);
                break;
            default:
                z2bVar.B0 = 1.0f;
                FrameLayout frameLayout = z2bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(z2bVar.B0);
                z2bVar.invalidate();
                break;
        }
    }
}
