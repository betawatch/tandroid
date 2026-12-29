// default package

import android.app.Activity;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class yp4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dq4 b;

    public /* synthetic */ yp4(dq4 dq4Var, byte b) {
        this.a = b;
        this.b = dq4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dq4 dq4Var = this.b;
        switch (b) {
            case 0:
                apa.L();
                Toast.makeText(dq4Var.getContext(), fj6.M0(apa.F0 ? 2131751541 : 2131751542, null), 0).show();
                break;
            case 1:
                ProfileActivity.J3((Activity) dq4Var.getContext(), false);
                break;
            default:
                dq4Var.n = true;
                try {
                    dq4Var.performHapticFeedback(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
