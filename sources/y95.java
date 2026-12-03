// default package

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y95 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fd5 b;

    public /* synthetic */ y95(fd5 fd5Var, byte b) {
        this.a = b;
        this.b = fd5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        fd5 fd5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (fd5Var.n2 && (S instanceof cw1)) {
                    ((cw1) S).ia(true, true);
                    break;
                }
                break;
            case 1:
                fd5Var.dismiss();
                break;
            case 2:
                fd5Var.g2 = null;
                break;
            default:
                fd5Var.u3 = null;
                break;
        }
    }
}
