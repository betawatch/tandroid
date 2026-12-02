// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh3 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk3 b;

    public /* synthetic */ yh3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                yk3Var.X3();
                break;
            case 1:
                if (yk3Var.Y3 != null) {
                    yk3Var.getMessagesController().v4(0L, yk3Var.Y3);
                    yk3Var.Y3 = null;
                    yk3Var.g5();
                    break;
                }
                break;
            case 2:
                yk3Var.A3(true);
                break;
            default:
                yk3Var.A3(true);
                break;
        }
    }
}
