// default package

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w75 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ db5 b;

    public /* synthetic */ w75(db5 db5Var, byte b) {
        this.a = b;
        this.b = db5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        db5 db5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (db5Var.r2 && (S instanceof zv1)) {
                    ((zv1) S).ja(true, true);
                    break;
                }
                break;
            case 1:
                db5Var.dismiss();
                break;
            case 2:
                db5Var.k2 = null;
                break;
            default:
                db5Var.y3 = null;
                break;
        }
    }
}
