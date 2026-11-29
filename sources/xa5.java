// default package

import android.content.Context;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class xa5 extends kb5 {
    public final /* synthetic */ byte h = 1;
    public final /* synthetic */ t99 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa5(md5 md5Var, Context context) {
        super(context, true);
        this.n = md5Var;
    }

    @Override // kb5, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        byte b = this.h;
        t99 t99Var = this.n;
        switch (b) {
            case 0:
                super.onAttachedToWindow();
                db5 db5Var = ((ya5) t99Var).N;
                if (db5Var.J1.getVisibility() == 0 && db5Var.F4) {
                    db5Var.F0(this, true);
                    break;
                }
                break;
            default:
                super.onAttachedToWindow();
                md5 md5Var = (md5) t99Var;
                if (md5Var.r && getParticipant() != null) {
                    md5Var.E(this, true);
                    break;
                }
                break;
        }
    }

    @Override // kb5, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        byte b = this.h;
        t99 t99Var = this.n;
        switch (b) {
            case 0:
                super.onDetachedFromWindow();
                db5 db5Var = ((ya5) t99Var).N;
                db5 db5Var2 = db5.s5;
                db5Var.F0(this, false);
                break;
            default:
                super.onDetachedFromWindow();
                ((md5) t99Var).E(this, false);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa5(ya5 ya5Var, LaunchActivity launchActivity) {
        super(launchActivity, false);
        this.n = ya5Var;
    }
}
