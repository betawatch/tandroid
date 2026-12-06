// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi3 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl3 b;

    public /* synthetic */ xi3(xl3 xl3Var, byte b) {
        this.a = b;
        this.b = xl3Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        xl3 xl3Var = this.b;
        switch (b) {
            case 0:
                xl3Var.X3();
                break;
            case 1:
                if (xl3Var.Y3 != null) {
                    xl3Var.getMessagesController().w4(0L, xl3Var.Y3);
                    xl3Var.Y3 = null;
                    xl3Var.g5();
                    break;
                }
                break;
            case 2:
                xl3Var.z3(true);
                break;
            default:
                xl3Var.z3(true);
                break;
        }
    }
}
