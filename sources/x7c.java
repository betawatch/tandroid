// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class x7c extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f8c b;

    public /* synthetic */ x7c(f8c f8cVar, byte b) {
        this.a = b;
        this.b = f8cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f8c f8cVar = this.b;
        switch (b) {
            case 0:
                if (f8cVar.b0 == animator) {
                    f8cVar.b0 = null;
                    break;
                }
                break;
            case 1:
                if (f8cVar.k0 == animator) {
                    f8cVar.k0 = null;
                }
                f8cVar.b(1.0f);
                break;
            default:
                if (f8cVar.K == animator) {
                    f8cVar.K = null;
                    break;
                }
                break;
        }
    }
}
