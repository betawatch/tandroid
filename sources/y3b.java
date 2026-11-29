// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.Window;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class y3b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a4b b;

    public /* synthetic */ y3b(a4b a4bVar, byte b) {
        this.a = b;
        this.b = a4bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a4b a4bVar = this.b;
        switch (b) {
            case 0:
                pg0 pg0Var = a4bVar.b;
                pg0Var.setVisibility(4);
                pg0Var.K = false;
                pg0 pg0Var2 = a4bVar.c;
                pg0Var2.K = true;
                pg0Var.z0 = (byte) 0;
                pg0Var2.z0 = (byte) 0;
                Window window = a4bVar.a;
                if (window != null) {
                    window.clearFlags(16);
                    break;
                }
                break;
            case 1:
                pg0 pg0Var3 = a4bVar.c;
                pg0Var3.setVisibility(4);
                pg0 pg0Var4 = a4bVar.b;
                pg0Var4.z0 = (byte) 0;
                pg0Var3.z0 = (byte) 0;
                pg0Var4.K = true;
                pg0Var3.K = false;
                if (pg0Var4 instanceof eta) {
                    pg0Var4.v0 = false;
                    pg0Var4.d();
                } else {
                    pg0Var4.v0 = true;
                    pg0Var4.x((pg0Var4.H0 * pg0Var4.h0.k) - pg0.l1);
                    pg0Var4.c(true);
                    pg0Var4.invalidate();
                }
                Window window2 = a4bVar.a;
                if (window2 != null) {
                    window2.clearFlags(16);
                    break;
                }
                break;
            default:
                a4bVar.b.z0 = (byte) 0;
                a4bVar.e.setVisibility(8);
                break;
        }
    }
}
