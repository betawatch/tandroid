// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zf3 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ cg3 a;

    public zf3(cg3 cg3Var) {
        this.a = cg3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        cg3 cg3Var = this.a;
        Dialog dialog = cg3Var.w0;
        if (dialog != null) {
            cg3Var.onCancel(dialog);
        }
    }
}
