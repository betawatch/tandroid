// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zi3 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ cj3 a;

    public zi3(cj3 cj3Var) {
        this.a = cj3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        cj3 cj3Var = this.a;
        Dialog dialog = cj3Var.z0;
        if (dialog != null) {
            cj3Var.onCancel(dialog);
        }
    }
}
