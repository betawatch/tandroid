// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zh3 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ ci3 a;

    public zh3(ci3 ci3Var) {
        this.a = ci3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        ci3 ci3Var = this.a;
        Dialog dialog = ci3Var.w0;
        if (dialog != null) {
            ci3Var.onCancel(dialog);
        }
    }
}
