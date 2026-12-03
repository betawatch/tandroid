// default package

import android.content.Context;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class zc5 extends md5 {
    public final /* synthetic */ byte h = 0;
    public final /* synthetic */ lc9 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc5(of5 of5Var, Context context) {
        super(context, true);
        this.n = of5Var;
    }

    @Override // md5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.h;
        lc9 lc9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                fd5 fd5Var = ((ad5) lc9Var).N;
                if (fd5Var.F1.getVisibility() == 0 && fd5Var.B4) {
                    fd5Var.z0(this, true);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                of5 of5Var = (of5) lc9Var;
                if (of5Var.r && getParticipant() != null) {
                    of5Var.E(this, true);
                    break;
                }
                break;
        }
    }

    @Override // md5, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.h;
        lc9 lc9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                fd5 fd5Var = ((ad5) lc9Var).N;
                fd5 fd5Var2 = fd5.o5;
                fd5Var.z0(this, false);
                break;
            default:
                super.onDetachedFromWindow();
                ((of5) lc9Var).E(this, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc5(ad5 ad5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = ad5Var;
    }
}
