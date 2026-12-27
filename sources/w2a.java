// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w2a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x2a b;

    public /* synthetic */ w2a(x2a x2aVar, byte b) {
        this.a = b;
        this.b = x2aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x2a x2aVar = this.b;
        switch (b) {
            case 0:
                if (x2aVar.h != null) {
                    x2aVar.h = null;
                    x2aVar.e = 0.0f;
                    x2aVar.g();
                    x2aVar.n.e();
                    xo3 xo3Var = x2aVar.a;
                    if (xo3Var != null) {
                        xo3Var.onPause();
                        x2aVar.a.onFragmentDestroy();
                        x2aVar.removeAllViews();
                        x2aVar.a = null;
                        q28.e().k(q28.A4, new Object[0]);
                    }
                    x2aVar.d(false);
                    break;
                }
                break;
            default:
                if (x2aVar.h != null) {
                    x2aVar.h = null;
                    x2aVar.d(true);
                    break;
                }
                break;
        }
    }
}
