// default package

import android.app.Dialog;
import android.content.DialogInterface;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
