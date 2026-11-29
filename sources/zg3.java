// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zg3 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ ch3 a;

    public zg3(ch3 ch3Var) {
        this.a = ch3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        ch3 ch3Var = this.a;
        Dialog dialog = ch3Var.w0;
        if (dialog != null) {
            ch3Var.onCancel(dialog);
        }
    }
}
