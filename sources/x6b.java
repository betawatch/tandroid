// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.Window;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class x6b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z6b b;

    public /* synthetic */ x6b(z6b z6bVar, byte b) {
        this.a = b;
        this.b = z6bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        z6b z6bVar = this.b;
        switch (b) {
            case 0:
                ng0 ng0Var = z6bVar.b;
                ng0Var.setVisibility(4);
                ng0Var.K = false;
                ng0 ng0Var2 = z6bVar.c;
                ng0Var2.K = true;
                ng0Var.z0 = (byte) 0;
                ng0Var2.z0 = (byte) 0;
                Window window = z6bVar.a;
                if (window != null) {
                    window.clearFlags(16);
                    break;
                }
                break;
            case 1:
                ng0 ng0Var3 = z6bVar.c;
                ng0Var3.setVisibility(4);
                ng0 ng0Var4 = z6bVar.b;
                ng0Var4.z0 = (byte) 0;
                ng0Var3.z0 = (byte) 0;
                ng0Var4.K = true;
                ng0Var3.K = false;
                if (ng0Var4 instanceof bwa) {
                    ng0Var4.v0 = false;
                    ng0Var4.d();
                } else {
                    ng0Var4.v0 = true;
                    ng0Var4.x((ng0Var4.H0 * ng0Var4.h0.k) - ng0.l1);
                    ng0Var4.c(true);
                    ng0Var4.invalidate();
                }
                Window window2 = z6bVar.a;
                if (window2 != null) {
                    window2.clearFlags(16);
                    break;
                }
                break;
            default:
                z6bVar.b.z0 = (byte) 0;
                z6bVar.e.setVisibility(8);
                break;
        }
    }
}
