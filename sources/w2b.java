// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class w2b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y2b b;

    public /* synthetic */ w2b(y2b y2bVar, byte b) {
        this.a = b;
        this.b = y2bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y2b y2bVar = this.b;
        switch (b) {
            case 0:
                y2bVar.o0 = false;
                break;
            case 1:
                y2bVar.o0 = false;
                break;
            case 2:
                y2bVar.T.setVisibility(4);
                break;
            case 3:
                y2bVar.D0 = y2bVar.C0;
                y2bVar.d(y2bVar.f0);
                break;
            default:
                y2bVar.E0 = 1.0f;
                FrameLayout frameLayout = y2bVar.b;
                frameLayout.setScaleX(1.0f);
                frameLayout.setScaleY(y2bVar.E0);
                y2bVar.invalidate();
                break;
        }
    }
}
