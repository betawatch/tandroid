// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.Window;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vjb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xjb b;

    public /* synthetic */ vjb(xjb xjbVar, byte b) {
        this.a = b;
        this.b = xjbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xjb xjbVar = this.b;
        switch (b) {
            case 0:
                ji0 ji0Var = xjbVar.b;
                ji0Var.setVisibility(4);
                ji0Var.N = false;
                ji0 ji0Var2 = xjbVar.c;
                ji0Var2.N = true;
                ji0Var.C0 = (byte) 0;
                ji0Var2.C0 = (byte) 0;
                Window window = xjbVar.a;
                if (window != null) {
                    window.clearFlags(16);
                    break;
                }
                break;
            case 1:
                ji0 ji0Var3 = xjbVar.c;
                ji0Var3.setVisibility(4);
                ji0 ji0Var4 = xjbVar.b;
                ji0Var4.C0 = (byte) 0;
                ji0Var3.C0 = (byte) 0;
                ji0Var4.N = true;
                ji0Var3.N = false;
                if (ji0Var4 instanceof v8b) {
                    ji0Var4.y0 = false;
                    ji0Var4.d();
                } else {
                    ji0Var4.y0 = true;
                    ji0Var4.x((ji0Var4.K0 * ji0Var4.k0.k) - ji0.o1);
                    ji0Var4.c(true);
                    ji0Var4.invalidate();
                }
                Window window2 = xjbVar.a;
                if (window2 != null) {
                    window2.clearFlags(16);
                    break;
                }
                break;
            default:
                xjbVar.b.C0 = (byte) 0;
                xjbVar.e.setVisibility(8);
                break;
        }
    }
}
