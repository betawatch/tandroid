// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class zh4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fi4 b;

    public /* synthetic */ zh4(fi4 fi4Var, byte b) {
        this.a = b;
        this.b = fi4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fi4 fi4Var = this.b;
        switch (b) {
            case 0:
                if (fi4Var.D0 == animator) {
                    fi4Var.D0 = null;
                    break;
                }
                break;
            default:
                fi4Var.W = fi4Var.e0;
                fi4Var.d0 = fi4Var.h0;
                fi4Var.a0 = fi4Var.f0;
                fi4Var.b0 = fi4Var.g0;
                fi4Var.e0 = -1;
                fi4Var.f0 = -1;
                fi4Var.g0 = -1;
                fi4Var.h0 = -1;
                break;
        }
    }
}
