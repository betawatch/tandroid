// default package

import android.app.Activity;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xp4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq4 b;

    public /* synthetic */ xp4(cq4 cq4Var, byte b) {
        this.a = b;
        this.b = cq4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cq4 cq4Var = this.b;
        switch (b) {
            case 0:
                fna.L();
                Toast.makeText(cq4Var.getContext(), ki6.M0(fna.F0 ? 2131751541 : 2131751542, null), 0).show();
                break;
            case 1:
                ProfileActivity.J3((Activity) cq4Var.getContext(), false);
                break;
            default:
                cq4Var.n = true;
                try {
                    cq4Var.performHapticFeedback(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
