// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
