// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class vg3 implements DialogInterface.OnCancelListener {
    public final /* synthetic */ yg3 a;

    public vg3(yg3 yg3Var) {
        this.a = yg3Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        yg3 yg3Var = this.a;
        Dialog dialog = yg3Var.w0;
        if (dialog != null) {
            yg3Var.onCancel(dialog);
        }
    }
}
