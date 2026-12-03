// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.Window;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class w6b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y6b b;

    public /* synthetic */ w6b(y6b y6bVar, byte b) {
        this.a = b;
        this.b = y6bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y6b y6bVar = this.b;
        switch (b) {
            case 0:
                mg0 mg0Var = y6bVar.b;
                mg0Var.setVisibility(4);
                mg0Var.K = false;
                mg0 mg0Var2 = y6bVar.c;
                mg0Var2.K = true;
                mg0Var.z0 = (byte) 0;
                mg0Var2.z0 = (byte) 0;
                Window window = y6bVar.a;
                if (window != null) {
                    window.clearFlags(16);
                    break;
                }
                break;
            case 1:
                mg0 mg0Var3 = y6bVar.c;
                mg0Var3.setVisibility(4);
                mg0 mg0Var4 = y6bVar.b;
                mg0Var4.z0 = (byte) 0;
                mg0Var3.z0 = (byte) 0;
                mg0Var4.K = true;
                mg0Var3.K = false;
                if (mg0Var4 instanceof awa) {
                    mg0Var4.v0 = false;
                    mg0Var4.d();
                } else {
                    mg0Var4.v0 = true;
                    mg0Var4.x((mg0Var4.H0 * mg0Var4.h0.k) - mg0.l1);
                    mg0Var4.c(true);
                    mg0Var4.invalidate();
                }
                Window window2 = y6bVar.a;
                if (window2 != null) {
                    window2.clearFlags(16);
                    break;
                }
                break;
            default:
                y6bVar.b.z0 = (byte) 0;
                y6bVar.e.setVisibility(8);
                break;
        }
    }
}
