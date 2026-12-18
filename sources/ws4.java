// default package

import android.app.Activity;
import android.widget.Toast;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ws4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bt4 b;

    public /* synthetic */ ws4(bt4 bt4Var, byte b) {
        this.a = b;
        this.b = bt4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bt4 bt4Var = this.b;
        switch (b) {
            case 0:
                hwa.J();
                Toast.makeText(bt4Var.getContext(), on6.M0(hwa.F0 ? 2131751577 : 2131751578, null), 0).show();
                break;
            case 1:
                ProfileActivity.E3((Activity) bt4Var.getContext(), false);
                break;
            default:
                bt4Var.n = true;
                try {
                    bt4Var.performHapticFeedback(0);
                    break;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
