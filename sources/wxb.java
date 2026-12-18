// default package

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class wxb extends dl3 {
    public AlertDialog E0;
    public DialogInterface.OnCancelListener F0;
    public AlertDialog G0;

    @Override // dl3
    public final Dialog P() {
        AlertDialog alertDialog = this.E0;
        if (alertDialog != null) {
            return alertDialog;
        }
        this.v0 = false;
        AlertDialog alertDialog2 = this.G0;
        if (alertDialog2 != null) {
            return alertDialog2;
        }
        Context n = n();
        mif.h(n);
        AlertDialog create = new AlertDialog.Builder(n).create();
        this.G0 = create;
        return create;
    }

    @Override // dl3, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.F0;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }
}
