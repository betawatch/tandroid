// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yt6 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cu6 b;

    public /* synthetic */ yt6(cu6 cu6Var, byte b) {
        this.a = b;
        this.b = cu6Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        cu6 cu6Var = this.b;
        switch (b) {
            case 0:
                cu6Var.y0.finishFragment();
                break;
            case 1:
                cu6Var.y0.finishFragment();
                break;
            case 2:
                cu6Var.y0.finishFragment();
                break;
            default:
                cu6Var.y0.finishFragment();
                break;
        }
    }
}
