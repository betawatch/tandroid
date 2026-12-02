// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
