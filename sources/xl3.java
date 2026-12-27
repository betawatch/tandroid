// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class xl3 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ am3 a;

    public xl3(am3 am3Var) {
        this.a = am3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        am3 am3Var = this.a;
        Dialog dialog = am3Var.z0;
        if (dialog != null) {
            am3Var.onCancel(dialog);
        }
    }
}
