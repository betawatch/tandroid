// default package

import android.content.Context;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class yc5 extends ld5 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ lc9 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc5(nf5 nf5Var, Context context) {
        super(context, true);
        this.n = nf5Var;
    }

    @Override // ld5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.h;
        lc9 lc9Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                ed5 ed5Var = ((zc5) lc9Var).N;
                if (ed5Var.F1.getVisibility() == 0 && ed5Var.B4) {
                    ed5Var.z0(this, true);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                nf5 nf5Var = (nf5) lc9Var;
                if (nf5Var.r && getParticipant() != null) {
                    nf5Var.E(this, true);
                    break;
                }
                break;
        }
    }

    @Override // ld5, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.h;
        lc9 lc9Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                ed5 ed5Var = ((zc5) lc9Var).N;
                ed5 ed5Var2 = ed5.o5;
                ed5Var.z0(this, false);
                break;
            default:
                super.onDetachedFromWindow();
                ((nf5) lc9Var).E(this, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc5(zc5 zc5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = zc5Var;
    }
}
