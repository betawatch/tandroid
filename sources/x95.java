// default package

import android.content.DialogInterface;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class x95 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ed5 b;

    public /* synthetic */ x95(ed5 ed5Var, byte b) {
        this.a = b;
        this.b = ed5Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        ed5 ed5Var = this.b;
        switch (b) {
            case 0:
                e S = LaunchActivity.S();
                if (ed5Var.n2 && (S instanceof bw1)) {
                    ((bw1) S).ia(true, true);
                    break;
                }
                break;
            case 1:
                ed5Var.dismiss();
                break;
            case 2:
                ed5Var.g2 = null;
                break;
            default:
                ed5Var.u3 = null;
                break;
        }
    }
}
