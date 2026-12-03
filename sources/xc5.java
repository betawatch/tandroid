// default package

import android.content.Context;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class xc5 extends kd5 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ kc9 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc5(mf5 mf5Var, Context context) {
        super(context, true);
        this.n = mf5Var;
    }

    @Override // kd5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.h;
        kc9 kc9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                dd5 dd5Var = ((yc5) kc9Var).N;
                if (dd5Var.F1.getVisibility() == 0 && dd5Var.B4) {
                    dd5Var.z0(this, true);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                mf5 mf5Var = (mf5) kc9Var;
                if (mf5Var.r && getParticipant() != null) {
                    mf5Var.E(this, true);
                    break;
                }
                break;
        }
    }

    @Override // kd5, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.h;
        kc9 kc9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                dd5 dd5Var = ((yc5) kc9Var).N;
                dd5 dd5Var2 = dd5.o5;
                dd5Var.z0(this, false);
                break;
            default:
                super.onDetachedFromWindow();
                ((mf5) kc9Var).E(this, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xc5(yc5 yc5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = yc5Var;
    }
}
