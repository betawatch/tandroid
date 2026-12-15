// default package

import android.content.DialogInterface;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w48 implements DialogInterface.OnDismissListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o58 b;

    public /* synthetic */ w48(o58 o58Var, byte b) {
        this.a = b;
        this.b = o58Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        o58 o58Var = this.b;
        switch (b) {
            case 0:
                o58Var.s0(false);
                break;
            default:
                o58Var.s0(false);
                break;
        }
    }
}
