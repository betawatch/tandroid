// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.Window;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wib extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yib b;

    public /* synthetic */ wib(yib yibVar, byte b) {
        this.a = b;
        this.b = yibVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yib yibVar = this.b;
        switch (b) {
            case 0:
                ih0 ih0Var = yibVar.b;
                ih0Var.setVisibility(4);
                ih0Var.N = false;
                ih0 ih0Var2 = yibVar.c;
                ih0Var2.N = true;
                ih0Var.C0 = (byte) 0;
                ih0Var2.C0 = (byte) 0;
                Window window = yibVar.a;
                if (window != null) {
                    window.clearFlags(16);
                    break;
                }
                break;
            case 1:
                ih0 ih0Var3 = yibVar.c;
                ih0Var3.setVisibility(4);
                ih0 ih0Var4 = yibVar.b;
                ih0Var4.C0 = (byte) 0;
                ih0Var3.C0 = (byte) 0;
                ih0Var4.N = true;
                ih0Var3.N = false;
                if (ih0Var4 instanceof x7b) {
                    ih0Var4.y0 = false;
                    ih0Var4.d();
                } else {
                    ih0Var4.y0 = true;
                    ih0Var4.x((ih0Var4.K0 * ih0Var4.k0.k) - ih0.o1);
                    ih0Var4.c(true);
                    ih0Var4.invalidate();
                }
                Window window2 = yibVar.a;
                if (window2 != null) {
                    window2.clearFlags(16);
                    break;
                }
                break;
            default:
                yibVar.b.C0 = (byte) 0;
                yibVar.e.setVisibility(8);
                break;
        }
    }
}
