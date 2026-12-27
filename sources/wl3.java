// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wl3 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ zl3 a;

    public wl3(zl3 zl3Var) {
        this.a = zl3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        zl3 zl3Var = this.a;
        Dialog dialog = zl3Var.z0;
        if (dialog != null) {
            zl3Var.onCancel(dialog);
        }
    }
}
