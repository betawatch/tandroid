// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class x1b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z1b b;

    public /* synthetic */ x1b(z1b z1bVar, byte b) {
        this.a = b;
        this.b = z1bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z1b z1bVar = this.b;
        switch (b) {
            case 0:
                z1bVar.k0 = false;
                break;
            case 1:
                z1bVar.k0 = false;
                break;
            case 2:
                z1bVar.P.setVisibility(4);
                break;
            case 3:
                z1bVar.z0 = z1bVar.y0;
                z1bVar.d(z1bVar.b0);
                break;
            default:
                z1bVar.A0 = 1.0f;
                FrameLayout frameLayout = z1bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(z1bVar.A0);
                z1bVar.invalidate();
                break;
        }
    }
}
